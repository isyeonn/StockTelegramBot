package com.isyeon.stocktelegrambot.domain.gold;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GoldServiceTest {

    @Mock
    private GoldClient goldClient;

    @InjectMocks
    private GoldService goldService;

    @Test
    @DisplayName("금 시세 조회 성공 시 리포트 반환")
    void getGoldReport_success() {
        // given
        String mockResponse = """
            {
                "Realtime Currency Exchange Rate": {
                    "1. From_Currency Code": "XAU",
                    "2. From_Currency Name": "Gold",
                    "3. To_Currency Code": "USD",
                    "4. To_Currency Name": "United States Dollar",
                    "5. Exchange Rate": "2345.67000000"
                }
            }
            """;
        when(goldClient.fetchInternationalPrice()).thenReturn(mockResponse);

        // when
        String result = goldService.getGoldReport();

        // then
        assertThat(result).contains("금 시세 리포트");
        assertThat(result).contains("2345.67000000");
    }

    @Test
    @DisplayName("금 시세 조회 실패 시 에러 메시지 반환")
    void getGoldReport_failure() {
        // given
        when(goldClient.fetchInternationalPrice()).thenThrow(new RuntimeException("API 호출 실패"));

        // when
        String result = goldService.getGoldReport();

        // then
        assertThat(result).isEqualTo("금 시세 조회에 실패했습니다.");
    }
}
