package com.complaintbox.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.complaintbox.entity.ComplaintBox;


@Service
public interface ComplaintBoxServiceInt  {
	/*//create the table using java in MYSQL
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
	public abstract void deleteHostelWaterReport(Long complaintId);*/
	//create the dable in mysql
	public abstract ComplaintBox createComplaintBox(ComplaintBox complaintbox);
	//retrive select the details
	public abstract List<ComplaintBox> getAllComplaintBox();
	//retrive based on id
	public abstract ComplaintBox getComplaintBox(Long complaintId);
	//retrive using another diff arguments
	public abstract List<ComplaintBox> getComplaintBox(LocalDate complaintDate,String priority);
	//delete using id 
	void deleteComplaintBox(Long complaintId);
	//update records 
	public abstract ComplaintBox updateComplaintBox(ComplaintBox complaintbox,Long complaintId);
	

}
