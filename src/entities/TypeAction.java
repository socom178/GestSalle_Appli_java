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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author audia
 */
@Entity
@Table(name = "type_action")
@NamedQueries({
    @NamedQuery(name = "TypeAction.findAll", query = "SELECT t FROM TypeAction t"),
    @NamedQuery(name = "TypeAction.findByCode", query = "SELECT t FROM TypeAction t WHERE t.code = :code"),
    @NamedQuery(name = "TypeAction.findByDesignation", query = "SELECT t FROM TypeAction t WHERE t.designation = :designation")})
public class TypeAction implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "code")
    private String code;
    @Column(name = "designation")
    private String designation;
    @OneToMany(mappedBy = "typeRelationCode")
    private Collection<ActionPersonneStructure> actionPersonneStructureCollection;

    public TypeAction() {
    }

    public TypeAction(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Collection<ActionPersonneStructure> getActionPersonneStructureCollection() {
        return actionPersonneStructureCollection;
    }

    public void setActionPersonneStructureCollection(Collection<ActionPersonneStructure> actionPersonneStructureCollection) {
        this.actionPersonneStructureCollection = actionPersonneStructureCollection;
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
        if (!(object instanceof TypeAction)) {
            return false;
        }
        TypeAction other = (TypeAction) object;
        if ((this.code == null && other.code != null) || (this.code != null && !this.code.equals(other.code))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.TypeAction[ code=" + code + " ]";
    }
    
}
