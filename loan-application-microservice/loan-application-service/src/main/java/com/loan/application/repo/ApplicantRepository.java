package com.loan.application.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loan.application.entity.Applicant;
@Repository
public interface ApplicantRepository extends JpaRepository<Applicant, Long> {

}
