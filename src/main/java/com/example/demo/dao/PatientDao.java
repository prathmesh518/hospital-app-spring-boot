package com.example.demo.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Repository;


import com.example.demo.entity.Patient;
import com.example.demo.repository.PatientRepository;

@Repository
public class PatientDao {

	@Autowired
	private PatientRepository patientRepository;
	
	

	public Patient savePatient(Patient patient) {
		// TODO Auto-generated method stub
		return patientRepository.save(patient);
	}



	public Patient findPatientById(int id) {
		// TODO Auto-generated method stub
		Optional<Patient> p = patientRepository.findById(id);
		return p.isPresent()? p.get(): null;
	}



	public boolean deleteById(int id) {
		// TODO Auto-generated method stub
		Patient p = findPatientById(id);
		if(p != null) {
			 patientRepository.delete(p);
			 return true;
		}else {
			return false;
		}
	}
}
