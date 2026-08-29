/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

/**
 *
 * @author student
 */
@Entity
@Table(name = "listaZelja")
@NamedQueries({
    @NamedQuery(name = "ListaZelja.findAll", query = "SELECT l FROM ListaZelja l"),
    @NamedQuery(name = "ListaZelja.findByIdLZ", query = "SELECT l FROM ListaZelja l WHERE l.idLZ = :idLZ"),
    @NamedQuery(name = "ListaZelja.findByDatumKreiranja", query = "SELECT l FROM ListaZelja l WHERE l.datumKreiranja = :datumKreiranja")})
public class ListaZelja implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idLZ")
    private Integer idLZ;
    @Basic(optional = false)
    @NotNull
    @Column(name = "datumKreiranja")
    @Temporal(TemporalType.DATE)
    private Date datumKreiranja;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idLZFK")
    private List<ListaZeljaStavka> listaZeljaStavkaList;
    @JoinColumn(name = "idKorFK", referencedColumnName = "idKor")
    @ManyToOne(optional = false)
    private Korisnik idKorFK;

    public ListaZelja() {
    }

    public ListaZelja(Integer idLZ) {
        this.idLZ = idLZ;
    }

    public ListaZelja(Integer idLZ, Date datumKreiranja) {
        this.idLZ = idLZ;
        this.datumKreiranja = datumKreiranja;
    }

    public Integer getIdLZ() {
        return idLZ;
    }

    public void setIdLZ(Integer idLZ) {
        this.idLZ = idLZ;
    }

    public Date getDatumKreiranja() {
        return datumKreiranja;
    }

    public void setDatumKreiranja(Date datumKreiranja) {
        this.datumKreiranja = datumKreiranja;
    }

    public List<ListaZeljaStavka> getListaZeljaStavkaList() {
        return listaZeljaStavkaList;
    }

    public void setListaZeljaStavkaList(List<ListaZeljaStavka> listaZeljaStavkaList) {
        this.listaZeljaStavkaList = listaZeljaStavkaList;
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
        hash += (idLZ != null ? idLZ.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ListaZelja)) {
            return false;
        }
        ListaZelja other = (ListaZelja) object;
        if ((this.idLZ == null && other.idLZ != null) || (this.idLZ != null && !this.idLZ.equals(other.idLZ))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.ListaZelja[ idLZ=" + idLZ + " ]";
    }
    
}
