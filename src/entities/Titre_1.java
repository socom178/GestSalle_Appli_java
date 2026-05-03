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
@Table(name = "titre")
@NamedQueries({
    @NamedQuery(name = "Titre_1.findAll", query = "SELECT t FROM Titre_1 t"),
    @NamedQuery(name = "Titre_1.findByCode", query = "SELECT t FROM Titre_1 t WHERE t.code = :code"),
    @NamedQuery(name = "Titre_1.findByDesignaton", query = "SELECT t FROM Titre_1 t WHERE t.designaton = :designaton")})
public class Titre_1 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "code")
    private String code;
    @Column(name = "designaton")
    private String designaton;

    public Titre_1() {
    }

    public Titre_1(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesignaton() {
        return designaton;
    }

    public void setDesignaton(String designaton) {
        this.designaton = designaton;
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
        if (!(object instanceof Titre_1)) {
            return false;
        }
        Titre_1 other = (Titre_1) object;
        if ((this.code == null && other.code != null) || (this.code != null && !this.code.equals(other.code))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Titre_1[ code=" + code + " ]";
    }
    
}
