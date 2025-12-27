package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Hospital;

public interface HospitalRepositoryJPA extends JpaRepository<Hospital, Integer>{

}
