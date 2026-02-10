package com.codewithhvt.shopmanagement.api;


import com.codewithhvt.shopmanagement.application.HelpService;
import com.codewithhvt.shopmanagement.domain.Help;
import com.codewithhvt.shopmanagement.dto.AddHelpRequest;
import com.codewithhvt.shopmanagement.dto.HelpRequest;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Help", description = "Help API")
@RestController
@RequestMapping("/api/help")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class HelpController {
    HelpService helpService;

    @GetMapping
    public List<Help> getHelp(
            @ParameterObject
            HelpRequest helpRequest) {
        return helpService.findHelp(helpRequest);
    }

    @PostMapping
    public String createHelp(
            @Parameter(description = "Help object to be created", required = true)
            AddHelpRequest help) {

        return helpService.insertHelp(help);
    }

    @PutMapping(value = "/{helpId}")
    public String updateHelp(
            @Parameter(description = "Help object to be updated", required = true)
                    @PathVariable Long helpId,
            AddHelpRequest help) {
        help.setHelpId(helpId);
        return helpService.updateHelp(help);
    }

    @DeleteMapping(value = "/{helpId}")
    public String deleteHelp(
           @PathVariable("helpId")
            Long helpId) {
        return helpService.deleteHelp(helpId);
    }
}
