package com.example.LovableApplication.mapper;

import com.example.LovableApplication.dto.subsription.PlanResponse;
import com.example.LovableApplication.dto.subsription.SubscriptionResponse;
import com.example.LovableApplication.entity.Plan;
import com.example.LovableApplication.entity.Subscription;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {

    SubscriptionResponse toSubscriptionResponse(Subscription subscription);

    PlanResponse toPlanResponse(Plan plan);
}

