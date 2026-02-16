package com.trx.price_sentinel.infrastructure.messaging;

import com.trx.price_sentinel.domain.port.PublicarAlertaPort;
import org.apache.camel.ProducerTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaAlertaAdapter implements PublicarAlertaPort {
  private final ProducerTemplate template;

  public KafkaAlertaAdapter(ProducerTemplate template) {
    this.template = template;
  }
  @Override
  public void publicarPreco(String mensagem) {
    template.sendBody("kafka:alerta-preco?brokers=localhost:9092", mensagem);
  }
}
