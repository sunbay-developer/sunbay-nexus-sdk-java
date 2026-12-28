package com.sunmi.sunbay.nexus.constant;

/**
 * API constants
 *
 * @since 2025-12-10
 */
public class ApiConstants {

    /**
     * Parameter error code (C17)
     */
    public static final String ERROR_CODE_PARAMETER_ERROR = "C17";

    /**
     * HTTP methods
     */
    public static final String HTTP_METHOD_POST = "POST";
    public static final String HTTP_METHOD_GET = "GET";

    /**
     * HTTP status codes
     */
    public static final int HTTP_STATUS_OK_START = 200;
    public static final int HTTP_STATUS_OK_END = 300;
    public static final int HTTP_STATUS_CLIENT_ERROR_START = 400;
    public static final int HTTP_STATUS_CLIENT_ERROR_END = 500;
    public static final int HTTP_STATUS_SERVER_ERROR_START = 500;

    /**
     * Response success code
     */
    public static final String RESPONSE_SUCCESS_CODE = "0";

    /**
     * Authorization header prefix
     */
    public static final String AUTHORIZATION_BEARER_PREFIX = "Bearer ";

    /**
     * JSON field names
     */
    public static final String JSON_FIELD_CODE = "code";
    public static final String JSON_FIELD_MSG = "msg";
    public static final String JSON_FIELD_DATA = "data";
    public static final String JSON_FIELD_TRACE_ID = "traceId";

    /**
     * Getter method name prefix length
     */
    public static final int GETTER_METHOD_PREFIX_LENGTH = 3;

    /**
     * Semi-integration API path prefix
     */
    public static final String SEMI_INTEGRATION_PREFIX = "/v1/semi-integration";

    /**
     * Common API path prefix
     */
    public static final String COMMON_PREFIX = "/v1";

    /**
     * Semi-integration transaction API paths
     */
    public static final String PATH_SALE = SEMI_INTEGRATION_PREFIX + "/transaction/sale";
    public static final String PATH_AUTH = SEMI_INTEGRATION_PREFIX + "/transaction/auth";
    public static final String PATH_FORCED_AUTH = SEMI_INTEGRATION_PREFIX + "/transaction/forced-auth";
    public static final String PATH_INCREMENTAL_AUTH = SEMI_INTEGRATION_PREFIX + "/transaction/incremental-auth";
    public static final String PATH_POST_AUTH = SEMI_INTEGRATION_PREFIX + "/transaction/post-auth";
    public static final String PATH_REFUND = SEMI_INTEGRATION_PREFIX + "/transaction/refund";
    public static final String PATH_VOID = SEMI_INTEGRATION_PREFIX + "/transaction/void";
    public static final String PATH_ABORT = SEMI_INTEGRATION_PREFIX + "/transaction/abort";
    public static final String PATH_TIP_ADJUST = SEMI_INTEGRATION_PREFIX + "/transaction/tip-adjust";
    public static final String PATH_QUERY = COMMON_PREFIX + "/transaction/query";
    public static final String PATH_LIST_TRANSACTIONS = COMMON_PREFIX + "/transaction/list";
    public static final String PATH_TRANSACTION_REPORTS = COMMON_PREFIX + "/transaction/reports";

    /**
     * Settlement API paths
     */
    public static final String PATH_BATCH_QUERY = COMMON_PREFIX + "/settlement/batch-query";
    public static final String PATH_BATCH_CLOSE = COMMON_PREFIX + "/settlement/batch-close";
    public static final String PATH_BATCH_CLOSE_LIST = COMMON_PREFIX + "/settlement/batch-close-list";

    /**
     * Merchant API paths
     */
    public static final String PATH_MERCHANT_QUERY = COMMON_PREFIX + "/merchant/query";
    /**
     * @deprecated Use {@link #PATH_MERCHANT_TERMINALS_QUERY_V2} instead
     */
    @Deprecated
    public static final String PATH_MERCHANT_TERMINALS_QUERY = COMMON_PREFIX + "/merchant/terminals/query";
    public static final String PATH_MERCHANT_TERMINALS_QUERY_V2 = "/v2/merchant/terminal/query";

    /**
     * Online checkout API paths (Hosted Payment Page and direct payment)
     */
    public static final String PATH_CHECKOUT_CREATE_SESSION = COMMON_PREFIX + "/checkout/create-session";
    public static final String PATH_CHECKOUT_EXPIRE_SESSION = COMMON_PREFIX + "/checkout/expire-session";
    public static final String PATH_CHECKOUT_SALE = COMMON_PREFIX + "/checkout/sale";
    public static final String PATH_CHECKOUT_REFUND = COMMON_PREFIX + "/checkout/refund";

    /**
     * Online checkout v2 API paths
     */
    public static final String PATH_CHECKOUT_SESSION_CREATE_V2 = "/v2/checkout/session/create";
    public static final String PATH_CHECKOUT_SESSION_QUERY_V2 = "/v2/checkout/session/query";
    public static final String PATH_CHECKOUT_SESSION_EXPIRE_V2 = "/v2/checkout/session/expire";
    public static final String PATH_CHECKOUT_PAYMENT_REFUND_V2 = "/v2/checkout/payment/refund";

    private ApiConstants() {
    }
}
