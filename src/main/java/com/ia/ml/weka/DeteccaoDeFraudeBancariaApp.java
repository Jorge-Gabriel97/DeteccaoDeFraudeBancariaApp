package com.ia.ml.weka;

import com.ia.ml.weka.dataset.EsquemaTransacao;
import com.ia.ml.weka.dataset.RepositorioTransacoesExemplo;
import com.ia.ml.weka.inference.ClassificadorFraude;
import com.ia.ml.weka.model.ResultadoClassificacao;
import com.ia.ml.weka.training.TreinadorFraudeJ48;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import weka.classifiers.Classifier;
import weka.core.Instances;

public class DeteccaoDeFraudeBancariaApp {

    private record CasoTeste(double valor, String origem) {}

    public static void main(String[] args) {
        Logger.getLogger("com.github.fommil.netlib").setLevel(Level.SEVERE);

        EsquemaTransacao esquema = new EsquemaTransacao();
        RepositorioTransacoesExemplo repositorio = new RepositorioTransacoesExemplo(esquema);
        TreinadorFraudeJ48 treinador = new TreinadorFraudeJ48();

        Instances dadosTreinamento;
        try {
            dadosTreinamento = repositorio.carregarDadosTreinamento();
        } catch (RuntimeException e) {
            System.err.println("[ETAPA: DATASET] " + e.getMessage());
            return;
        }

        Classifier modelo;
        try {
            modelo = treinador.treinar(dadosTreinamento);
        } catch (RuntimeException e) {
            System.err.println("[ETAPA: TREINO] " + e.getMessage());
            return;
        }

        ClassificadorFraude classificador = new ClassificadorFraude(modelo, esquema);

        List<CasoTeste> casos = List.of(
                new CasoTeste(5000, "internacional"),
                new CasoTeste(200, "nacional"),
                new CasoTeste(10000, "internacional"),
                new CasoTeste(150, "nacional"),
                new CasoTeste(75000, "internacional"),
                new CasoTeste(300, "nacional"),
                new CasoTeste(80000, "internacional"),
                new CasoTeste(400, "nacional")
        );

        for (int i = 0; i < casos.size(); i++) {
            CasoTeste caso = casos.get(i);
            try {
                ResultadoClassificacao resultado = classificador.classificarTransacao(caso.valor(), caso.origem());
                System.out.printf(
                        "Teste %d: Fraude=%s (valor=%.2f, origem=%s, confianca=%.2f%%)%n",
                        i + 1,
                        resultado.rotuloPrevisto(),
                        resultado.valor(),
                        resultado.origem(),
                        resultado.confianca() * 100
                );
            } catch (RuntimeException e) {
                System.err.printf("[ETAPA: INFERENCIA | Teste %d] %s%n", i + 1, e.getMessage());
            }
        }
    }
}
