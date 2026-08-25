package com.example.tiktokanalyzer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TikTokAnalyzer {

    // Примечание: TikTok не предоставляет официального API для таких запросов
    // В реальном приложении нужно использовать веб-скрейпинг или сторонние API

    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";

    public AnalysisResult analyzeProfiles(String username1, String username2) {
        AnalysisResult result = new AnalysisResult();

        try {
            // Получаем данные первого пользователя
            UserData user1 = fetchUserData(username1);
            // Получаем данные второго пользователя
            UserData user2 = fetchUserData(username2);

            if (user1 == null || user2 == null) {
                result.setSuccess(false);
                result.setErrorMessage("Не удалось получить данные профилей");
                return result;
            }

            // Находим общих подписчиков
            Set<String> commonFollowers = new HashSet<>(user1.getFollowers());
            commonFollowers.retainAll(user2.getFollowers());

            // Находим общие подписки
            Set<String> commonFollowing = new HashSet<>(user1.getFollowing());
            commonFollowing.retainAll(user2.getFollowing());

            result.setSuccess(true);
            result.setUsername1(username1);
            result.setUsername2(username2);
            result.setCommonFollowers(new ArrayList<>(commonFollowers));
            result.setCommonFollowing(new ArrayList<>(commonFollowing));
            result.setUser1Data(user1);
            result.setUser2Data(user2);

        } catch (Exception e) {
            result.setSuccess(false);
            result.setErrorMessage(e.getMessage());
        }

        return result;
    }

    private UserData fetchUserData(String username) throws Exception {
        // Это демонстрационная реализация
        // В реальном приложении нужно реализовать парсинг TikTok

        UserData userData = new UserData();
        userData.setUsername(username);

        // Демо-данные (в реальном приложении замените на реальный парсинг)
        List<String> demoFollowers = new ArrayList<>();
        List<String> demoFollowing = new ArrayList<>();

        // Здесь должен быть реальный код для получения данных
        // Например, через веб-скрейпинг или API

        userData.setFollowers(demoFollowers);
        userData.setFollowing(demoFollowing);

        return userData;
    }

    private String makeHttpRequest(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("User-Agent", USER_AGENT);
        connection.setRequestProperty("Accept", "application/json");

        BufferedReader reader = new BufferedReader(
            new InputStreamReader(connection.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();
        connection.disconnect();

        return response.toString();
    }
}
