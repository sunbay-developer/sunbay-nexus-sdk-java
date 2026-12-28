package com.sunmi.sunbay.nexus.model.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import com.sunmi.sunbay.nexus.model.common.BaseResponse;

/**
 * Response for {@code GET /v1/transaction/reports}.
 * <p>
 * The report file is a gzip-compressed CSV encrypted with your PGP public key.
 * </p>
 *
 * @author andy.li, kiro
 * @since 2026-12-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class TransactionReportResponse extends BaseResponse {

    /**
     * Report date, format yyyy-MM-dd
     */
    private String reportDate;

    /**
     * Time zone used to cut the report day
     */
    private String timeZone;

    /**
     * Pre-signed download URL, valid for 30 minutes (see expiresAt)
     */
    private String fileUrl;

    /**
     * File name of the encrypted report
     */
    private String fileName;

    /**
     * Size of the encrypted file in bytes
     */
    private Long fileSize;

    /**
     * Lowercase hex SHA-256 of the encrypted file
     */
    private String sha256;

    /**
     * Number of records in the report
     */
    private Long recordCount;

    /**
     * Fingerprint of the PGP public key used to encrypt the file
     */
    private String keyFingerprint;

    /**
     * Generation time, ISO 8601 UTC date-time
     */
    private String generatedAt;

    /**
     * Download URL expiry time, ISO 8601 UTC date-time
     */
    private String expiresAt;
}
