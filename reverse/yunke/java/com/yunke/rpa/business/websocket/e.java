package com.yunke.rpa.business.websocket;
public final class e extends okhttp3.m {
    public static final com.yunke.rpa.business.websocket.e m;
    public final kotlin.c a;
    public boolean b;
    public okhttp3.l c;
    public kotlinx.coroutines.u1 d;
    public kotlinx.coroutines.u1 e;
    public kotlinx.coroutines.u1 f;
    public kotlinx.coroutines.u1 g;
    public long h;
    public String i;
    public String j;
    public int k;
    public com.yunke.rpa.business.interaction.dataengine.d0 l;

    static e()
    {
        com.yunke.rpa.business.websocket.e.m = com.yunke.rpa.business.websocket.a.a;
        return;
    }

    public e()
    {
        this.a = kotlin.d.a(com.yunke.rpa.business.websocket.DYWebsocket$okHttpClient$2.INSTANCE);
        return;
    }

    public final void a(okhttp3.l p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "reason");
        int v4_2 = new Object[0];
        timber.log.Timber.a.a("onClosed", v4_2);
        com.yunke.rpa.business.websocket.k v2_3 = com.yunke.rpa.business.websocket.k.d;
        if (v2_3.c != 1) {
            v2_3.a(0);
            this.j();
            return;
        } else {
            v2_3.a(0);
            this.l();
            return;
        }
    }

    public final void b(okhttp3.l p1, int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "reason");
        int v2_3 = new Object[0];
        timber.log.Timber.a.a("onClosing", v2_3);
        com.yunke.rpa.business.websocket.k.d.a(3);
        this.j();
        return;
    }

    public final void c(okhttp3.l p7, Throwable p8, okhttp3.j p9)
    {
        String v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "t");
        String v1_0 = 0;
        if (p9 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p9.Q();
        }
        int v3_1 = new StringBuilder();
        v3_1.append("onFailure:");
        v3_1.append(p8);
        v3_1.append(", ");
        v3_1.append(v2_1);
        Object[] v5 = new Object[0];
        timber.log.Timber.a.t(p8, v3_1.toString(), v5);
        if (p9 != null) {
            v1_0 = p9.Q();
        }
        if (v1_0 != null) {
            String v9_1 = p9.Q();
            Object[] v8_1 = p8.getMessage();
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("连接出错：");
            v0_3.append(v9_1);
            v0_3.append(", ");
            v0_3.append(v8_1);
            Object[] v8_2 = v0_3.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v8_2, "message");
            h.a.a.setValue(v8_2);
        }
        com.yunke.rpa.business.websocket.k.d.a(0);
        try {
            p7.close(1000, "手动关闭");
            this.j();
            return;
        } catch (Exception v6_1) {
            Object[] v8_5 = new Object[0];
            timber.log.Timber.a.t(v6_1, "WebSocketListener :  onFailure close", v8_5);
            return;
        }
    }

    public final void d(okhttp3.l p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        int v0_3 = new StringBuilder();
        v0_3.append("WebSocketListener :  onMessage：");
        v0_3.append(p4);
        Object[] v1_0 = new Object[0];
        timber.log.Timber.a.k(v0_3.toString(), v1_0);
        this.h = System.currentTimeMillis();
        this.k = 0;
        this.g();
        return;
    }

    public final void e(okhttp3.l p5, okio.ByteString p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "bytes");
        String v1_1 = p6.size();
        int v2_2 = new StringBuilder();
        v2_2.append("WebSocketListener :  onMessage size：");
        v2_2.append(v1_1);
        Object[] v3_0 = new Object[0];
        timber.log.Timber.a.p(v2_2.toString(), v3_0);
        this.k = 0;
        this.h = System.currentTimeMillis();
        com.yunke.rpa.business.websocket.k v0_2 = com.yunke.rpa.business.websocket.k.d;
        v0_2.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "bytes");
        v0_2.b.setValue(p6);
        this.g();
        return;
    }

    public final void f(okhttp3.l p2, okhttp3.j p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "response");
        Object[] v3_2 = new Object[0];
        timber.log.Timber.a.a("onOpen", v3_2);
        this.g();
        com.yunke.rpa.business.websocket.k.d.a(2);
        return;
    }

    public final void g()
    {
        kotlinx.coroutines.u1 v0_0 = this.f;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        kotlinx.coroutines.u1 v0_1 = this.d;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        this.d = 0;
        return;
    }

    public final void h(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "ttwId");
        this.i = p9;
        this.j = p10;
        this.k = 0;
        int v0_3 = new Object[0];
        timber.log.Timber.a.a("start", v0_3);
        if (!this.b) {
            this.b = 1;
            kotlinx.coroutines.u1 v10_2 = this.e;
            if (v10_2 != null) {
                kotlinx.coroutines.u1$a.b(v10_2, 0, 1, 0);
            }
            this.e = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.DYWebsocket$listenNetworkState$1(this, 0), 3, 0);
            this.g = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.DYWebsocket$listenNetworkState$2(this, 0), 3, 0);
        }
        this.b = 1;
        this.i(0);
        return;
    }

    public final void i(boolean p2)
    {
        this.g();
        if (com.android.sdk.net.NetContext.Companion.get().isConnected()) {
            this.k(p2);
            return;
        } else {
            Object[] v2_2 = new Object[0];
            timber.log.Timber.a.r("Network.isConnected = false ", v2_2);
            return;
        }
    }

    public final void j()
    {
        if (this.b) {
            kotlinx.coroutines.u1 v0_3 = (this.k + 1);
            this.k = v0_3;
            if (v0_3 <= 50) {
                kotlinx.coroutines.u1 v0_4 = this.f;
                if (v0_4 != null) {
                    kotlinx.coroutines.u1$a.b(v0_4, 0, 1, 0);
                }
                this.f = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.DYWebsocket$delayReconnect$1(this, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void k(boolean p10)
    {
        com.yunke.rpa.business.websocket.DYWebsocket$realStartConnect$1 v6_0;
        Object[] v1_0 = com.yunke.rpa.business.websocket.k.d;
        String v2_0 = v1_0.c;
        kotlinx.coroutines.m0 v3_0 = timber.log.Timber.a;
        if (v2_0 == null) {
            v6_0 = "STATE_CLOSED";
        } else {
            if (v2_0 == 1) {
                v6_0 = "STATE_CONNECTING";
            } else {
                if (v2_0 == 2) {
                    v6_0 = "STATE_CONNECTED";
                } else {
                    if (v2_0 == 3) {
                        v6_0 = "STATE_CLOSING";
                    } else {
                        v6_0 = "error";
                    }
                }
            }
        }
        int v7_1 = new StringBuilder();
        v7_1.append("current ");
        v7_1.append(v6_0);
        int v8_1 = new Object[0];
        v3_0.a(v7_1.toString(), v8_1);
        if ((p10 != null) || ((v2_0 != 2) && (v2_0 != 1))) {
            kotlinx.coroutines.u1 v10_1 = new Object[0];
            v3_0.a("start connect", v10_1);
            kotlinx.coroutines.u1 v10_2 = this.i;
            if ((v10_2 != null) && (v10_2.length() != 0)) {
                kotlinx.coroutines.u1 v10_4 = this.j;
                if ((v10_4 != null) && (v10_4.length() != 0)) {
                    kotlinx.coroutines.u1 v10_6 = this.c;
                    if (v10_6 != null) {
                        v10_6.cancel();
                    }
                    v1_0.a(1);
                    kotlinx.coroutines.u1 v10_9 = new okhttp3.i$a();
                    String v2_4 = java.net.URLDecoder.decode(this.j);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "decode(...)");
                    kotlinx.coroutines.u1 v10_10 = v10_9.a("Cookie", v2_4);
                    Object[] v1_4 = java.net.URLDecoder.decode(this.i);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "decode(...)");
                    this.c = ((okhttp3.OkHttpClient) this.a.getValue()).y(v10_10.n(v1_4).b(), this);
                    this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.DYWebsocket$realStartConnect$1(this, 0), 3, 0);
                    return;
                }
            }
            Object[] v9_1 = new Object[0];
            v3_0.r("wss or ttwId is empty", v9_1);
            return;
        } else {
            return;
        }
    }

    public final void l()
    {
        this.k = 0;
        this.b = 0;
        this.g();
        Throwable v0_3 = this.e;
        if (v0_3 != null) {
            kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
        }
        Throwable v0_4 = this.c;
        if (v0_4 != null) {
            v0_4.cancel();
        }
        try {
            Throwable v0_1 = this.c;
        } catch (Throwable v0_2) {
            timber.log.Timber.a.s(v0_2);
            kotlinx.coroutines.u1 v5_1 = this.g;
            if (v5_1 != null) {
                kotlinx.coroutines.u1$a.b(v5_1, 0, 1, 0);
            }
            return;
        }
        if (v0_1 == null) {
        } else {
            v0_1.close(1000, "结束关闭");
        }
    }
}
