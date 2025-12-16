package com.vcube.sbapp02.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.sbapp02.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{

	Optional<Student> findBySname(String sname);

}
