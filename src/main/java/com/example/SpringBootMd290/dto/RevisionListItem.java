package com.example.SpringBootMd290.dto;

public record RevisionListItem(
        String revDate, // 'YYYY-MM-DD'
        int rev,
        String yyyymm   // 'YYYYMM'
) {}
