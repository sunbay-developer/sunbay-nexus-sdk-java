package com.sunmi.sunbay.nexus.model.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Amount breakdown for the v2 online payment APIs (create session, refund). transAmount is the total transaction amount.
 *
 * @since 2026-12-01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutAmountV2 {

    /**
     * Order amount (smallest currency unit)
     */
    private Integer orderAmount;

    /**
     * Price currency (ISO 4217)
     */
    private String priceCurrency;

    /**
     * Surcharge amount
     */
    private Integer surchargeAmount;

    /**
     * Tax amount
     */
    private Integer taxAmount;

    /**
     * Tip amount
     */
    private Integer tipAmount;

    /**
     * Total transaction amount (smallest currency unit)
     */
    private Integer transAmount;
}
