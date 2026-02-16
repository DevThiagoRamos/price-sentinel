package com.trx.price_sentinel.domain.port;

import com.trx.price_sentinel.domain.model.ProductPrice;

public interface HistoricoPrecoPort {
  Double buscarUltimoPreco(String produtoId);
  void salvarPreco(ProductPrice preco);
}
