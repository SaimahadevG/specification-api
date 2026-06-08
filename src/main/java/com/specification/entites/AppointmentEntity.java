package com.specification.entites;

import java.time.LocalDate;

import com.specification.enums.AppointmentEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appointments", indexes = { @Index(name = "idx_appointments_doctor", columnList = "doctor_id") })
public class AppointmentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "date")
	private LocalDate date;

	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	private AppointmentEnum status;

	@Column(name = "patient_name")
	private String patientName;

	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private DoctorEntity doctor;
}
