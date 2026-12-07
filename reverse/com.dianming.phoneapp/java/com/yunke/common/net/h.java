package com.yunke.common.net;
public class h implements okhttp3.Interceptor {
    public static String a = "YunKeHttpLog";
    private static java.util.HashMap b;

    static h()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        com.yunke.common.net.h.b = v0_1;
        v0_1.put("Host", "");
        com.yunke.common.net.h.b.put("Connection", "");
        com.yunke.common.net.h.b.put("Accept-Encoding", "");
        return;
    }

    public h()
    {
        return;
    }

    private boolean a(okhttp3.MediaType p2)
    {
        if (p2 != 0) {
            int v2_3;
            if (p2 == 0) {
                v2_3 = 0;
            } else {
                v2_3 = p2.toString();
            }
            if (!android.text.TextUtils.isEmpty(v2_3)) {
                int v2_5 = v2_3.toLowerCase();
                if ((v2_5.contains("text")) || (v2_5.contains("application/json"))) {
                    return 1;
                }
            }
        }
        return 0;
    }

    private String c(okhttp3.RequestBody p6)
    {
        if (p6 != null) {
            okio.Buffer v0_1 = new okio.Buffer();
            try {
                if (p6.contentLength() > 2097152) {
                    return "content is more than 2M";
                } else {
                    p6.writeTo(v0_1);
                    return v0_1.readUtf8();
                }
            } catch (Exception) {
                return v0_1.readUtf8();
            }
        } else {
            return "";
        }
    }

    private String d(okhttp3.Response p4)
    {
        if (p4 != null) {
            try {
                return p4.peekBody(9223372036854775807).string();
            } catch (Exception) {
                return "";
            }
        } else {
            return "";
        }
    }

    private String e(okhttp3.RequestBody p6)
    {
        if (!(p6 instanceof okhttp3.MultipartBody)) {
            return this.c(p6);
        } else {
            StringBuilder v0_2 = new StringBuilder();
            String v6_4 = ((okhttp3.MultipartBody) p6).parts();
            int v1 = v6_4.size();
            int v2 = 0;
            while (v2 < v1) {
                okhttp3.MediaType v3_2 = ((okhttp3.MultipartBody$Part) v6_4.get(v2)).body();
                if (v3_2 != null) {
                    if (v0_2.length() > 0) {
                        v0_2.append(",");
                    }
                    if (!this.a(v3_2.contentType())) {
                        v0_2.append("other-param-type=");
                        v0_2.append(v3_2.contentType());
                    } else {
                        v0_2.append(this.c(v3_2));
                    }
                }
                v2++;
            }
            return v0_2.toString();
        }
    }

    protected void b(String p2)
    {
        com.yunke.util.LogUtils.a.c(p2);
        return;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p10)
    {
        okhttp3.MediaType v0_0 = p10.request();
        StringBuilder v1_3 = android.os.SystemClock.elapsedRealtime();
        okhttp3.Response v10_1 = p10.proceed(p10.request());
        long v3_0 = (android.os.SystemClock.elapsedRealtime() - v1_3);
        StringBuilder v1_1 = v0_0.url().toString();
        this.b("----------Request Start----------");
        String v2_2 = new StringBuilder();
        String v5 = "";
        v2_2.append("");
        v2_2.append(v0_0.method());
        v2_2.append(" ");
        v2_2.append(v1_1);
        this.b(v2_2.toString());
        StringBuilder v1_4 = v0_0.headers();
        if (v1_4 != null) {
            String v2_3 = v1_4.size();
            int v6_0 = 0;
            while (v6_0 < v2_3) {
                if (!com.yunke.common.net.h.b.containsKey(v1_4.name(v6_0))) {
                    String v7_4 = new StringBuilder();
                    v7_4.append(v1_4.name(v6_0));
                    v7_4.append(": ");
                    v7_4.append(v1_4.value(v6_0));
                    this.b(v7_4.toString());
                }
                v6_0++;
            }
        }
        okhttp3.MediaType v0_2 = this.e(v0_0.body());
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            StringBuilder v1_7 = new StringBuilder();
            v1_7.append("Params:");
            v1_7.append(v0_2);
            this.b(v1_7.toString());
        }
        okhttp3.MediaType v0_4 = v10_1.body();
        if (v0_4 != null) {
            if (!this.a(v0_4.contentType())) {
                StringBuilder v1_11 = new StringBuilder();
                v1_11.append("other-type=");
                v1_11.append(v0_4.contentType());
                v5 = v1_11.toString();
            } else {
                v5 = this.d(v10_1);
            }
        }
        okhttp3.MediaType v0_7 = new StringBuilder();
        v0_7.append("Response Body:");
        v0_7.append(v5);
        this.b(v0_7.toString());
        okhttp3.MediaType v0_10 = new StringBuilder();
        v0_10.append("Time:");
        v0_10.append(v3_0);
        v0_10.append(" ms");
        this.b(v0_10.toString());
        this.b("----------Request End----------");
        return v10_1;
    }
}
