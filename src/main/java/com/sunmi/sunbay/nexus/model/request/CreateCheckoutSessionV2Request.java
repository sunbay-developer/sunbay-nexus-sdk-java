package com.sunmi.sunbay.nexus.model.request;

import java.util.List;

import lombok.Builder;
import lombok.Data;

import com.sunmi.sunbay.nexus.model.common.CheckoutAmountV2;
import com.sunmi.sunbay.nexus.model.common.CheckoutProductV2;

/**
 * Request for {@code POST /v2/checkout/session/create}.
 *
 * @since 2026-12-01
 */
@Data
@Builder
public class CreateCheckoutSessionV2Request {

    /**
     * Application ID assigned by SUNBAY (required)
     */
    private String appId;

    /**
     * Merchant ID assigned by SUNBAY (required)
     */
    private String merchantId;

    /**
     * Merchant reference order ID (required)
     */
    private String referenceOrderId;

    /**
     * Amount breakdown (required)
     */
    private CheckoutAmountV2 amount;

    /**
     * Order description (required)
     */
    private String description;

    /**
     * Session type: hosted_page (default) / element / sdk (optional)
     */
    private String sessionType;

    /**
     * Customer ID (optional)
     */
    private String customerId;

    /**
     * Whether the customer may save the card (optional)
     */
    private Boolean allowSaveCard;

    /**
     * Cart line items (optional)
     */
    private List<CheckoutProductV2> productList;

    /**
     * Whether to collect the billing address (optional)
     */
    private Boolean collectBillingAddress;

    /**
     * Whether to collect the shipping address (optional)
     */
    private Boolean collectShippingAddress;

    /**
     * Return URL after payment completes or is cancelled (optional)
     */
    private String merchantReturnUrl;

    /**
     * Async webhook URL (optional)
     */
    private String notifyUrl;
}
