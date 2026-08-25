package com.example.tiktokanalyzer;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.widget.Toast;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HTMLReportGenerator {

    public static void generateReport(Context context, AnalysisResult result) {
        try {
            String htmlContent = buildHTMLReport(result);
            File reportFile = saveReport(context, htmlContent);

            // Открываем отчет в браузере
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(Uri.fromFile(reportFile), "text/html");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);

        } catch (Exception e) {
            Toast.makeText(context, "Ошибка создания отчета: " + e.getMessage(),
                Toast.LENGTH_LONG).show();
        }
    }

    private static String buildHTMLReport(AnalysisResult result) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"ru\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>TikTok Analysis Report</title>\n");
        html.append("    <style>\n");
        html.append("        body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }\n");
        html.append("        .container { max-width: 800px; margin: 0 auto; background: white; ");
        html.append("                    padding: 20px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }\n");
        html.append("        h1 { color: #333; text-align: center; }\n");
        html.append("        h2 { color: #555; margin-top: 30px; }\n");
        html.append("        .user-info { display: flex; justify-content: space-around; margin: 20px 0; }\n");
        html.append("        .user-card { background: #f8f9fa; padding: 15px; border-radius: 8px; ");
        html.append("                   flex: 1; margin: 0 10px; text-align: center; }\n");
        html.append("        .username { font-weight: bold; color: #0066cc; font-size: 18px; }\n");
        html.append("        .common-list { background: #f8f9fa; padding: 15px; border-radius: 8px; margin: 10px 0; }\n");
        html.append("        .common-list ul { list-style: none; padding: 0; }\n");
        html.append("        .common-list li { padding: 8px; margin: 5px 0; background: white; ");
        html.append("                         border-radius: 5px; border-left: 3px solid #0066cc; }\n");
        html.append("        .empty-message { color: #999; font-style: italic; text-align: center; }\n");
        html.append("        .timestamp { text-align: center; color: #999; font-size: 12px; margin-top: 30px; }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class=\"container\">\n");
        html.append("        <h1>Отчет об анализе профилей TikTok</h1>\n");
        html.append("        \n");
        html.append("        <div class=\"user-info\">\n");
        html.append("            <div class=\"user-card\">\n");
        html.append("                <div class=\"username\">@").append(result.getUsername1()).append("</div>\n");
        html.append("                <div>Подписчики: ").append(result.getUser1Data().getFollowers().size()).append("</div>\n");
        html.append("                <div>Подписки: ").append(result.getUser1Data().getFollowing().size()).append("</div>\n");
        html.append("            </div>\n");
        html.append("            <div class=\"user-card\">\n");
        html.append("                <div class=\"username\">@").append(result.getUsername2()).append("</div>\n");
        html.append("                <div>Подписчики: ").append(result.getUser2Data().getFollowers().size()).append("</div>\n");
        html.append("                <div>Подписки: ").append(result.getUser2Data().getFollowing().size()).append("</div>\n");
        html.append("            </div>\n");
        html.append("        </div>\n");
        html.append("        \n");
        html.append("        <h2>Общие подписчики (").append(result.getCommonFollowers().size()).append(")</h2>\n");
        html.append("        <div class=\"common-list\">\n");

        if (result.getCommonFollowers().isEmpty()) {
            html.append("            <p class=\"empty-message\">Общие подписчики не найдены</p>\n");
        } else {
            html.append("            <ul>\n");
            for (String follower : result.getCommonFollowers()) {
                html.append("                <li>@").append(follower).append("</li>\n");
            }
            html.append("            </ul>\n");
        }

        html.append("        </div>\n");
        html.append("        \n");
        html.append("        <h2>Общие подписки (").append(result.getCommonFollowing().size()).append(")</h2>\n");
        html.append("        <div class=\"common-list\">\n");

        if (result.getCommonFollowing().isEmpty()) {
            html.append("            <p class=\"empty-message\">Общие подписки не найдены</p>\n");
        } else {
            html.append("            <ul>\n");
            for (String following : result.getCommonFollowing()) {
                html.append("                <li>@").append(following).append("</li>\n");
            }
            html.append("            </ul>\n");
        }

        html.append("        </div>\n");
        html.append("        \n");
        html.append("        <div class=\"timestamp\">");
        html.append("Отчет создан: ").append(getCurrentTimestamp()).append("</div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");

        return html.toString();
    }

    private static File saveReport(Context context, String htmlContent) throws IOException {
        File directory = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
        if (directory == null) {
            directory = context.getFilesDir();
        }

        String fileName = "tiktok_report_" + System.currentTimeMillis() + ".html";
        File reportFile = new File(directory, fileName);

        FileWriter writer = new FileWriter(reportFile);
        writer.write(htmlContent);
        writer.close();

        return reportFile;
    }

    private static String getCurrentTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }
}
