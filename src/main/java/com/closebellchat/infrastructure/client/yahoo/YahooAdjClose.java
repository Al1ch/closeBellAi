package com.closebellchat.infrastructure.client.yahoo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YahooAdjClose(
        List<Double> adjclose
) {}
