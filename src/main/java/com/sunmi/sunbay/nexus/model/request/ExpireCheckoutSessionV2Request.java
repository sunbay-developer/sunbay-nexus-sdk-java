package com.sunmi.sunbay.nexus.model.request;

import lombok.Builder;
import lombok.Data;

/**
 * Request for {@code POST /v2/checkout/session/expire}.
 *
 * @since 2026-12-01
 */
@Data
@Builder
public class ExpireCheckoutSessionV2Request {

    /**
     * Application ID assigned by SUNBAY (required)
     */
    private String appId;

    /**
     * Merchant ID assigned by SUNBAY (required)
     */
    private String merchantId;

    /**
     * The session ID to expire (required)
     */
    private String sessionId;

    /**
     * Reason for closing the session (optional)
     */
    private String reason;
}
