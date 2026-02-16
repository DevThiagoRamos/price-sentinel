package com.trx.price_sentinel.infrastructure.camel.route;

import com.trx.price_sentinel.infrastructure.camel.processor.ProductPriceEnricherProcessor;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

import static com.trx.price_sentinel.infrastructure.camel.route.ProcessadorRoute.PROCESSADOR;

@Component
public class PrecoCollectorRoute extends RouteBuilder {

  @Autowired
  private ProductPriceEnricherProcessor  productPriceEnricherProcessor;

  @Override
  public void configure() throws Exception {
        from("timer:buscarPreco?period=600000")
            .setHeader(Exchange.HTTP_METHOD, constant(HttpMethod.GET))
            .to("https://fakestoreapi.com/products")
            .unmarshal().json()
            .split(body())
            .process(productPriceEnricherProcessor)
            .to(PROCESSADOR);
    }
}
