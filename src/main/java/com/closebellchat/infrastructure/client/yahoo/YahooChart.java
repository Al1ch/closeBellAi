package com.closebellchat.infrastructure.client.yahoo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YahooChart(
        List<YahooResult> result,
        Object error
) {}
