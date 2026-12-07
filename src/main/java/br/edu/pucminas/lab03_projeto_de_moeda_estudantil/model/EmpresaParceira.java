package br.edu.pucminas.lab03_projeto_de_moeda_estudantil.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "empresa_parceira")
public class EmpresaParceira extends Usuario {

    /**
     * Empresas parceiras possuem saldo ilimitado para reconhecer alunos.
     * Valor exposto ao frontend no login e no extrato da empresa.
     */
    public static final int SALDO_ILIMITADO = Integer.MAX_VALUE;

    @Column(nullable = false, unique = true)
    private String cnpj;

    @Embedded
    private Endereco endereco;

    public EmpresaParceira() {
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
