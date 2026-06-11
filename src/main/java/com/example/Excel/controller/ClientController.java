package com.example.Excel.controller;

import com.example.Excel.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ClientController {

    @Autowired
    private ExcelService service;

    @GetMapping("/clients")
    public String viewClients(Model model) {

        model.addAttribute("clients", service.getAllClients());

        return "clients";
    }
}