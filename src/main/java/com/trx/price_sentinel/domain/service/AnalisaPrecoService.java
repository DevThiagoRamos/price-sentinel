package com.trx.price_sentinel.domain.service;

import com.trx.price_sentinel.domain.model.TipoAlerta;
import org.springframework.stereotype.Service;

@Service
public class AnalisaPrecoService {

  public TipoAlerta analisaPreco(double anterior, double atual) {

    if (anterior == 0) return TipoAlerta.NORMAL;
    double variacao = ((atual - anterior)/ anterior) * 100;
    if (variacao > 15) return TipoAlerta.AUMENTO_ABUSIVO;
    if (variacao < -20) return TipoAlerta.QUERDA_SUSPEITA;

    return TipoAlerta.NORMAL;
  }
}
