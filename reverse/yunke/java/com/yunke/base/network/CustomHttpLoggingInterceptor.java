package com.yunke.base.network;
public final class CustomHttpLoggingInterceptor implements okhttp3.Interceptor {
    public final com.yunke.base.network.CustomHttpLoggingInterceptor$Logger a;
    public volatile java.util.Set b;
    public volatile com.yunke.base.network.CustomHttpLoggingInterceptor$Level c;

    public CustomHttpLoggingInterceptor()
    {
        this(0, 1, 0);
        return;
    }

    public CustomHttpLoggingInterceptor(com.yunke.base.network.CustomHttpLoggingInterceptor$Logger p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "logger");
        this.a = p2;
        this.b = kotlin.collections.k0.e();
        this.c = com.yunke.base.network.CustomHttpLoggingInterceptor$Level.NONE;
        return;
    }

    public synthetic CustomHttpLoggingInterceptor(com.yunke.base.network.CustomHttpLoggingInterceptor$Logger p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = com.yunke.base.network.CustomHttpLoggingInterceptor$Logger.a;
        }
        this(p1);
        return;
    }

    public final boolean a(okhttp3.Headers p1)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p1.a("Content-Type"), "multipart/form-data")) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean b(okhttp3.Headers p3)
    {
        boolean v2_2 = p3.a("Content-Encoding");
        if (v2_2) {
            if ((kotlin.text.t.u(v2_2, "identity", 1)) || (kotlin.text.t.u(v2_2, "gzip", 1))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean c(okhttp3.j p1, okhttp3.ResponseBody p2)
    {
        int v0_3;
        int v0_0 = p2.contentType();
        if (v0_0 == 0) {
            v0_3 = "";
        } else {
            v0_3 = v0_0.toString();
            if (v0_3 == 0) {
            }
        }
        if (!kotlin.text.StringsKt__StringsKt.I(v0_3, "text/event-stream", 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void d(com.yunke.base.network.CustomHttpLoggingInterceptor$Level p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        java.util.TreeSet v0_2 = new java.util.TreeSet(kotlin.text.t.v(kotlin.jvm.internal.StringCompanionObject.INSTANCE));
        kotlin.collections.t.x(v0_2, this.b);
        v0_2.add(p3);
        this.b = v0_2;
        return;
    }

    public okhttp3.j intercept(okhttp3.Interceptor$a p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "chain");
        String v2_30 = this.c;
        long v3_11 = p23.request();
        if (v2_30 != com.yunke.base.network.CustomHttpLoggingInterceptor$Level.NONE) {
            com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v4_0;
            StringBuilder v5_0 = 0;
            if (v2_30 != com.yunke.base.network.CustomHttpLoggingInterceptor$Level.BODY) {
                v4_0 = 0;
            } else {
                v4_0 = 1;
            }
            if ((v4_0 != null) || (v2_30 == com.yunke.base.network.CustomHttpLoggingInterceptor$Level.HEADERS)) {
                v5_0 = 1;
            }
            String v2_8 = v3_11.a();
            String v7_1 = p23.connection();
            try {
                String v8_1 = v3_11.k().d();
            } catch (Exception) {
                v8_1 = v3_11.k().toString();
            }
            String v7_6;
            StringBuilder v9_6 = v3_11.h();
            if (v7_1 == null) {
                v7_6 = "";
            } else {
                String v7_7 = v7_1.protocol();
                String v12_1 = new StringBuilder();
                v12_1.append(" ");
                v12_1.append(v7_7);
                v7_6 = v12_1.toString();
            }
            String v12_3 = new StringBuilder();
            v12_3.append("-->");
            v12_3.append(v9_6);
            v12_3.append(" ");
            v12_3.append(v8_1);
            v12_3.append(v7_6);
            String v7_8 = v12_3.toString();
            if ((v5_0 == null) && (v2_8 != null)) {
                long v13_1 = v2_8.contentLength();
                StringBuilder v15_19 = new StringBuilder();
                v15_19.append(v7_8);
                v15_19.append(" (");
                v15_19.append(v13_1);
                v15_19.append("-byte body)");
                v7_8 = v15_19.toString();
            }
            int v17;
            String v18_0;
            this.a.a(v7_8);
            if (v5_0 == null) {
                v18_0 = v4_0;
                v17 = v5_0;
            } else {
                v3_11.f();
                if ((v4_0 != null) && (v2_8 != null)) {
                    if (!this.b(v3_11.f())) {
                        if (!v2_8.isDuplex()) {
                            if (!v2_8.isOneShot()) {
                                if (!this.a(v3_11.f())) {
                                    if (v2_8.contentLength() >= 7800) {
                                    } else {
                                        String v2_1;
                                        StringBuilder v6_31 = new okio.d();
                                        v2_8.writeTo(v6_31);
                                        StringBuilder v15_0 = v2_8.contentType();
                                        com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v16_0 = v2_8;
                                        if (v15_0 == null) {
                                            v2_1 = java.nio.charset.StandardCharsets.UTF_8;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "UTF_8");
                                        } else {
                                            v2_1 = v15_0.c(java.nio.charset.StandardCharsets.UTF_8);
                                            if (v2_1 == null) {
                                            }
                                        }
                                        this.a.a("");
                                        if (!com.yunke.base.utils.v.a(v6_31)) {
                                            v18_0 = v4_0;
                                            v17 = v5_0;
                                            String v2_2 = this.a;
                                            com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v4_1 = v3_11.h();
                                            StringBuilder v5_1 = v16_0.contentLength();
                                            StringBuilder v15_4 = new StringBuilder();
                                            v15_4.append("--> END ");
                                            v15_4.append(v4_1);
                                            v15_4.append(" (binary ");
                                            v15_4.append(v5_1);
                                            v15_4.append("-byte body omitted)");
                                            v2_2.a(v15_4.toString());
                                        } else {
                                            this.a.a(v6_31.v(v2_1));
                                            String v2_4 = this.a;
                                            StringBuilder v6_0 = v3_11.h();
                                            StringBuilder v15_6 = v4_0;
                                            v17 = v5_0;
                                            com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v4_4 = v16_0.contentLength();
                                            v18_0 = v15_6;
                                            StringBuilder v15_8 = new StringBuilder();
                                            v15_8.append("--> END ");
                                            v15_8.append(v6_0);
                                            v15_8.append(" (");
                                            v15_8.append(v4_4);
                                            v15_8.append("-byte body)");
                                            v2_4.a(v15_8.toString());
                                        }
                                    }
                                } else {
                                    String v2_5 = this.a;
                                    StringBuilder v6_1 = v3_11.h();
                                    StringBuilder v15_10 = new StringBuilder();
                                    v15_10.append("--> END ");
                                    v15_10.append(v6_1);
                                    v15_10.append(" (body has multiPar)");
                                    v2_5.a(v15_10.toString());
                                }
                            } else {
                                String v2_6 = this.a;
                                StringBuilder v6_4 = v3_11.h();
                                StringBuilder v15_12 = new StringBuilder();
                                v15_12.append("--> END ");
                                v15_12.append(v6_4);
                                v15_12.append(" (one-shot body omitted)");
                                v2_6.a(v15_12.toString());
                            }
                        } else {
                            String v2_7 = this.a;
                            StringBuilder v6_7 = v3_11.h();
                            StringBuilder v15_14 = new StringBuilder();
                            v15_14.append("--> END ");
                            v15_14.append(v6_7);
                            v15_14.append(" (duplex request body omitted)");
                            v2_7.a(v15_14.toString());
                        }
                    } else {
                        String v2_9 = this.a;
                        StringBuilder v15_15 = v3_11.h();
                        StringBuilder v6_11 = new StringBuilder();
                        v6_11.append("--> END ");
                        v6_11.append(v15_15);
                        v6_11.append(" (encoded body omitted)");
                        v2_9.a(v6_11.toString());
                    }
                } else {
                    v18_0 = v4_0;
                    v17 = v5_0;
                    String v2_11 = this.a;
                    com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v4_6 = v3_11.h();
                    StringBuilder v5_3 = new StringBuilder();
                    v5_3.append("--> END ");
                    v5_3.append(v4_6);
                    v2_11.a(v5_3.toString());
                }
            }
            com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v4_8 = System.nanoTime();
            try {
                String v14_5;
                Throwable v0_1 = p23.proceed(v3_11);
                String v2_13 = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis((System.nanoTime() - v4_8));
                com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v4_9 = v0_1.h();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_9);
                StringBuilder v5_4 = v4_9.contentLength();
            } catch (Throwable v0_2) {
                com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v1_1 = this.a;
                String v2_15 = new StringBuilder();
                v2_15.append("<-- HTTP FAILED: ");
                v2_15.append(v0_2);
                v1_1.a(v2_15.toString());
                throw v0_2;
            }
            if (v5_4 == -1) {
                v14_5 = "unknown-length";
            } else {
                String v14_7 = new StringBuilder();
                v14_7.append(v5_4);
                v14_7.append("-byte");
                v14_5 = v14_7.toString();
            }
            StringBuilder v6_16;
            String v21;
            com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v16_1;
            StringBuilder v15_17 = this.a;
            long v19 = v5_4;
            StringBuilder v5_5 = v0_1.H();
            if (v0_1.Q().length() != 0) {
                StringBuilder v6_15 = v0_1.Q();
                v16_1 = "-byte body)";
                StringBuilder v9_1 = new StringBuilder();
                v21 = "-byte body omitted)";
                v9_1.append(32);
                v9_1.append(v6_15);
                v6_16 = v9_1.toString();
            } else {
                v21 = "-byte body omitted)";
                v16_1 = "-byte body)";
                v6_16 = "";
            }
            String v7_3;
            if (v17 != 0) {
                v7_3 = "";
            } else {
                String v7_5 = new StringBuilder();
                v7_5.append(", ");
                v7_5.append(v14_5);
                v7_5.append(" body");
                v7_3 = v7_5.toString();
            }
            StringBuilder v9_5 = new StringBuilder();
            v9_5.append("<-- ");
            v9_5.append(v5_5);
            v9_5.append(v6_16);
            v9_5.append(" ");
            v9_5.append(v8_1);
            v9_5.append(" (");
            v9_5.append(v2_13);
            v9_5.append("ms");
            v9_5.append(v7_3);
            v9_5.append(")");
            v15_17.a(v9_5.toString());
            if (v17 != 0) {
                String v2_20 = v0_1.O();
                if ((v18_0 != null) && (okhttp3.internal.http.HttpHeaders.promisesBody(v0_1))) {
                    if (!this.c(v0_1, v4_9)) {
                        if (!this.b(v0_1.O())) {
                            long v3_5 = v4_9.source();
                            v3_5.j(9223372036854775807);
                            long v3_6 = v3_5.getBuffer();
                            StringBuilder v5_9 = 0;
                            if (kotlin.text.t.u("gzip", v2_20.a("Content-Encoding"), 1)) {
                                String v2_23 = Long.valueOf(v3_6.size());
                                StringBuilder v6_20 = new okio.n(v3_6.h());
                                try {
                                    v3_6 = new okio.d();
                                    v3_6.i(v6_20);
                                    kotlin.io.b.a(v6_20, 0);
                                    v5_9 = v2_23;
                                } catch (Throwable v0_3) {
                                    com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v1_2 = v0_3;
                                    try {
                                        throw v1_2;
                                    } catch (Throwable v0_4) {
                                        kotlin.io.b.a(v6_20, v1_2);
                                        throw v0_4;
                                    }
                                }
                            }
                            String v2_25;
                            String v2_24 = v4_9.contentType();
                            if (v2_24 == null) {
                                v2_25 = java.nio.charset.StandardCharsets.UTF_8;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_25, "UTF_8");
                            } else {
                                v2_25 = v2_24.c(java.nio.charset.StandardCharsets.UTF_8);
                                if (v2_25 == null) {
                                }
                            }
                            if (com.yunke.base.utils.v.a(v3_6)) {
                                if (v19 != 0) {
                                    this.a.a("");
                                    this.a.a(v3_6.h().v(v2_25));
                                }
                                if (v5_9 == null) {
                                    com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v1_3 = this.a;
                                    long v3_9 = v3_6.size();
                                    StringBuilder v5_11 = new StringBuilder();
                                    v5_11.append("<-- END HTTP (");
                                    v5_11.append(v3_9);
                                    v5_11.append(v16_1);
                                    v1_3.a(v5_11.toString());
                                } else {
                                    com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v1_4 = this.a;
                                    long v3_10 = v3_6.size();
                                    StringBuilder v6_24 = new StringBuilder();
                                    v6_24.append("<-- END HTTP (");
                                    v6_24.append(v3_10);
                                    v6_24.append("-byte, ");
                                    v6_24.append(v5_9);
                                    v6_24.append("-gzipped-byte body)");
                                    v1_4.a(v6_24.toString());
                                }
                            } else {
                                this.a.a("");
                                com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v1_5 = this.a;
                                String v2_35 = v3_6.size();
                                com.yunke.base.network.CustomHttpLoggingInterceptor$Logger v4_16 = new StringBuilder();
                                v4_16.append("<-- END HTTP (binary ");
                                v4_16.append(v2_35);
                                v4_16.append(v21);
                                v1_5.a(v4_16.toString());
                                return v0_1;
                            }
                        } else {
                            this.a.a("<-- END HTTP (encoded body omitted)");
                        }
                    } else {
                        this.a.a("<-- END HTTP (streaming body omitted)");
                    }
                } else {
                    this.a.a("<-- END HTTP");
                }
            }
            return v0_1;
        } else {
            return p23.proceed(v3_11);
        }
    }
}
