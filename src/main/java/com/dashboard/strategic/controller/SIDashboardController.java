package com.dashboard.strategic.controller;

import com.dashboard.strategic.dto.StrategicInitiativeRecordWithKpiDto;
import com.dashboard.strategic.service.SIDashboardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SIDashboardController {

    @Autowired
    SIDashboardService sIService;

    @GetMapping("/company/strategicInitiative/dashboard")
    public ResponseEntity<StrategicInitiativeRecordWithKpiDto> getSIdetailsWithKPI(
            HttpServletRequest request, @RequestParam(value = "sorted", defaultValue = "false") Boolean sorted) {

        String token = request. getHeader("cookie");
        String companyId = request.getHeader("company_id");

        StrategicInitiativeRecordWithKpiDto strategicInitiativeWithKpiResponse = sIService.
        getCompanySIDetailsWithKpi(token, companyId, sorted);

        return ResponseEntity.ok().body(strategicInitiativeWithKpiResponse);
        }
}
