package kg.devcats.internlabs.systemraffleaward.spin.controller;


import kg.devcats.internlabs.systemraffleaward.spin.dto.SpinDto;
import kg.devcats.internlabs.systemraffleaward.spin.payload.CreateSpinRequest;
import kg.devcats.internlabs.systemraffleaward.spin.service.SpinService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/spin")
@RequiredArgsConstructor
public class SpinController {


    private final SpinService spinService;

    @PostMapping("/create")
    public ResponseEntity<SpinDto> createSpin(@RequestBody CreateSpinRequest request) {
        SpinDto response = spinService.processSpinRequest(request);
        if ("ELIGIBLE".equals(response.status())) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }



}
