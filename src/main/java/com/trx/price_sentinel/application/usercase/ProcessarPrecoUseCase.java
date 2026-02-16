package com.trx.price_sentinel.application.usercase;

import com.trx.price_sentinel.domain.model.ProductPrice;
import com.trx.price_sentinel.domain.model.TipoAlerta;
import com.trx.price_sentinel.domain.port.HistoricoPrecoPort;
import com.trx.price_sentinel.domain.port.PublicarAlertaPort;
import com.trx.price_sentinel.domain.service.AnalisaPrecoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class ProcessarPrecoUseCase {
  
  private static final Logger logger = LoggerFactory.getLogger(ProcessarPrecoUseCase.class);
  
  @Autowired
  private HistoricoPrecoPort historicoPrecoPort;
  @Autowired
  private PublicarAlertaPort publicarAlertaPort;
  @Autowired
  private AnalisaPrecoService analisaPrecoService;

  public void executar (ProductPrice preco){
    Double anterior = historicoPrecoPort.buscarUltimoPreco(preco.getProdutoId());
    logger.info("Produto: {} | Preço anterior: {} | Preço atual: {}", 
      preco.getProdutoId(), anterior, preco.getPreco());

    TipoAlerta tipo = analisaPrecoService.analisaPreco(
            anterior == null ? 0 : anterior,
            preco.getPreco()
    );
    
    logger.info("Análise resultado: {}", tipo);

    historicoPrecoPort.salvarPreco(preco);

    if (tipo != TipoAlerta.NORMAL) {
      String mensagem = "Produto "+ preco.getProdutoId() + " -> " + tipo;
      logger.warn("ALERTA PUBLICADO: {}", mensagem);
      publicarAlertaPort.publicarPreco(mensagem);
    }
  }
}
