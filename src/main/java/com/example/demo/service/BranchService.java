package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dao.BranchDao;
import com.example.demo.dao.HospitalDao;
import com.example.demo.entity.Branch;
import com.example.demo.entity.Hospital;
import com.example.demo.entity.Patient;
import com.example.demo.util.ResponseStructure;


@Service
public class BranchService {

	@Autowired
	private HospitalDao hospitalDao;
	
	@Autowired
	private BranchDao branchDao;

	public ResponseEntity<ResponseStructure<Branch>> saveBranch(int hospital_id, Branch branch) {
		// TODO Auto-generated method stub
		
		Hospital hospital = hospitalDao.findHospitalById(hospital_id);
		if(hospital.getBranchs() == null) {
			ArrayList<Branch> al= new ArrayList<>();
			al.add(branch);
			hospital.setBranchs(al);
		}else {
			branchDao.saveBranch(branch);
			hospital.getBranchs().add(branch);
		}
		hospitalDao.saveHospital(hospital);
		ResponseStructure<Branch> responseStructure= new ResponseStructure<>();
		if(branch != null) {
			responseStructure.setMessage("success");
			responseStructure.setData(branch);
			responseStructure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
		}else {
			responseStructure.setMessage(HttpStatus.NOT_FOUND.getReasonPhrase());
			responseStructure.setData(null);
			responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
			
			return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
		}
	}

	public ResponseEntity<ResponseStructure<Branch>> findBranchById(int id) {
		// TODO Auto-generated method stub
		ResponseStructure<Branch> responseStructure=new ResponseStructure<>();
		Branch b = branchDao.findBranchById(id);
		if(b != null) {
			responseStructure.setData(b);
			responseStructure.setMessage("success"); 
			responseStructure.setStatusCode(HttpStatus.OK.value()); 
			
			return new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.OK);
		}else {
			responseStructure.setData(null);
			responseStructure.setMessage(HttpStatus.NOT_FOUND.getReasonPhrase()); 
			responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value()); 
			
			return new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.OK);
		}
	}

	public ResponseEntity<ResponseStructure<Branch>> updateBranchById(int id, Branch branch) {
		// TODO Auto-generated method stub
		ResponseStructure<Branch> responseStructure= new ResponseStructure<>();
		Branch b = branchDao.updateBranchById(id,branch);
		if(b != null) {
			responseStructure.setData(b);
			responseStructure.setMessage("updated");
			responseStructure.setStatusCode(HttpStatus.OK.value());
			
			return  new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.OK);
		}else {
			throw new NullPointerException();
		}
	}

	public ResponseEntity<ResponseStructure<Branch>> deleteBranchById(int id) {
		// TODO Auto-generated method stub
		ResponseStructure<Branch> responseStructure= new ResponseStructure<>();
		boolean b = branchDao.deleteBranchById(id);
		if(b != false) {
			responseStructure.setData(null);
			responseStructure.setMessage("deleted success");
			responseStructure.setStatusCode(HttpStatus.OK.value());
			
			return  new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.OK);
		}else{
			throw new NullPointerException();
		}
	}

	public ResponseEntity<ResponseStructure<List<Patient>>> findAllPatients(int id) {
		// TODO Auto-generated method stub
		ResponseStructure<List<Patient>> responseStructure = new ResponseStructure<>();
		List<Patient> p = branchDao.findAllPatients(id);
		if(p != null) {
			responseStructure.setData(p);
			responseStructure.setMessage("success");
			responseStructure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<List<Patient>>>(HttpStatus.OK);
			
		}else {
			throw new NullPointerException();
		}
	}

	
	
	
}
