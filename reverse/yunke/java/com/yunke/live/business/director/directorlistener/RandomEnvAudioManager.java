package com.yunke.live.business.director.directorlistener;
public final class RandomEnvAudioManager implements com.yunke.live.business.g {
    public static final com.yunke.live.business.director.directorlistener.RandomEnvAudioManager$Companion Companion;
    public final java.util.List a;
    public com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer b;
    public kotlinx.coroutines.u1 c;
    public final kotlinx.coroutines.m0 d;

    static RandomEnvAudioManager()
    {
        com.yunke.live.business.director.directorlistener.RandomEnvAudioManager.Companion = new com.yunke.live.business.director.directorlistener.RandomEnvAudioManager$Companion(0);
        return;
    }

    public RandomEnvAudioManager()
    {
        this.a = kotlin.collections.o.m(new String[] {"https://yk-livem-cdn.yunkecn.com/livescript/20250702/273B0143CE5045FDB0039E1282A8A121/d5a5b3dd1ccb90d30360f0c068fd43fc.mp3", "https://yk-livem-cdn.yunkecn.com/livescript/20250702/273B0143CE5045FDB0039E1282A8A121/1b71a228d39c3ee41bd6c205f3097fed.mp3", "https://yk-livem-cdn.yunkecn.com/livescript/20250702/273B0143CE5045FDB0039E1282A8A121/48642b8f99cec17ca6a479867c37865b.mp3", "https://yk-livem-cdn.yunkecn.com/livescript/20250702/273B0143CE5045FDB0039E1282A8A121/a4a9dad5e7823b3845e5e4239dee3cd4.mp3", "https://yk-livem-cdn.yunkecn.com/livescript/20250702/273B0143CE5045FDB0039E1282A8A121/0e26c5c849305d61fb6b6cadfc38d525.mp3"}));
        this.d = kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.b().plus(kotlinx.coroutines.m2.b(0, 1, 0)));
        return;
    }

    public static final synthetic long d(com.yunke.live.business.director.directorlistener.RandomEnvAudioManager p2)
    {
        return p2.i();
    }

    public static final synthetic com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer e(com.yunke.live.business.director.directorlistener.RandomEnvAudioManager p0)
    {
        return p0.b;
    }

    public static final synthetic void f(com.yunke.live.business.director.directorlistener.RandomEnvAudioManager p0)
    {
        p0.j();
        return;
    }

    public static final synthetic void g(com.yunke.live.business.director.directorlistener.RandomEnvAudioManager p0, com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer p1)
    {
        p0.b = p1;
        return;
    }

    public void a()
    {
        try {
            Object[] v3 = new Object[0];
            timber.log.Timber.a.a("RandomEnvAudioManager: 开始随机环境音播放", v3);
            this.k();
            return;
        } catch (Exception v4_1) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.f(v4_1, "RandomEnvAudioManager: 启动随机环境音播放失败", v0_1);
            return;
        }
    }

    public void b(com.yunke.live.business.b p1, com.yunke.live.model.info.ProgramInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "programManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programInfo");
        return;
    }

    public void c()
    {
        try {
            Object[] v3 = new Object[0];
            timber.log.Timber.a.a("RandomEnvAudioManager: 停止随机环境音播放", v3);
            this.h();
            return;
        } catch (Exception v4_1) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.f(v4_1, "RandomEnvAudioManager: 停止随机环境音播放失败", v0_1);
            return;
        }
    }

    public final void h()
    {
        Object[] v3 = new Object[0];
        timber.log.Timber.a.a("RandomEnvAudioManager: 销毁随机环境音管理器", v3);
        this.l();
        timber.log.Timber$a v1_3 = this.b;
        if (v1_3 != null) {
            v1_3.stopPlay();
        }
        this.b = 0;
        kotlinx.coroutines.n0.c(this.d, 0, 1, 0);
        return;
    }

    public final long i()
    {
        return kotlin.random.Random.Default.nextLong(30000, 180001);
    }

    public final void j()
    {
        try {
            if (this.a.isEmpty()) {
                return;
            } else {
                timber.log.Timber$a v1_2 = kotlin.random.Random.Default.nextInt(this.a.size());
                String v2_4 = ((String) this.a.get(v1_2));
                int v4_1 = new StringBuilder();
                v4_1.append("RandomEnvAudioManager: 播放随机环境音 (索引: ");
                v4_1.append(v1_2);
                v4_1.append(")");
                int v4_2 = new Object[0];
                timber.log.Timber.a.a(v4_1.toString(), v4_2);
                timber.log.Timber$a v1_7 = new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer(kotlin.collections.n.e(v2_4), 0, 2, 0);
                this.b = v1_7;
                v1_7.a();
                return;
            }
        } catch (Exception v6_1) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.f(v6_1, "RandomEnvAudioManager: 播放随机音频失败", v0_1);
            return;
        }
    }

    public final void k()
    {
        this.l();
        this.c = kotlinx.coroutines.g.b(this.d, 0, 0, new com.yunke.live.business.director.directorlistener.RandomEnvAudioManager$startRandomPlayTask$1(this, 0), 3, 0);
        return;
    }

    public final void l()
    {
        kotlinx.coroutines.u1 v0 = this.c;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.c = 0;
        return;
    }
}
