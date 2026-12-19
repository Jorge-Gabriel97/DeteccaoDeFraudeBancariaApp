package com.ia.ml.weka.inference;

import com.ia.ml.weka.dataset.EsquemaTransacao;
import com.ia.ml.weka.model.ResultadoClassificacao;
import weka.classifiers.Classifier;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;

public class ClassificadorFraude {

    private final Classifier modelo;
    private final EsquemaTransacao esquema;
    private final Instances cabecalhoReferencia;

    public ClassificadorFraude(Classifier modelo, EsquemaTransacao esquema) {
        if (modelo == null) {
            throw new IllegalArgumentException("Modelo treinado não pode ser nulo.");
        }
        if (esquema == null) {
            throw new IllegalArgumentException("Esquema de transação não pode ser nulo.");
        }
        this.modelo = modelo;
        this.esquema = esquema;
        this.cabecalhoReferencia = esquema.criarDatasetVazio("transacoes_inferencia", 1);
    }

    public ResultadoClassificacao classificarTransacao(double valor, String origem) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor da transação não pode ser negativo: " + valor);
        }
        esquema.validarOrigem(origem);

        try {
            Instance instancia = new DenseInstance(cabecalhoReferencia.numAttributes());
            instancia.setDataset(cabecalhoReferencia);
            instancia.setValue(esquema.getAtributoValor(), valor);
            instancia.setValue(esquema.getAtributoOrigem(), origem);
            instancia.setMissing(esquema.getAtributoFraude());

            double indicePrevisto = modelo.classifyInstance(instancia);
            double[] distribuicao = modelo.distributionForInstance(instancia);

            String rotulo = cabecalhoReferencia.classAttribute().value((int) indicePrevisto);
            double confianca = distribuicao[(int) indicePrevisto];

            return new ResultadoClassificacao(valor, origem, rotulo, confianca);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Erro ao classificar transação (valor=" + valor + ", origem=" + origem + ").",
                    e
            );
        }
    }
}
