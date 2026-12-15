package com.example.account_service.dto.subscription;

public record PlanResponse( Long id,
                            String name,
                            Integer maxProjects,
                            Integer maxTokensPerDay,
                            Boolean unlimitedAi,
                            String price) {
}
