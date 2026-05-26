package com.bajaj.bfhl.controller;

import com.bajaj.bfhl.dto.BfhlRequestDto;
import com.bajaj.bfhl.dto.BfhlResponseDto;
import com.bajaj.bfhl.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@CrossOrigin(origins = "*")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    // POST /bfhl
    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponseDto> handleBfhlRequest(@RequestBody BfhlRequestDto requestDto) {
        try {
            if (requestDto == null || requestDto.getData() == null) {
                throw new IllegalArgumentException("Input data list is required");
            }
            BfhlResponseDto response = bfhlService.processData(requestDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            BfhlResponseDto errorResponse = new BfhlResponseDto(
                    false,
                    "abhay_dugaya_01052004",
                    "abhaydugaya230499@acropolis.in",
                    "0827CI231003",
                    Collections.emptyList(),
                    Collections.emptyList(),
                    Collections.emptyList(),
                    Collections.emptyList(),
                    0,
                    ""
            );
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    // GET /bfhl
    @GetMapping("/bfhl")
    public ResponseEntity<?> handleGetBfhl() {
        return ResponseEntity.ok(Collections.singletonMap("operation_code", 1));
    }

    // GET /health
    @GetMapping("/health")
    public ResponseEntity<?> handleHealthCheck() {
        return ResponseEntity.ok(Collections.singletonMap("status", "UP"));
    }
}
