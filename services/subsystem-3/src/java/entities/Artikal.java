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
import javax.validation.constraints.Size;

/**
 *
 * @author student
 */
@Entity
@Table(name = "artikal")
@NamedQueries({
    @NamedQuery(name = "Artikal.findAll", query = "SELECT a FROM Artikal a"),
    @NamedQuery(name = "Artikal.findByIdA", query = "SELECT a FROM Artikal a WHERE a.idA = :idA"),
    @NamedQuery(name = "Artikal.findByNaziv", query = "SELECT a FROM Artikal a WHERE a.naziv = :naziv"),
    @NamedQuery(name = "Artikal.findByOpis", query = "SELECT a FROM Artikal a WHERE a.opis = :opis"),
    @NamedQuery(name = "Artikal.findByCijena", query = "SELECT a FROM Artikal a WHERE a.cijena = :cijena"),
    @NamedQuery(name = "Artikal.findByPopust", query = "SELECT a FROM Artikal a WHERE a.popust = :popust")})
public class Artikal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idA")
    private Integer idA;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "naziv")
    private String naziv;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "opis")
    private String opis;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cijena")
    private double cijena;
    @Basic(optional = false)
    @NotNull
    @Column(name = "popust")
    private double popust;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idAFK")
    private List<KorpaStavka> korpaStavkaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idAFK")
    private List<ListaZeljaStavka> listaZeljaStavkaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idAFK")
    private List<NarudzbinaStavka> narudzbinaStavkaList;
    @JoinColumn(name = "idKatFK", referencedColumnName = "IdKat")
    @ManyToOne(optional = false)
    private Kategorija idKatFK;
    @JoinColumn(name = "IdKorFK", referencedColumnName = "idKor")
    @ManyToOne(optional = false)
    private Korisnik idKorFK;

    public Artikal() {
    }

    public Artikal(Integer idA) {
        this.idA = idA;
    }

    public Artikal(Integer idA, String naziv, String opis, double cijena, double popust) {
        this.idA = idA;
        this.naziv = naziv;
        this.opis = opis;
        this.cijena = cijena;
        this.popust = popust;
    }

    public Integer getIdA() {
        return idA;
    }

    public void setIdA(Integer idA) {
        this.idA = idA;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public double getPopust() {
        return popust;
    }

    public void setPopust(double popust) {
        this.popust = popust;
    }

    public List<KorpaStavka> getKorpaStavkaList() {
        return korpaStavkaList;
    }

    public void setKorpaStavkaList(List<KorpaStavka> korpaStavkaList) {
        this.korpaStavkaList = korpaStavkaList;
    }

    public List<ListaZeljaStavka> getListaZeljaStavkaList() {
        return listaZeljaStavkaList;
    }

    public void setListaZeljaStavkaList(List<ListaZeljaStavka> listaZeljaStavkaList) {
        this.listaZeljaStavkaList = listaZeljaStavkaList;
    }

    public List<NarudzbinaStavka> getNarudzbinaStavkaList() {
        return narudzbinaStavkaList;
    }

    public void setNarudzbinaStavkaList(List<NarudzbinaStavka> narudzbinaStavkaList) {
        this.narudzbinaStavkaList = narudzbinaStavkaList;
    }

    public Kategorija getIdKatFK() {
        return idKatFK;
    }

    public void setIdKatFK(Kategorija idKatFK) {
        this.idKatFK = idKatFK;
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
        hash += (idA != null ? idA.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Artikal)) {
            return false;
        }
        Artikal other = (Artikal) object;
        if ((this.idA == null && other.idA != null) || (this.idA != null && !this.idA.equals(other.idA))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Artikal[ idA=" + idA + " ]";
    }
    
}
