package com.sunmi.sunbay.nexus.model.request;

import lombok.Builder;
import lombok.Data;

/**
 * Request for {@code POST /v2/checkout/session/query}.
 *
 * @since 2026-12-01
 */
@Data
@Builder
public class QueryCheckoutSessionV2Request {

    /**
     * Application ID assigned by SUNBAY (required)
     */
    private String appId;

    /**
     * Merchant ID assigned by SUNBAY (required)
     */
    private String merchantId;

    /**
     * Checkout session ID (required)
     */
    private String sessionId;
}
