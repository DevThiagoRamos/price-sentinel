package com.trx.price_sentinel.infrastructure.repository;

import com.trx.price_sentinel.domain.model.ProductPrice;
import com.trx.price_sentinel.domain.port.HistoricoPrecoPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HistoricoMemoriaAdapter implements HistoricoPrecoPort {
  
  @Autowired
  private ProductPriceRepository repository;
  
  @Override
  public Double buscarUltimoPreco(String produtoId) {
    return repository.findLastPrice(produtoId).orElse(null);
  }

  @Override
  public void salvarPreco(ProductPrice preco) {
    ProductPriceEntity entity = new ProductPriceEntity(
      null,
      preco.getProdutoId(),
      preco.getPreco(),
      preco.getDataHora()
    );
    repository.save(entity);
  }
}
