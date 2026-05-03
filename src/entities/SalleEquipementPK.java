/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 *
 * @author audia
 */
@Embeddable
public class SalleEquipementPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "equipement_id")
    private int equipementId;
    @Basic(optional = false)
    @Column(name = "salle_id")
    private int salleId;

    public SalleEquipementPK() {
    }

    public SalleEquipementPK(int equipementId, int salleId) {
        this.equipementId = equipementId;
        this.salleId = salleId;
    }

    public int getEquipementId() {
        return equipementId;
    }

    public void setEquipementId(int equipementId) {
        this.equipementId = equipementId;
    }

    public int getSalleId() {
        return salleId;
    }

    public void setSalleId(int salleId) {
        this.salleId = salleId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) equipementId;
        hash += (int) salleId;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SalleEquipementPK)) {
            return false;
        }
        SalleEquipementPK other = (SalleEquipementPK) object;
        if (this.equipementId != other.equipementId) {
            return false;
        }
        if (this.salleId != other.salleId) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.SalleEquipementPK[ equipementId=" + equipementId + ", salleId=" + salleId + " ]";
    }
    
}
