package com.project.email_campaign_api.controller;

import com.project.email_campaign_api.dto.CampaignStatisticsResponse;
import com.project.email_campaign_api.dto.CreateCampaignRequest;
import com.project.email_campaign_api.dto.ScheduleCampaignRequest;
import com.project.email_campaign_api.entity.Campaign;
import com.project.email_campaign_api.service.CampaignProcessingService;
import com.project.email_campaign_api.service.CampaignService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService campaignService;
    private final CampaignProcessingService campaignProcessingService;

    public CampaignController(
            CampaignService campaignService,
            CampaignProcessingService campaignProcessingService) {

        this.campaignService = campaignService;
        this.campaignProcessingService = campaignProcessingService;
    }
    @PostMapping
    public ResponseEntity<Campaign> createCampaign(@Valid @RequestBody CreateCampaignRequest request) {
        Campaign campaign = campaignService.createCampaign(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(campaign);
    }

    @GetMapping
    public ResponseEntity<List<Campaign>> getAllCampaigns() {
        List<Campaign> campaigns =  campaignService.getAllCampaigns();
        return ResponseEntity.ok(campaigns);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Campaign> getCampaignById(@PathVariable Long id) {

        return campaignService.getCampaignById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/{id}/schedule")
    public ResponseEntity<Campaign> scheduleCampaign(
            @PathVariable Long id,
            @Valid @RequestBody ScheduleCampaignRequest request) {

        Campaign campaign =
                campaignService.scheduleCampaign(id, request);

        return ResponseEntity.ok(campaign);
    }

    @PostMapping("/process")
    public ResponseEntity<Campaign> processCampaign(
            @RequestParam Long campaignId) {

        Campaign campaign =
                campaignProcessingService.processCampaign(campaignId);

        return ResponseEntity.ok(campaign);
    }

    @GetMapping("/{id}/statistics")
    public ResponseEntity<CampaignStatisticsResponse> getCampaignStatistics(
            @PathVariable Long id) {

        CampaignStatisticsResponse statistics =
                campaignService.getCampaignStatistics(id);

        return ResponseEntity.ok(statistics);
    }
}
