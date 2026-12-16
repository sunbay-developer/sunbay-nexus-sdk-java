package com.sunmi.sunbay.nexus.model.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import com.sunmi.sunbay.nexus.model.common.BaseResponse;
import com.sunmi.sunbay.nexus.model.common.CheckoutAmountV2;

/**
 * Response for {@code POST /v2/checkout/payment/refund}.
 *
 * @since 2026-12-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class OnlineRefundV2Response extends BaseResponse {

    /**
     * SUNBAY transaction ID of the refund
     */
    private String transactionId;

    /**
     * Transaction request ID, returned as-is from request
     */
    private String transactionRequestId;

    /**
     * Original transaction ID
     */
    private String originalTransactionId;

    /**
     * Transaction type
     */
    private String transactionType;

    /**
     * Transaction status
     */
    private String transactionStatus;

    /**
     * Transaction result code
     */
    private String transactionResultCode;

    /**
     * Transaction result message
     */
    private String transactionResultMsg;

    /**
     * Refund amount
     */
    private CheckoutAmountV2 amount;

    /**
     * Refund description
     */
    private String description;

    /**
     * Transaction creation time
     */
    private String createTime;

    /**
     * Transaction completion time
     */
    private String completeTime;
}
