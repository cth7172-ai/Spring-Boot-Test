package com.example.SpringBootMd290.dto;

import java.math.BigDecimal;

public record DetailItem(
        String jakbun,
        String pumgyu,
        String spec,
        String endDate,    // 'YYYY-MM-DD'
        String sulno,
        BigDecimal suQty,
        String gong,
        String gongSeq,
        String mchn,
        String inputDate,  // 'YYYY-MM-DD'
        String compDate    // 'YYYY-MM-DD'
) {}
