package com.yunke.tts;
public final class LiveBroadcastTTSManager$a {
    public final android.content.Context a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public com.yunke.tts.ITTSClient$TTSConfig g;
    public com.yunke.tts.ITTSClient$TransportType h;
    public com.yunke.tts.ITTSAudioPlayer$a i;
    public int j;
    public String k;
    public Integer l;
    public long m;
    public long n;

    public LiveBroadcastTTSManager$a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        this.a = p3;
        this.b = "";
        this.c = "";
        this.e = "";
        this.f = "";
        this.h = com.yunke.tts.ITTSClient$TransportType.WEBSOCKET;
        this.m = 300;
        this.n = 800;
        return;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager a()
    {
        if (kotlin.text.StringsKt__StringsKt.W(this.b)) {
            throw new IllegalArgumentException("App ID is required");
        } else {
            if (kotlin.text.StringsKt__StringsKt.W(this.c)) {
                throw new IllegalArgumentException("Access Key is required");
            } else {
                if (kotlin.text.StringsKt__StringsKt.W(this.e)) {
                    throw new IllegalArgumentException("Speaker ID is required");
                } else {
                    if (kotlin.text.StringsKt__StringsKt.W(this.f)) {
                        throw new IllegalArgumentException("Speaker version is required");
                    } else {
                        String v10_0;
                        android.content.Context v1_10 = this.g;
                        if (v1_10 != null) {
                            v10_0 = v1_10;
                        } else {
                            v10_0 = new com.yunke.tts.ITTSClient$TTSConfig(this.e, 0, 0, this.j, 0, 0, this.k, this.l, 0, 0, 0, 1846, 0);
                        }
                        android.content.Context v1_11 = this.d;
                        if (v1_11 == null) {
                            v1_11 = com.yunke.tts.g.a.b(this.h, 1, 0);
                        }
                        String v7_1 = v1_11;
                        android.content.Context v4_2 = this.a.getApplicationContext();
                        String v5_1 = this.b;
                        String v6_1 = this.c;
                        String v8_1 = this.e;
                        com.yunke.tts.ITTSClient$TransportType v11_1 = this.h;
                        String v9_1 = this.f;
                        com.yunke.tts.ITTSAudioPlayer$a v12_1 = this.i;
                        long v13_1 = this.m;
                        long v0_9 = this.n;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                        return new com.yunke.tts.LiveBroadcastTTSManager(v4_2, v5_1, v6_1, v7_1, v8_1, v9_1, v10_0, v11_1, v12_1, v13_1, v0_9, 0);
                    }
                }
            }
        }
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "accessKey");
        this.c = p2;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appId");
        this.b = p2;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a d(com.yunke.tts.ITTSAudioPlayer$a p1)
    {
        this.i = p1;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a e(String p3)
    {
        if ((p3 == 0) || (kotlin.text.StringsKt__StringsKt.W(p3))) {
            p3 = 0;
        }
        this.k = p3;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a f(Integer p3)
    {
        int v3_1;
        if (p3 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = Integer.valueOf(kotlin.ranges.a.l(p3.intValue(), 1, 5));
        }
        this.l = v3_1;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a g(long p1)
    {
        this.n = p1;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "resourceId");
        this.d = p2;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a i(long p1)
    {
        this.m = p1;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a j(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakerId");
        this.e = p2;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a k(int p1)
    {
        this.j = p1;
        return this;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager$a l(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakerVersion");
        this.f = p2;
        return this;
    }
}
