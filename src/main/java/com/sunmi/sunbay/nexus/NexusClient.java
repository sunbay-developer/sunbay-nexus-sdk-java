package com.sunmi.sunbay.nexus;

import com.sunmi.sunbay.nexus.http.HttpClient;
import com.sunmi.sunbay.nexus.constant.ApiConstants;
import com.sunmi.sunbay.nexus.exception.SunbayBusinessException;
import com.sunmi.sunbay.nexus.exception.SunbayNetworkException;
import com.sunmi.sunbay.nexus.model.request.*;
import com.sunmi.sunbay.nexus.model.response.*;

/**
 * Sunbay SDK main client
 * <p>
 * This client is thread-safe and can be safely used by multiple threads.
 * The client implements AutoCloseable, so it can be used with
 * try-with-resources.
 * </p>
 * <p>
 * All API methods may throw the following unchecked exceptions:
 * </p>
 * <ul>
 * <li>{@link SunbayBusinessException} - invalid request parameters, or the API
 * returned a business error code ({@link SunbayBusinessException#getCode()},
 * {@link SunbayBusinessException#getTraceId()})</li>
 * <li>{@link SunbayNetworkException} - network, timeout or HTTP errors. The SDK
 * retries idempotent GET requests internally. Callers that need to retry a POST
 * must own the retry policy and use the API's idempotency key
 * ({@code transactionRequestId}) to make the retry safe.</li>
 * </ul>
 *
 * @since 2025-12-10
 */
public class NexusClient implements AutoCloseable {

    private static final String DEFAULT_BASE_URL = "https://open.sunbay.us";
    private static final int DEFAULT_CONNECT_TIMEOUT = 10000;
    private static final int DEFAULT_READ_TIMEOUT = 30000;
    private static final int DEFAULT_MAX_RETRIES = 3;
    private static final int DEFAULT_MAX_TOTAL = 200;
    private static final int DEFAULT_MAX_PER_ROUTE = 200;

    private final HttpClient httpClient;

    private NexusClient(Builder builder) {
        this.httpClient = new HttpClient(
                builder.apiKey,
                builder.baseUrl,
                builder.connectTimeout,
                builder.readTimeout,
                builder.maxRetries,
                builder.maxTotal,
                builder.maxPerRoute);
    }

