package com.automation.base.services;


import org.springframework.web.client.RestTemplate;

public class SingleClient {
    protected  static final RestTemplate REST_TEMPLATE = new RestTemplate();

    public SingleClient() {
    }

}
