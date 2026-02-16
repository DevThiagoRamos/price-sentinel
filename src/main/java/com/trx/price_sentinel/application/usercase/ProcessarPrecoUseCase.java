package com.trx.price_sentinel.application.usercase;

import com.trx.price_sentinel.domain.model.ProductPrice;
import com.trx.price_sentinel.domain.model.TipoAlerta;
import com.trx.price_sentinel.domain.port.HistoricoPrecoPort;
import com.trx.price_sentinel.domain.port.PublicarAlertaPort;
import com.trx.price_sentinel.domain.service.AnalisaPrecoService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class ProcessarPrecoUseCase {
  @Autowired
  private HistoricoPrecoPort historicoPrecoPort;
  @Autowired
  private PublicarAlertaPort publicarAlertaPort;
  @Autowired
  private AnalisaPrecoService analisaPrecoService;

  public void executar (ProductPrice preco){
    Double anterior = historicoPrecoPort.buscarUltimoPreco(preco.getProdutoId());

    TipoAlerta tipo = analisaPrecoService.analisaPreco(
            anterior == null ? 0 : anterior,
            preco.getPreco()
    );

    historicoPrecoPort.salvarPreco(preco);

    if (tipo != TipoAlerta.NORMAL) {
      publicarAlertaPort.publicarPreco("Produto "+ preco.getProdutoId() + " -> " + tipo);
    }
  }
}
