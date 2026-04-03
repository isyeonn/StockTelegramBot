package com.isyeon.stocktelegrambot.domain.gold;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class GoldService implements GoldServiceInterface {
    private final GoldClient goldClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String getGoldReport() {
        try {
            String intlData = goldClient.fetchInternationalPrice();
            String intlPrice = parseInternationalPrice(intlData);

            return formatReport(intlPrice);
        } catch (Exception e) {
            log.error("금 시세 조회 실패", e);
            return "금 시세 조회에 실패했습니다.";
        }
    }

    private String parseInternationalPrice(String json) {
        try {
            JsonNode root = objectMapper.readTree(json);
            JsonNode rateNode = root.path("Realtime Currency Exchange Rate");
            String rate = rateNode.path("5. Exchange Rate").asText();
            return rate.isEmpty() ? "N/A" : rate;
        } catch (Exception e) {
            log.error("국제 금 시세 파싱 실패", e);
            return "N/A";
        }
    }

    private String formatReport(String intlPrice) {
        return String.format("""
            💰 금 시세 리포트
            ━━━━━━━━━━━━━━━
            🌍 국제 금 시세: $%s/oz
            """, intlPrice);
    }
}
