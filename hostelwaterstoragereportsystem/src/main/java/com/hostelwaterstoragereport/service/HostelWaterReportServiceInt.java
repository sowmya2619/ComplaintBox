package com.hostelwaterstoragereport.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hostelwaterstoragereport.entity.HostelWaterReport;

@Service
public interface HostelWaterReportServiceInt {
	//create the table using java in MYSQL
	public abstract HostelWaterReport createhostelwaterreport(HostelWaterReport hostelwaterreport);
	//selecting all the details
	public abstract List<HostelWaterReport> getAllhostelwaterReport();
	//select details using Id
	public abstract HostelWaterReport getHostelWaterReport(Long complaintId);
	//get details by block number
	public abstract List<HostelWaterReport> getHostelWaterReport(String blockName);
	// update details using id
	public abstract HostelWaterReport updateHostelWaterReport(HostelWaterReport hostelwaterreport,Long complaintId);
	//delete the details using id
	public abstract void deleteHostelWaterReport(Long complaintId);
	

}
