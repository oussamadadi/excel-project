package com.example.Excel.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "CLIENT")
public class Client {

        @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_client")
    @SequenceGenerator(
        name = "seq_client",
        sequenceName = "SEQ_CLIENT",
        allocationSize = 1
    )
    private Long id;

    private String categorie;
    private String police;
    private String numeroSinistreCie;
    private String sort;
    private String motif;
    private String numeroAdhesion;

    private LocalDate dateConsultation;

    private Double fraisEngages;
    private Double baseRemboursement;
    private Double fraisRembourses;

    private String referenceReglement;
    private String referenceExterne;

    private LocalDate dateTraitement;

    private String malade;
    private String nomDocument;

    private String fileName;
    private LocalDateTime importDate;
  

    // ===== GETTERS / SETTERS =====

    public Long getId() { return id; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getPolice() { return police; }
    public void setPolice(String police) { this.police = police; }

    public String getNumeroSinistreCie() { return numeroSinistreCie; }
    public void setNumeroSinistreCie(String numeroSinistreCie) { this.numeroSinistreCie = numeroSinistreCie; }

    public String getSort() { return sort; }
    public void setSort(String sort) { this.sort = sort; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getNumeroAdhesion() { return numeroAdhesion; }
    public void setNumeroAdhesion(String numeroAdhesion) { this.numeroAdhesion = numeroAdhesion; }

    public LocalDate getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(LocalDate dateConsultation) { this.dateConsultation = dateConsultation; }

    public Double getFraisEngages() { return fraisEngages; }
    public void setFraisEngages(Double fraisEngages) { this.fraisEngages = fraisEngages; }

    public Double getBaseRemboursement() { return baseRemboursement; }
    public void setBaseRemboursement(Double baseRemboursement) { this.baseRemboursement = baseRemboursement; }

    public Double getFraisRembourses() { return fraisRembourses; }
    public void setFraisRembourses(Double fraisRembourses) { this.fraisRembourses = fraisRembourses; }

    public String getReferenceReglement() { return referenceReglement; }
    public void setReferenceReglement(String referenceReglement) { this.referenceReglement = referenceReglement; }

    public String getReferenceExterne() { return referenceExterne; }
    public void setReferenceExterne(String referenceExterne) { this.referenceExterne = referenceExterne; }

    public LocalDate getDateTraitement() { return dateTraitement; }
    public void setDateTraitement(LocalDate dateTraitement) { this.dateTraitement = dateTraitement; }

    public String getMalade() { return malade; }
    public void setMalade(String malade) { this.malade = malade; }

    public String getNomDocument() { return nomDocument; }
    public void setNomDocument(String nomDocument) { this.nomDocument = nomDocument; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public LocalDateTime getImportDate() { return importDate; }
    public void setImportDate(LocalDateTime importDate) { this.importDate = importDate; }

   
}