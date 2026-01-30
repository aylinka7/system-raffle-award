package kg.devcats.internlabs.systemraffleaward.spin.controller;


import jakarta.validation.Valid;
import kg.devcats.internlabs.systemraffleaward.spin.dto.CreateSpinRequest;
import kg.devcats.internlabs.systemraffleaward.spin.dto.SpinResponse;
import kg.devcats.internlabs.systemraffleaward.spin.service.SpinService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/spin")
@RequiredArgsConstructor
public class SpinController {

    private final SpinService spinService;

    @PostMapping("/create")
    public ResponseEntity<SpinResponse> createSpin(@Valid @RequestBody CreateSpinRequest request) {
        log.info("Received spin request for user: {}", request.getUserId());
        SpinResponse response = spinService.processSpinRequest(request);

        return response.isProcessed()
                ? ResponseEntity.ok(response)
                : ResponseEntity.badRequest().body(response);
    }

}
