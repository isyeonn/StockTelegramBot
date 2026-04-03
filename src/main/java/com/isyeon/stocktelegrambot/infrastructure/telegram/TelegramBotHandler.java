package com.isyeon.stocktelegrambot.infrastructure.telegram;

import com.isyeon.stocktelegrambot.domain.gold.GoldService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
@Slf4j
@RequiredArgsConstructor
public class TelegramBotHandler extends TelegramLongPollingBot {
    private final TelegramProperties telegramProperties;
    private final GoldService goldService;

    @Override
    public void onUpdateReceived(Update update) {
        if (!isValidUpdate(update)) return;

        long chatId = update.getMessage().getChatId();

        // [보안점검 1순위] 인가된 사용자(나)인지 확인
        Long allowedId = telegramProperties.getAuth().getAllowedId();
        if (allowedId != null && !allowedId.equals(chatId)) {
            log.warn("Unauthorized access attempt from ChatID: {}", chatId);
            return;
        }

        String message = update.getMessage().getText();
        if ("/금".equals(message)) {
            executeSendMessage(chatId, goldService.getGoldReport());
        }
    }

    @Override
    public String getBotToken() {
        return telegramProperties.getBot().getToken();
    }

    @Override
    public String getBotUsername() {
        return telegramProperties.getBot().getName();
    }

    private boolean isValidUpdate(Update update) {
        return update.hasMessage() && update.getMessage().hasText();
    }

    private void executeSendMessage(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(text);
        try {
            execute(message);
        } catch (TelegramApiException e) {
            log.error("메시지 전송 실패: chatId={}", chatId, e);
        }
    }
}
