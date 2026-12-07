package com.yunke.repository.net.interceptor;
public final class HttpLogInterceptor implements okhttp3.Interceptor {
    public static final com.yunke.repository.net.interceptor.HttpLogInterceptor$Companion Companion;
    private static final java.nio.charset.Charset UTF8;
    private boolean printResponseHeader;
    private final String requestPrefixEnd;
    private final String requestPrefixStart;
    private final String responsePrefixEnd;
    private final String responsePrefixStart;
    private final String tag;

    static HttpLogInterceptor()
    {
        com.yunke.repository.net.interceptor.HttpLogInterceptor.Companion = new com.yunke.repository.net.interceptor.HttpLogInterceptor$Companion(0);
        com.yunke.repository.net.interceptor.HttpLogInterceptor.UTF8 = java.nio.charset.Charset.forName("UTF-8");
        return;
    }

    public HttpLogInterceptor()
    {
        this(0, 1, 0);
        return;
    }

    public HttpLogInterceptor(boolean p1)
    {
        this.printResponseHeader = p1;
        this.requestPrefixStart = "-------->";
        this.requestPrefixEnd = "--------------------------------------->";
        this.responsePrefixStart = "<--------";
        this.responsePrefixEnd = "<-------------------------------------";
        this.tag = "HttpLogInterceptor";
        return;
    }

