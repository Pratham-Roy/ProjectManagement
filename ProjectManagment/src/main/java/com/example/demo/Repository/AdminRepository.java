package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Models.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {

}
