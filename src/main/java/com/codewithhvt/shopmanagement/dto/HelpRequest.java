package com.codewithhvt.shopmanagement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class HelpRequest {
    @NotNull(message = "Staff ID cannot be null")
    Long staffId;

    Long parentHelpId;

    String status;

    String type;

    Long shopId;
}
