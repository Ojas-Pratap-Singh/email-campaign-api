package com.project.email_campaign_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AddRecipientsRequest {
    @NotEmpty(message = "Recipients list cannot be empty")
    @Valid
    private List<RecipientRequest> recipients;
}
