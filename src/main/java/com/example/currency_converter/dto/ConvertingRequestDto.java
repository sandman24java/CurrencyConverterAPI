package com.example.currency_converter.dto;

import com.example.currency_converter.enums.CurrencyEnum;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ConvertingRequestDto (@NotNull LocalDate date,
                                    @NotNull CurrencyEnum from,
                                    @NotNull CurrencyEnum to,
                                    @Positive BigDecimal amount)
{}
