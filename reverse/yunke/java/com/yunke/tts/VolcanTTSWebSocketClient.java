package com.yunke.tts;
public final class VolcanTTSWebSocketClient implements com.yunke.tts.ITTSClient {
    public static final com.yunke.tts.VolcanTTSWebSocketClient$Companion Companion;
    public final String a;
    public final String b;
    public final String c;
    public final okhttp3.OkHttpClient d;
    public final kotlinx.coroutines.m0 e;
    public okhttp3.l f;
    public String g;
    public volatile kotlinx.coroutines.v h;
    public final kotlinx.coroutines.sync.a i;
    public final kotlinx.coroutines.sync.a j;
    public volatile com.yunke.tts.VolcanTTSWebSocketClient$a k;
    public kotlinx.coroutines.u1 l;
    public final com.yunke.tts.VolcanTTSWebSocketClient$b m;
    public final kotlin.c n;

    static VolcanTTSWebSocketClient()
    {
        com.yunke.tts.VolcanTTSWebSocketClient.Companion = new com.yunke.tts.VolcanTTSWebSocketClient$Companion(0);
        return;
    }

    public VolcanTTSWebSocketClient(String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "accessKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "resourceId");
        this.a = p5;
        this.b = p6;
        this.c = p7;
        int v6_1 = java.util.concurrent.TimeUnit.SECONDS;
        this.d = new okhttp3.OkHttpClient$a().e(30, v6_1).R(60, v6_1).O(30, v6_1).c();
        this.e = kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.b().plus(kotlinx.coroutines.m2.b(0, 1, 0)));
        this.i = kotlinx.coroutines.sync.MutexKt.b(0, 1, 0);
        this.j = kotlinx.coroutines.sync.MutexKt.b(0, 1, 0);
        this.m = new com.yunke.tts.VolcanTTSWebSocketClient$b(this);
        this.n = kotlin.d.a(com.yunke.tts.VolcanTTSWebSocketClient$uid$2.INSTANCE);
        return;
    }

    private final byte[] A(java.util.List p7)
    {
        if (!p7.isEmpty()) {
            if (p7.size() != 1) {
                byte[] v6_8 = p7.iterator();
                int v1_0 = 0;
                while (v6_8.hasNext()) {
                    v1_0 += ((byte[]) v6_8.next()).length;
                }
                if ((v1_0 % 2) != 0) {
                    v1_0--;
                }
                byte[] v6_2 = new byte[v1_0];
                java.util.Iterator v7_1 = p7.iterator();
                int v2_1 = 0;
                while (v7_1.hasNext()) {
                    byte[] v3_2 = ((byte[]) v7_1.next());
                    int v4_1 = Math.min(v3_2.length, (v1_0 - v2_1));
                    if (v4_1 > 0) {
                        System.arraycopy(v3_2, 0, v6_2, v2_1, v4_1);
                        v2_1 += v4_1;
                    }
                    if (v2_1 >= v1_0) {
                        break;
                    }
                }
                return v6_2;
            } else {
                java.util.Iterator v7_5;
                byte[] v6_4 = ((byte[]) p7.get(0));
                if ((v6_4.length % 2) != 0) {
                    v7_5 = (v6_4.length - 1);
                } else {
                    v7_5 = v6_4.length;
                }
                if (v7_5 != v6_4.length) {
                    byte[] v6_6 = java.util.Arrays.copyOf(v6_4, v7_5);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "copyOf(...)");
                    return v6_6;
                } else {
                    return v6_4;
                }
            }
        } else {
            byte[] v6_7 = new byte[0];
            return v6_7;
        }
    }

    public static final synthetic void b(com.yunke.tts.VolcanTTSWebSocketClient p0)
    {
        p0.u();
        return;
    }

    public static final synthetic void c(com.yunke.tts.VolcanTTSWebSocketClient p0, byte[] p1, okhttp3.l p2)
    {
        p0.v(p1, p2);
        return;
    }

    public static final synthetic Object d(com.yunke.tts.VolcanTTSWebSocketClient p0, kotlin.coroutines.c p1)
    {
        return p0.w(p1);
    }

    public static final synthetic void e(com.yunke.tts.VolcanTTSWebSocketClient p0, kotlinx.coroutines.l p1, com.yunke.tts.ITTSClient$TTSConfig p2, java.util.List p3, java.util.List p4, String p5)
    {
        p0.x(p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic com.yunke.tts.VolcanTTSWebSocketClient$a f(com.yunke.tts.VolcanTTSWebSocketClient p0)
    {
        return p0.k;
    }

    public static final synthetic kotlinx.coroutines.v g(com.yunke.tts.VolcanTTSWebSocketClient p0)
    {
        return p0.h;
    }

    public static final synthetic okhttp3.l h(com.yunke.tts.VolcanTTSWebSocketClient p0)
    {
        return p0.f;
    }

    public static final synthetic void i(com.yunke.tts.VolcanTTSWebSocketClient p0, Throwable p1)
    {
        p0.z(p1);
        return;
    }

    public static final synthetic void j(com.yunke.tts.VolcanTTSWebSocketClient p0, okhttp3.l p1, String p2)
    {
        p0.I(p1, p2);
        return;
    }

    public static final synthetic void k(com.yunke.tts.VolcanTTSWebSocketClient p0, okhttp3.l p1)
    {
        p0.J(p1);
        return;
    }

    public static final synthetic void l(com.yunke.tts.VolcanTTSWebSocketClient p0, okhttp3.l p1, String p2, com.yunke.tts.ITTSClient$TTSConfig p3)
    {
        p0.K(p1, p2, p3);
        return;
    }

    public static final synthetic void m(com.yunke.tts.VolcanTTSWebSocketClient p0, okhttp3.l p1, String p2, String p3, com.yunke.tts.ITTSClient$TTSConfig p4)
    {
        p0.L(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void n(com.yunke.tts.VolcanTTSWebSocketClient p0, com.yunke.tts.VolcanTTSWebSocketClient$a p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void o(com.yunke.tts.VolcanTTSWebSocketClient p0, okhttp3.l p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic Object p(com.yunke.tts.VolcanTTSWebSocketClient p0, String p1, com.yunke.tts.ITTSClient$TTSConfig p2, kotlin.coroutines.c p3)
    {
        return p0.M(p1, p2, p3);
    }

    private final long t(byte[] p4, String p5, int p6)
    {
        if (p4.length != 0) {
            long v3_12 = p5.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "toLowerCase(...)");
            long v5_11 = v3_12.hashCode();
            if (v5_11 == 108272) {
                if (v3_12.equals("mp3")) {
                    return ((((long) p4.length) * 1000) / ((long) 16000));
                }
            } else {
                if (v5_11 == 110810) {
                    if (v3_12.equals("pcm")) {
                        return ((((long) p4.length) * 1000) / ((long) (p6 * 2)));
                    }
                } else {
                    if ((v5_11 == 141972719) && (v3_12.equals("ogg_opus"))) {
                        return ((((long) p4.length) * 1000) / ((long) 8000));
                    }
                }
            }
            return ((((long) p4.length) * 1000) / ((long) (p6 * 2)));
        } else {
            return 0;
        }
    }

    public final void B(java.nio.ByteBuffer p5, int p6, java.util.List p7, java.util.List p8, j4.l p9)
    {
        if (p5.remaining() >= 4) {
            int v1_11 = p5.getInt();
            if ((v1_11 > 0) && (p5.remaining() >= v1_11)) {
                p5.position((p5.position() + v1_11));
            }
        }
        try {
            if (p5.remaining() >= 4) {
                int v1_1 = p5.getInt();
                if ((v1_1 > 0) && (p5.remaining() >= v1_1)) {
                    byte[] v2_1 = new byte[v1_1];
                    p5.get(v2_1);
                    if (p6 != 1) {
                        if ((v1_1 >= 100) && ((v1_1 % 2) == 0)) {
                            p7.add(v2_1);
                        }
                    } else {
                        org.json.JSONObject v5_3 = new org.json.JSONObject(new String(v2_1, kotlin.text.c.b));
                        boolean v6_4 = v5_3.optString("data", "");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4);
                        if (!kotlin.text.StringsKt__StringsKt.W(v6_4)) {
                            boolean v6_5 = android.util.Base64.decode(v6_4, 0);
                            if ((v6_5.length >= 100) && ((v6_5.length % 2) == 0)) {
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                                p7.add(v6_5);
                            }
                        }
                        if (v5_3.has("res_params")) {
                            org.json.JSONObject v5_4 = v5_3.getJSONObject("res_params");
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                            this.E(v5_4, p8, p9);
                            return;
                        }
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public final void C(java.nio.ByteBuffer p4, j4.p p5)
    {
        if (p4.remaining() >= 4) {
            String v3_8 = p4.getInt();
            if ((v3_8 > null) && (p4.remaining() >= v3_8)) {
                String v3_1 = new byte[v3_8];
                p4.get(v3_1);
                try {
                    StringBuilder v0_1 = new org.json.JSONObject(new String(v3_1, kotlin.text.c.b));
                    String v3_3 = v0_1.optInt("status_code", -1);
                    StringBuilder v0_3 = v0_1.optString("message", "Unknown error");
                    String v3_4 = Integer.valueOf(v3_3);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                    p5.invoke(v3_4, v0_3);
                    return;
                } catch (String v3_5) {
                    Integer v4_2 = Integer.valueOf(-1);
                    String v3_6 = v3_5.getMessage();
                    StringBuilder v0_5 = new StringBuilder();
                    v0_5.append("Parse error: ");
                    v0_5.append(v3_6);
                    p5.invoke(v4_2, v0_5.toString());
                }
            }
        }
        return;
    }

    public final void D(java.nio.ByteBuffer p3, j4.p p4)
    {
        if (p3.remaining() >= 4) {
            int v0_1 = p3.getInt();
            if ((v0_1 > 0) && (p3.remaining() >= v0_1)) {
                p3.position((p3.position() + v0_1));
            }
        }
        this.C(p3, p4);
        return;
    }

    public final void E(org.json.JSONObject p13, java.util.List p14, j4.l p15)
    {
        if (p13.has("words")) {
            float v0_3 = p13.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "toString(...)");
            p15.invoke(v0_3);
            org.json.JSONArray v12_1 = p13.getJSONArray("words");
            int v13_1 = v12_1.length();
            int v15_1 = 0;
            while (v15_1 < v13_1) {
                float v0_0 = v12_1.getJSONObject(v15_1);
                String v2_1 = v0_0.optString("word", "");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "optString(...)");
                p14.add(new com.yunke.tts.TextSegmenter$d(v2_1, ((long) (v0_0.optDouble("start_time", 0) * ((double) 1000))), ((long) (v0_0.optDouble("end_time", 0) * ((double) 1000))), ((float) v0_0.optDouble("confidence", 4607182418800017408))));
                v15_1++;
            }
        }
        return;
    }

    public final void F(java.nio.ByteBuffer p5, int p6, java.util.List p7, j4.l p8)
    {
        if (p5.remaining() >= 4) {
            String v1_5 = p5.getInt();
            if ((v1_5 > null) && (p5.remaining() >= v1_5)) {
                p5.position((p5.position() + v1_5));
            }
        }
        try {
            if (p5.remaining() >= 4) {
                String v1_1 = p5.getInt();
                if ((v1_1 > null) && ((p5.remaining() >= v1_1) && (p6 == 1))) {
                    String v6_1 = new byte[v1_1];
                    p5.get(v6_1);
                    org.json.JSONObject v5_2 = new org.json.JSONObject(new String(v6_1, kotlin.text.c.b));
                    if (v5_2.has("res_params")) {
                        org.json.JSONObject v5_3 = v5_2.getJSONObject("res_params");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "getJSONObject(...)");
                        this.E(v5_3, p7, p8);
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public final void G()
    {
        kotlinx.coroutines.u1 v0_0 = this.l;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.l = kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.tts.VolcanTTSWebSocketClient$resetIdleTimer$1(this, 0), 3, 0);
        return;
    }

    public final Object H(String p14, com.yunke.tts.ITTSClient$TTSConfig p15, kotlin.coroutines.c p16)
    {
        kotlinx.coroutines.n v3_1;
        kotlinx.coroutines.n v6_1 = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(p16), 1);
        v6_1.initCancellability();
        com.yunke.tts.VolcanTTSWebSocketClient$a v7_2 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "toString(...)");
        Object v1_0 = kotlin.text.t.B(v7_2, "-", "", 0, 4, 0);
        kotlinx.coroutines.n v3_0 = com.yunke.tts.VolcanTTSWebSocketClient.h(this);
        if (v3_0 != null) {
            com.yunke.tts.VolcanTTSWebSocketClient$a v7_1 = new com.yunke.tts.VolcanTTSWebSocketClient$a(v1_0, p14, p15);
            v7_1.h(v6_1);
            kotlinx.coroutines.n v8_1 = v3_0;
            v7_1.k(new com.yunke.tts.VolcanTTSWebSocketClient$runSession$2$handler$1$1(v1_0, this, v3_0, p14, p15));
            v3_1 = v6_1;
            com.yunke.tts.VolcanTTSWebSocketClient$a v5_1 = v7_1;
            v5_1.j(new com.yunke.tts.VolcanTTSWebSocketClient$runSession$2$handler$1$2(v1_0, this, v3_1, p15, v5_1));
            v5_1.i(new com.yunke.tts.VolcanTTSWebSocketClient$runSession$2$handler$1$3(this, v3_1));
            com.yunke.tts.VolcanTTSWebSocketClient.n(this, v5_1);
            v3_1.invokeOnCancellation(new com.yunke.tts.VolcanTTSWebSocketClient$runSession$2$1(this));
            com.yunke.tts.VolcanTTSWebSocketClient.l(this, v8_1, v1_0, p15);
        } else {
            v6_1.resumeWith(kotlin.Result.constructor-impl(kotlin.e.a(new RuntimeException("WebSocket not connected"))));
            v3_1 = v6_1;
        }
        Object v0_14 = v3_1.getResult();
        if (v0_14 == kotlin.coroutines.intrinsics.a.e()) {
            d4.f.c(p16);
        }
        return v0_14;
    }

    public final void I(okhttp3.l p9, String p10)
    {
        p9.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, this.q(102, p10, "{}"), 0, 0, 3, 0));
        return;
    }

    public final void J(okhttp3.l p10)
    {
        p10.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, this.q(1, 0, "{}"), 0, 0, 3, 0));
        return;
    }

    public final void K(okhttp3.l p8, String p9, com.yunke.tts.ITTSClient$TTSConfig p10)
    {
        String v10_1 = this.r(p10);
        okio.ByteString$Companion v1_2 = new StringBuilder();
        v1_2.append("payload:");
        v1_2.append(v10_1);
        byte[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v1_2.toString(), v2_1);
        p8.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, this.q(100, p9, v10_1), 0, 0, 3, 0));
        return;
    }

    public final void L(okhttp3.l p7, String p8, String p9, com.yunke.tts.ITTSClient$TTSConfig p10)
    {
        p7.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, this.q(200, p8, this.s(p9, p10)), 0, 0, 3, 0));
        return;
    }

    public final Object M(String p9, com.yunke.tts.ITTSClient$TTSConfig p10, kotlin.coroutines.c p11)
    {
        com.yunke.tts.VolcanTTSWebSocketClient$synthesizeWithConnection$1 v0_2;
        if (!(p11 instanceof com.yunke.tts.VolcanTTSWebSocketClient$synthesizeWithConnection$1)) {
            v0_2 = new com.yunke.tts.VolcanTTSWebSocketClient$synthesizeWithConnection$1(this, p11);
        } else {
            v0_2 = ((com.yunke.tts.VolcanTTSWebSocketClient$synthesizeWithConnection$1) p11);
            Object v1_2 = ((com.yunke.tts.VolcanTTSWebSocketClient$synthesizeWithConnection$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.VolcanTTSWebSocketClient$synthesizeWithConnection$1) p11).label = (v1_2 - -2147483648);
            }
        }
        String v8_3;
        Object v11_2;
        Throwable v9_4;
        Object v11_3;
        Object v11_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        Object v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v11_1);
                v11_2 = this.j;
                v0_2.L$0 = this;
                v0_2.L$1 = p9;
                v0_2.L$2 = p10;
                v0_2.L$3 = v11_2;
                v0_2.label = 1;
                if (v11_2.lock(0, v0_2) != v1_1) {
                    Object v2_4 = this.l;
                    if (v2_4 != null) {
                        kotlinx.coroutines.u1$a.b(v2_4, 0, 1, 0);
                    }
                    this.l = 0;
                    v0_2.L$0 = this;
                    v0_2.L$1 = p9;
                    v0_2.L$2 = p10;
                    v0_2.L$3 = v11_2;
                    v0_2.label = 2;
                    if (this.w(v0_2) != v1_1) {
                        v9_4 = this;
                        v8_3 = v11_2;
                        v11_3 = p9;
                        v0_2.L$0 = v9_4;
                        v0_2.L$1 = v8_3;
                        v0_2.L$2 = 0;
                        v0_2.L$3 = 0;
                        v0_2.label = 3;
                        v11_1 = v9_4.H(v11_3, p10, v0_2);
                        if (v11_1 != v1_1) {
                            v9_4.G();
                            v8_3.unlock(0);
                            return v11_1;
                        } else {
                            return v1_1;
                        }
                    }
                }
            } else {
                if (v2_0 == 1) {
                    String v8_2 = ((kotlinx.coroutines.sync.a) v0_2.L$3);
                    p10 = ((com.yunke.tts.ITTSClient$TTSConfig) v0_2.L$2);
                    p9 = ((String) v0_2.L$1);
                    Object v2_3 = ((com.yunke.tts.VolcanTTSWebSocketClient) v0_2.L$0);
                    kotlin.e.b(v11_1);
                    v11_2 = v8_2;
                    this = v2_3;
                } else {
                    if (v2_0 == 2) {
                        v8_3 = ((kotlinx.coroutines.sync.a) v0_2.L$3);
                        Throwable v9_6 = ((com.yunke.tts.ITTSClient$TTSConfig) v0_2.L$2);
                        Throwable v10_3 = ((String) v0_2.L$1);
                        Object v2_8 = ((com.yunke.tts.VolcanTTSWebSocketClient) v0_2.L$0);
                        kotlin.e.b(v11_1);
                        v11_3 = v10_3;
                        p10 = v9_6;
                        v9_4 = v2_8;
                    } else {
                        if (v2_0 != 3) {
                            String v8_5 = new IllegalStateException;
                            v8_5("call to \'resume\' before \'invoke\' with coroutine");
                            throw v8_5;
                        } else {
                            v8_3 = ((kotlinx.coroutines.sync.a) v0_2.L$1);
                            v9_4 = ((com.yunke.tts.VolcanTTSWebSocketClient) v0_2.L$0);
                            kotlin.e.b(v11_1);
                            v9_4.G();
                            v8_3.unlock(0);
                            return v11_1;
                        }
                    }
                }
            }
        } catch (Throwable v9_1) {
        } catch (Throwable v10_4) {
            v9_4.G();
            throw v10_4;
        }
        v8_3.unlock(0);
        throw v9_1;
    }

    public Object a(String p4, com.yunke.tts.ITTSClient$TTSConfig p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.tts.VolcanTTSWebSocketClient$synthesize$3(this, p4, p5, 0), p6);
    }

    public final byte[] q(int p5, String p6, String p7)
    {
        byte[] v4_0 = new java.io.ByteArrayOutputStream;
        v4_0();
        v4_0.write(17);
        v4_0.write(20);
        v4_0.write(16);
        v4_0.write(0);
        java.nio.ByteOrder v2 = java.nio.ByteOrder.BIG_ENDIAN;
        byte[] v1_1 = java.nio.ByteBuffer.allocate(4).order(v2);
        v1_1.putInt(p5);
        v4_0.write(v1_1.array());
        if (p6 != null) {
            byte[] v6_1 = p6.getBytes(kotlin.text.c.b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "getBytes(...)");
            byte[] v1_4 = java.nio.ByteBuffer.allocate(4).order(v2);
            v1_4.putInt(v6_1.length);
            v4_0.write(v1_4.array());
            v4_0.write(v6_1);
        }
        byte[] v6_3 = p7.getBytes(kotlin.text.c.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "getBytes(...)");
        String v5_4 = java.nio.ByteBuffer.allocate(4).order(v2);
        v5_4.putInt(v6_3.length);
        v4_0.write(v5_4.array());
        v4_0.write(v6_3);
        byte[] v4_1 = v4_0.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "toByteArray(...)");
        return v4_1;
    }

    public final String r(com.yunke.tts.ITTSClient$TTSConfig p5)
    {
        org.json.JSONObject v0_1 = new org.json.JSONObject();
        String v1_6 = new org.json.JSONObject();
        v1_6.put("uid", this.y());
        v0_1.put("user", v1_6);
        v0_1.put("namespace", "BidirectionalTTS");
        v0_1.put("model", "seed-tts-2.0-expressive");
        String v4_3 = new org.json.JSONObject;
        v4_3();
        v4_3.put("speaker", p5.getSpeakerId());
        String v1_5 = new org.json.JSONObject();
        v1_5.put("format", p5.getFormat());
        v1_5.put("sample_rate", p5.getSampleRate());
        v1_5.put("speech_rate", p5.getSpeechRate());
        v1_5.put("loudness_rate", p5.getLoudnessRate());
        v1_5.put("enable_timestamp", p5.getEnableTimestamp());
        String v2_7 = p5.getEmotion();
        if (v2_7 != null) {
            v1_5.put("emotion", v2_7);
        }
        String v2_8 = p5.getEmotionScale();
        if (v2_8 != null) {
            v1_5.put("emotion_scale", v2_8.intValue());
        }
        v4_3.put("audio_params", v1_5);
        String v1_8 = new org.json.JSONObject();
        if (p5.getDisableMarkdownFilter()) {
            v1_8.put("disable_markdown_filter", 1);
        }
        v1_8.put("silence_duration", p5.getSilenceDuration());
        v1_8.put("context_texts", new com.google.gson.Gson().toJson(kotlin.collections.n.e("请像真人直播主播一样激情营销，语气亲切轻松，不要播音腔，不要机械朗读，带少量自然停顿和互动感。")));
        String v5_1 = p5.getExplicitLanguage();
        if (v5_1 != null) {
            v1_8.put("explicit_language", v5_1);
        }
        if (v1_8.length() > 0) {
            v4_3.put("additions", v1_8.toString());
        }
        v0_1.put("req_params", v4_3);
        String v4_6 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "toString(...)");
        return v4_6;
    }

    public void release()
    {
        okhttp3.l v0_0 = this.l;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.l = 0;
        this.k = 0;
        okhttp3.l v0_1 = this.f;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        if (v0_1 != null) {
            try {
                v0_1.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, this.q(2, 0, "{}"), 0, 0, 3, 0));
                v0_1.close(1000, "release");
                return;
            } catch (Exception) {
                v0_1.cancel();
            }
        }
        return;
    }

    public final String s(String p3, com.yunke.tts.ITTSClient$TTSConfig p4)
    {
        String v2_0 = new org.json.JSONObject;
        v2_0();
        v2_0.put("event", 200);
        org.json.JSONObject v0_2 = new org.json.JSONObject();
        v0_2.put("text", p3);
        v0_2.put("speaker", p4.getSpeakerId());
        v2_0.put("req_params", v0_2);
        String v2_1 = v2_0.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "toString(...)");
        return v2_1;
    }

    public final void u()
    {
        timber.log.Timber$a v0_0 = this.l;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.l = 0;
        okhttp3.l v2_1 = this.f;
        if (v2_1 != null) {
            this.f = 0;
            this.g = 0;
            this.h = 0;
            try {
                v2_1.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, this.q(2, 0, "{}"), 0, 0, 3, 0));
                v2_1.close(1000, "idle timeout");
                return;
            } catch (timber.log.Timber$a v0_3) {
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.t(v0_3, "关闭连接异常", v1_2);
                v2_1.cancel();
                return;
            }
        } else {
            return;
        }
    }

    public final void v(byte[] p8, okhttp3.l p9)
    {
        if (p8.length >= 4) {
            Integer v8_13;
            java.nio.ByteBuffer v2 = java.nio.ByteBuffer.wrap(p8).order(java.nio.ByteOrder.BIG_ENDIAN);
            v2.get();
            Integer v8_1 = v2.get();
            byte[] v9_7 = (((v8_1 & 255) >> 4) & 15);
            int v3_4 = (((v2.get() & 255) >> 4) & 15);
            v2.get();
            java.util.List v4_1 = 0;
            if ((v8_1 & 4) == 0) {
                v8_13 = 0;
            } else {
                v8_13 = 1;
            }
            if (v9_7 == 9) {
                if (v8_13 != null) {
                    Integer v8_14 = v2.getInt();
                    switch (v8_14) {
                        case 50:
                            java.util.List v7_11 = new byte[v2.getInt()];
                            v2.get(v7_11);
                            this.g = new String(v7_11, kotlin.text.c.b);
                            java.util.List v7_13 = timber.log.Timber.a.v("TTSWebSocketClient");
                            Integer v8_19 = this.g;
                            byte[] v9_18 = new StringBuilder();
                            v9_18.append("Connection started: ");
                            v9_18.append(v8_19);
                            byte[] v9_19 = new Object[0];
                            v7_13.a(v9_18.toString(), v9_19);
                            java.util.List v7_14 = this.h;
                            if (v7_14 != null) {
                                v7_14.complete(kotlin.l.a);
                            }
                            break;
                        case 51:
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
                            java.util.List v7_9 = new com.yunke.tts.VolcanTTSWebSocketClient$dispatchResponse$1;
                            v7_9(this);
                            this.C(v2, v7_9);
                            return;
                        case 52:
                            byte[] v9_15 = new Object[0];
                            timber.log.Timber.a.v("TTSWebSocketClient").a("Connection finished by server", v9_15);
                            this.z(0);
                            return;
                        default:
                            switch (v8_14) {
                                case 150:
                                    java.util.List v7_19 = new byte[v2.getInt()];
                                    v2.get(v7_19);
                                    java.util.List v7_20 = this.k;
                                    if (v7_20 != null) {
                                        java.util.List v7_21 = v7_20.e();
                                        if (v7_21 != null) {
                                            v7_21.invoke();
                                            return;
                                        }
                                    }
                                case 151:
                                case 153:
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
                                    java.util.List v7_17 = new com.yunke.tts.VolcanTTSWebSocketClient$dispatchResponse$2;
                                    v7_17(this);
                                    this.D(v2, v7_17);
                                    return;
                                case 152:
                                    java.util.List v7_15 = this.k;
                                    if (v7_15 != null) {
                                        java.util.List v7_16 = v7_15.d();
                                        if (v7_16 != null) {
                                            v7_16.invoke();
                                            return;
                                        }
                                    }
                                default:
                                    switch (v8_14) {
                                        case 350:
                                        case 351:
                                            java.util.List v7_1 = this.k;
                                            if ((v7_1 != null) && (v8_14 == 351)) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
                                                this.F(v2, v3_4, v7_1.g(), new com.yunke.tts.VolcanTTSWebSocketClient$dispatchResponse$3(v7_1));
                                                return;
                                            }
                                        case 352:
                                            Integer v8_2 = this.k;
                                            if (v8_2 != null) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
                                                this.B(v2, v3_4, v8_2.a(), v8_2.g(), new com.yunke.tts.VolcanTTSWebSocketClient$dispatchResponse$4(v8_2));
                                                return;
                                            }
                                        default:
                                    }
                            }
                    }
                }
            } else {
                if (v9_7 == 11) {
                    if ((v8_13 != null) && (v2.getInt() == 352)) {
                        java.util.List v7_2 = this.k;
                        if (v7_2 != null) {
                            Integer v8_5 = v2.getInt();
                            if ((v8_5 > null) && (v2.remaining() >= v8_5)) {
                                Integer v8_6 = new byte[v8_5];
                                v2.get(v8_6);
                            }
                            if (v2.remaining() >= 4) {
                                Integer v8_8 = v2.getInt();
                                if ((v8_8 > null) && (v2.remaining() >= v8_8)) {
                                    byte[] v9_10 = new byte[v8_8];
                                    v2.get(v9_10);
                                    if (v8_8 >= 100) {
                                        v7_2.a().add(v9_10);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if ((v9_7 == 15) && (v2.remaining() >= 4)) {
                        Integer v8_10 = v2.getInt();
                        if (v2.remaining() >= 4) {
                            v4_1 = v2.getInt();
                        }
                        if ((v4_1 <= null) || (v2.remaining() < v4_1)) {
                            int v0_2 = "Unknown error";
                        } else {
                            byte[] v9_13 = new byte[v4_1];
                            v2.get(v9_13);
                            v0_2 = new String(v9_13, kotlin.text.c.b);
                        }
                        java.util.List v7_4 = this.k;
                        if (v7_4 != null) {
                            java.util.List v7_5 = v7_4.c();
                            if (v7_5 != null) {
                                v7_5.invoke(Integer.valueOf(v8_10), v0_2);
                                return;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final Object w(kotlin.coroutines.c p11)
    {
        com.yunke.tts.VolcanTTSWebSocketClient$ensureConnected$1 v0_2;
        if (!(p11 instanceof com.yunke.tts.VolcanTTSWebSocketClient$ensureConnected$1)) {
            v0_2 = new com.yunke.tts.VolcanTTSWebSocketClient$ensureConnected$1(this, p11);
        } else {
            v0_2 = ((com.yunke.tts.VolcanTTSWebSocketClient$ensureConnected$1) p11);
            Object v1_2 = ((com.yunke.tts.VolcanTTSWebSocketClient$ensureConnected$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.VolcanTTSWebSocketClient$ensureConnected$1) p11).label = (v1_2 - -2147483648);
            }
        }
        kotlin.l v11_3;
        kotlin.l v10_1;
        kotlin.l v11_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        okhttp3.l v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v11_2);
                v11_3 = this.i;
                v0_2.L$0 = this;
                v0_2.L$1 = v11_3;
                v0_2.label = 1;
                if (v11_3.lock(0, v0_2) != v1_1) {
                    try {
                        okhttp3.l v2_4 = this.h;
                    } catch (kotlin.l v10_6) {
                        kotlin.l v11_1 = v10_6;
                        v10_1 = v11_3;
                    }
                    if ((v2_4 == null) || ((!v2_4.isCompleted()) || (this.f == null))) {
                        okhttp3.l v2_8 = java.util.UUID.randomUUID().toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "toString(...)");
                        kotlinx.coroutines.v v4_1 = kotlinx.coroutines.x.c(0, 1, 0);
                        this.h = v4_1;
                        this.d.y(new okhttp3.i$a().n("wss://openspeech.bytedance.com/api/v3/tts/bidirection").a("X-Api-App-Key", this.a).a("X-Api-Access-Key", this.b).a("X-Api-Resource-Id", this.c).a("X-Api-Connect-Id", v2_8).b(), this.m);
                        v0_2.L$0 = v11_3;
                        v0_2.L$1 = 0;
                        v0_2.label = 2;
                        if (v4_1.await(v0_2) != v1_1) {
                            v10_1 = v11_3;
                            v10_1.unlock(0);
                            v10_1 = kotlin.l.a;
                            return v10_1;
                        } else {
                            return v1_1;
                        }
                    } else {
                        v11_3.unlock(0);
                        return kotlin.l.a;
                    }
                }
            } else {
                if (v2_0 == 1) {
                    kotlin.l v10_3 = ((kotlinx.coroutines.sync.a) v0_2.L$1);
                    okhttp3.l v2_3 = ((com.yunke.tts.VolcanTTSWebSocketClient) v0_2.L$0);
                    kotlin.e.b(v11_2);
                    v11_3 = v10_3;
                    this = v2_3;
                } else {
                    if (v2_0 != 2) {
                        kotlin.l v10_8 = new IllegalStateException;
                        v10_8("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_8;
                    } else {
                        v10_1 = ((kotlinx.coroutines.sync.a) v0_2.L$0);
                        kotlin.e.b(v11_2);
                        v10_1.unlock(0);
                        v10_1 = kotlin.l.a;
                        return v10_1;
                    }
                }
            }
        } catch (kotlin.l v11_1) {
        }
        v10_1.unlock(0);
        throw v11_1;
    }

    public final void x(kotlinx.coroutines.l p8, com.yunke.tts.ITTSClient$TTSConfig p9, java.util.List p10, java.util.List p11, String p12)
    {
        byte[] v1 = this.A(p10);
        long v2 = this.t(v1, p9.getFormat(), p9.getSampleRate());
        Object v7_4 = new org.json.JSONObject;
        v7_4();
        v7_4.put("format", p9.getFormat());
        v7_4.put("sample_rate", p9.getSampleRate());
        v7_4.put("speech_rate", p9.getSpeechRate());
        v7_4.put("loudness_rate", p9.getLoudnessRate());
        String v4 = v7_4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "toString(...)");
        com.yunke.tts.ITTSClient$a v0_4 = new com.yunke.tts.ITTSClient$a(v1, v2, v4, p12, p11);
        if (p8.isActive()) {
            p8.resumeWith(kotlin.Result.constructor-impl(v0_4));
        }
        return;
    }

    public final String y()
    {
        return ((String) this.n.getValue());
    }

    public final void z(Throwable p4)
    {
        this.f = 0;
        this.g = 0;
        com.yunke.tts.VolcanTTSWebSocketClient$a v1_0 = this.l;
        if (v1_0 != null) {
            kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
        }
        this.l = 0;
        this.h = 0;
        com.yunke.tts.VolcanTTSWebSocketClient$a v1_1 = this.k;
        if (v1_1 != null) {
            this.k = 0;
            kotlinx.coroutines.l v3_1 = v1_1.b();
            if ((v3_1 != null) && (v3_1.isActive())) {
                if (p4 == null) {
                    p4 = new RuntimeException("WebSocket connection lost");
                }
                v3_1.resumeWith(kotlin.Result.constructor-impl(kotlin.e.a(p4)));
            }
        }
        return;
    }
}
