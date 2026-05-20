package br.fugii.eti.ViaCep.cepService;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
public class CepHttpClientConfig {
    
    /** 
     *Coloca de forma automatica o servicos.viacep.base-url que esta no application
     * e coloca a variavel apiBaseUrl ---- https://viacep.com.br/ws/
     */
    
    @Value("${servicos.viacep.base-url}")
    private String cepApiBaseUrl;
    
    @Bean
    public RestClient cepRestCliente(){
        return RestClient.builder()
                .baseUrl(cepApiBaseUrl)
                .defaultHeader(HttpHeaders.ACCEPT,
                        MediaType.APPLICATION_JSON_VALUE)
                .build();
    }
}
