package com.example.Taskmanager_Proj_1.ProfantiyFilter;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProfanityService {
    private final RestTemplate restTemplate;

    @Value("${profanity-api-url}")
    private String apiUrl;

    public ProfanityResponse checkText(String text) {
        URI uri = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("text", text)
                .build()
                .encode()
                .toUri();

        Map response = restTemplate.getForObject(uri, Map.class);
        String censored = response != null ? (String) response.get("result") : null;

        ProfanityResponse result = new ProfanityResponse();
        result.setCensoredText(censored);
        result.setContainsProfanity(censored != null && text != null && !censored.equals(text));
        return result;
    }
}
