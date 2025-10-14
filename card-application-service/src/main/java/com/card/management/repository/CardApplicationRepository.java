package com.card.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.card.management.entity.CardApplication;
@Repository
public interface CardApplicationRepository extends JpaRepository<CardApplication, Long> {

}
