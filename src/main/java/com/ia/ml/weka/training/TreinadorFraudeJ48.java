package com.ia.ml.weka.training;

import weka.classifiers.Classifier;
import weka.classifiers.trees.J48;
import weka.core.Instances;

public class TreinadorFraudeJ48 {

    public Classifier treinar(Instances dadosTreinamento) {
        if (dadosTreinamento == null || dadosTreinamento.isEmpty()) {
            throw new IllegalArgumentException("Conjunto de treinamento vazio ou nulo.");
        }
        if (dadosTreinamento.classIndex() < 0) {
            throw new IllegalStateException("Índice da classe não foi definido no dataset.");
        }

        try {
            J48 modelo = new J48();
            modelo.buildClassifier(dadosTreinamento);
            return modelo;
        } catch (Exception e) {
            throw new IllegalStateException("Falha ao treinar o classificador J48.", e);
        }
    }
}
