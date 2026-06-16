package com.closebellchat.domain.entity;

import java.time.LocalDate;

public record Bar(
        LocalDate date,
        double open,
        double high,
        double low,
        double close,
        long volume
) {
}
