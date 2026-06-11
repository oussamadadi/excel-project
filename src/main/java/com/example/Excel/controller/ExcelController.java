package com.example.Excel.controller;

import com.example.Excel.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/* LOG IMPORTS */
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class ExcelController {

    @Autowired
    private ExcelService excelService;

    /* LOGGER */
    private static final Logger logger =
            LoggerFactory.getLogger(ExcelController.class);

    @GetMapping("/index")
    public String index(Model model) {

        model.addAttribute("clients",
                excelService.getAllClients());

        return "index";
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file,
                             Model model) {

        logger.info("UPLOAD STARTED");

        if (file.isEmpty()) {

            logger.warn("FILE EMPTY");

            model.addAttribute("message",
                    "Please select a file");

            model.addAttribute("clients",
                    excelService.getAllClients());

            return "index";
        }

        int savedRows = excelService.saveExcelData(file);

        logger.info("UPLOAD FINISHED - Rows inserted: {}", savedRows);

        model.addAttribute("message",
                "File uploaded successfully ✅ Rows inserted: " + savedRows);

        model.addAttribute("clients",
                excelService.getAllClients());

        return "redirect:/index";
    }
}