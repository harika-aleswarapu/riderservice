package com.demo.riderservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.riderservice.entity.Rider;

@Repository
public interface RiderRepository extends JpaRepository<Rider, Integer> {

}