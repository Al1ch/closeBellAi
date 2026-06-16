package com.closebellchat.application.dto.response;

public record StockCandleDto(
        Long timestamp,
        Double open,
        Double high,
        Double low,
        Double close,
        Double adjClose,
        Long volume
) {}
