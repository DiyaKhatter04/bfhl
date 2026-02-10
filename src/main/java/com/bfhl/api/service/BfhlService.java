package com.bfhl.api.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
public class BfhlService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient webClient = WebClient.create();

    // Existing math logic (keep yours)
    public List<Integer> fibonacci(int n) {
        List<Integer> list = new ArrayList<>();
        int a = 0, b = 1;
        for(int i=0;i<n;i++){
            list.add(a);
            int c = a + b;
            a = b;
            b = c;
        }
        return list;
    }

    public List<Integer> prime(List<Integer> arr){
        List<Integer> res = new ArrayList<>();
        for(int x : arr){
            if(isPrime(x)) res.add(x);
        }
        return res;
    }

    private boolean isPrime(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }

    public int lcm(List<Integer> arr){
        int res = arr.get(0);
        for(int i=1;i<arr.size();i++){
            res = res*arr.get(i)/gcd(res,arr.get(i));
        }
        return res;
    }

    public int hcf(List<Integer> arr){
        int res = arr.get(0);
        for(int i=1;i<arr.size();i++){
            res = gcd(res,arr.get(i));
        }
        return res;
    }

    private int gcd(int a,int b){
        return b==0?a:gcd(b,a%b);
    }

    // ⭐ AI METHOD
    public String askAI(String question){
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key=" + apiKey;

        String body = """
        {
          "contents": [
            {
              "parts": [
                { "text": "%s" }
              ]
            }
          ]
        }
        """.formatted(question);

        return webClient.post()
                .uri(url)
                .header("Content-Type","application/json")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}