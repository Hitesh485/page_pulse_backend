package com.example.digital_heroes.page_pulse.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for website audit")
public class AuditRequest {

    @NotBlank(message = "URL cannot be blank")
    @Schema(
            description = "Website URL to audit",
            example = "https://example.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String url;
}
