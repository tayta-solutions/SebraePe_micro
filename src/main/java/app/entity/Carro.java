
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
* Classe que representa a tabela CARRO
* @generated
*/
@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "\"CARRO\"")
@XmlRootElement
@CronappSecurity
@CronappSwagger
@JsonFilter("app.entity.Carro")
@CronappTable(role=CronappTableRole.CLASS)
public class Carro implements Serializable {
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
    @CronappColumn(attributeType="STRING", label="Nome")
    @Column(name = "Nome", nullable = true, unique = false, insertable=true, updatable=true)
        
        private java.lang.String nome;


    /**
    * @generated
    */
    @CronappColumn(attributeType="STRING", label="Modelo")
    @Column(name = "Modelo", nullable = true, unique = false, insertable=true, updatable=true)
        
        private java.lang.String modelo;


    /**
    * @generated
    */
    @CronappColumn(attributeType="DOUBLE", label="Ano")
    @Column(name = "Ano", nullable = true, unique = false, insertable=true, updatable=true)
        
        private java.lang.Double ano;


    /**
    * @generated
    */
    @ManyToOne
    @JoinColumn(name="fk_cliente", nullable = true, referencedColumnName = "id", insertable=true, updatable=true)
        
        private Cliente cliente;


    /**
    * Construtor
    * @generated
    */
    public Carro(){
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
    public Carro setId(java.lang.String id) {
        this.id = id;
        return this;
    }
    /**
    * Obtém nome
    * return nome
    * @generated
    */
    public java.lang.String getNome() {
        return this.nome;
    }

    /**
    * Define nome
    * @param nome nome
    * @generated
    */
    public Carro setNome(java.lang.String nome) {
        this.nome = nome;
        return this;
    }
    /**
    * Obtém modelo
    * return modelo
    * @generated
    */
    public java.lang.String getModelo() {
        return this.modelo;
    }

    /**
    * Define modelo
    * @param modelo modelo
    * @generated
    */
    public Carro setModelo(java.lang.String modelo) {
        this.modelo = modelo;
        return this;
    }
    /**
    * Obtém ano
    * return ano
    * @generated
    */
    public java.lang.Double getAno() {
        return this.ano;
    }

    /**
    * Define ano
    * @param ano ano
    * @generated
    */
    public Carro setAno(java.lang.Double ano) {
        this.ano = ano;
        return this;
    }
    /**
    * Obtém cliente
    * return cliente
    * @generated
    */
    public Cliente getCliente() {
        return this.cliente;
    }

    /**
    * Define cliente
    * @param cliente cliente
    * @generated
    */
    public Carro setCliente(Cliente cliente) {
        this.cliente = cliente;
        return this;
    }

    /**
    * @generated
    */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
Carro object = (Carro)obj;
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
