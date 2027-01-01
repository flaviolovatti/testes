package testes;

import testes.approval.AprovacaoDemo;
import testes.chaos.ChaosDemo;
import testes.characterization.CaracterizacaoDemo;
import testes.contract.ContractTestingDemo;
import testes.doubles.TestDoublesDemo;
import testes.fuzzing.FuzzingDemo;
import testes.load.CargaDemo;
import testes.mutation.MutationTestingDemo;
import testes.property.PropertyBasedDemo;
import testes.simulation.SimulacaoDemo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Ponto de entrada único para todos os exemplos, na ordem de estudo.
 *
 * <pre>
 *   Launcher            lista os exemplos
 *   Launcher 3          roda o exemplo pelo número
 *   Launcher chaos      roda o exemplo pelo id
 * </pre>
 *
 * Os exemplos estão em três níveis, e cada nível usa o que o anterior construiu:
 * 1 a unidade, 2 código legado e entradas inesperadas, 3 entre sistemas e sob carga.
 * Cada exemplo traz as alternativas lado a lado num pacote só, e cada demo tem o seu próprio {@code main}
 * e pode ser rodada direto pela IDE.
 * Para adicionar um exemplo novo: crie o pacote com a classe {@code XxxDemo} e registre uma linha em {@link #EXAMPLES}.
 */
public final class Launcher {

    @FunctionalInterface
    interface Demo {
        void run(String[] args) throws Exception;
    }

    record Example(String number, String id, String title, String doc, Demo demo) {
    }

    static final List<Example> EXAMPLES = List.of(
            // Nível 1 · A unidade
            new Example("01", "test-doubles", "Test doubles", "nivel-1/01-test-doubles.html", TestDoublesDemo::main),
            new Example("02", "property-based", "Property-based testing", "nivel-1/02-property-based.html", PropertyBasedDemo::main),
            new Example("03", "mutation-testing", "Mutation testing", "nivel-1/03-mutation-testing.html", MutationTestingDemo::main),
            // Nível 2 · Código legado e entradas inesperadas
            new Example("04", "characterization", "Characterization tests: gravar o comportamento antes de refatorar", "nivel-2/04-characterization.html", CaracterizacaoDemo::main),
            new Example("05", "approval-testing", "Approval testing: o texto aprovado por uma pessoa e o diff", "nivel-2/05-approval-testing.html", AprovacaoDemo::main),
            new Example("06", "fuzzing", "Fuzzing: mutação guiada pela cobertura e a entrada mínima", "nivel-2/06-fuzzing.html", FuzzingDemo::main),
            // Nível 3 · Entre sistemas e sob carga
            new Example("07", "contract-testing", "Consumer-driven contract testing", "nivel-3/07-contract-testing.html", ContractTestingDemo::main),
            new Example("08", "simulation-testing", "Deterministic simulation testing", "nivel-3/08-deterministic-simulation.html", SimulacaoDemo::main),
            new Example("09", "load-testing", "Load testing", "nivel-3/09-load-testing.html", CargaDemo::main),
            new Example("10", "chaos", "Chaos engineering", "nivel-3/10-chaos-engineering.html", ChaosDemo::main)
    );

    private Launcher() {
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            printList();
            return;
        }
        Optional<Example> found = find(args[0]);
        if (found.isEmpty()) {
            System.out.println("Exemplo não encontrado: " + args[0]);
            printList();
            System.exit(1);
        }
        Example e = found.get();
        System.out.printf("▶ %s %s  (página: docs/%s)%n", e.number(), e.title(), e.doc());
        e.demo().run(Arrays.copyOfRange(args, 1, args.length));
    }

    static Optional<Example> find(String key) {
        String k = key.toLowerCase();
        return EXAMPLES.stream()
                .filter(e -> e.number().equals(k) || e.id().equals(k) || String.valueOf(Integer.parseInt(e.number())).equals(k))
                .findFirst();
    }

    private static void printList() {
        System.out.println("Uso: Launcher <número|id>\n");
        for (Example e : EXAMPLES) {
            System.out.printf("  %s  %-20s %s%n", e.number(), e.id(), e.title());
        }
    }
}
