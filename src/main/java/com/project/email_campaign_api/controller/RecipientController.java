package com.project.email_campaign_api.controller;

import com.project.email_campaign_api.dto.AddRecipientsRequest;
import com.project.email_campaign_api.entity.Recipient;
import com.project.email_campaign_api.service.RecipientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
public class RecipientController {

    private final RecipientService recipientService;

    public RecipientController(RecipientService recipientService) {
        this.recipientService = recipientService;
    }

    @PostMapping("/{campaignId}/recipients")
    public ResponseEntity<List<Recipient>> addRecipients(
            @PathVariable Long campaignId,
            @Valid @RequestBody AddRecipientsRequest request) {

        List<Recipient> recipients =
                recipientService.addRecipients(campaignId, request);

        return ResponseEntity.ok(recipients);
    }
}
