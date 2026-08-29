/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

/**
 *
 * @author student
 */
@Entity
@Table(name = "internetKorpa")
@NamedQueries({
    @NamedQuery(name = "InternetKorpa.findAll", query = "SELECT i FROM InternetKorpa i"),
    @NamedQuery(name = "InternetKorpa.findByIdIntKor", query = "SELECT i FROM InternetKorpa i WHERE i.idIntKor = :idIntKor"),
    @NamedQuery(name = "InternetKorpa.findByCijena", query = "SELECT i FROM InternetKorpa i WHERE i.cijena = :cijena")})
public class InternetKorpa implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idIntKor")
    private Integer idIntKor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cijena")
    private double cijena;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idIntKorFK")
    private List<KorpaStavka> korpaStavkaList;
    @JoinColumn(name = "idKorFK", referencedColumnName = "idKor")
    @ManyToOne(optional = false)
    private Korisnik idKorFK;

    public InternetKorpa() {
    }

    public InternetKorpa(Integer idIntKor) {
        this.idIntKor = idIntKor;
    }

    public InternetKorpa(Integer idIntKor, double cijena) {
        this.idIntKor = idIntKor;
        this.cijena = cijena;
    }

    public Integer getIdIntKor() {
        return idIntKor;
    }

    public void setIdIntKor(Integer idIntKor) {
        this.idIntKor = idIntKor;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public List<KorpaStavka> getKorpaStavkaList() {
        return korpaStavkaList;
    }

    public void setKorpaStavkaList(List<KorpaStavka> korpaStavkaList) {
        this.korpaStavkaList = korpaStavkaList;
    }

    public Korisnik getIdKorFK() {
        return idKorFK;
    }

    public void setIdKorFK(Korisnik idKorFK) {
        this.idKorFK = idKorFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idIntKor != null ? idIntKor.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof InternetKorpa)) {
            return false;
        }
        InternetKorpa other = (InternetKorpa) object;
        if ((this.idIntKor == null && other.idIntKor != null) || (this.idIntKor != null && !this.idIntKor.equals(other.idIntKor))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.InternetKorpa[ idIntKor=" + idIntKor + " ]";
    }
    
}
