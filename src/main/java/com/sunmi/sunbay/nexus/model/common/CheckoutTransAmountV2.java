package com.sunmi.sunbay.nexus.model.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Transaction amount returned by the v2 query session API.
 *
 * @since 2026-12-01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutTransAmountV2 {

    /**
     * Price currency (ISO 4217)
     */
    private String priceCurrency;

    /**
     * Total transaction amount (smallest currency unit)
     */
    private Integer transAmount;
}
