package com.yunke.live.business.director.lanso.player.video;
public abstract class BaseCustomExoPlayer {
    public static final com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$Companion Companion;
    public androidx.media3.exoplayer.ExoPlayer a;
    public final kotlin.c b;
    public volatile float c;
    public volatile float d;
    public volatile boolean e;
    public volatile float f;
    public volatile float g;
    public volatile long h;
    public kotlinx.coroutines.m0 i;
    public volatile boolean j;
    public long k;
    public long l;
    public volatile float m;

    static BaseCustomExoPlayer()
    {
        com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer.Companion = new com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$Companion(0);
        return;
    }

    public BaseCustomExoPlayer()
    {
        this.b = kotlin.d.a(com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$myInnerIoScope$2.INSTANCE);
        this.c = 1065353216;
        this.d = 1065353216;
        this.f = 1061997773;
        this.g = 1067030938;
        this.h = 10000;
        this.m = 1065353216;
        return;
    }

    public static final synthetic void a(com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer p0)
    {
        p0.m();
        return;
    }

    public static final synthetic Object b(com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer p0, kotlin.coroutines.c p1)
    {
        return p0.n(p1);
    }

    public final void c()
    {
        timber.log.Timber$b v0_0 = this.a;
        if (v0_0 != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(Thread.currentThread(), android.os.Looper.getMainLooper().getThread())) {
                try {
                    v0_0.setPlaybackParameters(new androidx.media3.common.PlaybackParameters(this.c, this.d));
                    timber.log.Timber$b v0_2 = timber.log.Timber.a.v("BaseCustomExoPlayer");
                    Object[] v3_2 = this.c;
                    Exception v9_1 = this.d;
                    StringBuilder v4_2 = new StringBuilder();
                    v4_2.append("应用播放参数成功 - 速度: ");
                    v4_2.append(v3_2);
                    v4_2.append("x, 音调: ");
                    v4_2.append(v9_1);
                    v4_2.append("x");
                    Object[] v3_4 = new Object[0];
                    v0_2.a(v4_2.toString(), v3_4);
                    return;
                } catch (timber.log.Timber$b v0_3) {
                    Object[] v1_1 = new Object[0];
                    timber.log.Timber.a.v("BaseCustomExoPlayer").f(v0_3, "应用播放参数失败", v1_1);
                    return;
                }
            } else {
                kotlinx.coroutines.g.b(this.i(), kotlinx.coroutines.x0.c(), 0, new com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$applyPlaybackParameters$1(this, v0_0, 0), 2, 0);
                return;
            }
        } else {
            return;
        }
    }

    public final float d()
    {
        return (((float) ((int) (((kotlin.random.Random.Default.nextFloat() * (this.g - this.f)) + this.f) * ((float) 100)))) / 1120403456);
    }

    public abstract int e();

    public final float f()
    {
        return this.d;
    }

    public final float g()
    {
        return this.c;
    }

    public abstract int h();

    public final kotlinx.coroutines.m0 i()
    {
        return ((kotlinx.coroutines.m0) this.b.getValue());
    }

    public com.yunke.api.live.model.VideoInfo j(int p1)
    {
        return 0;
    }

    public final androidx.media3.exoplayer.ExoPlayer k()
    {
        return this.a;
    }

    public boolean l()
    {
        boolean v2_1 = this.a;
        if ((!v2_1) || (v2_1.isPlaying() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void m()
    {
        try {
            int v0_0 = this.a;
        } catch (int v0_1) {
            timber.log.Timber.a.s(v0_1);
            this.a = 0;
            return;
        }
        if (v0_0 == 0) {
            this.a = 0;
            return;
        } else {
            v0_0.release();
            this.a = 0;
            return;
        }
    }

    public final Object n(kotlin.coroutines.c p15)
    {
        Object[] v0_4;
        if (!(p15 instanceof com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$runRandomSpeedLoop$1)) {
            v0_4 = new com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$runRandomSpeedLoop$1(this, p15);
        } else {
            v0_4 = ((com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$runRandomSpeedLoop$1) p15);
            String v1_3 = ((com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$runRandomSpeedLoop$1) p15).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$runRandomSpeedLoop$1) p15).label = (v1_3 - -2147483648);
            }
        }
        String v15_4;
        String v15_3 = v0_4.result;
        String v1_2 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$b v2_4 = v0_4.label;
        try {
            if (v2_4 == null) {
                kotlin.e.b(v15_3);
                this.j = 1;
                v15_4 = 0;
                while ((this.e) && (this.a != null)) {
                    if (!this.l()) {
                        v15_4++;
                        if ((v15_4 == 1) || ((v15_4 % 10) == 0)) {
                            timber.log.Timber$b v2_13 = timber.log.Timber.a.v("BaseCustomExoPlayer");
                            long v8_3 = new StringBuilder();
                            v8_3.append("播放器暂停，随机变速等待中... (第");
                            v8_3.append(v15_4);
                            v8_3.append("次)");
                            long v8_4 = new Object[0];
                            v2_13.a(v8_3.toString(), v8_4);
                        }
                    } else {
                        String v15_13 = this.d();
                        if (Math.abs((v15_13 - this.m)) <= 1008981770) {
                            timber.log.Timber$b v2_19 = timber.log.Timber.a.v("BaseCustomExoPlayer");
                            Object[] v7_5 = new StringBuilder();
                            v7_5.append("随机变速跳过微小变化: ");
                            v7_5.append(v15_13);
                            v7_5.append("x");
                            Object[] v7_6 = new Object[0];
                            v2_19.p(v7_5.toString(), v7_6);
                        } else {
                            if (this.q(v15_13)) {
                                this.m = v15_13;
                                long v8_8 = (this.k + 1);
                                this.k = v8_8;
                                if ((v8_8 % ((long) 10)) == 1) {
                                    timber.log.Timber$b v2_2 = timber.log.Timber.a.v("BaseCustomExoPlayer");
                                    long v8_1 = this.k;
                                    StringBuilder v10_1 = new StringBuilder();
                                    v10_1.append("随机变速切换到: ");
                                    v10_1.append(v15_13);
                                    v10_1.append("x (第");
                                    v10_1.append(v8_1);
                                    v10_1.append("次)");
                                    Object[] v7_0 = new Object[0];
                                    v2_2.a(v10_1.toString(), v7_0);
                                }
                            }
                        }
                        v15_4 = 0;
                    }
                    Object[] v7_1 = this.h;
                    v0_4.L$0 = this;
                    v0_4.I$0 = v15_4;
                    v0_4.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(v7_1, v0_4) == v1_2) {
                        return v1_2;
                    }
                }
                this.j = 0;
                String v15_12 = new Object[0];
                timber.log.Timber.a.v("BaseCustomExoPlayer").a("随机变速协程结束", v15_12);
            } else {
                if (v2_4 != 1) {
                    kotlin.l v14_3 = new IllegalStateException;
                    v14_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v14_3;
                } else {
                    kotlin.l v14_4 = v0_4.I$0;
                    timber.log.Timber$b v2_3 = ((com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer) v0_4.L$0);
                    try {
                        kotlin.e.b(v15_3);
                        v15_4 = v14_4;
                        this = v2_3;
                    } catch (kotlin.l v14_0) {
                        String v15_7 = timber.log.Timber.a;
                        Object[] v4_0 = new Object[0];
                        v15_7.v("BaseCustomExoPlayer").f(this, "随机变速协程异常", v4_0);
                        v2_3.j = 0;
                        String v15_8 = new Object[0];
                        v15_7.v("BaseCustomExoPlayer").a("随机变速协程结束", v15_8);
                    }
                }
            }
        } catch (kotlin.l v14_0) {
            v2_3.j = 0;
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.v("BaseCustomExoPlayer").a("随机变速协程结束", v0_2);
            throw this;
        }
        return kotlin.l.a;
    }

    public abstract boolean o(int p0, long p1);

    public void p(com.LanSongSDK.box.LSOCamLayer p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "lsoCamLayer");
        return;
    }

    public final boolean q(float p5)
    {
        if (p5 > 0) {
            if (this.a != null) {
                Object[] v0_9 = this.c;
                this.c = p5;
                this.c();
                int v4_2 = timber.log.Timber.a.v("BaseCustomExoPlayer");
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("播放速度变更：");
                v1_1.append(v0_9);
                v1_1.append("x -> ");
                v1_1.append(p5);
                v1_1.append("x");
                Object[] v0_3 = new Object[0];
                v4_2.k(v1_1.toString(), v0_3);
                return 1;
            } else {
                String v5_3 = new Object[0];
                timber.log.Timber.a.v("BaseCustomExoPlayer").r("设置播放速度失败：播放器未初始化", v5_3);
                return 0;
            }
        } else {
            int v4_7 = timber.log.Timber.a.v("BaseCustomExoPlayer");
            Object[] v0_6 = new StringBuilder();
            v0_6.append("设置播放速度失败：速度值无效 ");
            v0_6.append(p5);
            Object[] v0_7 = new Object[0];
            v4_7.r(v0_6.toString(), v0_7);
            return 0;
        }
    }

    public final void r(androidx.media3.exoplayer.ExoPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void s()
    {
        return;
    }

    public void t()
    {
        this.u();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$stopPlay$1(this, 0), 3, 0);
        kotlinx.coroutines.n0.c(this.i(), 0, 1, 0);
        return;
    }

    public final void u()
    {
        this.v(0);
        return;
    }

    public final void v(boolean p10)
    {
        if (this.e) {
            this.e = 0;
            this.j = 0;
            if (p10 == null) {
                timber.log.Timber$b v10_8 = this.i;
                if (v10_8 != null) {
                    kotlinx.coroutines.n0.c(v10_8, 0, 1, 0);
                }
                this.i = 0;
            }
            if (this.a != null) {
                this.m = 1065353216;
                this.q(1065353216);
            }
            long v3 = 0;
            if (this.k <= 0) {
                timber.log.Timber$b v10_4 = new Object[0];
                timber.log.Timber.a.v("BaseCustomExoPlayer").k("随机变速已停止，播放速度已恢复为正常", v10_4);
                return;
            } else {
                long v5_1 = (System.currentTimeMillis() - this.l);
                if (v5_1 > 0) {
                    v3 = (v5_1 / this.k);
                }
                timber.log.Timber$b v10_7 = timber.log.Timber.a.v("BaseCustomExoPlayer");
                String v1_2 = this.k;
                String v9_3 = new StringBuilder;
                v9_3();
                v9_3.append("随机变速已停止 - 总计切换: ");
                v9_3.append(v1_2);
                v9_3.append("次, 运行时长: ");
                v9_3.append(v5_1);
                v9_3.append("ms, 平均间隔: ");
                v9_3.append(v3);
                v9_3.append("ms");
                Object[] v0_3 = new Object[0];
                v10_7.k(v9_3.toString(), v0_3);
                return;
            }
        } else {
            return;
        }
    }
}
