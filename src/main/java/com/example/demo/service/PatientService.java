package com.example.demo.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dao.BranchDao;
import com.example.demo.dao.PatientDao;
import com.example.demo.entity.Branch;
import com.example.demo.entity.Patient;
import com.example.demo.util.ResponseStructure;

@Service
public class PatientService {

	@Autowired
	private PatientDao patientDao;
	
	@Autowired
	private BranchDao branchDao;

	public ResponseEntity<ResponseStructure<Patient>> savePatient(int id,Patient patient) {
		// TODO Auto-generated method stub
		Branch b = branchDao.findBranchById(id);
		
		if(b.getPatient() == null) {
			ArrayList<Patient> al=new ArrayList<>();
			al.add(patient);
			b.setPatient(al);
		}else {
			patientDao.savePatient(patient);
			b.getPatient().add(patient);
		}
		
		ResponseStructure<Patient> responseStructure=new ResponseStructure<>();
		branchDao.saveBranch(b);
		responseStructure.setData(patient);
		responseStructure.setMessage("success");
		responseStructure.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<Patient>>(responseStructure,HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Patient>> findPatientById(int id) {
		// TODO Auto-generated method stub
		ResponseStructure<Patient> responseStructure=new ResponseStructure<>();
		Patient p = patientDao.findPatientById(id);
		if(p != null) {
			responseStructure.setData(p);
			responseStructure.setMessage("success");
			responseStructure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Patient>>(responseStructure,HttpStatus.OK);
		}else {
			throw new NullPointerException();
		}
	}

	public ResponseEntity<ResponseStructure<Patient>> updatePatientById(int id, Patient patient) {
		// TODO Auto-generated method stub
		ResponseStructure<Patient> responseStructure=new ResponseStructure<>();
		Patient p = patientDao.findPatientById(id);
		if(p != null) {
			patient.setPatient_id(p.getPatient_id());
			patientDao.savePatient(p);
			responseStructure.setData(p);
			responseStructure.setMessage("success");
			responseStructure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Patient>>(responseStructure,HttpStatus.OK);
		}else {
			throw new NullPointerException();
		}
	}

	public ResponseEntity<ResponseStructure<Patient>> deleteById(int id) {
		// TODO Auto-generated method stub
		ResponseStructure<Patient> responseStructure=new ResponseStructure<>();
		Patient p = patientDao.findPatientById(id);
		if(p != null) {
			patientDao.deleteById(id);
			responseStructure.setData(null);
			responseStructure.setMessage("success");
			responseStructure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Patient>>(responseStructure,HttpStatus.OK);
		}else {
			throw new NullPointerException();
		}
		
	}
}
