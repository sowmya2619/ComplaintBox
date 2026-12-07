package com.complaintbox.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="complaintbox")
public class ComplaintBox {
/*Field	Java data type
complaintId	Long
studentName	String
studentEmail	String
complaintTitle	String
complaintDescription	String
category	String
complaintDate	LocalDate
priority	String
*/
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Long ComplaintId;
	String studentName;
	String studentEmail;
	String complaintTitle;
	String complaintDescription;
	String category;
	LocalDate complaintDate;
	String priority;
	public Long getComplaintId() {
		return ComplaintId;
	}
	public void setComplaintId(Long complaintId) {
		ComplaintId = complaintId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getStudentEmail() {
		return studentEmail;
	}
	public void setStudentEmail(String studentEmail) {
		this.studentEmail = studentEmail;
	}
	public String getComplaintTitle() {
		return complaintTitle;
	}
	public void setComplaintTitle(String complaintTitle) {
		this.complaintTitle = complaintTitle;
	}
	public String getComplaintDescription() {
		return complaintDescription;
	}
	public void setComplaintDescription(String complaintDescription) {
		this.complaintDescription = complaintDescription;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public LocalDate getComplaintDate() {
		return complaintDate;
	}
	public void setComplaintDate(LocalDate complaintDate) {
		this.complaintDate = complaintDate;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	
}
