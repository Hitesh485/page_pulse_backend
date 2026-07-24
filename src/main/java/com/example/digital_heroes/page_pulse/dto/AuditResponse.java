package com.example.digital_heroes.page_pulse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Website audit report")
public class AuditResponse {

    @Schema(description = "HTTP status code", example = "200")
    private int status;

    @Schema(description = "Response time in milliseconds", example = "342")
    private long responseTime;

    @Schema(description = "Page title", example = "Example Domain")
    private String title;

    @Schema(description = "Meta description of the page")
    private String metaDescription;

    @Schema(description = "Number of H1 tags", example = "1")
    private int h1Count;

    @Schema(description = "Number of images missing alt attributes", example = "2")
    private int missingAltImages;

    @Schema(description = "Approximate word count", example = "278")
    private int wordCount;
}
