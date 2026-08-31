package com.project.email_campaign_api.service;

import com.project.email_campaign_api.controller.CampaignController;
import org.mockito.Mock;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@WebMvcTest(CampaignController.class)
public class CampaignServiceTest {
    @MockitoBean
    private CampaignService campaignService;
}
