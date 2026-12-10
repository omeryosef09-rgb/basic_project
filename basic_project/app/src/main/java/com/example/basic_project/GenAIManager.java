package com.example.basic_project;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GenAIManager {

    private final String apiKey;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public interface AiCallback {
        void onSuccess(String reply);
        void onError(String errorMessage);
    }

    public GenAIManager(String apiKey) {
        this.apiKey = apiKey;
    }

    // שולחת שאלה לעיבוד ברקע כדי לא לתקוע את המסך של המשתמשת
    public void getAiResponse(String prompt, AiCallback callback) {
        if (prompt == null || prompt.trim().isEmpty()) {
            callback.onError("נא להקליד שאלה קודם.");
            return;
        }

        executor.execute(() -> {
            try {
                // כאן תחברי את קריאת הרשת (HTTP / SDK) למודל השפה עם ה-apiKey וה-prompt
                String sampleResponse = "קיבלתי את השאלה: \"" + prompt + "\". מומלץ לעדכן את בעלת העסק על כל רגישות לפני הטיפול.";
                callback.onSuccess(sampleResponse);
            } catch (Exception e) {
                callback.onError("לא הצלחתי להתחבר ליועצת כרגע. נסי שוב.");
            }
        });
    }
}