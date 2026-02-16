package com.trx.price_sentinel.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductPriceRepository extends JpaRepository<ProductPriceEntity, Long> {
  
  @Query(value = "SELECT preco FROM product_prices WHERE produto_id = ?1 ORDER BY data_hora DESC LIMIT 1", nativeQuery = true)
  Optional<Double> findLastPrice(String produtoId);
  
  void deleteByProdutoId(String produtoId);
}
