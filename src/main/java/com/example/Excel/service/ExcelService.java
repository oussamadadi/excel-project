package com.example.Excel.service;

import com.example.Excel.entity.ImportLog;
import com.example.Excel.model.Client;
import com.example.Excel.repository.ClientRepository;
import com.example.Excel.repository.ImportLogRepository;

import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ExcelService {

    @Autowired
    private ClientRepository repo;

    @Autowired
    private ImportLogRepository logRepository;

    // ================= MAIN UPLOAD =================
    public int saveExcelData(MultipartFile file) {

        int count = 0;

        DataFormatter formatter = new DataFormatter();

        DateTimeFormatter[] dateFormats = new DateTimeFormatter[]{
                DateTimeFormatter.ofPattern("d/M/yy"),
                DateTimeFormatter.ofPattern("d/M/yyyy"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd"),
                DateTimeFormatter.ofPattern("yyyyMMdd") // 🔥 IMPORTANT (20260602)
        };

        try (InputStream is = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                ImportLog log = new ImportLog();
                log.setFileName(file.getOriginalFilename());
                log.setLineNumber(i + 1);

                try {

                    Client c = new Client();

                    // ================= TEXT FIELDS =================
                    c.setCategorie(get(row, 0, formatter));
                    c.setPolice(get(row, 1, formatter));
                    c.setNumeroSinistreCie(get(row, 2, formatter));
                    c.setSort(get(row, 3, formatter));
                    c.setMotif(get(row, 4, formatter));
                    c.setNumeroAdhesion(get(row, 5, formatter));

                    // ================= DATE =================
                    c.setDateConsultation(parseDate(row.getCell(6), formatter, dateFormats));

                    // ================= NUMBERS =================
                    c.setFraisEngages(parseDouble(row.getCell(7), formatter));
                    c.setBaseRemboursement(parseDouble(row.getCell(8), formatter));
                    c.setFraisRembourses(parseDouble(row.getCell(9), formatter));

                    // ================= MORE TEXT =================
                    c.setReferenceReglement(get(row, 10, formatter));
                    c.setReferenceExterne(get(row, 11, formatter));

                    // ================= DATE =================
                    c.setDateTraitement(parseDate(row.getCell(12), formatter, dateFormats));

                    c.setMalade(get(row, 13, formatter));
                    c.setNomDocument(get(row, 14, formatter));

                    // ================= SYSTEM FIELDS =================
                    c.setFileName(file.getOriginalFilename());
                    c.setImportDate(LocalDateTime.now());
                   

                    repo.save(c);
                    count++;

                    log.setStatus("SUCCESS");
                    log.setMessage("Row inserted successfully");

                } catch (Exception e) {
                    log.setStatus("ERROR");
                    log.setMessage(e.getMessage());
                }

                logRepository.save(log);
            }

            return count;

        } catch (Exception e) {
            throw new RuntimeException("Upload failed: " + e.getMessage());
        }
    }

    // ================= GET ALL CLIENTS =================
    public List<Client> getAllClients() {
        return repo.findAll();
    }

    // ================= SAFE STRING =================
    private String get(Row row, int index, DataFormatter formatter) {
        try {
            Cell cell = row.getCell(index);
            return cell == null ? "" : formatter.formatCellValue(cell);
        } catch (Exception e) {
            return "";
        }
    }

    // ================= SAFE DATE =================
    private LocalDate parseDate(Cell cell, DataFormatter formatter, DateTimeFormatter[] formats) {

        try {
            if (cell == null) return null;

            // Excel real date
            if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
                return cell.getLocalDateTimeCellValue().toLocalDate();
            }

            String value = formatter.formatCellValue(cell);
            if (value == null || value.isEmpty()) return null;

            // try formats
            for (DateTimeFormatter f : formats) {
                try {
                    return LocalDate.parse(value, f);
                } catch (Exception ignored) {}
            }

        } catch (Exception ignored) {}

        return null;
    }

    // ================= SAFE DOUBLE =================
    private Double parseDouble(Cell cell, DataFormatter formatter) {
        try {
            String val = formatter.formatCellValue(cell);
            if (val == null || val.isEmpty()) return null;
            return Double.parseDouble(val.replace(",", "."));
        } catch (Exception e) {
            return null;
        }
    }
}