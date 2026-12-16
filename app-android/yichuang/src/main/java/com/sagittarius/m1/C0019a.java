package com.sagittarius.m1;

import android.os.Build;
import androidx.camera.camera2.internal.Camera2CameraImpl;
import java.io.DataOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.sagittarius.m1.a, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class C0019a implements Thread.UncaughtExceptionHandler {
    private static Thread.UncaughtExceptionHandler a;
    private static final String[] b = null;

    static {
        d();
    }

    public static int a(String str, JSONObject jSONObject) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestProperty(b[6], b[7]);
            httpURLConnection.setRequestProperty(b[8], b[9]);
            httpURLConnection.setRequestMethod(b[10]);
            httpURLConnection.setConnectTimeout(Camera2CameraImpl.StateCallback.CameraReopenMonitor.REOPEN_LIMIT_MS);
            httpURLConnection.setReadTimeout(Camera2CameraImpl.StateCallback.CameraReopenMonitor.REOPEN_LIMIT_MS);
            httpURLConnection.connect();
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.writeBytes(jSONObject.toString());
            dataOutputStream.flush();
            dataOutputStream.close();
            httpURLConnection.getResponseCode();
            r1 = 200 == httpURLConnection.getResponseCode() ? 0 : 1;
            httpURLConnection.disconnect();
        } catch (Exception e) {
        }
        return r1;
    }

    public static String a() {
        return UUID.randomUUID().toString();
    }

    private static String a(String str, String str2) {
        byte[] a2 = com.sagittarius.v6.a.a.a(str);
        StringBuilder sb = new StringBuilder();
        char[] charArray = str2.toCharArray();
        int i = 0;
        for (byte b2 : a2) {
            sb.append((char) (b2 ^ charArray[i % charArray.length]));
            i++;
        }
        return sb.toString();
    }

    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            jSONObject.put(b[0], Build.VERSION.RELEASE);
            jSONObject.put(b[1], Build.VERSION.SDK_INT);
            jSONObject.put(b[2], Build.MANUFACTURER);
            jSONObject.put(b[3], Build.MODEL);
            jSONObject.put(b[4], Build.DEVICE);
            jSONObject.put(b[5], Build.BRAND);
            return jSONObject;
        } catch (Exception e) {
            return null;
        }
    }

    public static JSONObject a(JSONObject jSONObject, String str, int i) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (Exception e) {
                return null;
            }
        } else {
            jSONObject2 = jSONObject;
        }
        jSONObject2.put(str, i);
        return jSONObject2;
    }

    public static JSONObject a(JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (Exception e) {
                return null;
            }
        } else {
            jSONObject2 = jSONObject;
        }
        jSONObject2.put(str, str2);
        return jSONObject2;
    }

    public static String b(JSONObject jSONObject) {
        try {
            return jSONObject.toString();
        } catch (Exception e) {
            return null;
        }
    }

    public static void b() {
        a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new C0019a());
    }

    public static void c() {
        try {
            new Thread(new b()).start();
        } catch (Exception e) {
        }
    }

    private static void d() {
        String[] strArr = new String[12];
        b = strArr;
        strArr[0] = a("HxYkMhgeFg==", "MShwY");
        b[1] = a("GwcoLSQGFw==", "HCcrm");
        b[2] = a("Lyg5HicjKiMeMyc7", "biwKa");
        b[3] = a("Dic9Big=", "ChyCd");
        b[4] = a("PBA1DQg9", "xUcDK");
        b[5] = a("EiEmFBA=", "PsgZT");
        b[6] = a("KjwJDhIHJ0ouDhk2", "iSgzw");
        b[7] = a("OD8gJRA6LiQgFjdgOjoWNw==", "YOPIy");
        b[8] = a("BDosCBMx", "EYOmc");
        b[9] = a("EDc8IzMSJjgmNR9oJjw1Hw==", "qGLOZ");
        b[10] = a("HT8YJg==", "MpKrJ");
        b[11] = a("LnQTIBAAKg==", "lYFTy");
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        A.b(stringWriter.toString());
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            System.exit(-1);
        }
    }
}
