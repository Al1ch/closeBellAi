package com.closebellchat.infrastructure.client.yahoo;

import com.closebellchat.application.dto.response.StockCandleDto;
import com.closebellchat.application.dto.response.YahooStockResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class YahooFinanceMapper {

    public YahooStockResponse toResponse(YahooResponseDto dto) {
        YahooResult result = dto.chart().result().getFirst();
        YahooMeta meta = result.meta();

        return new YahooStockResponse(
                meta.symbol(),
                meta.longName(),
                meta.currency(),
                meta.regularMarketPrice(),
                meta.chartPreviousClose(),
                meta.fiftyTwoWeekHigh(),
                meta.fiftyTwoWeekLow(),
                meta.dataGranularity(),
                meta.range(),
                toCandles(result)
        );
    }

    private List<StockCandleDto> toCandles(YahooResult result) {
        List<Long> timestamps = result.timestamp();
        YahooQuote quote = result.indicators().quote().getFirst();
        List<Double> adjCloseList = result.indicators().adjclose() != null
                ? result.indicators().adjclose().getFirst().adjclose()
                : null;

        List<StockCandleDto> candles = new ArrayList<>();
        for (int i = 0; i < timestamps.size(); i++) {
            candles.add(new StockCandleDto(
                    timestamps.get(i),
                    getOrNull(quote.open(), i),
                    getOrNull(quote.high(), i),
                    getOrNull(quote.low(), i),
                    getOrNull(quote.close(), i),
                    adjCloseList != null ? getOrNull(adjCloseList, i) : null,
                    getOrNull(quote.volume(), i)
            ));
        }
        return candles;
    }

    private <T> T getOrNull(List<T> list, int index) {
        if (list == null || index >= list.size()) return null;
        return list.get(index);
    }
}
