package com.trx.price_sentinel.infrastructure.camel.processor;

import com.trx.price_sentinel.domain.model.ProductPrice;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
public class ProductPriceEnricherProcessor implements Processor {

  @Override
  public void process(Exchange exchange) throws Exception {

    Map body = exchange.getIn().getBody(Map.class);

    ProductPrice preco = new ProductPrice(
            body.get("id").toString(),
            Double.valueOf(body.get("price").toString()),
            LocalDateTime.now()
    );

    exchange.getIn().setBody(preco);
  }
}

