# Sistema de Representação Comercial (AT — Java)

Aplicação de console em **Java** desenvolvida de forma incremental para o **Assessment (AT)** de Fundamentos Java, aplicando orientação a objetos, interfaces, exceções personalizadas, coleções, lambdas, `record`s, *pattern matching*, persistência em arquivo/JSON com **Jackson** e um menu integrado no `main`.

---

## Funcionalidades e Módulos

* **Análise de Nota Fiscal (Opção 1):** calcula penalidades por atraso, classifica situação/porte e exibe resumo acumulado das NFs processadas.
* **Normalização de Registros (Opção 2):** separa campos delimitados por `;`, normaliza códigos de clientes e valida formatos com métodos da classe `Character`.
* **Gestão de Clientes e Limites (Opção 3):** exibe clientes cadastrados (`ClientePadaria`, `ClienteSupermercado`, `ClienteDistribuidor`), prazos, prioridades e permite atualização de limite de crédito dentro da regra de negócio.
* **Liberação Comercial (Opção 4):** avalia clientes e expressão lambda implementando a interface `LiberacaoComercial`.
* **Novo Pedido e Tratamento de Exceções (Opção 5):** valida pedidos contra o limite de crédito lançando e tratando `OperacaoComercialException` (`try/catch/finally`) com registro automático em `historico_pedidos.txt`.
* **Histórico de Operações (Opção 6):** lê e exibe os registros salvos em `historico_pedidos.txt`.
* **Catálogo e Busca Binária (Opção 7):** consulta empresas representadas e produtos em matrizes (`String[][]` e `int[][]`) utilizando busca binária por linha.
* **Carteira, Resumo, Filtro e JSON (Opção 8):** trabalha com `List<Cliente>`, contagem por `PorteCliente`, ordenação de nomes, filtro com *lambda*, `record` `ResumoSistema` e serialização/desserialização polimórfica em `carteira_clientes.json` via Jackson.
* **Busca por Estado e Destaques (Opção 9):** filtra clientes por UF com a interface funcional `FiltroCliente` + *lambda* e apresenta destaques (`DestaqueComercial`) usando `switch` com *pattern matching*.
* **Cadastro de Clientes (Opção 10):** permite cadastrar novos clientes em tempo de execução (`ClientePadaria`, `ClienteSupermercado` ou `ClienteDistribuidor`) e adicioná-los à carteira ativa.

---

## Estrutura do Projeto

* `src/` — código-fonte `.java` (`SistemaRepresentacaoComercial`, `Cliente`, `ClientePadaria`, `ClienteSupermercado`, `ClienteDistribuidor`, `LiberacaoComercial`, `FiltroCliente`, `OperacaoComercialException`, `ResumoSistema`, `DestaqueComercial` e arquivos gerados em execução).
* `lib/` — bibliotecas do Jackson (`jackson-annotations-2.18.2.jar`, `jackson-core-2.18.2.jar`, `jackson-databind-2.18.2.jar`).
* `out/` — classes compiladas (`.class`).

---

## Como Compilar e Executar

Na pasta `src/`, compile todas as classes para `../out` incluindo os `.jar` de `../lib/*` e execute `SistemaRepresentacaoComercial`:

```bash
cd src
rm -rf ../out/*.class
javac -cp "../lib/*" -d ../out *.java
java -cp "../out:../lib/*" SistemaRepresentacaoComercial