package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Models.Meeting;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {

}
