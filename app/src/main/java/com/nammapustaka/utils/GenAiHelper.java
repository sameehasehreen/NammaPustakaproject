package com.nammapustaka.utils;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import okhttp3.*;

/**
 * GenAI utility using Google Gemini API (free tier).
 * Get your free API key at: https://aistudio.google.com/app/apikey
 *
 * Used for:
 *  1. Kannada book summary generation
 *  2. Book metadata extraction (title, author, category)
 *  3. Similar book recommendations
 */
public class GenAiHelper {

    private static final String TAG = "GenAiHelper";

    // ⚠ Replace with your free Gemini API key from https://aistudio.google.com/app/apikey
    private static final String API_KEY = "YOUR_GEMINI_API_KEY_HERE";

    private static final String API_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=";

    private static final OkHttpClient client = new OkHttpClient();

    public interface GenAiCallback {
        void onSuccess(String result);
        void onError(String error);
    }

    // ─── 1. Kannada Summary ───────────────────────────────────────────────────
    public static void generateKannadaSummary(String title, String author, GenAiCallback callback) {
        String prompt = "You are a helpful assistant for a school library in Karnataka, India.\n" +
                "Generate a short, engaging summary (3-4 sentences) of the book titled \"" + title + "\"" +
                " by " + author + ".\n" +
                "Write the summary in Kannada (ಕನ್ನಡ) language. Keep it simple for school students.";
        callApi(prompt, callback);
    }

    // ─── 2. Metadata Extraction ───────────────────────────────────────────────
    public static void extractBookMetadata(String titleHint, GenAiCallback callback) {
        String prompt = "Extract or suggest book information for: \"" + titleHint + "\"\n" +
                "Respond ONLY with a valid JSON object with these exact keys: " +
                "title, author, category (one of: Story, Science, History, Poetry, General)\n" +
                "Example: {\"title\":\"Wings of Fire\",\"author\":\"APJ Abdul Kalam\",\"category\":\"General\"}\n" +
                "No extra text, no markdown, just the JSON.";
        callApi(prompt, callback);
    }

    // ─── 3. Book Recommendations ─────────────────────────────────────────────
    public static void getRecommendations(String finishedTitle, String availableTitles, GenAiCallback callback) {
        String prompt = "A student just finished reading \"" + finishedTitle + "\".\n" +
                "From this list of available books: " + availableTitles + "\n" +
                "Recommend 3 books the student might enjoy next.\n" +
                "Respond with just the book titles separated by commas, nothing else.";
        callApi(prompt, callback);
    }

    // ─── Core Gemini API call ─────────────────────────────────────────────────
    private static void callApi(String userMessage, GenAiCallback callback) {
        new Thread(() -> {
            try {
                // Build Gemini request body
                JSONObject part = new JSONObject();
                part.put("text", userMessage);

                JSONArray parts = new JSONArray();
                parts.put(part);

                JSONObject content = new JSONObject();
                content.put("parts", parts);

                JSONArray contents = new JSONArray();
                contents.put(content);

                JSONObject body = new JSONObject();
                body.put("contents", contents);

                RequestBody requestBody = RequestBody.create(
                        body.toString(),
                        MediaType.parse("application/json")
                );

                Request request = new Request.Builder()
                        .url(API_URL + API_KEY)
                        .addHeader("Content-Type", "application/json")
                        .post(requestBody)
                        .build();

                try (Response response = client.newCall(request).execute()) {
                    if (!response.isSuccessful()) {
                        String errorBody = response.body() != null ? response.body().string() : "Unknown error";
                        callback.onError("API error " + response.code() + ": " + errorBody);
                        return;
                    }

                    String responseBody = response.body().string();
                    JSONObject json = new JSONObject(responseBody);

                    // Parse Gemini response format
                    String text = json
                            .getJSONArray("candidates")
                            .getJSONObject(0)
                            .getJSONObject("content")
                            .getJSONArray("parts")
                            .getJSONObject(0)
                            .getString("text");

                    callback.onSuccess(text.trim());
                }

            } catch (Exception e) {
                Log.e(TAG, "Gemini API call failed", e);
                callback.onError("Request failed: " + e.getMessage());
            }
        }).start();
    }
}
