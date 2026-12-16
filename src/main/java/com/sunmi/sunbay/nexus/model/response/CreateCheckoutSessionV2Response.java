package com.sunmi.sunbay.nexus.model.response;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;

import com.sunmi.sunbay.nexus.model.common.BaseResponse;
import com.sunmi.sunbay.nexus.model.common.CheckoutAmountV2;
import com.sunmi.sunbay.nexus.model.common.CheckoutProductV2;

/**
 * Response for {@code POST /v2/checkout/session/create}.
 *
 * @since 2026-12-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class CreateCheckoutSessionV2Response extends BaseResponse {

    /**
     * Checkout session ID
     */
    private String sessionId;

    /**
     * Application ID
     */
    private String appId;

    /**
     * Merchant ID
     */
    private String merchantId;

    /**
     * Merchant reference order ID
     */
    private String referenceOrderId;

    /**
     * Amount breakdown
     */
    private CheckoutAmountV2 amount;

    /**
     * Order description
     */
    private String description;

    /**
     * Session expiry time
     */
    private String timeExpire;

    /**
     * URL of the hosted payment page (hosted_page session type)
     */
    private String checkoutUrl;

    /**
     * Client secret for the element checkout (element session type)
     */
    private String checkoutClientSecret;

    /**
     * Customer access secret
     */
    private String customerAccessSecret;

    /**
     * Whether the customer may save the card
     */
    private Boolean allowSaveCard;

    /**
     * Cart line items
     */
    private List<CheckoutProductV2> productList;

    /**
     * Whether billing address is collected on checkout
     */
    private Boolean collectBillingAddress;

    /**
     * Whether shipping address is collected on checkout
     */
    private Boolean collectShippingAddress;

    /**
     * Return URL after payment completes or is cancelled
     */
    private String merchantReturnUrl;

    /**
     * Async webhook URL
     */
    private String notifyUrl;
}
