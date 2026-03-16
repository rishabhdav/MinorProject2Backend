package com.example.Project20.Controller;

import com.example.Project20.DTO.PredictionRequestDto;
import com.example.Project20.DTO.PredictionResponseDto;
import com.example.Project20.Services.IPredictionServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PredictionController {

    private final IPredictionServices predictionService;

    @PostMapping("/resnet-classifier")
    public ResponseEntity<PredictionResponseDto> resnet(
            @RequestBody PredictionRequestDto request){

        return ResponseEntity.ok(
                predictionService.resnetClassifier(request)
        );
    }

    @PostMapping("/cnn-classifier")
    public ResponseEntity<PredictionResponseDto> cnn(
            @RequestBody PredictionRequestDto request){

        return ResponseEntity.ok(
                predictionService.cnnClassifier(request)
        );
    }

    @PostMapping("/efficientnet-classifier")
    public ResponseEntity<PredictionResponseDto> efficientnet(
            @RequestBody PredictionRequestDto request){

        return ResponseEntity.ok(
                predictionService.efficientNetClassifier(request)
        );
    }
}