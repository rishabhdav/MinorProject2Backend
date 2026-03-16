package com.example.Project20.Services;

import com.example.Project20.DTO.PredictionRequestDto;
import com.example.Project20.DTO.PredictionResponseDto;
public interface IPredictionServices {

    PredictionResponseDto resnetClassifier(PredictionRequestDto request);

    PredictionResponseDto cnnClassifier(PredictionRequestDto request);

    PredictionResponseDto efficientNetClassifier(PredictionRequestDto request);

}