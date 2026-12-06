package com.hostelwaterstoragereport.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hostelwaterstoragereport.entity.HostelWaterReport;

@Repository
public interface HostelWaterReportRepository extends JpaRepository<HostelWaterReport,Long> {

	List<HostelWaterReport> findByBlockName(String blockName);

	//List<HostelWaterReport> findBlockName1(String blockName);

	//List<HostelWaterReport> findBlockName(String blockName);

}
