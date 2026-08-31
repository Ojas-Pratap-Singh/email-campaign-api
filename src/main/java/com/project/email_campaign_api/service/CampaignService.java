package com.project.email_campaign_api.service;

import com.project.email_campaign_api.dto.CampaignStatisticsResponse;
import com.project.email_campaign_api.dto.CreateCampaignRequest;
import com.project.email_campaign_api.dto.ScheduleCampaignRequest;
import com.project.email_campaign_api.entity.Campaign;
import com.project.email_campaign_api.entity.CampaignStatus;
import com.project.email_campaign_api.entity.RecipientStatus;
import com.project.email_campaign_api.exception.ResourceNotFoundException;
import com.project.email_campaign_api.repository.CampaignRepository;
import com.project.email_campaign_api.repository.RecipientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;
    private final RecipientRepository recipientRepository;


    public CampaignService(
            CampaignRepository campaignRepository,
            RecipientRepository recipientRepository) {

        this.campaignRepository = campaignRepository;
        this.recipientRepository = recipientRepository;
    }

    public Campaign createCampaign(CreateCampaignRequest request) {
        Campaign campaign = new Campaign();

        campaign.setName(request.getName());
        campaign.setSubject(request.getSubject());
        campaign.setSenderEmail(request.getSenderEmail());
        campaign.setContent(request.getContent());

        campaign.setStatus(CampaignStatus.DRAFT);

        LocalDateTime now = LocalDateTime.now();
        campaign.setCreatedAt(now);
        campaign.setUpdatedAt(now);

        return campaignRepository.save(campaign);
    }


    public List<Campaign> getAllCampaigns() {
       return campaignRepository.findAll();
    }

    public Optional<Campaign> getCampaignById(Long id) {
        return  campaignRepository.findById(id);

    }

    public Campaign scheduleCampaign(
            Long campaignId,
            ScheduleCampaignRequest request) {

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Campaign not found with id: " + campaignId));

        if (campaign.getStatus() != CampaignStatus.DRAFT) {
            throw new IllegalStateException(
                    "Only a draft campaign can be scheduled");
        }

        long recipientCount =
                recipientRepository.countByCampaignId(campaignId);

        if (recipientCount == 0) {
            throw new IllegalStateException(
                    "Campaign must have at least one recipient");
        }

        campaign.setScheduledAt(request.getScheduledAt());
        campaign.setStatus(CampaignStatus.SCHEDULED);
        campaign.setUpdatedAt(LocalDateTime.now());

        return campaignRepository.save(campaign);
    }

    public CampaignStatisticsResponse getCampaignStatistics(Long campaignId) {

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Campaign not found with id: " + campaignId));

        long totalRecipients =
                recipientRepository.countByCampaignId(campaignId);

        long deliveredCount =
                recipientRepository.countByCampaignIdAndStatus(
                        campaignId,
                        RecipientStatus.DELIVERED
                );

        long failedCount =
                recipientRepository.countByCampaignIdAndStatus(
                        campaignId,
                        RecipientStatus.FAILED
                );

        long pendingCount =
                recipientRepository.countByCampaignIdAndStatus(
                        campaignId,
                        RecipientStatus.PENDING
                );

        return new CampaignStatisticsResponse(
                campaign.getId(),
                campaign.getName(),
                campaign.getSubject(),
                campaign.getStatus(),
                totalRecipients,
                deliveredCount,
                failedCount,
                pendingCount,
                campaign.getScheduledAt()
        );
    }
}
