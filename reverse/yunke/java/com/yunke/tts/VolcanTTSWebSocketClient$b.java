package com.yunke.tts;
public final class VolcanTTSWebSocketClient$b extends okhttp3.m {
    public final synthetic com.yunke.tts.VolcanTTSWebSocketClient a;

    public VolcanTTSWebSocketClient$b(com.yunke.tts.VolcanTTSWebSocketClient p1)
    {
        this.a = p1;
        return;
    }

    public void a(okhttp3.l p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "reason");
        int v3_4 = timber.log.Timber.a.v("TTSWebSocketClient");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("WebSocket closed: ");
        v0_3.append(p4);
        v0_3.append(" ");
        v0_3.append(p5);
        Object[] v5_2 = new Object[0];
        v3_4.a(v0_3.toString(), v5_2);
        com.yunke.tts.VolcanTTSWebSocketClient.i(this.a, 0);
        return;
    }

    public void c(okhttp3.l p4, Throwable p5, okhttp3.j p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "t");
        if (!(p5 instanceof java.net.SocketTimeoutException)) {
            Object[] v6_1 = new Object[0];
            timber.log.Timber.a.t(p5, "WebSocket连接失败", v6_1);
        } else {
            timber.log.Timber$a v4_6 = p5.getMessage();
            if ((v4_6 == null) || (kotlin.text.StringsKt__StringsKt.K(v4_6, "pong", 0, 2, 0) != 1)) {
            } else {
                timber.log.Timber.a.t(p5, "WebSocket 保活超时(未在 %ds 内收到 pong)，可能为网络或服务端延迟", new Object[] {Long.valueOf(30)}));
            }
        }
        com.yunke.tts.VolcanTTSWebSocketClient.i(this.a, p5);
        return;
    }

    public void d(okhttp3.l p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        timber.log.Timber$b v1_3 = timber.log.Timber.a.v("TTSWebSocketClient");
        String v2_4 = new StringBuilder();
        v2_4.append("onMessage:");
        v2_4.append(p3);
        Object[] v3_2 = new Object[0];
        v1_3.k(v2_4.toString(), v3_2);
        return;
    }

    public void e(okhttp3.l p3, okio.ByteString p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "bytes");
        try {
            com.yunke.tts.VolcanTTSWebSocketClient.c(this.a, p4.toByteArray(), p3);
            return;
        } catch (int v3_4) {
            kotlin.Result$Companion v0_2 = new Object[0];
            timber.log.Timber.a.f(v3_4, "解析WebSocket响应错误", v0_2);
            kotlinx.coroutines.l v4_3 = com.yunke.tts.VolcanTTSWebSocketClient.f(this.a);
            if (v4_3 != null) {
                kotlin.Result$Companion v0_4 = v4_3.b();
                if (v0_4 != null) {
                    if (v0_4.isActive() == 1) {
                        kotlinx.coroutines.l v4_4 = v4_3.b();
                        if (v4_4 != null) {
                            v4_4.resumeWith(kotlin.Result.constructor-impl(kotlin.e.a(v3_4)));
                        }
                        com.yunke.tts.VolcanTTSWebSocketClient.n(this.a, 0);
                    }
                }
            }
            return;
        }
    }

    public void f(okhttp3.l p3, okhttp3.j p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "webSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "response");
        Object[] v0_4 = new Object[0];
        timber.log.Timber.a.v("TTSWebSocketClient").a("WebSocket connected", v0_4);
        com.yunke.tts.VolcanTTSWebSocketClient.o(this.a, p3);
        com.yunke.tts.VolcanTTSWebSocketClient.k(this.a, p3);
        return;
    }
}
