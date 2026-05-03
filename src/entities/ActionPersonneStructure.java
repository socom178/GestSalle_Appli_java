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
@Table(name = "action_personne_structure")
@NamedQueries({
    @NamedQuery(name = "ActionPersonneStructure.findAll", query = "SELECT a FROM ActionPersonneStructure a"),
    @NamedQuery(name = "ActionPersonneStructure.findById", query = "SELECT a FROM ActionPersonneStructure a WHERE a.id = :id"),
    @NamedQuery(name = "ActionPersonneStructure.findByRelationStructurePersonne1", query = "SELECT a FROM ActionPersonneStructure a WHERE a.relationStructurePersonne1 = :relationStructurePersonne1"),
    @NamedQuery(name = "ActionPersonneStructure.findByRelationStructurePersonne2", query = "SELECT a FROM ActionPersonneStructure a WHERE a.relationStructurePersonne2 = :relationStructurePersonne2")})
public class ActionPersonneStructure implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "relation_structure_personne_1")
    private String relationStructurePersonne1;
    @Column(name = "relation_structure_personne_2")
    private String relationStructurePersonne2;
    @JoinColumn(name = "type_relation_code", referencedColumnName = "code")
    @ManyToOne
    private TypeAction typeRelationCode;

    public ActionPersonneStructure() {
    }

    public ActionPersonneStructure(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRelationStructurePersonne1() {
        return relationStructurePersonne1;
    }

    public void setRelationStructurePersonne1(String relationStructurePersonne1) {
        this.relationStructurePersonne1 = relationStructurePersonne1;
    }

    public String getRelationStructurePersonne2() {
        return relationStructurePersonne2;
    }

    public void setRelationStructurePersonne2(String relationStructurePersonne2) {
        this.relationStructurePersonne2 = relationStructurePersonne2;
    }

    public TypeAction getTypeRelationCode() {
        return typeRelationCode;
    }

    public void setTypeRelationCode(TypeAction typeRelationCode) {
        this.typeRelationCode = typeRelationCode;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ActionPersonneStructure)) {
            return false;
        }
        ActionPersonneStructure other = (ActionPersonneStructure) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.ActionPersonneStructure[ id=" + id + " ]";
    }
    
}
