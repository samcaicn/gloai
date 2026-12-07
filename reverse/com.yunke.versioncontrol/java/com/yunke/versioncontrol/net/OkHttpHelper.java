package com.yunke.versioncontrol.net;
public class OkHttpHelper {
    private static final String DOWNLOAD_UA = "okhttp/4.12.0";
    private static final String TAG = "OkHttpHelper";

    public OkHttpHelper()
    {
        return;
    }

    private static java.util.Map buildHeadersMap()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("imei", com.yunke.versioncontrol.utils.PhoneUtil.getIMEI());
        v0_1.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
        return v0_1;
    }

    public static void cancelRequestByTag(Object p1)
    {
        try {
            F1.d.k(0).h(p1);
        } catch (Exception) {
        }
        return;
    }

    public static void downloadFile(String p6, long p7, String p9, H1.d p10)
    {
        String v1_3 = new StringBuilder(" url:");
        v1_3.append(p6);
        v1_3.append(" name :");
        v1_3.append(p9);
        v1_3.append(" RANGE: bytes=");
        v1_3.append(p7);
        v1_3.append("-");
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v1_3.toString());
        if ((!android.text.TextUtils.isEmpty(p6)) && ((p6.startsWith("http:")) || (p6.startsWith("https:")))) {
            I1.c v0_7 = new StringBuilder("bytes=");
            v0_7.append(p7);
            v0_7.append("-");
            String v7_1 = v0_7.toString();
            java.util.LinkedHashMap v4_1 = new java.util.LinkedHashMap();
            v4_1.put("RANGE", v7_1);
            v4_1.put("User-Agent", "okhttp/4.12.0");
            new I1.c(p6, p6, 0, v4_1, 0).a().a(p10);
            return;
        } else {
            return;
        }
    }

    public static void executeHeadRequset(String p3, okhttp3.Callback p4)
    {
        if ((!android.text.TextUtils.isEmpty(p3)) && (p4 != null)) {
            if ((p3.startsWith("http:")) || (p3.startsWith("https:"))) {
                okhttp3.Request v0_8 = new okhttp3.Request$Builder().head().url(p3).header("User-Agent", "okhttp/4.12.0").tag(p3).build();
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, p3);
                ((okhttp3.OkHttpClient) F1.d.k(0).b).newCall(v0_8).enqueue(p4);
            } else {
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, "url address wrong");
                return;
            }
        }
        return;
    }

    public static void getByOkhttpUtils(String p7, H1.e p8)
    {
        I1.f v1_4 = new StringBuilder("url 11 :");
        v1_4.append(p7);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v1_4.toString());
        if ((p7.startsWith("http:")) || (p7.startsWith("https:"))) {
            java.util.ArrayList v0_5 = new java.util.ArrayList();
            java.util.LinkedHashMap v5_1 = new java.util.LinkedHashMap();
            v5_1.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
            I1.f v1_3 = new I1.f(p7, p7, 0, v5_1, 0);
            v1_3.e = v0_5;
            v1_3.a().a(p8);
            return;
        } else {
            return;
        }
    }

    public static void getByOkhttpUtils(String p8, java.util.Map p9, int p10, H1.e p11)
    {
        if ((p8.startsWith("http:")) || (p8.startsWith("https:"))) {
            if (p9 == null) {
                p9 = new java.util.HashMap();
                p9.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
            }
            String v0_3 = new StringBuilder("headerMap:");
            v0_3.append(p9.size());
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v0_3.toString());
            java.util.Iterator v9_3 = p9.keySet().iterator();
            while (v9_3.hasNext()) {
                String v0_9 = ((String) v9_3.next());
                I1.c v2_3 = B2.a.q("key= ", v0_9, " and value= ");
                v2_3.append(((String) p9.get(v0_9)));
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v2_3.toString());
            }
            new I1.c(p8, Integer.valueOf(p10), 0, p9, p10).a().a(p11);
            return;
        } else {
            return;
        }
    }

    public static declared_synchronized void getDataPostByOkhttpUtils(String p8, String p9, int p10, H1.e p11)
    {
        try {
            Throwable v3_2 = new StringBuilder("getDataPostByOkhttpUtils url: ");
            v3_2.append(p8);
            com.elvishew.xlog.XLog$Log.d("okhttp3", v3_2.toString());
        } catch (okhttp3.MediaType v0_8) {
            throw v0_8;
        }
        if (!android.text.TextUtils.isEmpty(p8)) {
            if ((p8.startsWith("http:")) || (p8.startsWith("https:"))) {
                java.util.Map v6 = com.yunke.versioncontrol.net.OkHttpHelper.buildHeadersMap();
                okhttp3.MediaType v0_7 = okhttp3.MediaType.parse("application/json; charset=utf-8");
                I1.g v2_2 = new I1.g(p8, Integer.valueOf(p10), 0, v6, p10);
                v2_2.e = p9;
                v2_2.f = v0_7;
                if (p9 == null) {
                    throw new IllegalArgumentException("the content can not be null !");
                } else {
                    if (v0_7 == null) {
                        v2_2.f = I1.g.g;
                    }
                    v2_2.a().a(p11);
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public static void postByOkhttpUtils(String p8, java.util.Map p9, int p10, H1.e p11)
    {
        if ((p8.startsWith("http:")) || (p8.startsWith("https:"))) {
            if (p9 == null) {
                p9 = new java.util.HashMap();
                p9.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
            }
            String v0_3 = new StringBuilder("headerMap:");
            v0_3.append(p9.size());
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v0_3.toString());
            java.util.ArrayList v9_3 = p9.keySet().iterator();
            while (v9_3.hasNext()) {
                String v0_9 = ((String) v9_3.next());
                I1.f v2_3 = B2.a.q("key= ", v0_9, " and value= ");
                v2_3.append(((String) p9.get(v0_9)));
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v2_3.toString());
            }
            java.util.ArrayList v9_5 = new java.util.ArrayList();
            I1.f v2_1 = new I1.f(p8, Integer.valueOf(p10), 0, p9, p10);
            v2_1.e = v9_5;
            v2_1.a().a(p11);
            return;
        } else {
            return;
        }
    }

    public static void postByOkhttpUtils(String p8, java.util.Map p9, String p10, int p11, H1.e p12)
    {
        String v1_2 = new StringBuilder("postByOkhttpUtils  url:");
        v1_2.append(p8);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v1_2.toString());
        if ((!android.text.TextUtils.isEmpty(p8)) && ((p8.startsWith("http:")) || (p8.startsWith("https:")))) {
            if (p9 == null) {
                p9 = new java.util.HashMap();
                p9.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
            }
            String v9_3 = okhttp3.MediaType.parse("application/json; charset=utf-8");
            I1.g v2_2 = new I1.g(p8, Integer.valueOf(p11), 0, p9, p11);
            v2_2.e = p10;
            v2_2.f = v9_3;
            if (p10 == null) {
                throw new IllegalArgumentException("the content can not be null !");
            } else {
                if (v9_3 == null) {
                    v2_2.f = I1.g.g;
                }
                v2_2.a().a(p12);
                return;
            }
        } else {
            return;
        }
    }

    public static void postByOkhttpUtils(String p8, java.util.Map p9, java.util.Map p10, java.util.Map p11, String p12, int p13, H1.e p14)
    {
        if ((p8.startsWith("http:")) || (p8.startsWith("https:"))) {
            if (p9 == null) {
                p9 = new java.util.HashMap();
                p9.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
            }
            java.util.Iterator v0_3 = new StringBuilder("headerMap:");
            v0_3.append(p9.size());
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v0_3.toString());
            java.util.ArrayList v9_3 = p9.keySet().iterator();
            while (v9_3.hasNext()) {
                java.util.Iterator v0_12 = ((String) v9_3.next());
                G1.a v2_8 = B2.a.q("key= ", v0_12, " and value= ");
                v2_8.append(((String) p9.get(v0_12)));
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v2_8.toString());
            }
            java.util.ArrayList v9_5 = new java.util.ArrayList();
            java.util.Iterator v0_8 = p11.keySet().iterator();
            while (v0_8.hasNext()) {
                java.io.File v1_5 = ((String) v0_8.next());
                if (android.text.TextUtils.isEmpty(p12)) {
                    v9_5.add(new G1.a(((java.io.File) p11.get(v1_5)), v1_5, ((java.io.File) p11.get(v1_5)).getName()));
                } else {
                    v9_5.add(new G1.a(((java.io.File) p11.get(v1_5)), p12, ((java.io.File) p11.get(v1_5)).getName()));
                }
            }
            G1.a v2_1 = new I1.f(p8, Integer.valueOf(p13), p10, p9, p13);
            v2_1.e = v9_5;
            v2_1.a().a(p14);
            return;
        } else {
            return;
        }
    }

    public static String postSync(String p5, java.util.Map p6)
    {
        Exception v1 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && ((p5.startsWith("http:")) || (p5.startsWith("https:")))) {
            if (p6 == null) {
                p6 = new java.util.HashMap();
                p6.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
            }
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.net.OkHttpHelper.TAG, "postSync url:".concat(p5));
            okhttp3.ResponseBody v5_7 = new okhttp3.Request$Builder().url(p5);
            String v6_6 = p6.entrySet().iterator();
            while (v6_6.hasNext()) {
                okhttp3.ResponseBody v0_16 = ((java.util.Map$Entry) v6_6.next());
                v5_7.addHeader(((String) v0_16.getKey()), ((String) v0_16.getValue()));
            }
            okhttp3.ResponseBody v5_11 = ((okhttp3.OkHttpClient) F1.d.k(0).b).newCall(v5_7.post(new okhttp3.FormBody$Builder().build()).build()).execute();
            try {
                if ((!v5_11.isSuccessful()) || (v5_11.body() == null)) {
                    okhttp3.ResponseBody v0_10 = new StringBuilder();
                    v0_10.append("postSync failed, code:");
                    v0_10.append(v5_11.code());
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v0_10.toString());
                    if (v5_11.body() == null) {
                        return 0;
                    } else {
                        okhttp3.ResponseBody v5_6 = v5_11.body();
                        v5_6.close();
                        return 0;
                    }
                } else {
                    String v6_20 = v5_11.body().string();
                    if (v5_11.body() != null) {
                        v5_11.body().close();
                    }
                    return v6_20;
                }
            } catch (String v6_18) {
                String v6_1 = v5_11;
                okhttp3.ResponseBody v5_1 = v6_18;
                try {
                    int v2_1 = new StringBuilder();
                    v2_1.append("postSync exception:");
                    v2_1.append(v5_1.getMessage());
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.net.OkHttpHelper.TAG, v2_1.toString());
                } catch (okhttp3.ResponseBody v5_2) {
                    v1 = v6_1;
                    if (v1 != null) {
                        if (v1.body() != null) {
                            v1.body().close();
                        }
                    }
                    throw v5_2;
                }
                if (v6_1 == null) {
                    return 0;
                } else {
                    if (v6_1.body() == null) {
                        return 0;
                    } else {
                        v5_6 = v6_1.body();
                    }
                }
            } catch (String v6_17) {
                v1 = v5_11;
                v5_2 = v6_17;
            }
        } else {
            return 0;
        }
    }
}
