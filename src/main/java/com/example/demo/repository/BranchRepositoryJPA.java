package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Branch;

public interface BranchRepositoryJPA extends JpaRepository<Branch, Integer> {

}
