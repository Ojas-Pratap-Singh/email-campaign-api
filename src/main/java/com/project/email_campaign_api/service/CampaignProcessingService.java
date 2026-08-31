package com.project.email_campaign_api.service;

import com.project.email_campaign_api.entity.Campaign;
import com.project.email_campaign_api.entity.CampaignStatus;
import com.project.email_campaign_api.entity.Recipient;
import com.project.email_campaign_api.entity.RecipientStatus;
import com.project.email_campaign_api.exception.ConflictException;
import com.project.email_campaign_api.exception.ResourceNotFoundException;
import com.project.email_campaign_api.repository.CampaignRepository;
import com.project.email_campaign_api.repository.RecipientRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class CampaignProcessingService {

    private final CampaignRepository campaignRepository;
    private final RecipientRepository recipientRepository;

    public CampaignProcessingService(
            CampaignRepository campaignRepository,
            RecipientRepository recipientRepository) {

        this.campaignRepository = campaignRepository;
        this.recipientRepository = recipientRepository;
    }

    @Transactional
    public Campaign processCampaign(Long campaignId) {

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Campaign not found with id: " + campaignId));

        int updatedRows = campaignRepository.updateStatusIfCurrentStatus(
                campaignId,
                CampaignStatus.SCHEDULED,
                CampaignStatus.PROCESSING
        );

        if (updatedRows == 0) {
            throw new ConflictException(
                    "Campaign cannot be processed because its current status is "
                            + campaign.getStatus());
        }

        List<Recipient> recipients =
                recipientRepository.findByCampaignId(campaignId);

        for (Recipient recipient : recipients) {

            if (recipient.getStatus() != RecipientStatus.PENDING) {
                continue;
            }

            RecipientStatus result =
                    ThreadLocalRandom.current().nextBoolean()
                            ? RecipientStatus.DELIVERED
                            : RecipientStatus.FAILED;

            recipient.setStatus(result);
            recipient.setUpdatedAt(LocalDateTime.now());
        }

        recipientRepository.saveAll(recipients);

        campaign.setStatus(CampaignStatus.COMPLETED);
        campaign.setUpdatedAt(LocalDateTime.now());

        return campaignRepository.save(campaign);
    }}
