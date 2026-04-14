package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.Company;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface CompanyRepository extends CrudRepository<Company, String> {

    @Query(value = "{CALL SP GetCompanySIWithKPI (:user id :company id)}", nativeQuery = true)
    List<Map<String, Object>> getActiveSIListWithKpi(@Param(value = "user_id") String userId,
                                                     @Param(value = "company_id") String companyId);
}
