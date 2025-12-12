package com.landsoft.prueba.gcp;
import com.google.cloud.bigquery.BigQuery;
import com.google.cloud.bigquery.BigQueryOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// esta clase configura el cliente de bigquery para que spring lo pueda inyectar
// bigquery no usa jdbc, usa su propio cliente oficial
@Configuration
public class BigQueryConfig {

     @Bean
    public BigQuery bigQuery() {
        return BigQueryOptions.getDefaultInstance().getService();
    }
}
