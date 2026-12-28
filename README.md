# Sunbay Java SDK

Official Java SDK for Sunbay Payment Platform

## Features

- ✅ Simple and intuitive API
- ✅ Builder pattern for easy request construction
- ✅ Support Java 8+
- ✅ Automatic authentication
- ✅ Automatic retry for GET requests
- ✅ Comprehensive exception handling
- ✅ Minimal dependencies

## Installation

### Maven

```xml
<dependency>
    <groupId>com.sunmi</groupId>
    <artifactId>sunbay-nexus-sdk-java</artifactId>
    <version>1.1.3</version>
</dependency>
```

### Gradle

```gradle
implementation 'com.sunmi:sunbay-nexus-sdk-java:1.1.3'
```

## Quick Start

### 1. Initialize Client

The `NexusClient` is thread-safe and can be reused across multiple threads. You have two options:

**Option 1: Use as a singleton (Recommended for production)**

```java
// Create once and reuse
NexusClient client = new NexusClient.Builder()
    .apiKey("{YOUR_API_KEY}")
    .baseUrl("https://open.sunbay.us")
    .build();

// Use the client throughout your application
// Remember to call client.close() when your application shuts down
```

**Option 2: Use try-with-resources (For temporary usage)**

```java
// The client implements AutoCloseable, so you can use try-with-resources
try (NexusClient client = new NexusClient.Builder()
        .apiKey("{YOUR_API_KEY}")
        .baseUrl("https://open.sunbay.us")
        .build()) {
    // Use client
    SaleResponse response = client.sale(request);
    // Client will be automatically closed when exiting the try block
}
```

### Spring Boot Integration

For Spring Boot applications, register `NexusClient` as a singleton bean and let Spring manage
its lifecycle. Since the client is thread-safe, a single instance shared by the whole application
is sufficient:

```java
@Configuration
public class SunbayConfig {

    @Bean(destroyMethod = "close")
    public NexusClient nexusClient(@Value("${sunbay.api-key}") String apiKey) {
        return new NexusClient.Builder()
                .apiKey(apiKey)
                .build();
    }
}
```

`destroyMethod = "close"` ensures the connection pool is released gracefully when the Spring
context shuts down.

Then inject and use it anywhere:

```java
@Service
public class PaymentService {

    private final NexusClient nexusClient;

    public PaymentService(NexusClient nexusClient) {
        this.nexusClient = nexusClient;
    }

    public SaleResponse pay(SaleRequest request) {
        return nexusClient.sale(request);
    }
}
```

Configuration in `application.yml`:

```yaml
sunbay:
  api-key: ${SUNBAY_API_KEY}
```

### 2. Sale Transaction

```java
import com.sunmi.sunbay.nexus.NexusClient;
import com.sunmi.sunbay.nexus.exception.SunbayBusinessException;
import com.sunmi.sunbay.nexus.exception.SunbayNetworkException;
import com.sunmi.sunbay.nexus.model.common.SaleAmount;
import com.sunmi.sunbay.nexus.model.request.SaleRequest;
import com.sunmi.sunbay.nexus.model.response.SaleResponse;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

// Assume client is already initialized (as singleton or in try-with-resources)
// NexusClient client = ... (from step 1)

// Set expiration time (optional)
ZonedDateTime expireTime = ZonedDateTime.now().plusMinutes(10);
String timeExpire = expireTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX"));

// Build amount using Builder pattern
// Note: All amount fields use Integer type and are in the smallest currency unit (cents)
// For example: 100.00 USD = 10000 cents
SaleAmount amount = SaleAmount.builder()
    .orderAmount(10000)  // 100.00 USD in cents
    .priceCurrency("USD")
    .build();

// Build sale request using Builder pattern
SaleRequest request = SaleRequest.builder()
    .appId("app_123456")
    .merchantId("mch_789012")
    .referenceOrderId("ORDER20231119001")
    .transactionRequestId("PAY_REQ_" + System.currentTimeMillis())
    .amount(amount)
    .description("Product purchase")
    .terminalSn("T1234567890")
    .timeExpire(timeExpire)
    .build();

// Execute transaction
try {
    SaleResponse response = client.sale(request);
    // If no exception is thrown, the transaction is successful
    System.out.println("Transaction ID: " + response.getTransactionId());
} catch (SunbayNetworkException e) {
    System.err.println("Network Error: " + e.getMessage());
} catch (SunbayBusinessException e) {
    System.err.println("API Error: " + e.getCode() + " - " + e.getMessage());
}
```

## API Methods

All request classes support Builder pattern for easy construction. Here are some examples:

### Transaction APIs

