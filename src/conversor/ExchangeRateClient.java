package com.alura.conversor;
* Cliente HTTP simples para consultar taxas de câmbio.
        * \n
* Por padrão utiliza "https://api.exchangerate.host/latest?base={BASE}" (sem chave).
        * Se você definir as variáveis de ambiente API_BASE_URL e API_KEY, o cliente monta a URL como:
        * {API_BASE_URL}/latest?base={BASE}&apikey={API_KEY}
        */
public class ExchangeRateClient {


    private static final String DEFAULT_BASE_URL = "https://api.exchangerate.host"; // sem chave
    private final String baseUrl;
    private final String apiKey; // opcional
    private final HttpClient http = HttpClient.newHttpClient();
    private final Gson gson = new Gson();


    private String cacheBase = null;
    private Map<String, Double> cacheRates = null;


    public ExchangeRateClient() {
        this.baseUrl = System.getenv().getOrDefault("API_BASE_URL", DEFAULT_BASE_URL);
        this.apiKey = System.getenv("API_KEY"); // pode ser null
    }


    public double obterTaxa(String de, String para) throws IOException, InterruptedException {
        if (!de.equals(cacheBase)) {
            atualizarCache(de);
        }
        Double taxa = cacheRates.get(para);
        if (taxa == null) {
            throw new RuntimeException("Moeda de destino não encontrada: " + para);
        }
        return taxa;
    }


    private void atualizarCache(String base) throws IOException, InterruptedException {
        String url = baseUrl + "/latest?base=" + base;
        if (apiKey != null && !apiKey.isBlank()) {
// Muitos provedores aceitam apikey como query param; ajuste se necessário para o seu provedor específico
            url += "&apikey=" + apiKey;
        }


        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();


        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() != 200) {
            throw new RuntimeException("Falha na requisição: HTTP " + resp.statusCode());
        }


        ExchangeRateResponse body = gson.fromJson(resp.body(), ExchangeRateResponse.class);
        if (body == null || body.rates == null) {
            throw new RuntimeException("Resposta inválida da API de câmbio.");
        }
        this.cacheBase = base;
        this.cacheRates = body.rates;
    }
}