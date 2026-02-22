package br.com.comercio.workshop.repositories;

import br.com.comercio.workshop.entities.Investidor;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

import javax.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InvestidorRepository implements PanacheRepository<Investidor> {
}
