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
public class StaffRequest {
    @NotNull(message = "Status cannot be null")
    String status;

    String staffCode;

    String staffName;

    String tel;

    Long shopId;

    Long helpId;

    String idNo;
}
