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
import javax.validation.constraints.Size;

/**
 *
 * @author student
 */
@Entity
@Table(name = "narudzbina")
@NamedQueries({
    @NamedQuery(name = "Narudzbina.findAll", query = "SELECT n FROM Narudzbina n"),
    @NamedQuery(name = "Narudzbina.findByIdN", query = "SELECT n FROM Narudzbina n WHERE n.idN = :idN"),
    @NamedQuery(name = "Narudzbina.findByCijena", query = "SELECT n FROM Narudzbina n WHERE n.cijena = :cijena"),
    @NamedQuery(name = "Narudzbina.findByVrijeme", query = "SELECT n FROM Narudzbina n WHERE n.vrijeme = :vrijeme"),
    @NamedQuery(name = "Narudzbina.findByAdresa", query = "SELECT n FROM Narudzbina n WHERE n.adresa = :adresa"),
    @NamedQuery(name = "Narudzbina.findByGrad", query = "SELECT n FROM Narudzbina n WHERE n.grad = :grad")})
public class Narudzbina implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idN")
    private Integer idN;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cijena")
    private double cijena;
    @Basic(optional = false)
    @NotNull
    @Column(name = "vrijeme")
    @Temporal(TemporalType.TIMESTAMP)
    private Date vrijeme;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "adresa")
    private String adresa;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "grad")
    private String grad;
    @JoinColumn(name = "idKorFK", referencedColumnName = "idKor")
    @ManyToOne(optional = false)
    private Korisnik idKorFK;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idNFK")
    private List<NarudzbinaStavka> narudzbinaStavkaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idNFK")
    private List<Transakcija> transakcijaList;

    public Narudzbina() {
    }

    public Narudzbina(Integer idN) {
        this.idN = idN;
    }

    public Narudzbina(Integer idN, double cijena, Date vrijeme, String adresa, String grad) {
        this.idN = idN;
        this.cijena = cijena;
        this.vrijeme = vrijeme;
        this.adresa = adresa;
        this.grad = grad;
    }

    public Integer getIdN() {
        return idN;
    }

    public void setIdN(Integer idN) {
        this.idN = idN;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public Date getVrijeme() {
        return vrijeme;
    }

    public void setVrijeme(Date vrijeme) {
        this.vrijeme = vrijeme;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getGrad() {
        return grad;
    }

    public void setGrad(String grad) {
        this.grad = grad;
    }

    public Korisnik getIdKorFK() {
        return idKorFK;
    }

    public void setIdKorFK(Korisnik idKorFK) {
        this.idKorFK = idKorFK;
    }

    public List<NarudzbinaStavka> getNarudzbinaStavkaList() {
        return narudzbinaStavkaList;
    }

    public void setNarudzbinaStavkaList(List<NarudzbinaStavka> narudzbinaStavkaList) {
        this.narudzbinaStavkaList = narudzbinaStavkaList;
    }

    public List<Transakcija> getTransakcijaList() {
        return transakcijaList;
    }

    public void setTransakcijaList(List<Transakcija> transakcijaList) {
        this.transakcijaList = transakcijaList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idN != null ? idN.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Narudzbina)) {
            return false;
        }
        Narudzbina other = (Narudzbina) object;
        if ((this.idN == null && other.idN != null) || (this.idN != null && !this.idN.equals(other.idN))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Narudzbina[ idN=" + idN + " ]";
    }
    
}
