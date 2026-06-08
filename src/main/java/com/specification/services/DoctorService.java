package com.specification.services;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.specification.entites.AppointmentEntity;
import com.specification.entites.DoctorEntity;
import com.specification.repositories.DoctorRepository;
import com.specification.requestdtos.DoctorFilterRequest;
import com.specification.specifications.DoctorSpecification;

@Service
public class DoctorService {

	@Autowired
	private DoctorRepository doctorRepo;

	private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("name", "rating", "experienceInYears");

	public List<DoctorEntity> filter(DoctorFilterRequest req) {

		Specification<DoctorEntity> spec = Specification.where(DoctorSpecification.nameContains(req.getName()))
				.and(DoctorSpecification.hasExperience(req.getExperienceInYears()))
				.and(DoctorSpecification.isAvailable(req.getIsAvailable()))
				.and(DoctorSpecification.ratingBetween(req.getMinRating(), req.getMaxRating()))
				.and(DoctorSpecification.experienceGreaterThan(req.getExperienceGreaterThan()))
				.and(DoctorSpecification.inLocation(req.getLocation()))
				.and(DoctorSpecification.hasDepartment(req.getDeptName()))
				.and(DoctorSpecification.statusIn(req.getAppointmentStatus()))
				.and(DoctorSpecification.inHospital(req.getHospitalName()));

		String sortBy = (req.getSortBy() != null && ALLOWED_SORT_FIELDS.contains(req.getSortBy())) ? req.getSortBy()
				: "name";

		String sortDir = req.getSortDir() != null ? req.getSortDir() : "desc";

		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		return doctorRepo.findAll(spec, sort);
	}

	public DoctorEntity fetchDetails(Integer id) {

		 DoctorEntity docEntity = doctorRepo.findById(Long.valueOf(id)).orElseThrow(() -> new RuntimeException("no doc found"));
		 for(AppointmentEntity doc:docEntity.getAppointments())
		 {
			 System.out.println(doc.getPatientName());
		 }
		 System.out.println(docEntity.getDepartment().getLocation());
		 System.out.println(docEntity.getAddress().getCity());
		 return docEntity;
	}
}