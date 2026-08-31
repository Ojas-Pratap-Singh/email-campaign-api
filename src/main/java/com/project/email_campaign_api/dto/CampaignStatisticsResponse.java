package com.project.email_campaign_api.dto;


import com.project.email_campaign_api.entity.CampaignStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class CampaignStatisticsResponse {

    private Long campaignId;
    private String campaignName;
    private String subject;
    private CampaignStatus campaignStatus;

    private long totalRecipients;
    private long deliveredCount;
    private long failedCount;
    private long pendingCount;

    private LocalDateTime scheduledAt;
}
