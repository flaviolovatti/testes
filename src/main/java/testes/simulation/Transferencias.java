package testes.simulation;

import testes.idempotency.after.ConectorSeguro.Resolucao;
import testes.idempotency.after.Resposta;

import java.util.Map;

/** O que os testes exercitam: a API de transferências do exemplo 12, ou uma versão dela. */
public interface Transferencias {

    Resposta transferir(String chave, String banco, String destino, long centavos);

    Map<String, Resolucao> resolverPendentes();
}
