package com.sunmi.sunbay.nexus.model.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import com.sunmi.sunbay.nexus.model.common.BaseResponse;

/**
 * Response for {@code POST /v2/checkout/session/expire}.
 *
 * @since 2026-12-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class ExpireCheckoutSessionV2Response extends BaseResponse {

    /**
     * Checkout session ID
     */
    private String sessionId;

    /**
     * Session status
     */
    private String sessionStatus;

    /**
     * Session expiry time
     */
    private String timeExpire;

    /**
     * SUNBAY transaction ID
     */
    private String transactionId;
}
