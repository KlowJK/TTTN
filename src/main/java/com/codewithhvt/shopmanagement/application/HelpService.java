package com.codewithhvt.shopmanagement.application;

import com.codewithhvt.shopmanagement.domain.Help;
import com.codewithhvt.shopmanagement.domain.Staff;
import com.codewithhvt.shopmanagement.dto.AddHelpRequest;
import com.codewithhvt.shopmanagement.dto.HelpRequest;
import com.codewithhvt.shopmanagement.infra.HelpRepository;
import com.codewithhvt.shopmanagement.infra.StaffRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class HelpService {
    HelpRepository helpRepository;
    StaffRepository staffRepository;

    public List<Help> findHelp(HelpRequest helpRequest) {
        return helpRepository.findStaffHelp(
                helpRequest.getStaffId(),
                helpRequest.getParentHelpId(),
                helpRequest.getStatus(),
                helpRequest.getType(),
                helpRequest.getShopId()
        );
    }

  public List<Help> findAllHelp() {
      List<Help> helps = helpRepository.findAll();
      List<Help> helps1 = helps.stream()
              .filter(help -> "Active".equals(help.getStatus()))
              .collect(Collectors.toList());
      return helps1;
  }

    public String insertHelp(AddHelpRequest request) {
        Staff staff = staffRepository.findById(request.getParentHelpId()).orElseThrow(() ->  new RuntimeException("Staff not found"));

        Help parentHelp = null;
        if(request.getParentHelpId() != null) {
            parentHelp = helpRepository.findById(request.getParentHelpId()).orElseThrow(() ->  new RuntimeException("Parent Help not found"));
        }
        Help helpNew = Help.builder()
                .helpName(request.getHelpName())
                .parentHelpId(parentHelp)
                .type(request.getType())
                .position(request.getPosition())
                .content(request.getContent())
                .status(request.getStatus())
                .createdUser(staff)
                .build();
        helpRepository.save(helpNew);
        return "Help request inserted successfully";
    }

    public String updateHelp(AddHelpRequest request) {
        Staff staff = staffRepository.findById(request.getParentHelpId()).orElseThrow(()-> new RuntimeException("Staff not found"));

        Help existingHelp = helpRepository.findById(request.getHelpId()).orElseThrow(() -> new RuntimeException("Help not found"));

        existingHelp.setHelpName(request.getHelpName());
        if(request.getParentHelpId() != null) {
            Help parentHelp = helpRepository.findById(request.getParentHelpId()).orElseThrow(() -> new RuntimeException("Parent Help not found"));
            existingHelp.setParentHelpId(parentHelp);
        } else {
            existingHelp.setParentHelpId(null);
        }
        existingHelp.setType(request.getType());
        existingHelp.setPosition(request.getPosition());
        existingHelp.setContent(request.getContent());
        existingHelp.setStatus(request.getStatus());
        existingHelp.setCreatedUser(staff);

        helpRepository.save(existingHelp);
        return "Help request updated successfully";
    }

    public String deleteHelp(Long request) {
        Help existingHelp = helpRepository.findById(request).orElseThrow(() -> new RuntimeException("Help not found"));
        existingHelp.setStatus("0");
        helpRepository.save(existingHelp);
        return "Help request deleted successfully";
    }

}
