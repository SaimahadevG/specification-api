package com.specification.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.specification.entites.DoctorEntity;
import com.specification.requestdtos.DoctorFilterRequest;
import com.specification.services.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
	private DoctorService docService;

	@PostMapping("/search")
	public List<DoctorEntity> search(@RequestBody DoctorFilterRequest filter) {
		return docService.filter(filter);
	}
	
	@GetMapping("/details")
	public DoctorEntity getDetails(@RequestParam Integer id)
	{
	  return  docService.fetchDetails(id);
	}
}
