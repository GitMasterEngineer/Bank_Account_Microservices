package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@Schema(
        name = "ErrorResponse",
        description = "Schema to hold the error response Information"
)
@AllArgsConstructor
public class ErrorResponseDto {

    @Schema(
            description = "API path invoked by Client"
    )
    private String apiPath;

    @Schema(
            description = "Error code representing the error happened"
    )
    private HttpStatus errorCode;

    @Schema(
            description = "Error message representig the error happened"
    )
    private String errorMessage;

    @Schema(
            description = "Time representing where the error happened"
    )
    private LocalDateTime errorTime;

}
