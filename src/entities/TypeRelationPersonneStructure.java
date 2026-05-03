/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author audia
 */
@Entity
@Table(name = "type_relation_personne_structure")
@NamedQueries({
    @NamedQuery(name = "TypeRelationPersonneStructure.findAll", query = "SELECT t FROM TypeRelationPersonneStructure t"),
    @NamedQuery(name = "TypeRelationPersonneStructure.findByCode", query = "SELECT t FROM TypeRelationPersonneStructure t WHERE t.code = :code"),
    @NamedQuery(name = "TypeRelationPersonneStructure.findByDesignation", query = "SELECT t FROM TypeRelationPersonneStructure t WHERE t.designation = :designation")})
public class TypeRelationPersonneStructure implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "code")
    private String code;
    @Column(name = "designation")
    private String designation;

    public TypeRelationPersonneStructure() {
    }

    public TypeRelationPersonneStructure(String code) {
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (code != null ? code.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TypeRelationPersonneStructure)) {
            return false;
        }
        TypeRelationPersonneStructure other = (TypeRelationPersonneStructure) object;
        if ((this.code == null && other.code != null) || (this.code != null && !this.code.equals(other.code))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.TypeRelationPersonneStructure[ code=" + code + " ]";
    }
    
}
