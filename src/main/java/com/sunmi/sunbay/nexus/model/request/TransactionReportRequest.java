package com.sunmi.sunbay.nexus.model.request;

import lombok.Builder;
import lombok.Data;

/**
 * Request for {@code GET /v1/transaction/reports}.
 *
 * @author andy.li, kiro
 * @since 2026-12-24
 */
@Data
@Builder
public class TransactionReportRequest {

    /**
     * Application ID assigned by SUNBAY, max 32 characters (required)
     */
    private String appId;

    /**
     * Report date in your time zone, format yyyyMMdd. Must be a past date (required)
     */
    private String reportDate;
}
