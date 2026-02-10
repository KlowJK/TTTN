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
public class AddHelpRequest {

    Long helpId;

    @NotNull(message = "Help Name cannot be null")
    String helpName;

    Long parentHelpId;

    @NotNull(message = "Help Type cannot be null")
    String type;

    @NotNull(message = "Help Position cannot be null")
    String position;

    @NotNull(message = "Help Content cannot be null")
    String content;

    @NotNull(message = "Help Status cannot be null")
    String status;

    @NotNull(message = "Staff ID cannot be null")
    Long staffId;
}
