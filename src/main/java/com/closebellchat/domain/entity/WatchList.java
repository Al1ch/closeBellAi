package com.closebellchat.domain.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "watchlist")
public class WatchList {
    private List<String> tickers;

    public List<String> getWatchList() {
        return tickers;
    }
}
