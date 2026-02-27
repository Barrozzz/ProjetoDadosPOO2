import DTO.Estatistica;
import services.*;
import service.BigQueryService;

import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        System.setProperty(
            "GOOGLE_APPLICATION_CREDENTIALS",
            "chave-google.json"
        );

        System.out.println("Consultando BigQuery...");

        List<Double> dados = BigQueryService.buscarAlturas();

        System.out.println("Total registros: " + dados.size());

        Estatistica estatistica = new Estatistica(
                dados,
                CalculadoraEstatistica.media(dados),
                CalculadoraEstatistica.mediana(dados),
                CalculadoraEstatistica.moda(dados),
                CalculadoraEstatistica.variancia(dados),
                CalculadoraEstatistica.desvioPadrao(dados)
        );

        HtmlService.gerarHtml(estatistica);

        System.out.println("HTML gerado com sucesso!");
    }
}