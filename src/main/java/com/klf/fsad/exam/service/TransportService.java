package com.klf.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klf.fsad.exam.model.Transport;
import com.klf.fsad.exam.repository.TransportRepository;

@Service
public class TransportService {

    @Autowired
    private TransportRepository repository;

    public Transport addTransport(Transport transport) {
        return repository.save(transport);
    }

    public String deleteTransport(int id) {
        repository.deleteById(id);
        return "Transport Deleted Successfully";
    }
}