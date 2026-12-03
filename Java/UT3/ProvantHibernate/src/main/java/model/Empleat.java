package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Empleat {
    @Id
    private int codi;
    private String nom;
    private LocalDate dataNaixement;
    private double salari;

    public Empleat() {

    }

    public Empleat(int codi, String nom, LocalDate dataNaixement, double salari) {
        this.codi = codi;
        this.nom = nom;
        this.dataNaixement = dataNaixement;
        this.salari = salari;
    }

    public int getCodi() {
        return codi;
    }

    public void setCodi(int codi) {
        this.codi = codi;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public LocalDate getDataNaixement() {
        return dataNaixement;
    }

    public void setDataNaixement(LocalDate dataNaixement) {
        this.dataNaixement = dataNaixement;
    }

    public double getSalari() {
        return salari;
    }

    public void setSalari(double salari) {
        this.salari = salari;
    }

    @Override
    public String toString() {
        return "Empleat{" +
                "codi=" + codi +
                ", nom='" + nom + '\'' +
                ", dataNaixement=" + dataNaixement +
                ", salari=" + salari +
                '}';
    }
}
