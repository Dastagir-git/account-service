package com.example.apiGateWay.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.URI;

@Component
public class JwtFilter implements GlobalFilter {

    @Autowired
    RestTemplate restTemplate;


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
       if(exchange.getRequest().getPath().pathWithinApplication().value().equals("/auth/generateToken")){
           return chain.filter(exchange);
       }



        HttpHeaders httpHeaders = exchange.getRequest().getHeaders();
        String token= httpHeaders.get("token").get(0);

        boolean isValidToken=restTemplate.getForObject("http://localhost:8080/auth/validateToken/"+token,Boolean.class);
        if(isValidToken){
            return chain.filter(exchange);
        }
        else {
            throw new RuntimeException();
        }
    }
}