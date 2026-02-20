package com.example.currency_converter.external;

import com.example.currency_converter.dto.ConvertingRequestDto;
import com.example.currency_converter.model.ValCurs;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
@AllArgsConstructor
public class DataMiner {
    private final RestTemplate restTemplate;


    public ValCurs goToWebsiteAndTakeData(LocalDate date){
        String url = "https://www.cbar.az/currencies/%s.xml";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String formattedDate = date.format(formatter);
        String resultUrl = String.format(url, formattedDate);
        return restTemplate.getForObject(resultUrl, ValCurs.class);
    }




}
