package kg.devcats.internlabs.systemraffleaward.admin.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class SpinCostNotFoundException extends RuntimeException {

    public SpinCostNotFoundException() {
        super("Spin cost config not found");
    }
}

