// AiServiceImpl.java
package com.data.wordly_back.service.Impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

@Service
public class AiServiceImpl {

    private static final Logger logger = LoggerFactory.getLogger(AiServiceImpl.class);
    private final String DEBUG_KEY = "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";


  
    private String apiKey= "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";

    
    private String apiUrl="https://openrouter.ai/api/v1/chat/completions";

    private final OkHttpClient client = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

  public String explainOfWord(String word) {
    return sendPrompt(
            "Ты толковый словарь русского языка. Дай краткое, ёмкое объяснение значения слова простыми словами. Без форматирования, списков, кавычек и служебных символов. Только суть.",
            "Объясни значение слова: " + word
    );
}

public String hintOfWord(String word) {
    return sendPrompt(
            "Ты ассоциативный словарь. Дай одно слово , которое поможет угадать слово. Только сами слова, без пояснений и пунктуации.",
            "Подсказка для слова: " + word
    );
}

public String explainOfPhrase(String phrase) {
    return sendPrompt(
            "Ты фразеологический словарь. Объясни значение фразеологизма или устойчивого выражения простым языком. Без форматирования, спецсимволов, кавычек и списков. Только суть значения.",
            "Объясни значение фразы: " + phrase
    );
}

public String hintOfPhrase(String phrase) {
    return sendPrompt(
            "Ты классификатор фразеологизмов. Дай одно-два слова, описывающих тематику или сферу применения фразы. Только сами слова, без пояснений и пунктуации.",
            "Тематика фразы: " + phrase
    );
}

    /* ------------------ ОБЩИЙ МЕТОД ------------------ */

    private String sendPrompt(String systemPrompt, String userPrompt) {
        // Логируем параметры в безопасном виде (не печатаем весь ключ)
        logger.info("OpenRouter API URL = {}", apiUrl);
        logger.info("API key length = {}", apiKey == null ? 0 : apiKey.length());
        if (apiKey != null && apiKey.length() > 8) {
            logger.info("API key prefix = {}", apiKey.substring(0, Math.min(apiKey.length(), 10)));
        }

        if (apiKey == null || apiKey.length() < 10) {
            logger.error("API key отсутствует или слишком короткий");
            return "Ошибка: API key отсутствует или некорректен";
        }
        if (apiUrl == null || apiUrl.isBlank()) {
            logger.error("API URL не задан");
            return "Ошибка: API URL не задан";
        }

        try {
            ObjectNode root = mapper.createObjectNode();
            // Модель можно менять на доступную в твоём аккаунте
            root.put("model", "qwen/qwen-turbo");
            root.put("temperature", 0.5);

            ArrayNode messages = root.putArray("messages");

            ObjectNode system = messages.addObject();
            system.put("role", "system");
            system.put("content", systemPrompt);

            ObjectNode user = messages.addObject();
            user.put("role", "user");
            user.put("content", userPrompt);

            String jsonBody = mapper.writeValueAsString(root);

            RequestBody body = RequestBody.create(jsonBody, MediaType.parse("application/json"));

            Request request = new Request.Builder()
                    .url(apiUrl)
                    .post(body)
                    .addHeader("Authorization", "Bearer " + DEBUG_KEY)
                    .addHeader("Content-Type", "application/json")
                    // Укажи корректный Referer для своего аккаунта/ключа, если требуется
                    .addHeader("HTTP-Referer", "https://t7lvb7zl-8070.euw.devtunnels.ms/")
                    .addHeader("X-Title", "Wordly Backend")
                    .build();

            try (Response response = client.newCall(request).execute()) {
                String respBody = response.body() != null ? response.body().string() : "";

                if (!response.isSuccessful()) {
                    logger.error("OpenRouter error. code={}, body={}", response.code(), respBody);
                    return "Ошибка AI: " + response.code() + " — " + (respBody.isBlank() ? response.message() : respBody);
                }

                // Читаем JSON и пытаемся получить текст в разных вариантах ответа
                JsonNode json = mapper.readTree(respBody);

                // 1) стандартный путь: choices[0].message.content
                JsonNode contentNode = json.path("choices").path(0).path("message").path("content");

                // 2) fallback: choices[0].text
                if (contentNode.isMissingNode() || contentNode.asText("").isBlank()) {
                    contentNode = json.path("choices").path(0).path("text");
                }

                String result = contentNode.asText("");
                if (result.isBlank()) {
                    // если JSON не в ожидаемом формате — вернём полностью тело (на случай отладки)
                    logger.warn("Не удалось найти поле content/text в ответе; возвращаю полный ответ для отладки.");
                    result = respBody;
                }

                return result.trim();
            }

        } catch (Exception e) {
            logger.error("Ошибка при вызове OpenRouter: ", e);
            return "Ошибка обработки запроса: " + e.getMessage();
        }
    }
}
