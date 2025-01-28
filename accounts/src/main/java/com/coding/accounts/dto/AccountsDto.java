package com.coding.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold Accounts information"
)
public class AccountsDto {

    @Schema(
            description = "AccountNo of the customer",example = "1234567890"
    )
    @NotEmpty(message = "AccountNo should not be empty")
    @Pattern(regexp = "^\\d{10}$", message = "AccountNo should be 10 digits")
    private Long accountNo;

    @Schema(
            description = "AccountType of the customer",example = "Savings"
    )
    @NotEmpty(message = "AccountType should not be empty")
    private String accountType;

    @Schema(
            description = "Branch Address of the customer",example = "123 Main Street"
    )
    @NotEmpty(message = "BranchAddress should not be empty")
    private String branchAddress;

}
