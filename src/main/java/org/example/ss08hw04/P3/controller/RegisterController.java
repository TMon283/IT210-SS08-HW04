package org.example.ss08hw04.P3.controller;

import jakarta.validation.Valid;
import org.example.ss08hw04.P3.dto.UserRegisterDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/register")
public class RegisterController {

    @PostMapping
    public ResponseEntity<String> register(@Valid @RequestBody UserRegisterDto dto) {
        return ResponseEntity.ok("Đăng ký thành công!");
    }
}

