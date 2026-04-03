package com.isyeon.stocktelegrambot.domain.gold;

/**
 * 금 시세 조회 서비스 인터페이스
 */
public interface GoldServiceInterface {

    /**
     * 금 시세 리포트를 조회한다.
     * <p>
     * Alpha Vantage API를 통해 국제 금 시세(XAU/USD)를 조회하고
     * 포맷팅된 리포트 문자열을 반환한다.
     *
     * @return 금 시세 리포트 문자열. 조회 실패 시 에러 메시지 반환
     */
    String getGoldReport();
}