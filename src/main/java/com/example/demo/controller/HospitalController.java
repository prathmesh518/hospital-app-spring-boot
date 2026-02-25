package com.example.demo.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Branch;
import com.example.demo.entity.Hospital;
import com.example.demo.service.HospitalService;
import com.example.demo.util.ResponseStructure;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
public class HospitalController {

	@Autowired
	private HospitalService hospitalService;
	
	
    @PostMapping("/saveHospital")
	public ResponseEntity<ResponseStructure<Hospital>> saveHospital(@RequestBody @Valid Hospital hospital) {
		return hospitalService.saveHospital(hospital);
	}
    
    @GetMapping("/findHospitalById")
    public ResponseEntity<ResponseStructure<Hospital>> findHospitalById(@RequestParam int id) {
		return hospitalService.findHospitalById(id);
	}
    
    @PutMapping("/updateHospital")
    public ResponseEntity<ResponseStructure<Hospital>> updateHospital(@RequestParam int id,@RequestBody Hospital hospital) {
    	return hospitalService.updateHospital(id,hospital);
		
	}
    
    @DeleteMapping("/deleteHaospital")
    public ResponseEntity<ResponseStructure<Hospital>> deleteHospital(@RequestParam int id) {
		return hospitalService.deleteHospital(id);
	}
    
    @GetMapping("/findAllHospital")
    public List<Hospital> findAllHospital() {
		return hospitalService.findAllHospital();
	}
    
    @GetMapping("/getBranchOfHospitalById")
    public ResponseEntity<ResponseStructure<List<Branch>>> getBranchOfHospitalById(@RequestParam int id) {
		return hospitalService.getBranchOfHospitalById(id);
	}


    @GetMapping("/excel")
	public void downloadHospitalExcel(HttpServletResponse response) throws Exception {
	
		response.setContentType("application/octet-stream");
		String headerKey="Content-Disposition";
		String headerValue ="attachment;filename=hospital.xls";
		response.setHeader(headerKey, headerValue);
		
		
		 hospitalService.downloadHospitalExcel(response);
	}
}
