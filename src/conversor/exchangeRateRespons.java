package com.alura.conversor;


import java.util.Map;


/**
 * Mapeamento mínimo do JSON de taxas para o Gson.
 * Espera um objeto com campo "rates" contendo pares moeda->taxa.
 * Exemplos de respostas compatíveis:
 * {"base":"USD","rates":{"BRL":5.10, "EUR":0.92, ...}}
 */
public class ExchangeRateResponse {
    public String base; // opcional
    public Map<String, Double> rates;
    public String date; // opcional
}