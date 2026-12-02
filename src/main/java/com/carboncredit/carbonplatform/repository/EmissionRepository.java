package com.carboncredit.carbonplatform.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.carboncredit.carbonplatform.entity.Emission;

public interface EmissionRepository extends JpaRepository<Emission, Long> {

    List<Emission> findByCompanyId(Long companyId);

}