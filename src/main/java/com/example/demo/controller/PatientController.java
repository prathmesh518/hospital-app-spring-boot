package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Patient;
import com.example.demo.service.PatientService;
import com.example.demo.util.ResponseStructure;

@RestController
public class PatientController {

	@Autowired
	private PatientService patientService;
	
	@PostMapping("/savePatient")
	public ResponseEntity<ResponseStructure<Patient>> savePaitent(@RequestParam int id,@RequestBody Patient patient ) {
		return patientService.savePatient(id ,patient);
	}
	
	@GetMapping("/findPatientById")
	public ResponseEntity<ResponseStructure<Patient>> findPatientById(@RequestParam int id) {
		return patientService.findPatientById(id);
	}
	
	@PutMapping("/updatePatientById")
	private ResponseEntity<ResponseStructure<Patient>> updatePatientById(@RequestParam int id, @RequestParam Patient patient) {
		return patientService.updatePatientById(id,patient);
	}
	
	@DeleteMapping("/deleteById")
	private ResponseEntity<ResponseStructure<Patient>> deleteById(@RequestParam int id) {
		return patientService.deleteById(id);
	}
	
	
}
