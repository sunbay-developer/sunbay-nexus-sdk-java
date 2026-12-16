package com.sunmi.sunbay.nexus.model.request;

import lombok.Builder;
import lombok.Data;

import com.sunmi.sunbay.nexus.model.common.CheckoutAmountV2;

/**
 * Request for {@code POST /v2/checkout/payment/refund}.
 *
 * @since 2026-12-01
 */
@Data
@Builder
public class OnlineRefundV2Request {

    /**
     * Application ID assigned by SUNBAY (required)
     */
    private String appId;

    /**
     * Merchant ID assigned by SUNBAY (required)
     */
    private String merchantId;

    /**
     * Transaction request ID, unique per request (required)
     */
    private String transactionRequestId;

    /**
     * Original transaction ID to refund (required)
     */
    private String originalTransactionId;

    /**
     * Refund amount (required)
     */
    private CheckoutAmountV2 amount;

    /**
     * Refund description (required)
     */
    private String description;

    /**
     * Additional data returned as-is (optional)
     */
    private String attach;

    /**
     * Async webhook URL (optional)
     */
    private String notifyUrl;
}
