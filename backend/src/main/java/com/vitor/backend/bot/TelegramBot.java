package com.vitor.backend.bot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;

import com.vitor.backend.entity.Role;
import com.vitor.backend.entity.User;
import com.vitor.backend.repository.UserRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TelegramBot {

    private final UserRepository repository;

    @Value("${telegram.bot.token}")
    private String token;

    @PostConstruct
    public void init() {

        try {

            TelegramBotsLongPollingApplication botsApplication =
                    new TelegramBotsLongPollingApplication();

            botsApplication.registerBot(
                    token,
                    getUpdatesConsumer()
            );

            System.out.println("BOT INICIADO");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public LongPollingUpdateConsumer getUpdatesConsumer() {

        return updates -> {

            OkHttpTelegramClient client =
                    new OkHttpTelegramClient(token);

            updates.forEach(update -> {

                try {

                    if (!update.hasMessage()) {
                        return;
                    }

                    String text =
                            update.getMessage().getText();

                    Long chatId =
                            update.getMessage().getChatId();

                    Long telegramId =
                            update.getMessage().getFrom().getId();

                    System.out.println("TELEGRAM ID: " + telegramId);

                    User user = repository
                            .findByTelegramId(telegramId)
                            .orElse(null);

                    if (text.equals("/start")) {

                        send(client, chatId,
                                "Bot iniciado");

                        return;
                    }

                    if (user == null) {

                        send(client, chatId,
                                "Usuário não autorizado");

                        return;
                    }

                    // USER

                    if (text.equals("/user")) {

                        send(client, chatId,
                                "Área USER");

                        return;
                    }

                    // MODERATOR

                    if (text.equals("/moderator")) {

                        if (user.getRole() == Role.USER) {

                            send(client, chatId,
                                    "Acesso negado");

                            return;
                        }

                        send(client, chatId,
                                "Área MODERATOR");

                        return;
                    }

                    // ADMIN

                    if (text.equals("/admin")) {

                        if (user.getRole() != Role.ADMIN) {

                            send(client, chatId,
                                    "Acesso negado");

                            return;
                        }

                        send(client, chatId,
                                "Área ADMIN");
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        };
    }

    private void send(
            OkHttpTelegramClient client,
            Long chatId,
            String text
    ) {

        try {

            client.execute(
                    org.telegram.telegrambots.meta.api.methods.send.SendMessage
                            .builder()
                            .chatId(chatId)
                            .text(text)
                            .build()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}