- `sale(SaleRequest)` - Sale transaction
- `auth(AuthRequest)` - Authorization (pre-auth)
- `forcedAuth(ForcedAuthRequest)` - Forced authorization
- `incrementalAuth(IncrementalAuthRequest)` - Incremental authorization
- `postAuth(PostAuthRequest)` - Post authorization (pre-auth completion)
- `refund(RefundRequest)` - Refund
- `voidTransaction(VoidRequest)` - Void transaction
- `abort(AbortRequest)` - Abort transaction
- `tipAdjust(TipAdjustRequest)` - Tip adjust

**Example: Authorization**

```java
AuthRequest request = AuthRequest.builder()
    .appId("app_123456")
    .merchantId("mch_789012")
    .referenceOrderId("AUTH" + System.currentTimeMillis())
    .transactionRequestId("PAY_REQ_" + System.currentTimeMillis())
    .amount(AuthAmount.builder()
        .orderAmount(20000)  // 200.00 USD in cents
        .priceCurrency("USD")
        .build())
    .description("Hotel reservation")
    .terminalSn("T1234567890")
    .build();

AuthResponse response = client.auth(request);
```

**Example: Query Transaction**

```java
QueryRequest request = QueryRequest.builder()
    .appId("app_123456")
    .merchantId("mch_789012")
    .transactionId("TXN20231119001")
    .build();

QueryResponse response = client.query(request);
```

### Query APIs

- `query(QueryRequest)` - Query transaction
- `batchQuery(BatchQueryRequest)` - Batch query
- `getTransactionReport(TransactionReportRequest)` - Get transaction report (`GET /v1/transaction/reports`), returns a download URL for the daily transaction report

### Transaction report

`getTransactionReport` returns a pre-signed `fileUrl` (valid for 30 minutes). Download it with a plain
HTTP GET, without extra headers, then compare the SHA-256 of the file with `sha256`. The file is a
gzip-compressed CSV encrypted with your PGP public key (`.csv.gz.pgp`). `PgpUtil` is a reference helper
that calls the `gpg` executable (GnuPG 2.x) with file paths. It is not used by the client and adds no
dependency. Decompress the decrypted file with `java.util.zip.GZIPInputStream`.

```java
TransactionReportResponse report = client.getTransactionReport(
    TransactionReportRequest.builder()
        .appId("app_123456")
        .reportDate("20261221")  // yyyyMMdd, a past date in your time zone
        .build());

// download report.getFileUrl() to report.csv.gz.pgp, then:
PgpUtil.decrypt("report.csv.gz.pgp", "private.asc", "report.csv.gz", null);  // passphrase or null
```

The business error code `C32` means the report is not ready yet. Try again later.

### Merchant APIs

- `merchantQuery(MerchantQueryRequest)` - Retrieve merchant profile
- `merchantTerminalsQuery(MerchantTerminalsQueryRequest)` - List merchant terminals

### Settlement APIs

- `batchClose(BatchCloseRequest)` - Batch close
- `batchCloseList(BatchCloseListRequest)` - Query closed batch records

**Example: Batch Close**

```java
BatchCloseRequest request = BatchCloseRequest.builder()
    .appId("app_123456")
    .merchantId("mch_789012")
    .transactionRequestId("BATCH_CLOSE_" + System.currentTimeMillis())
    .terminalSn("T1234567890")
    .description("End of day settlement")
    .build();

BatchCloseResponse response = client.batchClose(request);
```

### Online Checkout APIs (v2)

These methods call the v2 endpoints and coexist with the v1 checkout endpoints.

- `createCheckoutSessionV2(CreateCheckoutSessionV2Request)` - Create checkout session (`POST /v2/checkout/session/create`)
- `queryCheckoutSessionV2(QueryCheckoutSessionV2Request)` - Query checkout session (`POST /v2/checkout/session/query`)
- `expireCheckoutSessionV2(ExpireCheckoutSessionV2Request)` - Expire checkout session (`POST /v2/checkout/session/expire`)
- `onlineRefundV2(OnlineRefundV2Request)` - Online refund (`POST /v2/checkout/payment/refund`)

**Example: Create Checkout Session**

```java
CreateCheckoutSessionV2Request request = CreateCheckoutSessionV2Request.builder()
    .appId("app_123456")
    .merchantId("mch_789012")
    .referenceOrderId("ORDER" + System.currentTimeMillis())
    .amount(CheckoutAmountV2.builder()
        .orderAmount(1000)  // 10.00 USD in cents
        .priceCurrency("USD")
        .build())
    .description("Online order")
    .sessionType("hosted_page")
    .build();

CreateCheckoutSessionV2Response response = client.createCheckoutSessionV2(request);
String checkoutUrl = response.getCheckoutUrl();
```

