package services;

import DTO.Estatistica;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class HtmlService {

    public static void gerarHtml(Estatistica estatistica) throws IOException {

        File pasta = new File("saida");
        if (!pasta.exists()) {
            pasta.mkdirs();
        }

        FileWriter writer = new FileWriter("saida/resultado.html");

        writer.write("<html>\n");
        writer.write("<head>\n");
        writer.write("<script type=\"text/javascript\" src=\"https://www.gstatic.com/charts/loader.js\"></script>\n");
        writer.write("<script type=\"text/javascript\">\n");
        writer.write("google.charts.load('current', {'packages':['corechart']});\n");
        writer.write("google.charts.setOnLoadCallback(drawChart);\n");

        writer.write("function drawChart() {\n");
        writer.write("var data = google.visualization.arrayToDataTable([\n");
        writer.write("['Medida', 'Valor'],\n");
        writer.write("['Média', " + estatistica.getMedia() + "],\n");
        writer.write("['Mediana', " + estatistica.getMediana() + "],\n");
        writer.write("['Moda', " + estatistica.getModa() + "],\n");
        writer.write("['Variância', " + estatistica.getVariancia() + "],\n");
        writer.write("['Desvio Padrão', " + estatistica.getDesvioPadrao() + "]\n");
        writer.write("]);\n");

        writer.write("var options = { title: 'Controle Estatístico' };\n");
        writer.write("var chart = new google.visualization.ColumnChart(document.getElementById('chart'));\n");
        writer.write("chart.draw(data, options);\n");
        writer.write("}\n");

        writer.write("</script>\n");
        writer.write("</head>\n");

        writer.write("<body>\n");
        writer.write("<h1>Resultado Estatístico</h1>\n");
        writer.write("<div id=\"chart\" style=\"width: 900px; height: 500px;\"></div>\n");
        writer.write("</body>\n");
        writer.write("</html>");

        writer.close();
    }
}