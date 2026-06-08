package com.specification.requestdtos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DoctorFilterRequest {
	private String name;
	private Integer experienceInYears;
	private Boolean isAvailable;
	private Double minRating;
	private Double maxRating;
	private Integer experienceGreaterThan;
	private String location;
	private String deptName;
	private List<String> appointmentStatus;
	private String hospitalName;
	private String sortBy = "name"; 
	private String sortDir = "desc";
}