**Example: Query and Expire Checkout Session**

```java
QueryCheckoutSessionV2Response session = client.queryCheckoutSessionV2(
    QueryCheckoutSessionV2Request.builder()
        .appId("app_123456")
        .merchantId("mch_789012")
        .sessionId(response.getSessionId())
        .build());

ExpireCheckoutSessionV2Response expired = client.expireCheckoutSessionV2(
    ExpireCheckoutSessionV2Request.builder()
        .appId("app_123456")
        .merchantId("mch_789012")
        .sessionId(response.getSessionId())
        .reason("Customer cancelled")
        .build());
```

**Example: Online Refund**

```java
OnlineRefundV2Request request = OnlineRefundV2Request.builder()
    .appId("app_123456")
    .merchantId("mch_789012")
    .transactionRequestId("REFUND_" + System.currentTimeMillis())
    .originalTransactionId("TXN20231119001")
    .amount(CheckoutAmountV2.builder()
        .orderAmount(500)
        .priceCurrency("USD")
        .build())
    .description("Customer refund")
    .build();

OnlineRefundV2Response response = client.onlineRefundV2(request);
```

## Exception Handling

The SDK throws two types of exceptions:

- **SunbayNetworkException**: Network-related errors (connection timeout, network error, etc.)
- **SunbayBusinessException**: Business logic errors (parameter validation, API business errors, etc.)

Always catch `SunbayNetworkException` before `SunbayBusinessException`:

```java
// Build request using Builder pattern
SaleRequest request = SaleRequest.builder()
    .appId("app_123456")
    .merchantId("mch_789012")
    .referenceOrderId("ORDER20231119001")
    .transactionRequestId("PAY_REQ_" + System.currentTimeMillis())
    .amount(SaleAmount.builder()
        .orderAmount(10000)  // 100.00 USD in cents
        .priceCurrency("USD")
        .build())
    .description("Product purchase")
    .terminalSn("T1234567890")
    .build();

try {
    SaleResponse response = client.sale(request);
    // If no exception is thrown, the transaction is successful
    // Use response object here
} catch (SunbayNetworkException e) {
    // Network / timeout / HTTP error. The SDK already retries idempotent GET
    // requests internally. For POST operations (sale, refund, void, ...), the SDK
    // does not retry: retrying a non-idempotent POST is only safe when you
    // guarantee idempotency at the business layer using the API's
    // transactionRequestId. Decide at your layer whether to surface, retry,
    // or query the transaction state.
    System.err.println("Network Error: " + e.getMessage());
} catch (SunbayBusinessException e) {
    // Business exception (e.g., insufficient funds, parameter error)
    System.err.println("API Error: " + e.getCode() + " - " + e.getMessage());
    if (e.getTraceId() != null) {
        System.err.println("Trace ID: " + e.getTraceId());
    }
}
```

## Configuration

```java
NexusClient client = new NexusClient.Builder()
    .apiKey("sk_test_xxx")
    .baseUrl("https://open.sunbay.us")  // Default: https://open.sunbay.us
    .connectTimeout(10000)               // Default: 10000ms (10 seconds)
    .readTimeout(30000)                   // Default: 30000ms (30 seconds)
    .maxRetries(3)                        // Default: 3 retries for GET requests
    .maxTotal(200)                        // Default: 200 (max total connections in pool)
    .maxPerRoute(200)                     // Default: 200 (max connections per route, same as maxTotal for single-host SDK)
    .build();
```

### Connection Pool Configuration

The SDK uses Apache HttpClient's connection pool to manage HTTP connections efficiently. You can configure:

- **maxTotal**: Maximum total connections in the connection pool across all routes (default: 200)
  - This is the total number of connections that can be open simultaneously across all hosts/routes
  - Example: If you have 10 different API endpoints, the total connections to all endpoints combined cannot exceed this value

- **maxPerRoute**: Maximum connections per route/host (default: 200)
  - This is the maximum number of connections that can be open to a single host/route
  - Since the SDK connects to a single host (`open.sunbay.us`), this defaults to the same value as maxTotal
  - A route is typically defined by the scheme (http/https), host, and port

**Example:**
- Default: `maxTotal = 200` and `maxPerRoute = 200`, allowing up to 200 concurrent connections to `open.sunbay.us`
- If you need higher concurrency, increase both values together (e.g., `maxTotal(500).maxPerRoute(500)`)

The SDK also automatically manages connection health:
- Expired connections are evicted automatically
- Idle connections are cleaned up after 60 seconds
- Connections have a maximum time-to-live of 5 minutes

## Requirements

- Java 8 or higher
- Apache HttpClient 5.6.1
- Jackson 2.18.8

## License

MIT License
