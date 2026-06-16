package com.closebellchat.infrastructure.client.yahoo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YahooFinanceResponse(
        Chart chart
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Chart(
            List<Result> result,
            Object error
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Result(
            Meta meta,
            List<Long> timestamp,
            Indicators indicators
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Meta(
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
            CurrentTradingPeriod currentTradingPeriod,
            String dataGranularity,
            String range,
            List<String> validRanges
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record CurrentTradingPeriod(
            TradingPeriodDetail pre,
            TradingPeriodDetail regular,
            TradingPeriodDetail post
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record TradingPeriodDetail(
            String timezone,
            long start,
            long end,
            int gmtoffset
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Indicators(
            List<Quote> quote,
            List<AdjClose> adjclose
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Quote(
            List<Double> open,
            List<Double> high,
            List<Double> low,
            List<Double> close,
            List<Long> volume
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record AdjClose(
            List<Double> adjclose
    ) {}
}
