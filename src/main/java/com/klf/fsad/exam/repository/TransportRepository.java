package com.klf.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klf.fsad.exam.model.Transport;

public interface TransportRepository extends JpaRepository<Transport, Integer> {

}