package com.dashboard.strategic.service;

import com.dashboard.strategic.dto.StrategicInitiativeRecordWithKpiDto;

public interface SIDashboardService {

    public StrategicInitiativeRecordWithKpiDto getCompanySIDetailsWithKpi(
            String userId,
            String companyId,
            Boolean sorted
    );
}
