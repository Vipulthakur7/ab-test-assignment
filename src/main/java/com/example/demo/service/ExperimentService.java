package com.example.demo.service;

import com.google.common.hash.Hashing;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;

@Service
public class ExperimentService {
    public String getVariant(String userId) {
        // Deterministic hashing ensures consistency across container restarts 
        int hash = Hashing.murmur3_32_fixed()
                          .hashString(userId, StandardCharsets.UTF_8)
                          .asInt();
        return (Math.abs(hash) % 2 == 0) ? "control" : "treatment";
    }
}