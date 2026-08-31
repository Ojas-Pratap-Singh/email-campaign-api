package com.project.email_campaign_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecipientRequest {
    @NotBlank(message = "Recipient name is required")
    private String name;

    @NotBlank(message = "Recipient email is required")
    @Email(message = "Invalid email address")
    private String email;
}
