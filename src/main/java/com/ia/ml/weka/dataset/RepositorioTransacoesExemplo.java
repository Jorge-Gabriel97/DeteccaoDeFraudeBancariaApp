package com.ia.ml.weka.dataset;

import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;

public class RepositorioTransacoesExemplo {

    private final EsquemaTransacao esquema;

    public RepositorioTransacoesExemplo(EsquemaTransacao esquema) {
        this.esquema = esquema;
    }

    public Instances carregarDadosTreinamento() {
        Instances dados = esquema.criarDatasetVazio("transacoes_treino", 16);

        adicionarTransacao(dados, 5000, "internacional", "sim");
        adicionarTransacao(dados, 10000, "internacional", "sim");
        adicionarTransacao(dados, 75000, "internacional", "sim");
        adicionarTransacao(dados, 8000, "internacional", "sim");

        adicionarTransacao(dados, 200, "nacional", "nao");
        adicionarTransacao(dados, 150, "nacional", "nao");
        adicionarTransacao(dados, 300, "nacional", "nao");
        adicionarTransacao(dados, 400, "nacional", "nao");

        return dados;
    }

    public void adicionarTransacao(Instances dataset, double valor, String origem, String fraude) {
        if (dataset == null) {
            throw new IllegalStateException("Dataset de treinamento não inicializado.");
        }
        if (valor < 0) {
            throw new IllegalArgumentException("Valor da transação não pode ser negativo: " + valor);
        }
        esquema.validarOrigem(origem);
        esquema.validarRotuloFraude(fraude);

        Instance instancia = new DenseInstance(dataset.numAttributes());
        instancia.setDataset(dataset);
        instancia.setValue(esquema.getAtributoValor(), valor);
        instancia.setValue(esquema.getAtributoOrigem(), origem);
        instancia.setValue(esquema.getAtributoFraude(), fraude);

        dataset.add(instancia);
    }
}
