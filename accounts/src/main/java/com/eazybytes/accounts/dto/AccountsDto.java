package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold Account Information"
)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AccountsDto {

    @NotEmpty(message = "Account Number can not a null and empty")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "Account Number must be 10 digits")
    @Schema(
            description = "Account Number of the eazy Bank account",example = "5034789288"
    )
    private Long accountNumber;

    @NotEmpty(message = "Account Type can not be null or empty")
    @Schema(
            description = "Account Type of Eazy Bank Account",example = "Savings"
    )
    private String accountType;

    @NotEmpty(message = "BranchAddress can not be a null or Empty")
    @Schema(
            description = "Eazy Bank branch address",example = "123 Main street, New York"
    )
    private String branchAddress;
}
