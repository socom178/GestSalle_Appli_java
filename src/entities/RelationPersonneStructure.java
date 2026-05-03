/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author audia
 */
@Entity
@Table(name = "relation_personne_structure")
@NamedQueries({
    @NamedQuery(name = "RelationPersonneStructure.findAll", query = "SELECT r FROM RelationPersonneStructure r"),
    @NamedQuery(name = "RelationPersonneStructure.findByCode", query = "SELECT r FROM RelationPersonneStructure r WHERE r.code = :code"),
    @NamedQuery(name = "RelationPersonneStructure.findByDateDebut", query = "SELECT r FROM RelationPersonneStructure r WHERE r.dateDebut = :dateDebut"),
    @NamedQuery(name = "RelationPersonneStructure.findByDateFin", query = "SELECT r FROM RelationPersonneStructure r WHERE r.dateFin = :dateFin"),
    @NamedQuery(name = "RelationPersonneStructure.findByPersonneId", query = "SELECT r FROM RelationPersonneStructure r WHERE r.personneId = :personneId"),
    @NamedQuery(name = "RelationPersonneStructure.findByStructureCode", query = "SELECT r FROM RelationPersonneStructure r WHERE r.structureCode = :structureCode"),
    @NamedQuery(name = "RelationPersonneStructure.findByTitreCode", query = "SELECT r FROM RelationPersonneStructure r WHERE r.titreCode = :titreCode"),
    @NamedQuery(name = "RelationPersonneStructure.findByGradeCode", query = "SELECT r FROM RelationPersonneStructure r WHERE r.gradeCode = :gradeCode")})
public class RelationPersonneStructure implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "code")
    private String code;
    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    @Column(name = "personne_id")
    private Integer personneId;
    @Column(name = "structure_code")
    private String structureCode;
    @Column(name = "titre_code")
    private String titreCode;
    @Column(name = "grade_code")
    private String gradeCode;

    public RelationPersonneStructure() {
    }

    public RelationPersonneStructure(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public Integer getPersonneId() {
        return personneId;
    }

    public void setPersonneId(Integer personneId) {
        this.personneId = personneId;
    }

    public String getStructureCode() {
        return structureCode;
    }

    public void setStructureCode(String structureCode) {
        this.structureCode = structureCode;
    }

    public String getTitreCode() {
        return titreCode;
    }

    public void setTitreCode(String titreCode) {
        this.titreCode = titreCode;
    }

    public String getGradeCode() {
        return gradeCode;
    }

    public void setGradeCode(String gradeCode) {
        this.gradeCode = gradeCode;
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
        if (!(object instanceof RelationPersonneStructure)) {
            return false;
        }
        RelationPersonneStructure other = (RelationPersonneStructure) object;
        if ((this.code == null && other.code != null) || (this.code != null && !this.code.equals(other.code))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.RelationPersonneStructure[ code=" + code + " ]";
    }
    
}
