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
import com.example.demo.entity.Patient;
import com.example.demo.service.BranchService;
import com.example.demo.util.ResponseStructure;

@RestController
public class BranchController{

	@Autowired
	private BranchService branchService;
	
	@PostMapping("/saveBranch")
	public ResponseEntity<ResponseStructure<Branch>> saveBranch(@RequestParam int hospital_id, @RequestBody Branch branch) {
		return branchService.saveBranch(hospital_id,branch);
	}
	
	@GetMapping("/findBranchById")
	public ResponseEntity<ResponseStructure<Branch>> findBranchById(@RequestParam int id) {
		return branchService.findBranchById(id);
	}
	
	@PutMapping("/updateBranchById")
	public ResponseEntity<ResponseStructure<Branch>> updateBranchById(@RequestParam int id , @RequestBody Branch branch) {
		return branchService.updateBranchById(id, branch);
	}
	
	@DeleteMapping("/deleteBranchById")
	public ResponseEntity<ResponseStructure<Branch>> deleteBranchById(@RequestParam int id) {
		return branchService.deleteBranchById(id);
	}
	@GetMapping("/getAllPatients")
	public ResponseEntity<ResponseStructure<List<Patient>>> findAllPatients(@RequestParam int id) {
		return branchService.findAllPatients(id);
	}
	
	
}
                                                                                                   