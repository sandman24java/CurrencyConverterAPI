package com.example.currency_converter.controller;


import com.example.currency_converter.dto.ConvertingRequestDto;
import com.example.currency_converter.dto.ConvertingResponseDto;
import com.example.currency_converter.service.ConverterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/converter")
@RequiredArgsConstructor
public class ConverterController {
    private final ConverterService converterService;



    @PostMapping("/convert")
    @ResponseStatus(HttpStatus.OK)
    public ConvertingResponseDto doConversion(@RequestBody ConvertingRequestDto req) {
        return converterService.doConversion(req);
    }






}
