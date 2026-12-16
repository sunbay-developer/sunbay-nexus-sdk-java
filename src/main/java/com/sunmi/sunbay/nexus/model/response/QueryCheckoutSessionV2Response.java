package com.sunmi.sunbay.nexus.model.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import com.sunmi.sunbay.nexus.model.common.BaseResponse;
import com.sunmi.sunbay.nexus.model.common.CheckoutSessionTransactionV2;
import com.sunmi.sunbay.nexus.model.common.CheckoutTransAmountV2;

/**
 * Response for {@code POST /v2/checkout/session/query}.
 *
 * @since 2026-12-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class QueryCheckoutSessionV2Response extends BaseResponse {

    /**
     * Checkout session ID
     */
    private String sessionId;

    /**
     * Session status: ACTIVE / PROCESSING / COMPLETED / EXPIRED / INACTIVE
     */
    private String sessionStatus;

    /**
     * Order status: U / P / S / F / C
     */
    private String orderStatus;

    /**
     * Merchant reference order ID
     */
    private String referenceOrderId;

    /**
     * Order amount
     */
    private CheckoutTransAmountV2 amount;

    /**
     * Session expiry time
     */
    private String timeExpire;

    /**
     * Transaction information
     */
    private CheckoutSessionTransactionV2 transaction;
}
