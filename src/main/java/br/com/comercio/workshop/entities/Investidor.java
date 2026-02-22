package br.com.comercio.workshop.entities;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Schema(description = "Clientes aptos a operar com o Home Broker")
@Entity
@Table(name = "public.\"Investidor\"")
public class Investidor{

    @Id
    @Column(name = "cpf")
    private String cpfInvestidor;

    @Column(name = "nome")
    private String nomeInvestidor;

    public String getCpfInvestidor() {
        return cpfInvestidor;
    }

    public void setCpfInvestidor(String cpfInvestidor) {
        this.cpfInvestidor = cpfInvestidor;
    }

    public String getNomeInvestidor() {
        return nomeInvestidor;
    }

    public void setNomeInvestidor(String nomeInvestidor) {
        this.nomeInvestidor = nomeInvestidor;
    }
}
