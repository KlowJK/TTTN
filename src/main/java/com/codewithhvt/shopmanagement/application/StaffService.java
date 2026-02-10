package com.codewithhvt.shopmanagement.application;

import com.codewithhvt.shopmanagement.domain.Staff;
import com.codewithhvt.shopmanagement.dto.StaffRequest;
import com.codewithhvt.shopmanagement.infra.StaffRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class StaffService {
    StaffRepository staffRepository;

    public List<Staff> findStaff(StaffRequest staffRequest) {
        List<Staff> staff =staffRepository.findStaff(
                staffRequest.getStatus(),
                staffRequest.getStaffCode(),
                staffRequest.getStaffName(),
                staffRequest.getTel(),
                staffRequest.getShopId(),
                staffRequest.getHelpId(),
                staffRequest.getIdNo());
        return staff;
    }
}
