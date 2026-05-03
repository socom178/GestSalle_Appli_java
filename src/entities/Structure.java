/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author audia
 */
@Entity
@Table(name = "structure")
@NamedQueries({
    @NamedQuery(name = "Structure.findAll", query = "SELECT s FROM Structure s"),
    @NamedQuery(name = "Structure.findByCode", query = "SELECT s FROM Structure s WHERE s.code = :code"),
    @NamedQuery(name = "Structure.findByAbreviation", query = "SELECT s FROM Structure s WHERE s.abreviation = :abreviation"),
    @NamedQuery(name = "Structure.findByRaisonSociale", query = "SELECT s FROM Structure s WHERE s.raisonSociale = :raisonSociale")})
public class Structure implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "code")
    private String code;
    @Column(name = "abreviation")
    private String abreviation;
    @Column(name = "raison_sociale")
    private String raisonSociale;
    @OneToMany(mappedBy = "structureMereCode")
    private Collection<Structure> structureCollection;
    @JoinColumn(name = "structure_mere_code", referencedColumnName = "code")
    @ManyToOne
    private Structure structureMereCode;

    public Structure() {
    }

    public Structure(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getAbreviation() {
        return abreviation;
    }

    public void setAbreviation(String abreviation) {
        this.abreviation = abreviation;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public Collection<Structure> getStructureCollection() {
        return structureCollection;
    }

    public void setStructureCollection(Collection<Structure> structureCollection) {
        this.structureCollection = structureCollection;
    }

    public Structure getStructureMereCode() {
        return structureMereCode;
    }

    public void setStructureMereCode(Structure structureMereCode) {
        this.structureMereCode = structureMereCode;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (code != null ? code.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Structure)) {
            return false;
        }
        Structure other = (Structure) object;
        if ((this.code == null && other.code != null) || (this.code != null && !this.code.equals(other.code))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Structure[ code=" + code + " ]";
    }
    
}
