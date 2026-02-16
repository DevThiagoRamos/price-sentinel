package com.trx.price_sentinel.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ProductPrice {
  private String produtoId;
  private double preco;
  private LocalDateTime dataHora;
}
