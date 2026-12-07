package com.yunke.live.business;
public final class d {
    public final com.yunke.live.business.a a;
    public final com.yunke.api.live.model.LiveInfo b;
    public com.yunke.live.business.director.directorlistener.b c;
    public com.yunke.live.business.director.directorlistener.c d;
    public com.yunke.live.business.director.directorlistener.a e;
    public com.yunke.live.business.director.directorlistener.RandomEnvAudioManager f;

    public d(com.yunke.live.business.a p2, com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "directorSystemManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final void a(com.yunke.api.live.model.LiveInfo p5)
    {
        if (p5.getShopCarRule() != null) {
            com.yunke.api.rpa.model.ShopCarRule v1 = p5.getShopCarRule();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1);
            com.yunke.live.business.director.directorlistener.ShopCarChangeManager v0_2 = new com.yunke.live.business.director.directorlistener.ShopCarChangeManager(p5, v1, System.currentTimeMillis());
            this.a.a(v0_2);
            this.e = v0_2;
        }
        return;
    }

    public final boolean b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        int v1_1 = this.e;
        if (v1_1 == 0) {
            return 0;
        } else {
            return v1_1.g(p2);
        }
    }

    public final void c()
    {
        com.yunke.live.business.a v1_5 = new Object[0];
        timber.log.Timber.a.a("listen", v1_5);
        if (!this.b.isLiveTask()) {
            com.yunke.live.business.director.directorlistener.c v0_1 = new com.yunke.live.business.director.directorlistener.c(this.b);
            this.a.a(v0_1);
            this.d = v0_1;
            return;
        } else {
            com.yunke.live.business.director.directorlistener.c v0_3 = new com.yunke.live.business.director.directorlistener.b(this.b);
            this.a.a(v0_3);
            this.c = v0_3;
            this.a(this.b);
            return;
        }
    }

    public final void d()
    {
        Object[] v0_0 = this.c;
        if (v0_0 != null) {
            this.a.f(v0_0);
        }
        this.c = 0;
        String v1_4 = this.d;
        if (v1_4 != null) {
            this.a.f(v1_4);
        }
        this.d = 0;
        String v1_0 = this.e;
        if (v1_0 != null) {
            this.a.f(v1_0);
        }
        this.e = 0;
        String v1_1 = this.f;
        if (v1_1 != null) {
            this.a.f(v1_1);
        }
        this.f = 0;
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.a("unListen", v0_2);
        return;
    }
}
