package com.example.demo.repository;

import com.example.demo.dto.Emp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SqlRepository extends JpaRepository<Emp, Long> {

}
