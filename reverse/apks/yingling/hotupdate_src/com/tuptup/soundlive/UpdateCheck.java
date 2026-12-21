package com.tuptup.soundlive;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * 新 app 热更新检查（复用快直播服务 kuaizhibo-update.pages.dev）。
 * 纯 Android 原生 API，零第三方依赖，异常一律吞掉不影响主功能。
 */
public final class UpdateCheck {
    private static final String TAG = "SoundLiveUpdate";
    private static final String API = "https://kuai-zhibo.pages.dev/api/update-soundlive";
    private static final String FALLBACK_URL = "https://kuai-zhibo.pages.dev/api/update-soundlive/download";

    /** 从 MainActivity.onCreate 调用；异步检查，有更新弹浏览器打开下载页。 */
    public static void check(final Context context) {
        try {
            new AsyncTask<Void, Void, String>() {
                @Override
                protected String doInBackground(Void... unused) {
                    HttpURLConnection conn = null;
                    try {
                        conn = (HttpURLConnection) new URL(API).openConnection();
                        conn.setConnectTimeout(8000);
                        conn.setReadTimeout(8000);
                        conn.setRequestMethod("GET");
                        int code = conn.getResponseCode();
                        if (code != 200) return null;
                        BufferedReader reader = new BufferedReader(
                                new InputStreamReader(conn.getInputStream(), "UTF-8"));
                        StringBuilder sb = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) sb.append(line);
                        reader.close();
                        JSONObject json = new JSONObject(sb.toString());
                        if (!json.optBoolean("ok", false)) return null;
                        // 只认属于本 App 的更新包，避免误弹快直播的更新
                        String artifact = json.optString("artifact", "");
                        if (!artifact.toLowerCase().contains("soundlive")) return null;
                        int latest = json.optInt("version_code", 0);
                        int cur = context.getPackageManager()
                                .getPackageInfo(context.getPackageName(), 0).versionCode;
                        if (latest > cur) return artifact;
                        return null;
                    } catch (Exception e) {
                        Log.w(TAG, "check failed: " + e.getMessage());
                        return null;
                    } finally {
                        if (conn != null) conn.disconnect();
                    }
                }

                @Override
                protected void onPostExecute(String artifact) {
                    if (artifact == null) return;
                    try {
                        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(FALLBACK_URL));
                        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(i);
                    } catch (Exception e) {
                        Log.w(TAG, "open update page failed: " + e.getMessage());
                    }
                }
            }.execute();
        } catch (Throwable t) {
            Log.w(TAG, "check skipped: " + t.getMessage());
        }
    }
}
