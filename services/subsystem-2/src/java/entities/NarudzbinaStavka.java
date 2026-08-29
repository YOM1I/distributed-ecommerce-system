/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

/**
 *
 * @author student
 */
@Entity
@Table(name = "narudzbinaStavka")
@NamedQueries({
    @NamedQuery(name = "NarudzbinaStavka.findAll", query = "SELECT n FROM NarudzbinaStavka n"),
    @NamedQuery(name = "NarudzbinaStavka.findByIdNarSta", query = "SELECT n FROM NarudzbinaStavka n WHERE n.idNarSta = :idNarSta"),
    @NamedQuery(name = "NarudzbinaStavka.findByKolicina", query = "SELECT n FROM NarudzbinaStavka n WHERE n.kolicina = :kolicina"),
    @NamedQuery(name = "NarudzbinaStavka.findByJedinicnaCijena", query = "SELECT n FROM NarudzbinaStavka n WHERE n.jedinicnaCijena = :jedinicnaCijena")})
public class NarudzbinaStavka implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idNarSta")
    private Integer idNarSta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "kolicina")
    private int kolicina;
    @Basic(optional = false)
    @NotNull
    @Column(name = "jedinicnaCijena")
    private double jedinicnaCijena;
    @JoinColumn(name = "idAFK", referencedColumnName = "idA")
    @ManyToOne(optional = false)
    private Artikal idAFK;
    @JoinColumn(name = "idNFK", referencedColumnName = "idN")
    @ManyToOne(optional = false)
    private Narudzbina idNFK;

    public NarudzbinaStavka() {
    }

    public NarudzbinaStavka(Integer idNarSta) {
        this.idNarSta = idNarSta;
    }

    public NarudzbinaStavka(Integer idNarSta, int kolicina, double jedinicnaCijena) {
        this.idNarSta = idNarSta;
        this.kolicina = kolicina;
        this.jedinicnaCijena = jedinicnaCijena;
    }

    public Integer getIdNarSta() {
        return idNarSta;
    }

    public void setIdNarSta(Integer idNarSta) {
        this.idNarSta = idNarSta;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getJedinicnaCijena() {
        return jedinicnaCijena;
    }

    public void setJedinicnaCijena(double jedinicnaCijena) {
        this.jedinicnaCijena = jedinicnaCijena;
    }

    public Artikal getIdAFK() {
        return idAFK;
    }

    public void setIdAFK(Artikal idAFK) {
        this.idAFK = idAFK;
    }

    public Narudzbina getIdNFK() {
        return idNFK;
    }

    public void setIdNFK(Narudzbina idNFK) {
        this.idNFK = idNFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idNarSta != null ? idNarSta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof NarudzbinaStavka)) {
            return false;
        }
        NarudzbinaStavka other = (NarudzbinaStavka) object;
        if ((this.idNarSta == null && other.idNarSta != null) || (this.idNarSta != null && !this.idNarSta.equals(other.idNarSta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.NarudzbinaStavka[ idNarSta=" + idNarSta + " ]";
    }
    
}
