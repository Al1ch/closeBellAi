package com.closebellchat.infrastructure.client.yahoo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YahooResponseDto(
        YahooChart chart
) {}
