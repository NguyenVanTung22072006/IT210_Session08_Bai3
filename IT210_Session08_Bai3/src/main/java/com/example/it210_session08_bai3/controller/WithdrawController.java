package com.example.it210_session08_bai3.controller;

import com.example.it210_session08_bai3.dto.WithdrawRequestDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class WithdrawController {

    @PostMapping("/withdraw")
    public String withdraw(@Valid @RequestBody WithdrawRequestDto request) {
        return "Rút tiền thành công";
    }
}