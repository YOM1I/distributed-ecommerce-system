/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

/**
 *
 * @author student
 */
@Entity
@Table(name = "transakcija")
@NamedQueries({
    @NamedQuery(name = "Transakcija.findAll", query = "SELECT t FROM Transakcija t"),
    @NamedQuery(name = "Transakcija.findByIdT", query = "SELECT t FROM Transakcija t WHERE t.idT = :idT"),
    @NamedQuery(name = "Transakcija.findBySuma", query = "SELECT t FROM Transakcija t WHERE t.suma = :suma"),
    @NamedQuery(name = "Transakcija.findByVrijemePlacanja", query = "SELECT t FROM Transakcija t WHERE t.vrijemePlacanja = :vrijemePlacanja")})
public class Transakcija implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idT")
    private Integer idT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "suma")
    private double suma;
    @Basic(optional = false)
    @NotNull
    @Column(name = "vrijemePlacanja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date vrijemePlacanja;
    @JoinColumn(name = "idNFK", referencedColumnName = "idN")
    @ManyToOne(optional = false)
    private Narudzbina idNFK;

    public Transakcija() {
    }

    public Transakcija(Integer idT) {
        this.idT = idT;
    }

    public Transakcija(Integer idT, double suma, Date vrijemePlacanja) {
        this.idT = idT;
        this.suma = suma;
        this.vrijemePlacanja = vrijemePlacanja;
    }

    public Integer getIdT() {
        return idT;
    }

    public void setIdT(Integer idT) {
        this.idT = idT;
    }

    public double getSuma() {
        return suma;
    }

    public void setSuma(double suma) {
        this.suma = suma;
    }

    public Date getVrijemePlacanja() {
        return vrijemePlacanja;
    }

    public void setVrijemePlacanja(Date vrijemePlacanja) {
        this.vrijemePlacanja = vrijemePlacanja;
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
        hash += (idT != null ? idT.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Transakcija)) {
            return false;
        }
        Transakcija other = (Transakcija) object;
        if ((this.idT == null && other.idT != null) || (this.idT != null && !this.idT.equals(other.idT))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Transakcija[ idT=" + idT + " ]";
    }
    
}
