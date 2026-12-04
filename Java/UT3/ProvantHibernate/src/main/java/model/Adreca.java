package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Adreca {
    @Id
    private int idAdreca;
    private String carrer;
    private String codiPostal;
    private String poblacio;
    @OneToOne(mappedBy = "adreca")
    private Usuari usuari;

    public Adreca() {

    }

    public Adreca(int idAdreca, String carrer, String codiPostal, String poblacio) {
        this.idAdreca = idAdreca;
        this.carrer = carrer;
        this.codiPostal = codiPostal;
        this.poblacio = poblacio;
    }

    public int getIdAdreca() {
        return idAdreca;
    }

    public void setIdAdreca(int idAdreca) {
        this.idAdreca = idAdreca;
    }

    public String getCarrer() {
        return carrer;
    }

    public void setCarrer(String carrer) {
        this.carrer = carrer;
    }

    public String getCodiPostal() {
        return codiPostal;
    }

    public void setCodiPostal(String codiPostal) {
        this.codiPostal = codiPostal;
    }

    public String getPoblacio() {
        return poblacio;
    }

    public void setPoblacio(String poblacio) {
        this.poblacio = poblacio;
    }

    public Usuari getUsuari() {
        return usuari;
    }

    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

    @Override
    public String toString() {
        return "Adreca{" +
                "idAdreca=" + idAdreca +
                ", carrer='" + carrer + '\'' +
                ", codiPostal='" + codiPostal + '\'' +
                ", poblacio='" + poblacio + '\'' +
                '}';
    }
}
