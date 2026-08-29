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
@Table(name = "listaZeljaStavka")
@NamedQueries({
    @NamedQuery(name = "ListaZeljaStavka.findAll", query = "SELECT l FROM ListaZeljaStavka l"),
    @NamedQuery(name = "ListaZeljaStavka.findByIdLZSta", query = "SELECT l FROM ListaZeljaStavka l WHERE l.idLZSta = :idLZSta"),
    @NamedQuery(name = "ListaZeljaStavka.findByVrijemeKreiranja", query = "SELECT l FROM ListaZeljaStavka l WHERE l.vrijemeKreiranja = :vrijemeKreiranja")})
public class ListaZeljaStavka implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idLZSta")
    private Integer idLZSta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "vrijemeKreiranja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date vrijemeKreiranja;
    @JoinColumn(name = "idAFK", referencedColumnName = "idA")
    @ManyToOne(optional = false)
    private Artikal idAFK;
    @JoinColumn(name = "idLZFK", referencedColumnName = "idLZ")
    @ManyToOne(optional = false)
    private ListaZelja idLZFK;

    public ListaZeljaStavka() {
    }

    public ListaZeljaStavka(Integer idLZSta) {
        this.idLZSta = idLZSta;
    }

    public ListaZeljaStavka(Integer idLZSta, Date vrijemeKreiranja) {
        this.idLZSta = idLZSta;
        this.vrijemeKreiranja = vrijemeKreiranja;
    }

    public Integer getIdLZSta() {
        return idLZSta;
    }

    public void setIdLZSta(Integer idLZSta) {
        this.idLZSta = idLZSta;
    }

    public Date getVrijemeKreiranja() {
        return vrijemeKreiranja;
    }

    public void setVrijemeKreiranja(Date vrijemeKreiranja) {
        this.vrijemeKreiranja = vrijemeKreiranja;
    }

    public Artikal getIdAFK() {
        return idAFK;
    }

    public void setIdAFK(Artikal idAFK) {
        this.idAFK = idAFK;
    }

    public ListaZelja getIdLZFK() {
        return idLZFK;
    }

    public void setIdLZFK(ListaZelja idLZFK) {
        this.idLZFK = idLZFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLZSta != null ? idLZSta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ListaZeljaStavka)) {
            return false;
        }
        ListaZeljaStavka other = (ListaZeljaStavka) object;
        if ((this.idLZSta == null && other.idLZSta != null) || (this.idLZSta != null && !this.idLZSta.equals(other.idLZSta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.ListaZeljaStavka[ idLZSta=" + idLZSta + " ]";
    }
    
}
