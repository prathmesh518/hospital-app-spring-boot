package com.example.demo.dao;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Branch;
import com.example.demo.entity.Patient;
import com.example.demo.repository.BranchRepositoryJPA;

@Repository
public class BranchDao {

	@Autowired
	private BranchRepositoryJPA branchRepositoryJPA;

	public Branch saveBranch(Branch branch) {
		// TODO Auto-generated method stub
		return branchRepositoryJPA.save(branch);
	}

	public Branch findBranchById(int id) {
		// TODO Auto-generated method stub
		Optional<Branch> b = branchRepositoryJPA.findById(id);
		if(b.isPresent()) {
			return b.get();
		}else {
			return null;
		}
		
	}

	public Branch updateBranchById(int id, Branch branch) {
		// TODO Auto-generated method stub
		Branch b = findBranchById(id);
		if(b != null) {
			branch.setBranch_id(b.getBranch_id());
			
			return branchRepositoryJPA.save(branch);
		}else {
			return null;
		}
	}

	public boolean deleteBranchById(int id) {
		// TODO Auto-generated method stub
		Branch b = findBranchById(id);
		if(b != null) {
			branchRepositoryJPA.delete(b);
			return true;
		}else {
			return false;
		}
	}

	public List<Patient> findAllPatients(int id) {
		// TODO Auto-generated method stub
		Branch b = findBranchById(id);
		if(b != null) {
			return b.getPatient();
		}else {
			return null;
		}
	}
}
