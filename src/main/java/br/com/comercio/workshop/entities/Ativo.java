package br.com.comercio.workshop.entities;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Schema(description = "Ativos negociados pelos Investidores no Home Broker")
@Entity
@Table(name = "InvestidorAtivo")
public class Ativo {

    @Id
    @Column(name = "codigoativo")
    private String id;

    @Column(name = "cpf")
    private String cpfInvestidor;

}
