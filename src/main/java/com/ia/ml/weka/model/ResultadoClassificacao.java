package com.ia.ml.weka.model;

public record ResultadoClassificacao(
        double valor,
        String origem,
        String rotuloPrevisto,
        double confianca
) {
    public boolean isFraude() {
        return "sim".equalsIgnoreCase(rotuloPrevisto);
    }
}
