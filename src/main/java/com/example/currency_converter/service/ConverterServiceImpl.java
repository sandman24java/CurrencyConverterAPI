package com.example.currency_converter.service;

import com.example.currency_converter.dto.ConvertingRequestDto;
import com.example.currency_converter.dto.ConvertingResponseDto;
import com.example.currency_converter.exception.ConverterErrorEnum;
import com.example.currency_converter.exception.ConverterException;
import com.example.currency_converter.external.DataMiner;
import com.example.currency_converter.model.ValCurs;
import com.example.currency_converter.model.ValType;
import com.example.currency_converter.model.Valute;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@AllArgsConstructor
public class ConverterServiceImpl implements ConverterService {

    private final DataMiner dataMiner;

    @Override
    public ConvertingResponseDto doConversion(ConvertingRequestDto req) {

        ValCurs valCurs = dataMiner.goToWebsiteAndTakeData(req.date());


        BigDecimal rateFrom = req.from().name().equals("AZN") ? BigDecimal.ONE : null;
        BigDecimal rateTo = req.to().name().equals("AZN") ? BigDecimal.ONE : null;


        for (ValType valType : valCurs.getValType()) {
            for (Valute valute : valType.getValute()) {
                if (req.from().name().equals(valute.getCode())) {
                    BigDecimal value = new BigDecimal(valute.getValue());
                    BigDecimal nominal = new BigDecimal(valute.getNominal());
                    rateFrom = value.divide(nominal, 6, RoundingMode.HALF_UP);

                }


                if (req.to().name().equals(valute.getCode())) {
                    BigDecimal value = new BigDecimal(valute.getValue());
                    BigDecimal nominal = new BigDecimal(valute.getNominal());
                    rateTo = value.divide(nominal, 6, RoundingMode.HALF_UP);
                }
            }
        }

        if (rateFrom == null || rateTo == null) {
            throw new ConverterException(ConverterErrorEnum.NO_CURRENCY_FOUND);
        }


        BigDecimal result = req.amount()
                .multiply(rateFrom)
                .divide(rateTo, 2, RoundingMode.HALF_UP);

        return new ConvertingResponseDto(result);
    }
}
