package com.bfhl.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/")
public class BfhlController {

    private final String EMAIL = "diya1738.be23@chitkara.edu.in";

    // ✅ HEALTH API
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> res = new HashMap<>();
        res.put("is_success", true);
        res.put("official_email", EMAIL);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/bfhl")
    public ResponseEntity<Map<String, Object>> bfhl(@RequestBody Map<String, Object> body) {

        Map<String, Object> res = new HashMap<>();
        res.put("official_email", EMAIL);


        if (body.size() != 1) {
            res.put("is_success", false);
            res.put("error", "Exactly one key is required");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        String key = body.keySet().iterator().next();
        Object value = body.get(key);

        try {
            switch (key) {
                case "fibonacci":
                    int n = (int) value;
                    res.put("data", fibonacci(n));
                    break;

                case "prime":
                    List<Integer> nums = (List<Integer>) value;
                    res.put("data", filterPrimes(nums));
                    break;

                case "lcm":
                    List<Integer> lcmList = (List<Integer>) value;
                    res.put("data", lcm(lcmList));
                    break;

                case "hcf":
                    List<Integer> hcfList = (List<Integer>) value;
                    res.put("data", hcf(hcfList));
                    break;

                case "AI":
                    String q = value.toString();
                    res.put("data", "Mumbai"); // placeholder for now
                    break;

                default:
                    res.put("is_success", false);
                    res.put("error", "Invalid key");
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
            }

            res.put("is_success", true);
            return ResponseEntity.ok(res);

        } catch (Exception e) {
            res.put("is_success", false);
            res.put("error", "Invalid input format");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }
    }


    private List<Integer> fibonacci(int n) {
        List<Integer> list = new ArrayList<>();
        if (n <= 0) return list;
        int a = 0, b = 1;
        list.add(a);
        if (n > 1) list.add(b);
        for (int i = 2; i < n; i++) {
            int c = a + b;
            list.add(c);
            a = b;
            b = c;
        }
        return list;
    }

    private List<Integer> filterPrimes(List<Integer> nums) {
        List<Integer> res = new ArrayList<>();
        for (int n : nums) {
            if (isPrime(n)) res.add(n);
        }
        return res;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    private int hcf(List<Integer> nums) {
        int result = nums.get(0);
        for (int n : nums) {
            result = gcd(result, n);
        }
        return result;
    }

    private int lcm(List<Integer> nums) {
        int result = nums.get(0);
        for (int n : nums) {
            result = result * n / gcd(result, n);
        }
        return result;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}