    /**
     * Sale transaction
     *
     * @param request sale request
     * @return sale response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public SaleResponse sale(SaleRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR, "SaleRequest cannot be null",
                    null);
        }
        return httpClient.post(ApiConstants.PATH_SALE, request, SaleResponse.class);
    }

    /**
     * Authorization (pre-auth)
     *
     * @param request auth request
     * @return auth response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public AuthResponse auth(AuthRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR, "AuthRequest cannot be null",
                    null);
        }
        return httpClient.post(ApiConstants.PATH_AUTH, request, AuthResponse.class);
    }

    /**
     * Forced authorization
     *
     * @param request forced auth request
     * @return forced auth response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public ForcedAuthResponse forcedAuth(ForcedAuthRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "ForcedAuthRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_FORCED_AUTH, request, ForcedAuthResponse.class);
    }

    /**
     * Incremental authorization
     *
     * @param request incremental auth request
     * @return incremental auth response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public IncrementalAuthResponse incrementalAuth(IncrementalAuthRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "IncrementalAuthRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_INCREMENTAL_AUTH, request, IncrementalAuthResponse.class);
    }

    /**
     * Post authorization (pre-auth completion)
     *
     * @param request post auth request
     * @return post auth response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public PostAuthResponse postAuth(PostAuthRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR, "PostAuthRequest cannot be null",
                    null);
        }
        return httpClient.post(ApiConstants.PATH_POST_AUTH, request, PostAuthResponse.class);
    }

    /**
     * Refund
     *
     * @param request refund request
     * @return refund response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public RefundResponse refund(RefundRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR, "RefundRequest cannot be null",
                    null);
        }
        return httpClient.post(ApiConstants.PATH_REFUND, request, RefundResponse.class);
    }

    /**
     * Void transaction
     *
     * @param request void request
     * @return void response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public VoidResponse voidTransaction(VoidRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR, "VoidRequest cannot be null",
                    null);
        }
        return httpClient.post(ApiConstants.PATH_VOID, request, VoidResponse.class);
    }

    /**
     * Abort transaction
     *
     * @param request abort request
     * @return abort response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public AbortResponse abort(AbortRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR, "AbortRequest cannot be null",
                    null);
        }
        return httpClient.post(ApiConstants.PATH_ABORT, request, AbortResponse.class);
    }

    /**
     * Tip adjust
     *
     * @param request tip adjust request
     * @return tip adjust response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public TipAdjustResponse tipAdjust(TipAdjustRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "TipAdjustRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_TIP_ADJUST, request, TipAdjustResponse.class);
    }

    /**
     * Query transaction
     *
     * @param request query request
     * @return query response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public QueryResponse query(QueryRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR, "QueryRequest cannot be null",
                    null);
        }
        return httpClient.get(ApiConstants.PATH_QUERY, request, QueryResponse.class);
    }

    /**
     * List transactions
     * <p>
     * Returns a paginated list of transactions for the specified merchant.
     * Uses token-based pagination: if the response contains a nextToken, pass it back
     * in the next request to fetch the following page.
     * </p>
     *
     * @param request list transactions request
     * @return list transactions response containing a page of transaction records
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public ListTransactionsResponse listTransactions(ListTransactionsRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "ListTransactionsRequest cannot be null", null);
        }
        return httpClient.get(ApiConstants.PATH_LIST_TRANSACTIONS, request, ListTransactionsResponse.class);
    }

    /**
     * Get transaction report
     * <p>
     * Returns a pre-signed download URL (valid for 30 minutes) for the daily transaction
     * report of an application. The file is a gzip-compressed CSV encrypted with your PGP
     * public key. Business error code {@code C32} means the report is not ready yet.
     * </p>
     *
     * @param request transaction report request
     * @return transaction report response containing the download URL and file metadata
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public TransactionReportResponse getTransactionReport(TransactionReportRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "TransactionReportRequest cannot be null", null);
        }
        return httpClient.get(ApiConstants.PATH_TRANSACTION_REPORTS, request, TransactionReportResponse.class);
    }

    /**
     * Batch query
     * <p>
     * Query batch summary data, returns statistics grouped by channel code and
     * price currency.
     * </p>
     *
     * @param request batch query request
     * @return batch query response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public BatchQueryResponse batchQuery(BatchQueryRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "BatchQueryRequest cannot be null", null);
        }
        return httpClient.get(ApiConstants.PATH_BATCH_QUERY, request, BatchQueryResponse.class);
    }

    /**
     * Batch close
     * <p>
     * Close the current transaction batch and trigger settlement process. After
     * batch close,
     * all transactions in the batch will enter the settlement process.
     * </p>
     *
     * @param request batch close request
     * @return batch close response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public BatchCloseResponse batchClose(BatchCloseRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "BatchCloseRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_BATCH_CLOSE, request, BatchCloseResponse.class);
    }

    /**
     * Retrieve merchant profile
     * <p>
     * Returns basic identity, address, MCC, and status of the merchant.
     * </p>
     *
     * @param request merchant query request
     * @return merchant query response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public MerchantQueryResponse merchantQuery(MerchantQueryRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "MerchantQueryRequest cannot be null", null);
        }
        return httpClient.get(ApiConstants.PATH_MERCHANT_QUERY, request, MerchantQueryResponse.class);
    }

    /**
     * List terminals bound to the specified merchant (v1)
     * <p>
     * Up to 100 items per response. Uses token-based pagination: if the response
     * contains a nextToken, pass it back in the next request to fetch the following page.
     * </p>
     *
     * @param request merchant terminals query request
     * @return merchant terminals query response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     * @deprecated Use {@link #merchantTerminalsQueryV2(MerchantTerminalsQueryRequest)} instead
     */
    @Deprecated
    public MerchantTerminalsQueryResponse merchantTerminalsQuery(MerchantTerminalsQueryRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "MerchantTerminalsQueryRequest cannot be null", null);
        }
        return httpClient.get(ApiConstants.PATH_MERCHANT_TERMINALS_QUERY, request,
                MerchantTerminalsQueryResponse.class);
    }

    /**
     * List terminals bound to the specified merchant (v2)
     * <p>
     * Page size is controlled via the size parameter (default 100, max 200).
     * Uses token-based pagination: if the response contains a nextToken, pass it back
     * in the next request to fetch the following page.
     * </p>
     *
     * @param request merchant terminals v2 query request
     * @return merchant terminals v2 query response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public MerchantTerminalsV2QueryResponse merchantTerminalsQueryV2(MerchantTerminalsV2QueryRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "MerchantTerminalsV2QueryRequest cannot be null", null);
        }
        return httpClient.get(ApiConstants.PATH_MERCHANT_TERMINALS_QUERY_V2, request,
                MerchantTerminalsV2QueryResponse.class);
    }

    /**
     * Batch close list query
     * <p>
     * Query closed (settled) batch records. You can filter results by payment channel
     * and time range. If no time range is specified, the API returns data from the last
     * 7 days by default. The maximum query span is 30 days.
     * </p>
     *
     * @param request batch close list request
     * @return batch close list response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public BatchCloseListResponse batchCloseList(BatchCloseListRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "BatchCloseListRequest cannot be null", null);
        }
        return httpClient.get(ApiConstants.PATH_BATCH_CLOSE_LIST, request, BatchCloseListResponse.class);
    }

    /**
     * Create Hosted Payment Page checkout session ({@code POST /v1/checkout/create-session}).
     *
     * @param request create session request
     * @return response including checkout URL and expiry
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public CreateCheckoutSessionResponse createCheckoutSession(CreateCheckoutSessionRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "CreateCheckoutSessionRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_CREATE_SESSION, request,
                CreateCheckoutSessionResponse.class);
    }

    /**
     * Expire (close) an existing checkout session, making it immediately invalid
     * ({@code POST /v1/checkout/expire-session}).
     *
     * @param request expire session request
     * @return expire session response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public ExpireCheckoutSessionResponse expireCheckoutSession(ExpireCheckoutSessionRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "ExpireCheckoutSessionRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_EXPIRE_SESSION, request,
                ExpireCheckoutSessionResponse.class);
    }

    /**
     * Online direct payment ({@code POST /v1/checkout/sale}), e.g. Google Pay / Apple Pay.
     *
     * @param request direct payment request
     * @return payment response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public CheckoutDirectPaymentResponse checkoutDirectPayment(CheckoutDirectPaymentRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "CheckoutDirectPaymentRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_SALE, request, CheckoutDirectPaymentResponse.class);
    }

    /**
     * Online refund ({@code POST /v1/checkout/refund}).
     * <p>
     * Either {@code originalTransactionId} or {@code originalTransactionRequestId} must be provided
     * in the request to identify the original transaction to refund.
     * </p>
     *
     * @param request online refund request
     * @return online refund response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public OnlineRefundResponse onlineRefund(OnlineRefundRequest request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "OnlineRefundRequest cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_REFUND, request, OnlineRefundResponse.class);
    }

    /**
     * Create checkout session ({@code POST /v2/checkout/session/create}). The session type decides where the
     * customer pays: hosted page, element or SDK.
     *
     * @param request create session request
     * @return create session response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public CreateCheckoutSessionV2Response createCheckoutSessionV2(CreateCheckoutSessionV2Request request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "CreateCheckoutSessionV2Request cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_SESSION_CREATE_V2, request, CreateCheckoutSessionV2Response.class);
    }

    /**
     * Query a checkout session ({@code POST /v2/checkout/session/query}).
     *
     * @param request query session request
     * @return session status and transaction information
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public QueryCheckoutSessionV2Response queryCheckoutSessionV2(QueryCheckoutSessionV2Request request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "QueryCheckoutSessionV2Request cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_SESSION_QUERY_V2, request, QueryCheckoutSessionV2Response.class);
    }

    /**
     * Expire (close) a checkout session ({@code POST /v2/checkout/session/expire}).
     *
     * @param request expire session request
     * @return expire session response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public ExpireCheckoutSessionV2Response expireCheckoutSessionV2(ExpireCheckoutSessionV2Request request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "ExpireCheckoutSessionV2Request cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_SESSION_EXPIRE_V2, request, ExpireCheckoutSessionV2Response.class);
    }

    /**
     * Online refund ({@code POST /v2/checkout/payment/refund}).
     *
     * @param request online refund request
     * @return online refund response
     * @throws SunbayBusinessException if the request is invalid or the API returns a business
     *         error code
     * @throws SunbayNetworkException  if a network, timeout or HTTP error occurs
     */
    public OnlineRefundV2Response onlineRefundV2(OnlineRefundV2Request request) {
        if (request == null) {
            throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                    "OnlineRefundV2Request cannot be null", null);
        }
        return httpClient.post(ApiConstants.PATH_CHECKOUT_PAYMENT_REFUND_V2, request, OnlineRefundV2Response.class);
    }

    /**
     * Close client and release resources
     */
    public void close() {
        httpClient.close();
    }

    /**
     * Builder for SunbayClient
     */
    public static class Builder {
        private String apiKey;
        private String baseUrl = DEFAULT_BASE_URL;
        private int connectTimeout = DEFAULT_CONNECT_TIMEOUT;
        private int readTimeout = DEFAULT_READ_TIMEOUT;
        private int maxRetries = DEFAULT_MAX_RETRIES;
        private Integer maxTotal = DEFAULT_MAX_TOTAL;
        private Integer maxPerRoute = DEFAULT_MAX_PER_ROUTE;

        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        public Builder connectTimeout(int connectTimeout) {
            this.connectTimeout = connectTimeout;
            return this;
        }

        public Builder readTimeout(int readTimeout) {
            this.readTimeout = readTimeout;
            return this;
        }

        public Builder maxRetries(int maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * Set maximum total connections in the connection pool
         *
         * @param maxTotal maximum total connections (default: 200)
         * @return builder
         */
        public Builder maxTotal(int maxTotal) {
            this.maxTotal = maxTotal;
            return this;
        }

        /**
         * Set maximum connections per route in the connection pool
         *
         * @param maxPerRoute maximum connections per route (default: 200)
         * @return builder
         */
        public Builder maxPerRoute(int maxPerRoute) {
            this.maxPerRoute = maxPerRoute;
            return this;
        }

        public NexusClient build() {
            if (apiKey == null || apiKey.isEmpty()) {
                throw new SunbayBusinessException(ApiConstants.ERROR_CODE_PARAMETER_ERROR,
                        "API key cannot be null or empty", null);
            }
            return new NexusClient(this);
        }
    }
}
