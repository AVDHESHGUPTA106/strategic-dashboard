package com.dashboard.strategic.serviceImpl;

import com.dashboard.strategic.dto.ActiveRecordWithKpi;
import com.dashboard.strategic.dto.SiUserDto;
import com.dashboard.strategic.dto.StrategicInitiativeRecordWithKpiDto;
import com.dashboard.strategic.repository.CompanyRepository;
import com.dashboard.strategic.service.SIDashboardService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.jpa.JpaSystemException;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class SIDashboardServiceImpl implements SIDashboardService {

    private ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    CompanyRepository companyRepository;

    @Override
    public StrategicInitiativeRecordWithKpiDto getCompanySIDetailsWithKpi(String userId, String companyId, Boolean sorted) throws BadRequestException {
        try {
            // TODO: Need to fetch active SI list directly
            List<Map<String, Object>> activeSIList = companyRepository.getActiveSIListWithKpi(userId,
                    companyId);

            StrategicInitiativeRecordWithKpiDto strategicInitiativeRecordWithKpiDto = mappingToSIDetailsWithKPI(activeSIList);
            // TODO: We may not need this logic
            if (sorted) {
                List<ActiveRecordWithKpi> recordList = strategicInitiativeRecordWithKpiDto.getRecords();
                List<Object[]> result = strategicInitiativeRepository.getSortOrderSI(userId, companyId);
                Map<String, Short> sortOrderSI = new HashMap<>();
                Map<String, Boolean> activeSIMap = new HashMap<>();
                for (Object[] row : result) {
                    String id = (String) row[0];
                    sortOrderSI.put(id, (Short) row[1]);
                    activeSIMap.put(id, (Boolean) row[2]);
                }

                List<ActiveRecordWithKpi> recordListActive = recordList.stream().filter(si -> activeSIMap.containsKey(si.getStrategicInitiativeId())
                        && activeSIMap.get(si.getStrategicInitiativeId())).collect(Collectors.toList());
                List<ActiveRecordWithKpi> recordListInActive
                        = recordList.stream().filter(si -> activeSIMap.containsKey(si.getStrategicInitiativeId())
                        && !activeSIMap.get(si.getStrategicInitiativeId())).collect(Collectors.toList());
                recordListActive.sort(Comparator.comparingInt(p -> sortOrderSI.get(p.getStrategicInitiativeId())));
                recordListInActive.sort(Comparator.comparing(ActiveRecordWithKpi::getStrategicInitiativeName));
                recordList = new ArrayList<>();
                recordList.addAll(recordListActive);
                recordList.addAll(recordListInActive);
                strategicInitiativeRecordWithKpiDto.setRecords(recordList);
            }
            return strategicInitiativeRecordWithKpiDto;
            } catch(JpaSystemException e){
                throw new BadRequestException(e.getMessage() + "cause: " + e.getRootCause());
            } catch(Exception e){
                throw new BadRequestException(e.getMessage());
            }
    }

    private StrategicInitiativeRecordWithKpiDto mappingToSIDetailsWithKPI(
            List<Map<String, Object>> activeSIList) throws IOException {

        StrategicInitiativeRecordWithKpiDto strategicInitiativeRecordWithKpiDto = new StrategicInitiativeRecordWithKpiDto();
        List<ActiveRecordWithKpi> recordList = new ArrayList<>();
        List<SiUserDto> userList = new ArrayList<>();

        activeSIList.forEach(row -> {
            ActiveRecordWithKpi record = new ActiveRecordWithKpi();
            record.setStrategicInitiativeId(Optional.ofNullable(row.get("si_id")).isPresent()
                    ? row.get("si_id").toString()
                    : null);
            record.setStrategicInitiativeName(Optional.ofNullable(row.get("si_name")).isPresent()
                    ? row.get("si_name").toString()
                    : null);
            record.setStatusColor(Optional.ofNullable(row.get("si_status_color")).isPresent()
                    ? row.get("si_status_color").toString()
                    : null);
            record.setIsEsg(Optional.ofNullable(row.get("is_esg")).isPresent()
                    ? row.get("is_esg").toString()
                    .equalsIgnoreCase("true") ? true : false
                    : false);
            record.setDescription(Optional.ofNullable(row.get("description")).isPresent()
                    ? row.get("description").toString()
                    : null);
            record.setImpact(Optional.ofNullable(row.get("impact")).isPresent()
                    ? row.get("impact").toString()
                    : null);
            if (row.get("is_owner") != null) {
                record.setIsOwner(row.get("is_owner").toString().equals("1") ? true : false);
            }

            if (Optional.ofNullable(row.get("si_status_color")).isPresent()) {
                String[] kpiStatusColor = row.get("si_status_color").toString()
                        .split(",");
                List<String> kpiList = Arrays.asList(kpiStatusColor);
                record.setKpi(kpiList);
            } else {
                record.setKpi(Collections.emptyList());
            }

            record.setTrendType(Optional.ofNullable(row.get("trend_type")).isPresent()
                    ? row.get("trend_type").toString()
                    : null);

            String user_list = Optional.ofNullable(row.get("user_list")).isPresent()
                    ? row.get("user_list").toString()
                    : null;

            List<SiUserDto> user = new ArrayList<>();
            try {
                if (Optional.ofNullable(row.get("user_list")).isPresent()) {
                    user = objectMapper.readerForListOf(SiUserDto.class)
                            .readValue(user_list);
                    record.setSiUserDto(user);
                } else {
                    record.setSiUserDto(Collections.emptyList());
                }
//                for (SiUserDto userData : record.getSiUserDto()) {
//                    if (userData.getUserPhoto() != null && !userData.getUserPhoto().isEmpty()) {
//                        String url = awsS3Service.generatePresignedURL(userData.getUserPhoto());
//                        userData.setUserPhoto(url);
//                    }
//                }
            } catch (JsonProcessingException e) {
                try {
                    throw new Exception(e.getMessage());
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
            recordList.add(record);
        });

        strategicInitiativeRecordWithKpiDto.setRecords(recordList);
        return strategicInitiativeRecordWithKpiDto;
    }

}