package hr.java.spring.boot.Example.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


public class Hardware {
    private String naziv;
    private String sifra;
    private Tip tip;
    private BigDecimal cijena;
    private int kolicina;

    public Hardware() {
    }

    public Hardware(String naziv, String sifra, Tip tip, BigDecimal cijena, int kolicina) {
        this.naziv = naziv;
        this.sifra = sifra;
        this.tip = tip;
        this.cijena = cijena;
        this.kolicina = kolicina;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public BigDecimal getCijena() {
        return cijena;
    }

    public void setCijena(BigDecimal cijena) {
        this.cijena = cijena;
    }

    public Tip getTip() {
        return tip;
    }

    public void setTip(Tip tip) {
        this.tip = tip;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }
}
