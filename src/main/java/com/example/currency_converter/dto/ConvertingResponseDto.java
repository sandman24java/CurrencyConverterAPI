package com.example.currency_converter.dto;

import com.example.currency_converter.enums.CurrencyEnum;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ConvertingResponseDto (BigDecimal result)
{}
