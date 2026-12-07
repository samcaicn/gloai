package com.yunke.module_auxiliary.speech.token;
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

    public static com.yunke.module_auxiliary.speech.token.HttpResponse send(com.yunke.module_auxiliary.speech.token.HttpRequest p5)
    {
        java.io.InputStream v1_0 = 0;
        try {
            int v2_6 = new StringBuilder("https://");
            v2_6.append(p5.getDomain());
            v2_6.append("/?");
            v2_6.append(p5.getQueryString());
            int v2_1 = new java.net.URL(v2_6.toString());
            System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
            java.io.IOException v0_5 = ((javax.net.ssl.HttpsURLConnection) v2_1.openConnection());
            v0_5.setRequestMethod(p5.getMethod());
        } catch (com.yunke.module_auxiliary.speech.token.HttpResponse v5_1) {
            java.io.IOException v0_6 = 0;
            if (v1_0 == null) {
                if (v0_6 != null) {
                    v0_6.close();
                }
            } else {
                v1_0.close();
            }
            throw v5_1;
        }
        if ("POST".equals(p5.getMethod())) {
            v0_5.setDoOutput(1);
            v0_5.setDoInput(1);
        }
        int v3_2;
        v0_5.setUseCaches(0);
        int v2_9 = p5.getBodyBytes();
        try {
            if (v2_9 == 0) {
                v3_2 = 0;
            } else {
                v3_2 = v0_5.getOutputStream();
                v3_2.write(v2_9);
                v3_2.flush();
            }
        } catch (com.yunke.module_auxiliary.speech.token.HttpResponse v5_1) {
            v0_6 = 0;
            v1_0 = v3_2;
        }
        java.io.IOException v0_8;
        int v2_10 = v0_5.getResponseCode();
        v0_5.getHeaderFields();
        v0_5.getResponseMessage();
        if (v2_10 != 200) {
            v0_8 = v0_5.getErrorStream();
        } else {
            v0_8 = v0_5.getInputStream();
        }
        java.io.InputStream v1_1 = v0_8;
        com.yunke.module_auxiliary.speech.token.HttpResponse v5_2 = p5.parse(v2_10, com.yunke.module_auxiliary.speech.token.HttpUtil.readAll(v1_1));
        if (v3_2 == 0) {
            if (v1_1 != null) {
                v1_1.close();
            }
        } else {
            v3_2.close();
        }
        return v5_2;
    }
}
