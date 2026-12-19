# Detecção de Fraude Bancária (Weka J48)

Laboratório em Java e Weka para estudo de classificação de transações bancárias utilizando árvore de decisão **J48**. O projeto foi refatorado em camadas independentes para facilitar a leitura do fluxo de dados e isolar erros por etapa.

## Arquitetura do Projeto

```text
com.ia.ml.weka/
├── model/
│   └── ResultadoClassificacao.java        # Record com valor, origem, rótulo previsto e confiança
├── dataset/
│   ├── EsquemaTransacao.java              # Definição dos atributos Weka e validações de entrada
│   └── RepositorioTransacoesExemplo.java  # Carga dos dados sintéticos de treinamento
├── training/
│   └── TreinadorFraudeJ48.java            # Encapsulamento do treino do classificador J48
├── inference/
│   └── ClassificadorFraude.java           # Classificação de novas transações e confiança
└── DeteccaoDeFraudeBancariaApp.java       # Orquestração das etapas e tratamento isolado de erros
```

## Tecnologias Utilizadas

- **Java 22** (compatível com Java 17+)
- **Weka** (`weka-stable` 3.8.6)
- **Maven**
- **GitHub Actions** (CI para compilação e verificação)

## Exemplo de Saída

```text
Teste 1: Fraude=sim (valor=5000,00, origem=internacional, confianca=100,00%)
Teste 2: Fraude=nao (valor=200,00, origem=nacional, confianca=100,00%)
Teste 3: Fraude=sim (valor=10000,00, origem=internacional, confianca=100,00%)
Teste 4: Fraude=nao (valor=150,00, origem=nacional, confianca=100,00%)
Teste 5: Fraude=sim (valor=75000,00, origem=internacional, confianca=100,00%)
Teste 6: Fraude=nao (valor=300,00, origem=nacional, confianca=100,00%)
Teste 7: Fraude=sim (valor=80000,00, origem=internacional, confianca=100,00%)
Teste 8: Fraude=nao (valor=400,00, origem=nacional, confianca=100,00%)
```

## Limitações Conhecidas

- **Dataset sintético:** os exemplos atuais são poucos e o atributo `origem` separa perfeitamente as classes (`internacional` = `sim`, `nacional` = `nao`). Por isso, o modelo tende a apresentar 100% de confiança apoiando-se principalmente em `origem`.
- **Sem avaliação estatística ainda:** o projeto ainda não executa validação cruzada (`Evaluation`) nem persiste o modelo treinado em disco.
- **Aviso `JniLoader`:** no Windows, o Weka/netlib exibe um log `INFO` ao carregar a `.dll` nativa em tempo de execução (não afeta o resultado).

## Como Executar

1. Clone o repositório:
   ```bash
   git clone [https://github.com/Jorge-Gabriel97/DeteccaoDeFraudeBancariaApp.git](https://github.com/Jorge-Gabriel97/DeteccaoDeFraudeBancariaApp.git)
   ```
2. Abra a pasta do projeto no IntelliJ IDEA e aguarde o download das dependências do Maven.
3. Execute a classe `com.ia.ml.weka.DeteccaoDeFraudeBancariaApp`.
