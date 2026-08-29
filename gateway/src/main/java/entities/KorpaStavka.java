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
@Table(name = "korpaStavka")
@NamedQueries({
    @NamedQuery(name = "KorpaStavka.findAll", query = "SELECT k FROM KorpaStavka k"),
    @NamedQuery(name = "KorpaStavka.findByKolicina", query = "SELECT k FROM KorpaStavka k WHERE k.kolicina = :kolicina"),
    @NamedQuery(name = "KorpaStavka.findByIdKorSta", query = "SELECT k FROM KorpaStavka k WHERE k.idKorSta = :idKorSta")})
public class KorpaStavka implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Column(name = "kolicina")
    private int kolicina;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idKorSta")
    private Integer idKorSta;
    @JoinColumn(name = "idAFK", referencedColumnName = "idA")
    @ManyToOne(optional = false)
    private Artikal idAFK;
    @JoinColumn(name = "idIntKorFK", referencedColumnName = "idIntKor")
    @ManyToOne(optional = false)
    private InternetKorpa idIntKorFK;

    public KorpaStavka() {
    }

    public KorpaStavka(Integer idKorSta) {
        this.idKorSta = idKorSta;
    }

    public KorpaStavka(Integer idKorSta, int kolicina) {
        this.idKorSta = idKorSta;
        this.kolicina = kolicina;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public Integer getIdKorSta() {
        return idKorSta;
    }

    public void setIdKorSta(Integer idKorSta) {
        this.idKorSta = idKorSta;
    }

    public Artikal getIdAFK() {
        return idAFK;
    }

    public void setIdAFK(Artikal idAFK) {
        this.idAFK = idAFK;
    }

    public InternetKorpa getIdIntKorFK() {
        return idIntKorFK;
    }

    public void setIdIntKorFK(InternetKorpa idIntKorFK) {
        this.idIntKorFK = idIntKorFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idKorSta != null ? idKorSta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof KorpaStavka)) {
            return false;
        }
        KorpaStavka other = (KorpaStavka) object;
        if ((this.idKorSta == null && other.idKorSta != null) || (this.idKorSta != null && !this.idKorSta.equals(other.idKorSta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.KorpaStavka[ idKorSta=" + idKorSta + " ]";
    }
    
}
