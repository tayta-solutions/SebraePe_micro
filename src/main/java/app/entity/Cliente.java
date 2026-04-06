
package app.entity;

import java.io.*;
import jakarta.persistence.*;
import java.util.*;
import jakarta.xml.bind.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonFilter;
import cronapi.rest.security.CronappSecurity;
import cronapi.swagger.CronappSwagger;



import cronapp.framework.core.persistence.*;

/**
* Classe que representa a tabela CLIENTE
* @generated
*/
@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "\"CLIENTE\"")
@XmlRootElement
@CronappSecurity
@CronappSwagger
@JsonFilter("app.entity.Cliente")
@EntityListeners({cronapi.database.HistoryListener.class})
@CronappTable(role=CronappTableRole.CLASS)
public class Cliente implements Serializable {
    /**
    * UID da classe, necessário na serialização
    * @generated
    */
    private static final long serialVersionUID = 1L;

    /**
    * @generated
    */
    @Id
    @CronappColumn(attributeType="STRING", label="Id", defaultValue = "UUID.randomUUID().toString().toUpperCase()")
    @Column(name = "id", nullable = false, insertable=true, updatable=true)
        private java.lang.String id = UUID.randomUUID().toString().toUpperCase();


    /**
    * @generated
    */
    @CronappColumn(attributeType="STRING", label="Nome do Cliente")
    @Column(name = "name", nullable = true, unique = false, insertable=true, updatable=true)
        
        private java.lang.String name;


    /**
    * @generated
    */
    @CronappColumn(attributeType="STRING", label="Sobrenome")
    @Column(name = "Sobrenome", nullable = true, unique = false, insertable=true, updatable=true)
        
        private java.lang.String sobrenome;


    /**
    * @generated
    */
    @CronappColumn(attributeType="DOUBLE", label="Idade")
    @Column(name = "Idade", nullable = true, unique = false, insertable=true, updatable=true)
        
        private java.lang.Double idade;


    /**
    * @generated
    */
    @CronappColumn(attributeType="STRING", label="Nome Mae")
    @Column(name = "NomeMae", nullable = true, unique = false, insertable=true, updatable=true)
        
        private java.lang.String nomeMae;


    /**
    * Construtor
    * @generated
    */
    public Cliente(){
    }

    /**
    * Obtém id
    * return id
    * @generated
    */
    public java.lang.String getId() {
        return this.id;
    }

    /**
    * Define id
    * @param id id
    * @generated
    */
    public Cliente setId(java.lang.String id) {
        this.id = id;
        return this;
    }
    /**
    * Obtém name
    * return name
    * @generated
    */
    public java.lang.String getName() {
        return this.name;
    }

    /**
    * Define name
    * @param name name
    * @generated
    */
    public Cliente setName(java.lang.String name) {
        this.name = name;
        return this;
    }
    /**
    * Obtém sobrenome
    * return sobrenome
    * @generated
    */
    public java.lang.String getSobrenome() {
        return this.sobrenome;
    }

    /**
    * Define sobrenome
    * @param sobrenome sobrenome
    * @generated
    */
    public Cliente setSobrenome(java.lang.String sobrenome) {
        this.sobrenome = sobrenome;
        return this;
    }
    /**
    * Obtém idade
    * return idade
    * @generated
    */
    public java.lang.Double getIdade() {
        return this.idade;
    }

    /**
    * Define idade
    * @param idade idade
    * @generated
    */
    public Cliente setIdade(java.lang.Double idade) {
        this.idade = idade;
        return this;
    }
    /**
    * Obtém nomeMae
    * return nomeMae
    * @generated
    */
    public java.lang.String getNomeMae() {
        return this.nomeMae;
    }

    /**
    * Define nomeMae
    * @param nomeMae nomeMae
    * @generated
    */
    public Cliente setNomeMae(java.lang.String nomeMae) {
        this.nomeMae = nomeMae;
        return this;
    }

    /**
    * @generated
    */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
Cliente object = (Cliente)obj;
        if (id != null ? !id.equals(object.id) : object.id != null) return false;
        return true;
    }

    /**
    * @generated
    */
    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

}
