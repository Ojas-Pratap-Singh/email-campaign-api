package com.project.email_campaign_api.repository;

import com.project.email_campaign_api.entity.Recipient;
import com.project.email_campaign_api.entity.RecipientStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipientRepository extends JpaRepository<Recipient, Long> {
    boolean existsByCampaignIdAndEmail(Long campaignId, String email);
    long countByCampaignId(Long campaignId);
    List<Recipient> findByCampaignId(Long campaignId);
    long countByCampaignIdAndStatus(
            Long campaignId,
            RecipientStatus status
    );
}

