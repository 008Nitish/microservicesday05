package com.example.demo.consumer;

import java.util.List;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ICICIRestConsumer {

    private final DiscoveryClient discoveryClient;

    public ICICIRestConsumer(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    public String getPayment() {

        List<ServiceInstance> instances =
                discoveryClient.getInstances("PAYMENT-SERVICE");

        if (instances == null || instances.isEmpty()) {
            return "Payment Service Not Available";
        }

        ServiceInstance instance = instances.get(0);

        String url = instance.getUri() + "/payment/data";

        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForObject(url, String.class);
    }
}