package com.project.email_campaign_api.repository;

import com.project.email_campaign_api.entity.Campaign;
import com.project.email_campaign_api.entity.CampaignStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    @Transactional
    @Modifying
    @Query("""
            UPDATE Campaign c
            SET c.status = :newStatus,
                c.updatedAt = CURRENT_TIMESTAMP
            WHERE c.id = :campaignId
              AND c.status = :currentStatus
            """)
    int updateStatusIfCurrentStatus(
            @Param("campaignId") Long campaignId,
            @Param("currentStatus") CampaignStatus currentStatus,
            @Param("newStatus") CampaignStatus newStatus
    );
}
