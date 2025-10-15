package beu.edu.az.verilog.controller;

import beu.edu.az.verilog.request.VerilogCodeRequest;
import beu.edu.az.verilog.service.VerilogSimulatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/compilers")
public class VerilogCompilerController {

    private final VerilogSimulatorService simulatorService;

    public VerilogCompilerController(VerilogSimulatorService simulatorService) {
        this.simulatorService = simulatorService;
    }

    @PostMapping("/run")
    public ResponseEntity<String> runVerilogCode(@RequestBody VerilogCodeRequest request) {
        try {
            String result = simulatorService.simulateVerilogCode(request.getCode());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Xəta baş verdi:\n" + e.getMessage());
        }
    }
}
