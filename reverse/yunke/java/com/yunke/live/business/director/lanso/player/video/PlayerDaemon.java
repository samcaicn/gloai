package com.yunke.live.business.director.lanso.player.video;
public final class PlayerDaemon {
    public static final com.yunke.live.business.director.lanso.player.video.PlayerDaemon$Companion Companion;
    public final j4.a a;
    public final long b;
    public android.os.Handler c;
    public final Runnable d;

    static PlayerDaemon()
    {
        com.yunke.live.business.director.lanso.player.video.PlayerDaemon.Companion = new com.yunke.live.business.director.lanso.player.video.PlayerDaemon$Companion(0);
        return;
    }

    public PlayerDaemon(j4.a p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onResume");
        this.a = p2;
        this.b = p3;
        this.d = new com.yunke.live.business.director.lanso.player.video.c(this);
        return;
    }

    public static synthetic void a(com.yunke.live.business.director.lanso.player.video.PlayerDaemon p0)
    {
        com.yunke.live.business.director.lanso.player.video.PlayerDaemon.c(p0);
        return;
    }

    public static final void c(com.yunke.live.business.director.lanso.player.video.PlayerDaemon p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        Object[] v3 = new Object[0];
        timber.log.Timber.a.v("PlayerDaemon").r("播放器缓冲超时，开始执行恢复操作", v3);
        try {
            p5.a.invoke();
            return;
        } catch (Exception v5_2) {
            Object[] v1_0 = new Object[0];
            timber.log.Timber.a.v("PlayerDaemon").f(v5_2, "执行恢复操作时发生异常", v1_0);
            return;
        }
    }

    public final void b()
    {
        this.e();
        this.c = 0;
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.v("PlayerDaemon").a("播放器守护进程已销毁", v0_3);
        return;
    }

    public final void d()
    {
        if (this.c == null) {
            this.c = new android.os.Handler(android.os.Looper.getMainLooper());
        }
        this.e();
        android.os.Handler v0_1 = timber.log.Timber.a.v("PlayerDaemon");
        Runnable v1_0 = this.b;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("开始监控播放器缓冲状态，超时时间: ");
        v3_1.append(v1_0);
        v3_1.append("ms");
        long v2_1 = new Object[0];
        v0_1.a(v3_1.toString(), v2_1);
        android.os.Handler v0_3 = this.c;
        if (v0_3 != null) {
            v0_3.postDelayed(this.d, this.b);
        }
        return;
    }

    public final void e()
    {
        android.os.Handler v0 = this.c;
        if (v0 != null) {
            v0.removeCallbacks(this.d);
        }
        return;
    }
}
