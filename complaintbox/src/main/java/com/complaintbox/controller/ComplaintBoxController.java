package com.complaintbox.controller;

import java.time.LocalDate;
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

import com.complaintbox.entity.ComplaintBox;
import com.complaintbox.service.ComplaintBoxServiceInt;

@RestController
@RequestMapping("/complaintbox")
@CrossOrigin(origins = "http://localhost:5173")
public class ComplaintBoxController {
	@Autowired
	ComplaintBoxServiceInt complaintboxServiceInt;
	/*
	 * @PostMapping("/Post")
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
	}*/
	@PostMapping("/Post")
	ComplaintBox createComplaintBox(@RequestBody ComplaintBox complaintbox) {
		return complaintboxServiceInt.createComplaintBox(complaintbox);
	}
	@GetMapping("/Get")
	List<ComplaintBox> getAllComplaintBox(){
		return complaintboxServiceInt.getAllComplaintBox();
	}
	@GetMapping("/Get/{complaintId}")
	ComplaintBox getComplaintBox(@PathVariable Long complaintId) {
		return complaintboxServiceInt.getComplaintBox(complaintId);
	}
	@GetMapping("/Get/{priority}/{complaintDate}")
	List<ComplaintBox> getComplaintBox(@PathVariable LocalDate complaintDate,@PathVariable String priority){
		return complaintboxServiceInt.getComplaintBox(complaintDate,priority);
	}
	@DeleteMapping("/Delete/{complaintId}")
	void deleteComplaintBox(@PathVariable Long complaintId) {
		complaintboxServiceInt.deleteComplaintBox(complaintId);
	}
	@PutMapping("/Put/{complaintId}")
	ComplaintBox UpdateComplaintBox(@RequestBody ComplaintBox complaintbox,@PathVariable Long compllainId) {
		return complaintboxServiceInt.updateComplaintBox(complaintbox, compllainId);
	}
}
