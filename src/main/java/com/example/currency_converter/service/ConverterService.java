package com.example.currency_converter.service;

import com.example.currency_converter.dto.ConvertingRequestDto;
import com.example.currency_converter.dto.ConvertingResponseDto;

public interface ConverterService {

    public ConvertingResponseDto doConversion(ConvertingRequestDto req);
}
