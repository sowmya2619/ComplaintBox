package com.hostelwaterstoragereport.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hostelwaterstoragereport.entity.HostelWaterReport;
import com.hostelwaterstoragereport.service.HostelWaterReportServiceInt;

@RestController
@RequestMapping("/hostelwaterreport")
@CrossOrigin(origins = "http://localhost:5173")
public class HostelWaterReportController {
	@Autowired
	HostelWaterReportServiceInt hostelWaterReportServiceInt;
	//creating the table
	@PostMapping("/Post")
	HostelWaterReport createhostelwaterreport(@RequestBody HostelWaterReport hostelwaterreport) {
		return hostelWaterReportServiceInt.createhostelwaterreport(hostelwaterreport);
	}
	//select the data into table using id
	@GetMapping("/GetById/{complaintId}")
	HostelWaterReport gethostelwaterreport(@PathVariable Long complaintId ) {
		return hostelWaterReportServiceInt.getHostelWaterReport(complaintId);
	}
	@GetMapping("/Get")
	List<HostelWaterReport> gethostelwaterreport(){
		return hostelWaterReportServiceInt.getAllhostelwaterReport();
	}
	@GetMapping("/GetByBlockName/{blockName}")
	List<HostelWaterReport> gethostelwaterreport(@PathVariable String blockName){
		return hostelWaterReportServiceInt.getHostelWaterReport(blockName);
	}
	@PutMapping("/Put/{complaintId}")
	public HostelWaterReport updateHostelWaterReport(
	        @RequestBody HostelWaterReport hostelwaterreport,
	        @PathVariable Long complaintId) {

	    return hostelWaterReportServiceInt
	            .updateHostelWaterReport(hostelwaterreport, complaintId);
	}
	@DeleteMapping("/Delete/{complaintId}")
	void deleteHostelWaterReport(@PathVariable Long complaintId) {
		hostelWaterReportServiceInt.deleteHostelWaterReport(complaintId);
	}
}