    public synthetic HttpLogInterceptor(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    private final String header2String(okhttp3.Headers p7)
    {
        int v0_0 = p7.size();
        int v1_1 = 0;
        String v2_1 = "";
        while (v1_1 < v0_0) {
            String v3 = p7.name(v1_1);
            if (!this.isExclude(v3)) {
                String v4_1 = p7.get(v3);
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append(v2_1);
                v5_1.append("\n    ");
                v5_1.append(v3);
                v5_1.append(": ");
                v5_1.append(v4_1);
                v2_1 = v5_1.toString();
            }
            v1_1++;
        }
        String v7_4 = new StringBuilder();
        v7_4.append("headers = {");
        v7_4.append(v2_1);
        v7_4.append("\n}\n        ");
        return kotlin.text.StringsKt.trimMargin$default(v7_4.toString(), 0, 1, 0);
    }

    private final boolean isExclude(String p5)
    {
        java.util.Iterator v0_3 = kotlin.collections.CollectionsKt.listOf(new String[] {"X-Powered-By", "ETag", "Date", "Connection"}));
        if ((v0_3 == null) || (!v0_3.isEmpty())) {
            java.util.Iterator v0_1 = v0_3.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.text.StringsKt.equals(((String) v0_1.next()), p5, 1)) {
                    return 0;
                }
            }
            return 1;
        } else {
            return 1;
        }
    }

    private final void log(String p1)
    {
        return;
    }

    public final boolean getPrintResponseHeader()
    {
        return this.printResponseHeader;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p15)
    {
        String v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "chain");
        StringBuilder v2_18 = p15.request();
        StringBuilder v3_26 = v2_18.body();
        String v4_10 = p15.connection();
        StringBuilder v5_0 = this.requestPrefixStart;
        long v6_3 = v2_18.method();
        okio.GzipSource v7_0 = v2_18.url();
        StringBuilder v8_0 = "";
        if (v4_10 == null) {
            v4_1 = "";
        } else {
            v4_1 = v4_10.protocol();
            if (v4_1 == null) {
            }
        }
        StringBuilder v3_0;
        String v9_8 = new StringBuilder();
        v9_8.append(v5_0);
        v9_8.append(" ");
        v9_8.append(v6_3);
        v9_8.append(" ");
        v9_8.append(v7_0);
        v9_8.append(" ");
        v9_8.append(v4_1);
        v9_8.append("\n");
        String v4_7 = v9_8.toString();
        StringBuilder v5_12 = this.header2String(v2_18.headers());
        long v6_13 = new StringBuilder();
        v6_13.append(v4_7);
        v6_13.append(v5_12);
        String v4_8 = v6_13.toString();
        StringBuilder v5_13 = com.yunke.repository.net.interceptor.HttpLogInterceptor.Companion;
        if (!com.yunke.repository.net.interceptor.HttpLogInterceptor$Companion.access$bodyHasUnknownEncoding(v5_13, v2_18.headers())) {
            if (v3_26 == null) {
                StringBuilder v3_24 = this.requestPrefixEnd;
                long v6_16 = v2_18.method();
                String v9_10 = new StringBuilder();
                v9_10.append(v4_8);
                v9_10.append("\n");
                v9_10.append(v3_24);
                v9_10.append(" END ");
                v9_10.append(v6_16);
                v9_10.append(" (no request body)");
                v3_0 = v9_10.toString();
            } else {
                long v6_18 = new StringBuilder();
                v6_18.append(v4_8);
                v6_18.append("\n");
                String v4_9 = v6_18.toString();
                long v6_19 = v3_26.contentType();
                String v9_12 = new okio.Buffer();
                v3_26.writeTo(v9_12);
                long v10_0 = com.yunke.repository.net.interceptor.HttpLogInterceptor.UTF8;
                if (v6_19 != 0) {
                    v10_0 = v6_19.charset(v10_0);
                }
                if (!v5_13.isPlaintext$yunke_repository_release(v9_12)) {
                    long v6_21 = this.requestPrefixEnd;
                    String v9_13 = v2_18.method();
                    long v10_1 = v3_26.contentLength();
                    StringBuilder v3_28 = new StringBuilder();
                    v3_28.append(v4_9);
                    v3_28.append("\n");
                    v3_28.append(v6_21);
                    v3_28.append(" END ");
                    v3_28.append(v9_13);
                    v3_28.append(" (binary ");
                    v3_28.append(v10_1);
                    v3_28.append(" -byte body omitted)");
                    v3_0 = v3_28.toString();
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_0);
                    StringBuilder v3_1 = v9_12.readString(v10_0);
                    long v6_1 = new StringBuilder();
                    v6_1.append(v4_9);
                    v6_1.append(v3_1);
                    StringBuilder v3_2 = v6_1.toString();
                    String v4_0 = this.requestPrefixEnd;
                    long v6_2 = v2_18.method();
                    String v9_1 = new StringBuilder();
                    v9_1.append(v3_2);
                    v9_1.append("\n");
                    v9_1.append(v4_0);
                    v9_1.append(" END ");
                    v9_1.append(v6_2);
                    v3_0 = v9_1.toString();
                }
            }
        } else {
            StringBuilder v3_3 = this.requestPrefixEnd;
            long v6_4 = v2_18.method();
            String v9_3 = new StringBuilder();
            v9_3.append(v4_8);
            v9_3.append("\n");
            v9_3.append(v3_3);
            v9_3.append(" END ");
            v9_3.append(v6_4);
            v9_3.append(" (encoded body omitted)");
            v3_0 = v9_3.toString();
        }
        this.log(v3_0);
        StringBuilder v3_5 = System.nanoTime();
        try {
            okio.GzipSource v7_2;
            Exception v15_1 = p15.proceed(v2_18);
            StringBuilder v3_6 = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis((System.nanoTime() - v3_5));
            long v6_6 = v15_1.body();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_6);
            String v9_6 = v6_6.contentLength();
        } catch (Exception v15_2) {
            String v0_1 = this.responsePrefixStart;
            String v1_2 = new StringBuilder();
            v1_2.append(v0_1);
            v1_2.append(" HTTP FAILED: ");
            v1_2.append(v15_2);
            this.log(v1_2.toString());
            throw v15_2;
        }
        if (v9_6 == -1) {
            v7_2 = "unknown-length";
        } else {
            okio.GzipSource v7_4 = new StringBuilder();
            v7_4.append(v9_6);
            v7_4.append("-byte");
            v7_2 = v7_4.toString();
        }
        String v11_2 = this.responsePrefixStart;
        int v12 = v15_1.code();
        StringBuilder v2_0 = v2_18.method();
        if (v15_1.message().length() != 0) {
            v8_0 = v15_1.message();
        }
        StringBuilder v13_3 = new StringBuilder();
        v13_3.append(v11_2);
        v13_3.append(" ");
        v13_3.append(v12);
        v13_3.append(" ");
        v13_3.append(v2_0);
        v13_3.append(" ");
        v13_3.append(v8_0);
        v13_3.append(" ");
        String v0_4 = v13_3.toString();
        StringBuilder v2_3 = v15_1.request().url();
        StringBuilder v8_2 = new StringBuilder();
        v8_2.append(v0_4);
        v8_2.append(v2_3);
        String v0_5 = v8_2.toString();
        StringBuilder v2_5 = new StringBuilder();
        v2_5.append(v0_5);
        v2_5.append(" (");
        v2_5.append(v3_6);
        v2_5.append("ms, ");
        v2_5.append(v7_2);
        v2_5.append(" body)\n");
        String v0_9 = v2_5.toString();
        StringBuilder v2_6 = v15_1.headers();
        if (this.printResponseHeader) {
            StringBuilder v3_8 = this.header2String(v2_6);
            String v4_3 = new StringBuilder();
            v4_3.append(v0_9);
            v4_3.append(v3_8);
            v0_9 = v4_3.toString();
        }
        String v0_12;
        if (okhttp3.internal.http.HttpHeaders.promisesBody(v15_1)) {
            if (!com.yunke.repository.net.interceptor.HttpLogInterceptor$Companion.access$bodyHasUnknownEncoding(v5_13, v15_1.headers())) {
                StringBuilder v3_12 = v6_6.source();
                v3_12.request(9223372036854775807);
                StringBuilder v3_13 = v3_12.buffer();
                String v4_5 = 0;
                if (kotlin.text.StringsKt.equals("gzip", v2_6.get("Content-Encoding"), 1)) {
                    StringBuilder v2_9 = Long.valueOf(v3_13.size());
                    okio.GzipSource v7_10 = new okio.GzipSource(v3_13.clone());
                    try {
                        v3_13 = new okio.Buffer();
                        v3_13.writeAll(v7_10);
                        kotlin.io.CloseableKt.closeFinally(v7_10, 0);
                        v4_5 = v2_9;
                    } catch (Exception v15_3) {
                        try {
                            throw v15_3;
                        } catch (String v0_10) {
                            kotlin.io.CloseableKt.closeFinally(v7_10, v15_3);
                            throw v0_10;
                        }
                    }
                }
                StringBuilder v2_10 = com.yunke.repository.net.interceptor.HttpLogInterceptor.UTF8;
                long v6_7 = v6_6.contentType();
                if (v6_7 != 0) {
                    v2_10 = v6_7.charset(v2_10);
                }
                long v6_9 = new StringBuilder();
                v6_9.append(v0_9);
                v6_9.append("\n");
                String v0_11 = v6_9.toString();
                if (v5_13.isPlaintext$yunke_repository_release(v3_13)) {
                    if (v9_6 != 0) {
                        StringBuilder v5_4 = v3_13.clone();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_10);
                        try {
                            StringBuilder v2_12 = new org.json.JSONObject(v5_4.readString(v2_10)).toString(2);
                        } catch (org.json.JSONException) {
                        } catch (Exception v15_4) {
                            throw v15_4;
                        }
                        StringBuilder v5_8 = new StringBuilder();
                        v5_8.append(v0_11);
                        v5_8.append(v2_12);
                        v0_11 = v5_8.toString();
                    }
                    String v1_4;
                    if (v4_5 == null) {
                        String v4_6 = this.responsePrefixEnd;
                        StringBuilder v5_9 = v3_13.size();
                        StringBuilder v3_17 = new StringBuilder();
                        v3_17.append("\n");
                        v3_17.append(v4_6);
                        v3_17.append(" END HTTP (");
                        v3_17.append(v5_9);
                        v3_17.append("-byte body)");
                        v1_4 = v3_17.toString();
                    } else {
                        StringBuilder v5_10 = this.responsePrefixEnd;
                        long v6_11 = v3_13.size();
                        StringBuilder v3_19 = new StringBuilder();
                        v3_19.append("\n");
                        v3_19.append(v5_10);
                        v3_19.append(" END HTTP (");
                        v3_19.append(v6_11);
                        v3_19.append("-byte, ");
                        v3_19.append(v4_5);
                        v3_19.append("-gzipped-byte body)");
                        v1_4 = v3_19.toString();
                    }
                    StringBuilder v2_15 = new StringBuilder();
                    v2_15.append(v0_11);
                    v2_15.append(v1_4);
                    v0_12 = v2_15.toString();
                } else {
                    v3_13.size();
                    return v15_1;
                }
            } else {
                StringBuilder v2_16 = this.responsePrefixEnd;
                StringBuilder v3_21 = new StringBuilder();
                v3_21.append(v0_9);
                v3_21.append("\n");
                v3_21.append(v2_16);
                v3_21.append(" END HTTP (encoded body omitted)");
                v0_12 = v3_21.toString();
            }
        } else {
            StringBuilder v2_17 = this.responsePrefixEnd;
            StringBuilder v3_23 = new StringBuilder();
            v3_23.append(v0_9);
            v3_23.append("\n");
            v3_23.append(v2_17);
            v3_23.append(" END HTTP");
            v0_12 = v3_23.toString();
        }
        this.log(v0_12);
        return v15_1;
    }

    public final void setPrintResponseHeader(boolean p1)
    {
        this.printResponseHeader = p1;
        return;
    }
}
