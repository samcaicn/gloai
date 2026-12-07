package com.yunke.home.ui.timbre;
public final class TimbrePreviewPlayer {
    public final j4.p a;
    public final j4.l b;
    public final j4.a c;
    public final android.content.Context d;
    public androidx.media3.exoplayer.ExoPlayer e;
    public final android.os.Handler f;
    public Runnable g;

    public TimbrePreviewPlayer(android.content.Context p2, j4.p p3, j4.l p4, j4.a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onProgress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onPlayingChanged");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onEnded");
        this.a = p3;
        this.b = p4;
        this.c = p5;
        this.d = p2.getApplicationContext();
        this.f = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final synthetic int a(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        return p0.j();
    }

    public static final synthetic int b(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        return p0.k();
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer c(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        return p0.e;
    }

    public static final synthetic j4.a d(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        return p0.c;
    }

    public static final synthetic j4.l e(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        return p0.b;
    }

    public static final synthetic j4.p f(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        return p0.a;
    }

    public static final synthetic android.os.Handler g(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        return p0.f;
    }

    public static final synthetic void h(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        p0.o();
        return;
    }

    public static final synthetic void i(com.yunke.home.ui.timbre.TimbrePreviewPlayer p0)
    {
        p0.q();
        return;
    }

    public final int j()
    {
        int v4_1 = this.e;
        long v0_0 = 0;
        if (v4_1 != 0) {
            int v4_2 = Long.valueOf(v4_1.getDuration());
            if (v4_2.longValue() <= 0) {
                v4_2 = 0;
            }
            if (v4_2 != 0) {
                v0_0 = v4_2.longValue();
            }
        }
        return ((int) (v0_0 / ((long) 1000)));
    }

    public final int k()
    {
        long v2_0;
        int v4_1 = this.e;
        if (v4_1 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v4_1.getCurrentPosition();
        }
        return ((int) (kotlin.ranges.a.e(v2_0, 0) / ((long) 1000)));
    }

    public final boolean l()
    {
        boolean v2_1 = this.e;
        if ((!v2_1) || (v2_1.isPlaying() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void m(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        this.p();
        try {
            timber.log.Timber$a v0_4 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.d).build();
            v0_4.setMediaItem(androidx.media3.common.MediaItem.fromUri(p3));
            v0_4.addListener(new com.yunke.home.ui.timbre.TimbrePreviewPlayer$play$1$1(v0_4, this));
            v0_4.prepare();
            v0_4.play();
            this.e = v0_4;
            return;
        } catch (Exception v3_3) {
            timber.log.Timber.a.s(v3_3);
            this.p();
            this.c.invoke();
            return;
        }
    }

    public final void n()
    {
        this.q();
        try {
            int v0_0 = this.e;
        } catch (Exception) {
            this.e = 0;
            return;
        }
        if (v0_0 == 0) {
            this.e = 0;
            return;
        } else {
            v0_0.release();
            this.e = 0;
            return;
        }
    }

    public final void o()
    {
        this.q();
        com.yunke.home.ui.timbre.TimbrePreviewPlayer$a v0_1 = new com.yunke.home.ui.timbre.TimbrePreviewPlayer$a(this);
        this.g = v0_1;
        android.os.Handler v1_1 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        v1_1.post(v0_1);
        return;
    }

    public final void p()
    {
        this.q();
        try {
            androidx.media3.exoplayer.ExoPlayer v0_0 = this.e;
        } catch (Exception) {
            this.b.invoke(Boolean.FALSE);
            this.a.invoke(Integer.valueOf(0), Integer.valueOf(this.j()));
            return;
        }
        if (v0_0 != null) {
            v0_0.stop();
        }
        androidx.media3.exoplayer.ExoPlayer v0_2 = this.e;
        if (v0_2 == null) {
            this.b.invoke(Boolean.FALSE);
            this.a.invoke(Integer.valueOf(0), Integer.valueOf(this.j()));
            return;
        } else {
            v0_2.clearMediaItems();
            this.b.invoke(Boolean.FALSE);
            this.a.invoke(Integer.valueOf(0), Integer.valueOf(this.j()));
            return;
        }
    }

    public final void q()
    {
        int v0_0 = this.g;
        if (v0_0 != 0) {
            this.f.removeCallbacks(v0_0);
        }
        this.g = 0;
        return;
    }
}
