package com.project.email_campaign_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCampaignRequest {
    @NotBlank
    private String name;

    @NotBlank
    private String subject;

    @NotBlank
    @Email
    private String senderEmail;

    @NotBlank
    private String content;
}
