package br.com.comercio.workshop.services;

import br.com.comercio.workshop.entities.Investidor;
import br.com.comercio.workshop.entities.dto.AssetDTO;
import br.com.comercio.workshop.repositories.InvestidorRepository;
import org.jboss.logging.Logger;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.transaction.Transactional;
import javax.validation.Valid;

@ApplicationScoped
@Transactional(Transactional.TxType.REQUIRED)
public class ApropriacaoAtivoService {

    @Inject
    Logger LOGGER;

    @Inject
    InvestidorRepository investidorRepository;

    public AssetDTO apropriarAtivos(@Valid AssetDTO ativoDTO){

        Investidor investidor = new Investidor();

        investidor.setCpfInvestidor(ativoDTO.getDocument());
        investidor.setNomeInvestidor(ativoDTO.getInvestor());

        investidorRepository.persist(investidor);

        return ativoDTO;

    }
}
