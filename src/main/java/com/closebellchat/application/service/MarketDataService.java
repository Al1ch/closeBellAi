package com.closebellchat.application.service;

import com.closebellchat.domain.entity.QuoteData;
import com.closebellchat.domain.entity.WatchList;
import com.closebellchat.infrastructure.client.yahoo.YahooFinanceMapper;
import com.closebellchat.infrastructure.client.yahoo.YahooFinanceResponse;
import com.closebellchat.infrastructure.client.yahoo.YahooResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class MarketDataService {
    private final WebClient yahooFinanceClient;
    private final WatchList tickers;
    private final YahooFinanceMapper yahooFinanceMapper;

    private YahooResponseDto fetchRawQuote(String symbol){
        return yahooFinanceClient
                .get()                          // méthode HTTP GET
                .uri(uriBuilder -> uriBuilder
                        .path("/v8/finance/chart/{symbol}")
                        .queryParam("interval", "1d")
                        .queryParam("range", "3mo")
                        .build(symbol)
                )
                .retrieve()
                .onStatus(status -> status.isError(),
                        response-> Mono.error(new RuntimeException("Yahoo Api error : " + response.statusCode())))
                .bodyToMono(YahooResponseDto.class)
                .block();
    }

    private QuoteData formattedQuote(QuoteData quote){

        return quote;
    }

    public YahooFinanceResponse fetchQuoteData(){
       return tickers.getWatchList()
                .stream()
                .map(this::fetchRawQuote)
                .map(yahooFinanceMapper::toDomain)
               .toList();

    }
}
