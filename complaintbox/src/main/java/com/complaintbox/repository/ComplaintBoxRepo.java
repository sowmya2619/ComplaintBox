package com.complaintbox.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.complaintbox.entity.ComplaintBox;

@Repository
public interface ComplaintBoxRepo extends JpaRepository<ComplaintBox, Long>{

	List<ComplaintBox> findByComplaintDateAndPriority( LocalDate complaintDate,String priority);

	//List<ComplaintBox> findByComplaintDateAndPriority(LocalDate complaintDate, String priority);

	//List<ComplaintBox> findByComplaintBox(String priority, LocalDate complaintDate);
	

}
