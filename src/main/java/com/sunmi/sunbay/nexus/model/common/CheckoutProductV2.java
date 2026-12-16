package com.sunmi.sunbay.nexus.model.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Single entry in the v2 checkout {@code productList}.
 *
 * @since 2026-12-01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutProductV2 {

    /**
     * Item name
     */
    private String name;

    /**
     * Quantity
     */
    private Integer quantity;

    /**
     * Unit price (smallest currency unit)
     */
    private Integer unitPrice;
}
