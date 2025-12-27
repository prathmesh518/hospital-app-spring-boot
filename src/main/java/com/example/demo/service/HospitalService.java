package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dao.HospitalDao;
import com.example.demo.entity.Branch;
import com.example.demo.entity.Hospital;
import com.example.demo.util.ResponseStructure;

@Service
public class HospitalService {

	@Autowired
	private HospitalDao hospitalDao;

	public ResponseEntity<ResponseStructure<Hospital>> saveHospital(Hospital hospital) {
		// TODO Auto-generated method stub
		ResponseStructure<Hospital> responseStructure= new ResponseStructure<>();
	      Hospital hospital1 = hospitalDao.saveHospital(hospital);
	    if(hospital1 != null) {
	    	responseStructure.setMessage("success");
	    	responseStructure.setData(hospital);
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
	    	
	    }else {
	    	responseStructure.setMessage(" not success");
	    	responseStructure.setData(null);
	    	responseStructure.setStatusCode(HttpStatus.NOT_MODIFIED.value()); 
	    	
	        return  new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.NOT_FOUND);
	    	
	    }
		
	}

	public ResponseEntity<ResponseStructure<Hospital>> findHospitalById(int id) {
		// TODO Auto-generated method stub
		ResponseStructure<Hospital> responseStructure=new ResponseStructure<>();
		Hospital hospital = hospitalDao.findHospitalById(id);
		if(hospital != null) {
			responseStructure.setMessage("success");
	    	responseStructure.setData(hospital);
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
		}else {
			responseStructure.setMessage(HttpStatus.NOT_FOUND.getReasonPhrase());
	    	responseStructure.setData(null);
	    	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value()); 
	    	
	        return  new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.NOT_FOUND);
		}
	}

	public ResponseEntity<ResponseStructure<Hospital>> updateHospital(int id, Hospital hospital) {
		// TODO Auto-generated method stub
		ResponseStructure<Hospital> responseStructure=new ResponseStructure<>();
		Hospital h = hospitalDao.findHospitalById(id);
		if(h != null) {
			hospital.setHospital_id(h.getHospital_id());
			hospitalDao.saveHospital(hospital);
			responseStructure.setMessage("updated");
	    	responseStructure.setData(hospital);
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
		}else {
			responseStructure.setMessage(HttpStatus.NOT_FOUND.getReasonPhrase());
	    	responseStructure.setData(null);
	    	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value()); 
	    	
	        return  new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.NOT_FOUND);
		}
	}

	public ResponseEntity<ResponseStructure<Hospital>> deleteHospital(int id) {
		// TODO Auto-generated method stub
		
		Hospital h = hospitalDao.findHospitalById(id);
		if(h != null) {
			ResponseStructure<Hospital> responseStructure=new ResponseStructure<>();
			hospitalDao.deleteHospital(id);
			responseStructure.setMessage("delete success");
	    	responseStructure.setData(null);
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
		}else {
			throw new NullPointerException();
		}
	}

	public List<Hospital> findAllHospital() {
		// TODO Auto-generated method stub
		return hospitalDao.findAllHopital();
	}

	public ResponseEntity<ResponseStructure<List<Branch>>> getBranchOfHospitalById(int id) {
		// TODO Auto-generated method stub
		ResponseStructure<List<Branch>> responseStructure=new ResponseStructure<>();
		Hospital h = hospitalDao.findHospitalById(id);
		if(h != null) {
			List<Branch> b = h.getBranchs();
			responseStructure.setData(b);
			responseStructure.setMessage("success");
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	return new ResponseEntity<ResponseStructure<List<Branch>>>(responseStructure,HttpStatus.ACCEPTED);
		}else {
			responseStructure.setMessage(HttpStatus.NOT_FOUND.getReasonPhrase());
	    	responseStructure.setData(null);
	    	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value()); 
	    	
	        return  new ResponseEntity<ResponseStructure<List<Branch>>>(responseStructure,HttpStatus.NOT_FOUND);
		}
	}
	
}
