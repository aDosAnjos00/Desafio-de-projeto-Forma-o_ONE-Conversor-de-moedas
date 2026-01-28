package br.com.conversor.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class ExchangeResponse {

    @SerializedName("conversion_rates")
    private Map<String, Double> conversionRates;

    public Map<String, Double> getConversionRates() {
        return conversionRates;
    }
}
