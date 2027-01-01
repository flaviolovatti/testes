# Caderno de Testes

Este é um dos cadernos de estudo da [Trilha dos cadernos](https://flaviolovatti.github.io/), que diz por onde começar e onde um continua o outro.

O que um teste prova e o que deixa passar, em três níveis: a unidade, código legado e entradas inesperadas, e entre sistemas e sob carga, em Java puro e sem dependências. Cada exemplo tem:

- uma **demo executável** (`XxxDemo.java`) que roda as alternativas lado a lado e **falha** se qualquer afirmação dela deixar de valer;
- uma **página em `docs/`** com simulador interativo, diagramas, limites da técnica, técnicas vizinhas e perguntas de entrevista.

As páginas trazem cópias dos trechos marcados com `// <region>` nos arquivos Java, e o `scripts/check_docs.py` confere que as cópias continuam iguais ao código. Não há JUnit: a própria demo é o teste.

## Os três níveis

Estude na ordem: cada nível usa o que o anterior construiu. O [índice](https://flaviolovatti.github.io/testes/) mostra o que você domina ao fim de cada nível e guarda, no seu navegador, quais exemplos você já estudou.

1. **A unidade**: o teste de uma peça: com que substituir a dependência, como cobrir entradas que você não pensou e como saber se a suíte confere alguma coisa.
2. **Código legado e entradas inesperadas**: quando não se sabe o que o código deveria fazer, gravar o que ele faz; quando a saída é grande, aprovar o texto; quando a entrada é hostil, gerar milhões delas.
3. **Entre sistemas e sob carga**: os defeitos que só aparecem entre serviços, numa ordem rara de eventos, perto do limite ou quando algo cai.

Antes deste caderno, ajuda o [DIP](https://flaviolovatti.github.io/principios-e-idiomas/nivel-1/05-dip.html), a dependência invertida que deixa trocar o relógio, a rede e o banco por um dublê. Depois dele, vêm as [fitness functions](https://flaviolovatti.github.io/evolucao-arquitetural/nivel-2/04-fitness-functions.html), regras de arquitetura como testes, e o [circuit breaker](https://flaviolovatti.github.io/resiliencia/nivel-2/07-circuit-breaker.html), uma das defesas que o chaos engineering põe à prova.

## Como rodar

Requer JDK 25 ou mais recente. Não é preciso instalar o Maven: o wrapper (`./mvnw`) baixa a versão certa na primeira execução.

```bash
./mvnw -q compile exec:java                         # lista os exemplos
./mvnw -q compile exec:java -Dexec.args=3           # roda pelo número
./mvnw -q compile exec:java -Dexec.args=chaos       # ou pelo id
```

Ou gere o jar uma vez e rode direto:

```bash
./mvnw -q package
java -jar target/testes-1.0-SNAPSHOT.jar chaos
```

Na IDE, abra a pasta como projeto Maven (pelo `pom.xml`) e rode o `main` de qualquer `XxxDemo`. A saída das demos é em UTF-8; se os acentos saírem quebrados no terminal, rode com `-Dstdout.encoding=UTF-8`.

## Conferindo as páginas

As páginas são HTML estático, e os trechos de código e as saídas que elas mostram são cópias. Um script confere que elas continuam em dia com o código e entre si (Launcher, navegação, índice, README, links, regiões de código e saídas das demos):

```bash
python3 scripts/check_docs.py              # conferências estáticas
python3 scripts/check_docs.py --run        # também compila e compara as saídas mostradas com as das demos
python3 scripts/check_docs.py --siblings   # também os links para os outros cadernos, clonados ao lado
scripts/run_all.sh                         # roda todas as demos e falha se alguma der erro
```

O GitHub Actions (`.github/workflows/check.yml`) roda, a cada push, o `run_all.sh` e o `check_docs.py --run`. O `--siblings` precisa dos outros cadernos clonados ao lado e fica para rodar localmente.

## Exemplos

| # | Exemplo | Nível | Cenário | Código | Página |
|---|---|---|---|---|---|
| 01 | Test doubles | 1 · A unidade | Confirmar a inscrição de uma pessoa num curso | `doubles` | [página](docs/nivel-1/01-test-doubles.html) |
| 02 | Property-based testing | 1 · A unidade | Juntar duas listas ordenadas (o merge do merge sort) | `property` | [página](docs/nivel-1/02-property-based.html) |
| 03 | Mutation testing | 1 · A unidade | A tabela de frete de uma loja | `mutation` | [página](docs/nivel-1/03-mutation-testing.html) |
| 04 | Characterization tests: gravar o comportamento antes de refatorar | 2 · Legado e entradas | Um cálculo de frete legado com três comportamentos escondidos, gravado antes da reescrita | `characterization` | [página](docs/nivel-2/04-characterization.html) |
| 05 | Approval testing: o texto aprovado por uma pessoa e o diff | 2 · Legado e entradas | Um recibo com data e id: aprovação humana, limpeza e diff | `approval` | [página](docs/nivel-2/05-approval-testing.html) |
| 06 | Fuzzing: mutação guiada pela cobertura e a entrada mínima | 2 · Legado e entradas | Um parser de linhas de arquivo de retorno com defeito raso, fuzzer com feedback de cobertura | `fuzzing` | [página](docs/nivel-2/06-fuzzing.html) |
| 07 | Consumer-driven contract testing | 3 · Entre sistemas | O serviço de Pagamentos e dois consumidores, Loja e Contabilidade | `contract` | [página](docs/nivel-3/07-contract-testing.html) |
| 08 | Deterministic simulation testing | 3 · Entre sistemas | O serviço de transferências do exemplo 12 e uma regressão dele, sobre o simulador de bancos | `simulation` | [página](docs/nivel-3/08-deterministic-simulation.html) |
| 09 | Load testing | 3 · Entre sistemas | A plataforma do exemplo 17 sob teste fechado e aberto, rampa, soluço com repetição e percentis | `load` | [página](docs/nivel-3/09-load-testing.html) |
| 10 | Chaos engineering | 3 · Entre sistemas | Experimentos de caos com guarda que aborta sozinha | `chaos` | [página](docs/nivel-3/10-chaos-engineering.html) |

O código de cada exemplo fica em `src/main/java/testes/<pacote>`.

## Origem

Os dez exemplos vieram de dois cadernos, na reorganização por tema: nove do [software-architecture-learning](https://github.com/flaviolovatti/software-architecture-learning) (antes 07, 08, 09, 24, 25, 26, 10, 18 e 19) e um do [system-design-learning](https://github.com/flaviolovatti/system-design-learning) (antes 92).
