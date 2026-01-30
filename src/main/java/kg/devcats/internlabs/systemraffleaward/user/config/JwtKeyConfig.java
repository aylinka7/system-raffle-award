package kg.devcats.internlabs.systemraffleaward.user.config;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.UUID;

@Configuration
@EnableConfigurationProperties(AppSecurityProperties.class)
public class JwtKeyConfig {
  @Bean
  public KeyPair jwtKeyPair(AppSecurityProperties props) {
    if (!props.useDevGeneratedKeys()) {
      // Здесь подключай загрузку ключей из ENV/Secret Manager (base64 PEM) — в проде так и надо.
      throw new IllegalStateException("Provide real JWT keys via secret manager / env (prod mode).");
    }
    try {
      KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
      gen.initialize(2048);
      return gen.generateKeyPair();
    } catch (Exception e) {
      throw new IllegalStateException("Cannot generate RSA keys", e);
    }
  }

  @Bean
  public JwtEncoder jwtEncoder(KeyPair keyPair) {
    RSAPublicKey pub = (RSAPublicKey) keyPair.getPublic();
    RSAPrivateKey priv = (RSAPrivateKey) keyPair.getPrivate();

    String kid = UUID.randomUUID().toString();
    RSAKey rsaKey = new RSAKey.Builder(pub)
        .privateKey(priv)
        .keyID(kid)
        .build();

    JWKSet jwkSet = new JWKSet(rsaKey);
    JWKSource<SecurityContext> jwkSource = new ImmutableJWKSet<>(jwkSet);
    return new NimbusJwtEncoder(jwkSource);
  }

  @Bean
  public JwtDecoder jwtDecoder(KeyPair kp) {
    RSAPublicKey pub = (RSAPublicKey) kp.getPublic();
    return NimbusJwtDecoder.withPublicKey(pub).build();
  }
}
