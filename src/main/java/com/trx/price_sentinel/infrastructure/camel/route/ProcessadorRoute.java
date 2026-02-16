package com.trx.price_sentinel.infrastructure.camel.route;

import com.trx.price_sentinel.application.usercase.ProcessarPrecoUseCase;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class ProcessadorRoute extends RouteBuilder {

  private final ProcessarPrecoUseCase useCase;
  public static final String PROCESSADOR = "direct:TO_processarPreco";

  public ProcessadorRoute(ProcessarPrecoUseCase useCase) {
    this.useCase = useCase;
  }

  @Override
    public void configure() throws Exception {
      from(PROCESSADOR)
              .bean(useCase, "executar");
  }
}
