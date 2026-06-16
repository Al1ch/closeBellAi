package com.closebellchat.infrastructure.client.yahoo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YahooCurrentTradingPeriod(
        YahooTradingPeriodDetail pre,
        YahooTradingPeriodDetail regular,
        YahooTradingPeriodDetail post
) {}
