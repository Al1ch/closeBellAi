package com.closebellchat.infrastructure.client.yahoo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YahooMeta(
        String currency,
        String symbol,
        String exchangeName,
        String fullExchangeName,
        String instrumentType,
        long firstTradeDate,
        long regularMarketTime,
        boolean hasPrePostMarketData,
        int gmtoffset,
        String timezone,
        String exchangeTimezoneName,
        double regularMarketPrice,
        double fiftyTwoWeekHigh,
        double fiftyTwoWeekLow,
        double regularMarketDayHigh,
        double regularMarketDayLow,
        long regularMarketVolume,
        String longName,
        String shortName,
        double chartPreviousClose,
        int priceHint,
        YahooCurrentTradingPeriod currentTradingPeriod,
        String dataGranularity,
        String range,
        List<String> validRanges
) {}
