package com.example.demo.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Branch;
import com.example.demo.entity.Hospital;
import com.example.demo.repository.HospitalRepositoryJPA;

@Repository
public class HospitalDao {

	@Autowired
	private HospitalRepositoryJPA hospitalRepositoryJPA;

	public Hospital saveHospital(Hospital hospital) {
		// TODO Auto-generated method stub
		return hospitalRepositoryJPA.save(hospital);
	}

	public Hospital findHospitalById(int id) {
		// TODO Auto-generated method stub
		Optional<Hospital> opt = hospitalRepositoryJPA.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
		
	}

	public Hospital updateHospital(int id, Hospital hospital) {
		// TODO Auto-generated method stub
		Hospital h = findHospitalById(id);
		if(h != null) {
			hospital.setHospital_id(h.getHospital_id());
			return hospitalRepositoryJPA.save(hospital);
		}else {
			return null;
		}
	}

	public boolean deleteHospital(int id) {
		// TODO Auto-generated method stub
		Hospital h = findHospitalById(id);
		if(h !=null) {
			hospitalRepositoryJPA.delete(h);
			return true;
		}else {
			return false;
		}
	}

	public List<Hospital> findAllHopital() {
		// TODO Auto-generated method stub
		return hospitalRepositoryJPA.findAll();
	}

	public List<Branch> getBranchOfHospitalById(int id) {
		// TODO Auto-generated method stub
		Hospital h = findHospitalById(id);
		return (h != null)? h.getBranchs():null;
	}

}
