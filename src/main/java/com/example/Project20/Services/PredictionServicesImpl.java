package com.example.Project20.Services;


import com.example.Project20.DTO.PredictionRequestDto;
import com.example.Project20.DTO.PredictionResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class PredictionServicesImpl implements IPredictionServices {

    private final RestTemplate restTemplate;

    private PredictionResponseDto callModel(String url, PredictionRequestDto request){

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<PredictionRequestDto> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<PredictionResponseDto> response =
                restTemplate.postForEntity(
                        url,
                        entity,
                        PredictionResponseDto.class
                );

        return response.getBody();
    }

    @Override
    public PredictionResponseDto resnetClassifier(PredictionRequestDto request) {

        return callModel("http://127.0.0.1:8001/predict", request);
    }

    @Override
    public PredictionResponseDto cnnClassifier(PredictionRequestDto request) {

        return callModel("http://127.0.0.1:8002/predict", request);
    }

    @Override
    public PredictionResponseDto efficientNetClassifier(PredictionRequestDto request) {

        return callModel("http://127.0.0.1:8003/predict", request);
    }
}