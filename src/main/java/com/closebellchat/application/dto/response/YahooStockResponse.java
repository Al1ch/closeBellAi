package com.closebellchat.application.dto.response;

import java.util.List;

public record YahooStockResponse(
        String symbol,
        String longName,
        String currency,
        double regularMarketPrice,
        double previousClose,
        double fiftyTwoWeekHigh,
        double fiftyTwoWeekLow,
        String dataGranularity,
        String range,
        List<StockCandleDto> candles
) {}
