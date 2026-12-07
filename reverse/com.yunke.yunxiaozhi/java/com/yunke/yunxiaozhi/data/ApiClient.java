package com.yunke.yunxiaozhi.data;
public final class ApiClient {
    private static final okhttp3.MediaType JSON_TYPE = None;
    private static final String SIGN_KEY = "YUNKE_PHONE_APP_ch0d5";
    private static final String SIGN_PLATFORM = "18";
    private static final String TAG = "网络";
    private static volatile okhttp3.OkHttpClient client;
    private static final android.os.Handler mainHandler;

    static ApiClient()
    {
        com.yunke.yunxiaozhi.data.ApiClient.JSON_TYPE = okhttp3.MediaType.parse("application/json; charset=utf-8");
        com.yunke.yunxiaozhi.data.ApiClient.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private ApiClient()
    {
        return;
    }

    static synthetic android.os.Handler access$000()
    {
        return com.yunke.yunxiaozhi.data.ApiClient.mainHandler;
    }

    private static void applyYunkeHeaders(okhttp3.Request$Builder p4, String p5, String p6)
    {
        String v3_2;
        String v0_0 = System.currentTimeMillis();
        p4.header("ts", String.valueOf(v0_0));
        p4.header("pt", "18");
        p4.header("device", "android");
        p4.header("source", "other");
        String v2_1 = "";
        if (p5 != null) {
            v3_2 = p5;
        } else {
            v3_2 = "";
        }
        if (p6 != null) {
            v2_1 = p6;
        }
        p4.header("sn", com.yunke.yunxiaozhi.data.ApiClient.sign(v0_0, v3_2, v2_1));
        p4.header("package", "com.yunke.yunxiaozhi");
        p4.header("version", "1.0.7");
        p4.header("ykcode", String.valueOf(7));
        p4.header("reqtime", String.valueOf(v0_0));
        p4.header("phonetype", android.os.Build.MANUFACTURER.toLowerCase(java.util.Locale.US));
        String v0_5 = java.util.Locale.getDefault().toLanguageTag();
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            p4.header("accept-language", v0_5);
        }
        if (!android.text.TextUtils.isEmpty(p6)) {
            p4.header("token", p6);
        }
        if (!android.text.TextUtils.isEmpty(p5)) {
            p4.header("userId", p5);
        }
        return;
    }

    public static okhttp3.OkHttpClient client()
    {
        if (com.yunke.yunxiaozhi.data.ApiClient.client == null) {
            try {
                if (com.yunke.yunxiaozhi.data.ApiClient.client == null) {
                    com.yunke.yunxiaozhi.data.ApiClient.client = new okhttp3.OkHttpClient$Builder().connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS).readTimeout(20, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(20, java.util.concurrent.TimeUnit.SECONDS).build();
                }
            } catch (okhttp3.OkHttpClient v1_4) {
                throw v1_4;
            }
        }
        return com.yunke.yunxiaozhi.data.ApiClient.client;
    }

    private static String md5(String p6)
    {
        try {
            String v6_5 = java.security.MessageDigest.getInstance("MD5").digest(p6.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            String v0_4 = new StringBuilder();
            String v1_0 = v6_5.length;
            int v2 = 0;
        } catch (String v6_2) {
            com.yunke.yunxiaozhi.common.XzLog.e("网络", "MD5 计算失败", v6_2);
            return "";
        }
        while (v2 < v1_0) {
            String v3_2 = Integer.toHexString((v6_5[v2] & 255));
            if (v3_2.length() == 1) {
                v0_4.append(48);
            }
            v0_4.append(v3_2);
            v2++;
        }
        return v0_4.toString();
    }

    public static void post(String p6, String p7, java.util.Map p8, com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p9)
    {
        com.yunke.yunxiaozhi.data.ApiClient.post(p6, p7, p8, 0, 0, p9);
        return;
    }

    public static void post(String p3, String p4, java.util.Map p5, String p6, String p7, com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p8)
    {
        String v3_6 = new StringBuilder().append(p3).append(p4).toString();
        try {
            com.yunke.yunxiaozhi.data.ApiClient$1 v5_5;
            okhttp3.Call v4_1 = com.yunke.yunxiaozhi.data.ApiClient.toJson(p5);
        } catch (okhttp3.Call v4_2) {
            com.yunke.yunxiaozhi.common.XzLog.e("网络", new StringBuilder("请求体组装失败: ").append(v3_6).toString(), v4_2);
            if (p8 != null) {
                p8.onError("REQUEST_BUILD_ERROR");
            }
            return;
        }
        if ((android.text.TextUtils.isEmpty(p6)) || (android.text.TextUtils.isEmpty(p7))) {
            v5_5 = 0;
        } else {
            v5_5 = 1;
        }
        com.yunke.yunxiaozhi.common.XzLog.i("网络", new StringBuilder("--> POST ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(v3_6)).append(" auth=").append(v5_5).append(" body=").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeJson(v4_1)).toString());
        long v0_1 = System.nanoTime();
        com.yunke.yunxiaozhi.data.ApiClient$1 v5_12 = new okhttp3.Request$Builder().url(v3_6);
        com.yunke.yunxiaozhi.data.ApiClient.applyYunkeHeaders(v5_12, p6, p7);
        com.yunke.yunxiaozhi.data.ApiClient.client().newCall(v5_12.post(okhttp3.RequestBody.create(v4_1.toString(), com.yunke.yunxiaozhi.data.ApiClient.JSON_TYPE)).build()).enqueue(new com.yunke.yunxiaozhi.data.ApiClient$1(v0_1, v3_6, p8));
        return;
    }

    static String sign(long p1, String p3, String p4)
    {
        return com.yunke.yunxiaozhi.data.ApiClient.md5(new StringBuilder(new StringBuilder().append(p3).append(p4).append("18").append(p1).append("YUNKE_PHONE_APP_ch0d5").toString()).reverse().toString());
    }

    private static org.json.JSONObject toJson(java.util.Map p4)
    {
        org.json.JSONObject v0_1 = new org.json.JSONObject();
        if (p4 != null) {
            java.util.Iterator v4_2 = p4.entrySet().iterator();
            while (v4_2.hasNext()) {
                String v1_1 = ((java.util.Map$Entry) v4_2.next());
                org.json.JSONObject v2_0 = v1_1.getValue();
                if (!(v2_0 instanceof java.util.Map)) {
                    if (v2_0 != null) {
                        v0_1.put(((String) v1_1.getKey()), v2_0);
                    }
                } else {
                    v0_1.put(((String) v1_1.getKey()), com.yunke.yunxiaozhi.data.ApiClient.toJson(((java.util.Map) v2_0)));
                }
            }
        }
        return v0_1;
    }
}
