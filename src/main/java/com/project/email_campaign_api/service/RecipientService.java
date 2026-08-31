package com.project.email_campaign_api.service;

import com.project.email_campaign_api.dto.AddRecipientsRequest;
import com.project.email_campaign_api.dto.RecipientRequest;
import com.project.email_campaign_api.entity.Campaign;
import com.project.email_campaign_api.entity.Recipient;
import com.project.email_campaign_api.entity.RecipientStatus;
import com.project.email_campaign_api.exception.ConflictException;
import com.project.email_campaign_api.exception.ResourceNotFoundException;
import com.project.email_campaign_api.repository.CampaignRepository;
import com.project.email_campaign_api.repository.RecipientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class RecipientService {

    private final RecipientRepository recipientRepository;
    private final CampaignRepository campaignRepository;

    public RecipientService(
            RecipientRepository recipientRepository,
            CampaignRepository campaignRepository) {
        this.recipientRepository = recipientRepository;
        this.campaignRepository = campaignRepository;
    }

    public List<Recipient> addRecipients(
            Long campaignId,
            AddRecipientsRequest request) {

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Campaign not found with id: " + campaignId));;

        Set<String> emailsInRequest = new HashSet<>();
        List<Recipient> recipients = new ArrayList<>();

        for (RecipientRequest recipientRequest : request.getRecipients()) {

            String email = recipientRequest.getEmail()
                    .trim()
                    .toLowerCase();

            if (!emailsInRequest.add(email)) {
                throw new ConflictException(
                        "Duplicate email in request: " + email
                );
            }

            boolean alreadyExists =
                    recipientRepository.existsByCampaignIdAndEmail(
                            campaignId,
                            email
                    );

            if (alreadyExists) {
                throw new ConflictException(
                        "Recipient email already exists in this campaign: "
                                + email
                );
            }

            Recipient recipient = new Recipient();

            recipient.setCampaign(campaign);
            recipient.setName(recipientRequest.getName());
            recipient.setEmail(recipientRequest.getEmail());
            recipient.setStatus(RecipientStatus.PENDING);

            LocalDateTime now = LocalDateTime.now();
            recipient.setCreatedAt(now);
            recipient.setUpdatedAt(now);

            recipients.add(recipient);
        }

        return recipientRepository.saveAll(recipients);
    }
}
