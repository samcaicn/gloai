package com.yunke.helper.utils;
public final class AudioPlayerHelper {
    public static final int g = 8;
    private android.media.MediaPlayer a;
    private boolean b;
    private android.media.audiofx.Visualizer c;
    private kotlin.jvm.functions.Function1 d;
    private android.media.AudioManager e;
    private final android.media.AudioManager$OnAudioFocusChangeListener f;

    static AudioPlayerHelper()
    {
        return;
    }

    public AudioPlayerHelper()
    {
        this.f = new com.yunke.helper.utils.c(this);
        return;
    }

    public static synthetic void a(com.yunke.helper.utils.AudioPlayerHelper p0, int p1)
    {
        com.yunke.helper.utils.AudioPlayerHelper.h(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.helper.utils.AudioPlayerHelper p0, android.media.MediaPlayer p1)
    {
        com.yunke.helper.utils.AudioPlayerHelper.n(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.utils.AudioPlayerHelper p0, kotlin.jvm.functions.Function0 p1, android.media.MediaPlayer p2, android.media.MediaPlayer p3)
    {
        com.yunke.helper.utils.AudioPlayerHelper.o(p0, p1, p2, p3);
        return;
    }

    private final void d()
    {
        try {
            android.media.AudioManager v0 = this.e;
        } catch (Exception) {
            return;
        }
        if (v0 == null) {
            return;
        } else {
            v0.abandonAudioFocus(this.f);
            return;
        }
    }

    public static final synthetic float e(com.yunke.helper.utils.AudioPlayerHelper p0, byte[] p1)
    {
        return p0.g(p1);
    }

    public static final synthetic kotlin.jvm.functions.Function1 f(com.yunke.helper.utils.AudioPlayerHelper p0)
    {
        return p0.d;
    }

    private final float g(byte[] p6)
    {
        int v2 = 0;
        float v3_0 = 0;
        while (v2 < p6.length) {
            v3_0 += ((float) Math.abs(p6[v2]));
            v2++;
        }
        return kotlin.ranges.RangesKt.coerceIn(((v3_0 / ((float) p6.length)) / 1124073472), 0, 1065353216);
    }

    private static final void h(com.yunke.helper.utils.AudioPlayerHelper p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (((p2 == -2) || (p2 == -1)) && (p1.j())) {
            p1.k();
        }
        return;
    }

    public static synthetic void m(com.yunke.helper.utils.AudioPlayerHelper p0, java.io.File p1, kotlin.jvm.functions.Function0 p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.l(p1, p2);
        return;
    }

    private static final void n(com.yunke.helper.utils.AudioPlayerHelper p1, android.media.MediaPlayer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.s(p2.getAudioSessionId()).q();
        p2.start();
        return;
    }

    private static final void o(com.yunke.helper.utils.AudioPlayerHelper p0, kotlin.jvm.functions.Function0 p1, android.media.MediaPlayer p2, android.media.MediaPlayer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this_apply");
        void v0_1 = p0.d();
        if (p1 != 0) {
            p1.invoke();
        }
        void v0_2 = v0_1.p();
        p2.release();
        v0_2.a = 0;
        return;
    }

    private final void p()
    {
        int v0_0 = this.c;
        if (v0_0 != 0) {
            v0_0.setEnabled(0);
            v0_0.release();
        }
        this.c = 0;
        return;
    }

    private final void q()
    {
        try {
            if (this.e != null) {
                android.media.AudioManager v0_1 = this.e;
                if (v0_1 != null) {
                    v0_1.requestAudioFocus(this.f, 3, 2);
                }
            } else {
                android.media.AudioManager v0_3 = com.yunke.helper.UiApp.mContext.getSystemService("audio");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type android.media.AudioManager");
                this.e = ((android.media.AudioManager) v0_3);
            }
        } catch (Exception) {
        }
        return;
    }

    private final void s(int p5)
    {
        try {
            this.p();
            android.media.audiofx.Visualizer v0_1 = new android.media.audiofx.Visualizer(p5);
            v0_1.setCaptureSize(android.media.audiofx.Visualizer.getCaptureSizeRange()[1]);
            v0_1.setDataCaptureListener(new com.yunke.helper.utils.AudioPlayerHelper$setupVisualizer$1$1(this), (android.media.audiofx.Visualizer.getMaxCaptureRate() / 2), 1, 0);
            v0_1.setEnabled(1);
            this.c = v0_1;
            return;
        } catch (Exception) {
            this.c = 0;
            return;
        }
    }

    public final boolean i()
    {
        return this.b;
    }

    public final boolean j()
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isPlaying();
        }
    }

    public final void k()
    {
        int v0_0 = this.a;
        if ((v0_0 != 0) && (v0_0.isPlaying())) {
            this.d();
            v0_0.pause();
            this.b = 1;
            this.p();
        }
        return;
    }

    public final void l(java.io.File p2, kotlin.jvm.functions.Function0 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "file");
        if (this.a != null) {
            if (this.b) {
                this.q();
                int v2_9 = this.a;
                if (v2_9 != 0) {
                    v2_9.start();
                }
                int v2_2;
                int v2_1 = this.a;
                if (v2_1 == 0) {
                    v2_2 = 0;
                } else {
                    v2_2 = v2_1.getAudioSessionId();
                }
                this.s(v2_2);
                this.b = 0;
            }
            return;
        } else {
            android.media.MediaPlayer v0_3 = new android.media.MediaPlayer();
            v0_3.setDataSource(p2.getAbsolutePath());
            v0_3.setOnPreparedListener(new com.yunke.helper.utils.d(this));
            v0_3.setOnCompletionListener(new com.yunke.helper.utils.e(this, p3, v0_3));
            v0_3.prepareAsync();
            this.a = v0_3;
            return;
        }
    }

    public final void r(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.d = p2;
        return;
    }

    public final void t()
    {
        this.d();
        this.p();
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0.stop();
            v0_0.release();
        }
        this.a = 0;
        this.b = 0;
        return;
    }
}
