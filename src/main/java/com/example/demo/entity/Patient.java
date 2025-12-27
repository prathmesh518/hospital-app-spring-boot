package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;
@Data
@Entity
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int patient_id;
	private String patient_name;
	private int patient_age;
	private long patient_phone;
	private String patient_email;
	
	@ManyToMany(mappedBy = "patient", fetch = FetchType.LAZY)
	private List<Branch> branches;
}
