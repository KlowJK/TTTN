package com.codewithhvt.shopmanagement.api;

import com.codewithhvt.shopmanagement.application.StaffService;
import com.codewithhvt.shopmanagement.domain.Staff;
import com.codewithhvt.shopmanagement.dto.StaffRequest;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class StaffController {
    StaffService staffService;

    @GetMapping
    public List<Staff> getAllStaff(
            @ParameterObject
            @Valid
            StaffRequest staffRequest) {
        System.out.println("Status received: " + staffRequest.getStatus());
        return staffService.findStaff(staffRequest);
    }

}
