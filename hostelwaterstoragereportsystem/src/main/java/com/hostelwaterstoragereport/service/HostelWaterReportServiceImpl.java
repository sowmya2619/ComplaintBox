package com.hostelwaterstoragereport.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hostelwaterstoragereport.entity.HostelWaterReport;
import com.hostelwaterstoragereport.repository.HostelWaterReportRepository;

@Service
public class HostelWaterReportServiceImpl implements HostelWaterReportServiceInt {
	@Autowired
	HostelWaterReportRepository hostelwaterreportRepo;

	@Override
	public HostelWaterReport createhostelwaterreport(HostelWaterReport hostelwaterreport) {
		// TODO Auto-generated method stub
		return hostelwaterreportRepo.save(hostelwaterreport);
	}

	@Override
	public List<HostelWaterReport> getAllhostelwaterReport() {
		// TODO Auto-generated method stub
		return hostelwaterreportRepo.findAll();
	}

	@Override
	public HostelWaterReport getHostelWaterReport(Long complaintId) {
		// TODO Auto-generated method stub
		return hostelwaterreportRepo.findById(complaintId).get();
	}

	@Override
	public List<HostelWaterReport> getHostelWaterReport(String blockName) {
		// TODO Auto-generated method stub
		return hostelwaterreportRepo.findByBlockName(blockName);
	}

	@Override
	public HostelWaterReport updateHostelWaterReport(HostelWaterReport hostelwaterreport, Long complaintId) {
		// TODO Auto-generated method stub
		HostelWaterReport upHostelWaterReport=getHostelWaterReport(complaintId);
		upHostelWaterReport.setStudentName(hostelwaterreport.getStudentName());
		upHostelWaterReport.setStudentEmail(hostelwaterreport.getStudentEmail());
		upHostelWaterReport.setHostelName(hostelwaterreport.getHostelName());
		upHostelWaterReport.setBlockName(hostelwaterreport.getBlockName());
		upHostelWaterReport.setRoomNumber(hostelwaterreport.getRoomNumber());
		upHostelWaterReport.setComplaintType(hostelwaterreport.getComplaintType());
		upHostelWaterReport.setDescription(hostelwaterreport.getDescription());
		upHostelWaterReport.setPriority(hostelwaterreport.getPriority());
		upHostelWaterReport.setComplaintDate(hostelwaterreport.getComplaintDate());
		upHostelWaterReport.setComplaintStatus(hostelwaterreport.getComplaintStatus());
		upHostelWaterReport.setResolutionRemarks(hostelwaterreport.getResolutionRemarks());
		return hostelwaterreportRepo.save(upHostelWaterReport);
		/*
		 * Field	Java data type
complaintId	Long
studentName	String
studentEmail	String
hostelName	String
blockName	String
roomNumber	String
complaintType	String
description	String
priority	String
complaintDate	LocalDateTime
complaintStatus	String
resolutionRemarks	String

3. Sample re*/
	}

	@Override
	public void deleteHostelWaterReport(Long complaintId) {
		// TODO Auto-generated method stub
		hostelwaterreportRepo.deleteById(complaintId);
		
	}
	
}
