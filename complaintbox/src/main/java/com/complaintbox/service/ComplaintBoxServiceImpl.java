package com.complaintbox.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.complaintbox.entity.ComplaintBox;
import com.complaintbox.repository.ComplaintBoxRepo;
@Service
public class ComplaintBoxServiceImpl implements ComplaintBoxServiceInt {
	@Autowired
	ComplaintBoxRepo complaintboxrepo;
	/*//create the dable in mysql
	public abstract ComplaintBox createComplaintBox(ComplaintBox complaintbox,Long complaintId);
	//retrive select the details
	public abstract List<ComplaintBox> getAllComplaintBox();
	//retrive based on id
	public abstract ComplaintBox getComplaintBox(Long complaintId);
	//retrive using another diff arguments
	public abstract List<ComplaintBox> getComplaintBox(String priority,LocalDate complaintDate);
	//delete using id 
	void deleteComplaintBox(Long complaintId);
	//update records 
	public abstract ComplaintBox updateComplaintBox(ComplaintBox complaintbox,Long complaintId);*/

	@Override
	public ComplaintBox createComplaintBox(ComplaintBox complaintbox) {
		// TODO Auto-generated method stub
		return complaintboxrepo.save(complaintbox);
	}

	@Override
	public List<ComplaintBox> getAllComplaintBox() {
		// TODO Auto-generated method stub
		return complaintboxrepo.findAll();
	}

	@Override
	public ComplaintBox getComplaintBox(Long complaintId) {
		// TODO Auto-generated method stub
		return complaintboxrepo.findById(complaintId).get();
	}

	@Override
	public List<ComplaintBox> getComplaintBox(LocalDate complaintDate,String priority){
		// TODO Auto-generated method stub
		return complaintboxrepo.findByComplaintDateAndPriority(complaintDate,priority);
	}

	@Override
	public void deleteComplaintBox(Long complaintId) {
		deleteComplaintBox(complaintId);
	}

	@Override
	public ComplaintBox updateComplaintBox(ComplaintBox complaintbox, Long complaintId) {
		// TODO Auto-generated method stub
		/*Long ComplaintId;
		String studentName;
		String studentEmail;
		String complaintTitle;
		String complaintDescription;
		String category;
		LocalDate complaintDate;
		String priority;*/
		ComplaintBox upcomplaintbox=getComplaintBox(complaintId);
		upcomplaintbox.setStudentName(complaintbox.getStudentName());
		upcomplaintbox.setStudentEmail(complaintbox.getStudentEmail());
		upcomplaintbox.setPriority(complaintbox.getPriority());
		upcomplaintbox.setCategory(complaintbox.getCategory());
		upcomplaintbox.setComplaintDate(complaintbox.getComplaintDate());
		upcomplaintbox.setComplaintDescription(complaintbox.getComplaintDescription());
		upcomplaintbox.setComplaintTitle(complaintbox.getComplaintTitle());
		upcomplaintbox.setComplaintId(complaintbox.getComplaintId());
		return complaintboxrepo.save(complaintbox);
	}
}
