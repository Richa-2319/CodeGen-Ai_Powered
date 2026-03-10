package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.subsription.PlanResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface PlanService {
     List<PlanResponse> getAllActivePlans();
}
