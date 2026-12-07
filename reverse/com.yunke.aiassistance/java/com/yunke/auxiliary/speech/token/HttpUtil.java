package com.yunke.auxiliary.speech.token;
public class HttpUtil {
    public static final int STATUS_OK = 200;

    public HttpUtil()
    {
        return;
    }

    private static byte[] readAll(java.io.InputStream p4)
    {
        java.io.ByteArrayOutputStream v0_1 = new java.io.ByteArrayOutputStream();
        byte[] v1_1 = new byte[1024];
        int v2 = p4.read(v1_1);
        while (v2 > 0) {
            v0_1.write(v1_1, 0, v2);
            v2 = p4.read(v1_1);
        }
        return v0_1.toByteArray();
    }

    public static com.yunke.auxiliary.speech.token.HttpResponse send(com.yunke.auxiliary.speech.token.HttpRequest p6)
    {
        java.io.InputStream v2_0 = 0;
        try {
            int v1_3 = new StringBuilder("https://").append(p6.getDomain()).append("/?").append(p6.getQueryString()).toString();
            android.util.Log.i("SIGN", new StringBuilder("request url is :").append(v1_3).toString());
            java.io.IOException v0_4 = new java.net.URL(v1_3);
            System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
            java.io.IOException v0_6 = ((javax.net.ssl.HttpsURLConnection) v0_4.openConnection());
            v0_6.setRequestMethod(p6.getMethod());
        } catch (com.yunke.auxiliary.speech.token.HttpResponse v6_1) {
            java.io.IOException v0_7 = 0;
            if (v2_0 == null) {
                if (v0_7 != null) {
                    v0_7.close();
                }
            } else {
                v2_0.close();
            }
            throw v6_1;
        }
        if ("POST".equals(p6.getMethod())) {
            v0_6.setDoOutput(1);
            v0_6.setDoInput(1);
        }
        int v3_6;
        v0_6.setUseCaches(0);
        int v1_10 = p6.getBodyBytes();
        try {
            if (v1_10 == 0) {
                v3_6 = 0;
            } else {
                v3_6 = v0_6.getOutputStream();
                v3_6.write(v1_10);
                v3_6.flush();
            }
        } catch (com.yunke.auxiliary.speech.token.HttpResponse v6_1) {
            v0_7 = 0;
            v2_0 = v3_6;
        }
        java.io.IOException v0_8;
        int v1_11 = v0_6.getResponseCode();
        v0_6.getHeaderFields();
        android.util.Log.d("HttpUtil", v0_6.getResponseMessage());
        if (v1_11 != 200) {
            v0_8 = v0_6.getErrorStream();
        } else {
            v0_8 = v0_6.getInputStream();
        }
        java.io.InputStream v2_1 = v0_8;
        com.yunke.auxiliary.speech.token.HttpResponse v6_2 = p6.parse(v1_11, com.yunke.auxiliary.speech.token.HttpUtil.readAll(v2_1));
        if (v3_6 == 0) {
            if (v2_1 != null) {
                v2_1.close();
                return v6_2;
            }
        } else {
            v3_6.close();
        }
        return v6_2;
    }
}
