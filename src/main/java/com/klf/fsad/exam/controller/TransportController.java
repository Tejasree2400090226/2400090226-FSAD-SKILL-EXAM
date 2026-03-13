package com.klf.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klf.fsad.exam.model.Transport;
import com.klf.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController {

    @Autowired
    private TransportService service;

    @PostMapping("/add")
    public Transport addTransport(@RequestBody Transport transport) {
        return service.addTransport(transport);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id) {
        return service.deleteTransport(id);
    }
}