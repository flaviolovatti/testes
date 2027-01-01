package testes.simulation;

import testes.idempotency.after.ConectorSeguro;
import testes.idempotency.after.ConectorSeguro.Resolucao;
import testes.idempotency.after.Resposta;
import testes.idempotency.after.ServicoDeTransferencias;
import testes.simulador.SimuladorDeBancos;

import java.util.Map;

/** O serviço de transferências do exemplo 12, sem mudar nada. */
public final class Exemplo12 implements Transferencias {

    private final ServicoDeTransferencias servico;

    public Exemplo12(SimuladorDeBancos sim) {
        this.servico = new ServicoDeTransferencias(new ConectorSeguro(sim));
    }

    @Override
    public Resposta transferir(String chave, String banco, String destino, long centavos) {
        return servico.transferir(chave, banco, destino, centavos);
    }

    @Override
    public Map<String, Resolucao> resolverPendentes() {
        return servico.resolverPendentes();
    }
}
