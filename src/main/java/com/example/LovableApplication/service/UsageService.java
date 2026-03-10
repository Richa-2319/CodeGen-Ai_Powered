package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.subsription.PlanLimitsResponse;
import com.example.LovableApplication.dto.subsription.UsageTodayResponse;
import org.jspecify.annotations.Nullable;

public interface UsageService {
    void recordTokenUsage(Long userId, int actualTokens);
    void checkDailyTokensUsage();
}

