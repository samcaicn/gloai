package com.yunke.home.ui.voicebank.player;
public final class SimpleAudioPlayer {
    public final com.android.lib.base.fragment.BaseFragment a;
    public com.yunke.home.ui.voicebank.player.c b;
    public final kotlin.c c;
    public boolean d;
    public String e;
    public final kotlin.c f;

    public SimpleAudioPlayer(com.android.lib.base.fragment.BaseFragment p2, com.yunke.home.ui.voicebank.player.c p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        this.a = p2;
        this.b = p3;
        this.c = kotlin.d.a(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$mediaPlayer$2.INSTANCE);
        this.e = "";
        p2.getLifecycle().addObserver(new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$1(this));
        this.f = kotlin.d.a(new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$handler$2(this));
        return;
    }

    public synthetic SimpleAudioPlayer(com.android.lib.base.fragment.BaseFragment p1, com.yunke.home.ui.voicebank.player.c p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static final synthetic android.os.Handler a(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0)
    {
        return p0.h();
    }

    public static final synthetic android.media.MediaPlayer b(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0)
    {
        return p0.i();
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.c c(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0)
    {
        return p0.b;
    }

    public static final synthetic String d(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0)
    {
        return p0.e;
    }

    public static final synthetic boolean e(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0)
    {
        return p0.d;
    }

    public static final synthetic void f(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0, com.yunke.home.ui.voicebank.player.c p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void g(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0, boolean p1)
    {
        p0.d = p1;
        return;
    }

    public static synthetic void l(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0, String p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.k(p1, p2);
        return;
    }

    public final android.os.Handler h()
    {
        return ((android.os.Handler) this.f.getValue());
    }

    public final android.media.MediaPlayer i()
    {
        return ((android.media.MediaPlayer) this.c.getValue());
    }

    public final void j()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$pause$1(this, 0), 2, 0);
        return;
    }

    public final void k(String p8, Integer p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        this.e = p8;
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$play$1(this, p8, p9, 0), 2, 0);
        return;
    }

    public final void m(String p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$seekToAndPlay$1(this, p8, p9, 0), 3, 0);
        return;
    }

    public final void n()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$stop$1(this, 0), 2, 0);
        return;
    }
}
