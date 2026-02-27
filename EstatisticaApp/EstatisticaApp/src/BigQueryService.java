package service;

import com.google.cloud.bigquery.*;
import java.util.ArrayList;
import java.util.List;

public class BigQueryService {

    public static List<Double> buscarAlturas() throws Exception {

        BigQuery bigquery = BigQueryOptions.getDefaultInstance().getService();

        String query =
            "SELECT height " +
            "FROM `basedosdados.world_olympedia_olympics.athlete_bio` " +
            "WHERE height IS NOT NULL " +
            "LIMIT 10000";

        QueryJobConfiguration queryConfig =
                QueryJobConfiguration.newBuilder(query)
                        .setUseLegacySql(false)
                        .build();

        TableResult result = bigquery.query(queryConfig);

        List<Double> alturas = new ArrayList<>();

        for (FieldValueList row : result.iterateAll()) {
            alturas.add(row.get("height").getDoubleValue());
        }

        return alturas;
    }
}