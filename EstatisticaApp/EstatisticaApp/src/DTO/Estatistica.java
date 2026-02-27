package DTO;

import java.util.List;

public class Estatistica {

    private List<Double> dados;
    private double media;
    private double mediana;
    private double moda;
    private double variancia;
    private double desvioPadrao;

    public Estatistica(List<Double> dados, double media, double mediana,
                       double moda, double variancia, double desvioPadrao) {
        this.dados = dados;
        this.media = media;
        this.mediana = mediana;
        this.moda = moda;
        this.variancia = variancia;
        this.desvioPadrao = desvioPadrao;
    }

    public List<Double> getDados() { return dados; }
    public double getMedia() { return media; }
    public double getMediana() { return mediana; }
    public double getModa() { return moda; }
    public double getVariancia() { return variancia; }
    public double getDesvioPadrao() { return desvioPadrao; }
}