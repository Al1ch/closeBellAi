package com.closebellchat.infrastructure.client.yahoo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YahooQuote(
        List<Double> open,
        List<Double> high,
        List<Double> low,
        List<Double> close,
        List<Long> volume
) {}
