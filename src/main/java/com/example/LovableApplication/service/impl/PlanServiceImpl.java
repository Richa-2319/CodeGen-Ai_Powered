package com.example.LovableApplication.service.impl;

import com.example.LovableApplication.dto.subsription.PlanResponse;
import com.example.LovableApplication.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }
}
