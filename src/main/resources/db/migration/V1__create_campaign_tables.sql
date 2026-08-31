CREATE TABLE campaigns (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    subject VARCHAR(255) NOT NULL,
    sender_email VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    scheduled_at DATETIME NULL,
    status VARCHAR(20) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,

    PRIMARY KEY (id),

    INDEX idx_campaign_status (status),
    INDEX idx_campaign_scheduled_at (scheduled_at)
);

CREATE TABLE recipients (
    id BIGINT NOT NULL AUTO_INCREMENT,
    campaign_id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,

    PRIMARY KEY (id),

    CONSTRAINT fk_recipient_campaign
        FOREIGN KEY (campaign_id)
        REFERENCES campaigns(id),

    CONSTRAINT uk_campaign_recipient_email
        UNIQUE (campaign_id, email),

    INDEX idx_recipient_campaign (campaign_id),
    INDEX idx_recipient_status (status)
);