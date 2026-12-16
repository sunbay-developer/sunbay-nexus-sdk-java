package com.sunmi.sunbay.nexus.model.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Transaction information returned by the v2 query session API.
 *
 * @since 2026-12-01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutSessionTransactionV2 {

    /**
     * SUNBAY transaction ID
     */
    private String transactionId;

    /**
     * Transaction request ID
     */
    private String transactionRequestId;

    /**
     * Transaction amount
     */
    private CheckoutTransAmountV2 amount;

    /**
     * Transaction completion time
     */
    private String completeTime;

    /**
     * Masked card number
     */
    private String maskedPan;

    /**
     * Payment method
     */
    private String paymentMethod;

    /**
     * Saved card token ID
     */
    private String tokenId;
}
