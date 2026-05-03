/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author audia
 */
@Entity
@Table(name = "salle_equipement")
@NamedQueries({
    @NamedQuery(name = "SalleEquipement.findAll", query = "SELECT s FROM SalleEquipement s"),
    @NamedQuery(name = "SalleEquipement.findByEquipementId", query = "SELECT s FROM SalleEquipement s WHERE s.salleEquipementPK.equipementId = :equipementId"),
    @NamedQuery(name = "SalleEquipement.findBySalleId", query = "SELECT s FROM SalleEquipement s WHERE s.salleEquipementPK.salleId = :salleId"),
    @NamedQuery(name = "SalleEquipement.findByQuantite", query = "SELECT s FROM SalleEquipement s WHERE s.quantite = :quantite")})
public class SalleEquipement implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected SalleEquipementPK salleEquipementPK;
    @Column(name = "quantite")
    private Integer quantite;
    @JoinColumn(name = "equipement_id", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Equipement equipement;
    @JoinColumn(name = "salle_id", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Salle salle;

    public SalleEquipement() {
    }

    public SalleEquipement(SalleEquipementPK salleEquipementPK) {
        this.salleEquipementPK = salleEquipementPK;
    }

    public SalleEquipement(int equipementId, int salleId) {
        this.salleEquipementPK = new SalleEquipementPK(equipementId, salleId);
    }

    public SalleEquipementPK getSalleEquipementPK() {
        return salleEquipementPK;
    }

    public void setSalleEquipementPK(SalleEquipementPK salleEquipementPK) {
        this.salleEquipementPK = salleEquipementPK;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Equipement getEquipement() {
        return equipement;
    }

    public void setEquipement(Equipement equipement) {
        this.equipement = equipement;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (salleEquipementPK != null ? salleEquipementPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SalleEquipement)) {
            return false;
        }
        SalleEquipement other = (SalleEquipement) object;
        if ((this.salleEquipementPK == null && other.salleEquipementPK != null) || (this.salleEquipementPK != null && !this.salleEquipementPK.equals(other.salleEquipementPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.SalleEquipement[ salleEquipementPK=" + salleEquipementPK + " ]";
    }
    
}
