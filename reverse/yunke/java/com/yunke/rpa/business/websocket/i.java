package com.yunke.rpa.business.websocket;
public final class i extends okhttp3.m {
    public final kotlin.c a;
    public boolean b;
    public okhttp3.l c;
    public kotlinx.coroutines.u1 d;
    public kotlinx.coroutines.u1 e;
    public kotlinx.coroutines.u1 f;
    public kotlinx.coroutines.u1 g;
    public kotlinx.coroutines.u1 h;
    public long i;
    public com.yunke.api.rpa.model.KSWssInfo j;
    public int k;

    public i()
    {
        this.a = kotlin.d.a(com.yunke.rpa.business.websocket.KSWebsocket$okHttpClient$2.INSTANCE);
        return;
    }

    public final void a(okhttp3.l p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "reason");
        int v4_2 = new Object[0];
        timber.log.Timber.a.a("onClosed", v4_2);
        com.yunke.rpa.business.websocket.k v2_4 = this.g;
        if (v2_4 != null) {
            kotlinx.coroutines.u1$a.b(v2_4, 0, 1, 0);
        }
        com.yunke.rpa.business.websocket.k v2_1 = com.yunke.rpa.business.websocket.k.d;
        if (v2_1.c != 1) {
            v2_1.a(0);
            this.j();
            return;
        } else {
            v2_1.a(0);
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
        int v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "t");
        String v1_0 = 0;
        if (p9 == null) {
            v2_2 = 0;
        } else {
            v2_2 = p9.Q();
        }
        int v3_1 = new StringBuilder();
        v3_1.append("onFailure:");
        v3_1.append(p8);
        v3_1.append(", ");
        v3_1.append(v2_2);
        Object[] v5 = new Object[0];
        timber.log.Timber.a.t(p8, v3_1.toString(), v5);
        StringBuilder v0_2 = this.g;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        if (p9 != null) {
            v1_0 = p9.Q();
        }
        if (v1_0 != null) {
            String v9_1 = p9.Q();
            Object[] v8_1 = p8.getMessage();
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("连接出错：");
            v0_4.append(v9_1);
            v0_4.append(", ");
            v0_4.append(v8_1);
            Object[] v8_2 = v0_4.toString();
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
        timber.log.Timber.a.p(v0_3.toString(), v1_0);
        this.i = System.currentTimeMillis();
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
        this.i = System.currentTimeMillis();
        com.yunke.rpa.business.websocket.k v0_2 = com.yunke.rpa.business.websocket.k.d;
        v0_2.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "bytes");
        v0_2.b.setValue(p6);
        this.g();
        return;
    }

    public final void f(okhttp3.l p9, okhttp3.j p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "response");
        int v10_10 = new Object[0];
        timber.log.Timber.a.a("onOpen", v10_10);
        kotlinx.coroutines.u1 v9_1 = AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$CSWebEnterRoom.newBuilder();
        int v10_1 = this.j;
        if (v10_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ksWssInfo");
            v10_1 = 0;
        }
        kotlinx.coroutines.u1 v9_3 = v9_1.setLiveStreamId(v10_1.getLiveStreamId());
        int v10_3 = this.j;
        if (v10_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ksWssInfo");
            v10_3 = 0;
        }
        kotlinx.coroutines.u1 v9_4 = v9_3.setPageId(v10_3.getPageId());
        int v10_5 = this.j;
        if (v10_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ksWssInfo");
            v10_5 = 0;
        }
        kotlinx.coroutines.u1 v9_6 = v9_4.setToken(v10_5.getToken()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_6, "build(...)");
        kotlinx.coroutines.u1 v9_11 = AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SocketMessage.newBuilder().setPayloadType(AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$PayloadType.CS_ENTER_ROOM).setPayload(((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$CSWebEnterRoom) v9_6).toByteString()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_11, "build(...)");
        int v10_9 = this.c;
        if (v10_9 != 0) {
            int v3_0 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SocketMessage) v9_11).toByteArray();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "toByteArray(...)");
            v10_9.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, v3_0, 0, 0, 3, 0));
        }
        this.g();
        com.yunke.rpa.business.websocket.k.d.a(2);
        kotlinx.coroutines.u1 v9_16 = this.g;
        if (v9_16 != null) {
            kotlinx.coroutines.u1$a.b(v9_16, 0, 1, 0);
        }
        this.g = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.KSWebsocket$startHeartTimer$1(this, 0), 3, 0);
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

    public final void h(com.yunke.api.rpa.model.KSWssInfo p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "ksWssResponse");
        this.j = p10;
        this.k = 0;
        int v1_1 = new Object[0];
        timber.log.Timber.a.a("start", v1_1);
        if (!this.b) {
            this.b = 1;
            kotlinx.coroutines.u1 v0_1 = this.e;
            if (v0_1 != null) {
                kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
            }
            this.e = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.KSWebsocket$listenNetworkState$1(this, 0), 3, 0);
            this.h = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.KSWebsocket$listenNetworkState$2(this, 0), 3, 0);
        }
        this.b = 1;
        this.i(0);
        return;
    }

    public final void i(boolean p4)
    {
        String v0_0 = this.g;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.g();
        if (com.android.sdk.net.NetContext.Companion.get().isConnected()) {
            this.k(p4);
            return;
        } else {
            Object[] v4_2 = new Object[0];
            timber.log.Timber.a.r("Network.isConnected = false ", v4_2);
            return;
        }
    }

    public final void j()
    {
        if (this.b) {
            kotlinx.coroutines.u1 v0_2 = this.g;
            if (v0_2 != null) {
                kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
            }
            kotlinx.coroutines.u1 v0_5 = (this.k + 1);
            this.k = v0_5;
            if (v0_5 <= 50) {
                kotlinx.coroutines.u1 v0_1 = this.f;
                if (v0_1 != null) {
                    kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
                }
                this.f = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.KSWebsocket$delayReconnect$1(this, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void k(boolean p11)
    {
        int v5_0;
        okhttp3.OkHttpClient v0_0 = com.yunke.rpa.business.websocket.k.d;
        Object[] v1_0 = v0_0.c;
        String v2_0 = timber.log.Timber.a;
        if (v1_0 == null) {
            v5_0 = "STATE_CLOSED";
        } else {
            if (v1_0 == 1) {
                v5_0 = "STATE_CONNECTING";
            } else {
                if (v1_0 == 2) {
                    v5_0 = "STATE_CONNECTED";
                } else {
                    if (v1_0 == 3) {
                        v5_0 = "STATE_CLOSING";
                    } else {
                        v5_0 = "error";
                    }
                }
            }
        }
        int v6_1 = new StringBuilder();
        v6_1.append("current ");
        v6_1.append(v5_0);
        com.yunke.rpa.business.websocket.KSWebsocket$realStartConnect$1 v7_1 = new Object[0];
        v2_0.a(v6_1.toString(), v7_1);
        if ((p11 != null) || ((v1_0 != 2) && (v1_0 != 1))) {
            Object[] v1_2 = new StringBuilder();
            v1_2.append("start connect, force:");
            v1_2.append(p11);
            Object[] v1_3 = new Object[0];
            v2_0.a(v1_2.toString(), v1_3);
            kotlinx.coroutines.u1 v11_2 = this.j;
            if (v11_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ksWssInfo");
                v11_2 = 0;
            }
            if (v11_2.getWss().length() != 0) {
                kotlinx.coroutines.u1 v11_5 = this.c;
                if (v11_5 != null) {
                    v11_5.cancel();
                }
                v0_0.a(1);
                kotlinx.coroutines.u1 v11_7 = new okhttp3.i$a();
                okhttp3.OkHttpClient v0_1 = this.j;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ksWssInfo");
                    v0_1 = 0;
                }
                this.c = ((okhttp3.OkHttpClient) this.a.getValue()).y(v11_7.n(v0_1.getWss()).b(), this);
                this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.websocket.KSWebsocket$realStartConnect$1(this, 0), 3, 0);
                return;
            } else {
                Object[] v10_1 = new Object[0];
                v2_0.r("wss is empty", v10_1);
                return;
            }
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
            kotlinx.coroutines.u1 v5_1 = this.h;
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
