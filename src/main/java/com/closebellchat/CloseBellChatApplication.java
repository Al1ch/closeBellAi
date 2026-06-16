package com.closebellchat;

import com.closebellchat.domain.entity.WatchList;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication

public class CloseBellChatApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloseBellChatApplication.class, args);
    }
}
