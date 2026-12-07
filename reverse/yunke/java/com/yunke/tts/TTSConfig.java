package com.yunke.tts;
public final class TTSConfig {
    public static final com.yunke.tts.TTSConfig a;
    public static volatile android.content.Context b;

    static TTSConfig()
    {
        com.yunke.tts.TTSConfig.a = new com.yunke.tts.TTSConfig();
        return;
    }

    private TTSConfig()
    {
        return;
    }

    public static synthetic com.yunke.tts.LiveBroadcastTTSManager b(com.yunke.tts.TTSConfig p17, android.content.Context p18, String p19, String p20, String p21, String p22, String p23, int p24, String p25, Integer p26, long p27, long p29, com.yunke.tts.ITTSAudioPlayer$a p31, int p32, Object p33)
    {
        int v9;
        if ((p32 & 64) == 0) {
            v9 = p24;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p32 & 128) == 0) {
            v10 = p25;
        } else {
            v10 = 0;
        }
        Integer v11;
        if ((p32 & 256) == 0) {
            v11 = p26;
        } else {
            v11 = 0;
        }
        long v12;
        if ((p32 & 512) == 0) {
            v12 = p27;
        } else {
            v12 = 300;
        }
        long v14;
        if ((p32 & 1024) == 0) {
            v14 = p29;
        } else {
            v14 = 800;
        }
        String v7;
        com.yunke.tts.ITTSAudioPlayer$a v16;
        String v5;
        String v8;
        android.content.Context v3_2;
        String v6;
        com.yunke.tts.TTSConfig v2_0;
        String v4;
        if ((p32 & 2048) == 0) {
            v16 = p31;
            v2_0 = p17;
            v3_2 = p18;
            v4 = p19;
            v5 = p20;
            v6 = p21;
            v7 = p22;
            v8 = p23;
        } else {
            v16 = 0;
            v3_2 = p18;
            v4 = p19;
            v5 = p20;
            v6 = p21;
            v7 = p22;
            v8 = p23;
            v2_0 = p17;
        }
        return v2_0.a(v3_2, v4, v5, v6, v7, v8, v9, v10, v11, v12, v14, v16);
    }

    public static final void l(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        com.yunke.tts.TTSConfig.b = p1.getApplicationContext();
        return;
    }

    public final com.yunke.tts.LiveBroadcastTTSManager a(android.content.Context p1, String p2, String p3, String p4, String p5, String p6, int p7, String p8, Integer p9, long p10, long p12, com.yunke.tts.ITTSAudioPlayer$a p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "accessToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "resourceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "version");
        com.yunke.tts.LiveBroadcastTTSManager v0_2 = new com.yunke.tts.LiveBroadcastTTSManager$a;
        v0_2(p1);
        return v0_2.c(p2).b(p3).j(p4).h(p5).l(p6).k(p7).e(p8).f(p9).i(p10).g(p12).d(p14).a();
    }

    public final long c(Long p1)
    {
        if (p1 == null) {
            return this.h();
        } else {
            return p1.longValue();
        }
    }

    public final long d(Long p1)
    {
        if (p1 == null) {
            return this.i();
        } else {
            return p1.longValue();
        }
    }

    public final android.content.Context e()
    {
        return com.yunke.tts.TTSConfig.b;
    }

    public final long f()
    {
        return this.k().getLong("fade_in_duration_ms", 300);
    }

    public final long g()
    {
        return this.k().getLong("fade_out_duration_ms", 300);
    }

    public final long h()
    {
        return this.k().getLong("interrupt_pause_after_ms", 1000);
    }

    public final long i()
    {
        return this.k().getLong("interrupt_pause_before_ms", 500);
    }

    public final com.yunke.tts.TTSConfig$InterruptTransitionMode j()
    {
        Object v0_0 = com.yunke.tts.TTSConfig$InterruptTransitionMode.NATURAL;
        int v3_2 = this.k().getInt("interrupt_transition_mode", v0_0.ordinal());
        kotlin.enums.a v1_1 = com.yunke.tts.TTSConfig$InterruptTransitionMode.getEntries();
        if ((v3_2 >= 0) && (v3_2 < v1_1.size())) {
            v0_0 = v1_1.get(v3_2);
        }
        return ((com.yunke.tts.TTSConfig$InterruptTransitionMode) v0_0);
    }

    public final android.content.SharedPreferences k()
    {
        IllegalStateException v2_0 = com.yunke.tts.TTSConfig.b;
        if (v2_0 == null) {
            IllegalStateException v2_1 = new IllegalStateException;
            v2_1("TTSConfig.init(context) must be called before use");
            throw v2_1;
        } else {
            IllegalStateException v2_2 = v2_0.getSharedPreferences("tts_config_prefs", 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getSharedPreferences(...)");
            return v2_2;
        }
    }
}
