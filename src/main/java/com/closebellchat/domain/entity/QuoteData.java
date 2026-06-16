package com.closebellchat.domain.entity;

import java.util.List;

public record QuoteData(
        String ticker,
        double closePrice,
        double variationPercent,
        List<Bar> history
) {
}
