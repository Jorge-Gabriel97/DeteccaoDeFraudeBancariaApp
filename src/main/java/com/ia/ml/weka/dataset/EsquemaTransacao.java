package com.ia.ml.weka.dataset;

import java.util.ArrayList;
import java.util.List;
import weka.core.Attribute;
import weka.core.Instances;

public class EsquemaTransacao {

    public static final List<String> ORIGENS_VALIDAS = List.of("internacional", "nacional");
    public static final List<String> ROTULOS_FRAUDE = List.of("nao", "sim");

    private final Attribute atributoValor;
    private final Attribute atributoOrigem;
    private final Attribute atributoFraude;

    public EsquemaTransacao() {
        this.atributoValor = new Attribute("valor");
        this.atributoOrigem = new Attribute("origem", new ArrayList<>(ORIGENS_VALIDAS));
        this.atributoFraude = new Attribute("fraude", new ArrayList<>(ROTULOS_FRAUDE));
    }

    public Instances criarDatasetVazio(String nomeRelacao, int capacidadeInicial) {
        ArrayList<Attribute> atributos = new ArrayList<>(3);
        atributos.add(atributoValor);
        atributos.add(atributoOrigem);
        atributos.add(atributoFraude);

        Instances dataset = new Instances(nomeRelacao, atributos, capacidadeInicial);
        dataset.setClassIndex(dataset.numAttributes() - 1);
        return dataset;
    }

    public void validarOrigem(String origem) {
        if (origem == null || !ORIGENS_VALIDAS.contains(origem)) {
            throw new IllegalArgumentException(
                    "Origem inválida: '" + origem + "'. Esperado: " + ORIGENS_VALIDAS
            );
        }
    }

    public void validarRotuloFraude(String fraude) {
        if (fraude == null || !ROTULOS_FRAUDE.contains(fraude)) {
            throw new IllegalArgumentException(
                    "Rótulo de fraude inválido: '" + fraude + "'. Esperado: " + ROTULOS_FRAUDE
            );
        }
    }

    public Attribute getAtributoValor() {
        return atributoValor;
    }

    public Attribute getAtributoOrigem() {
        return atributoOrigem;
    }

    public Attribute getAtributoFraude() {
        return atributoFraude;
    }
}
