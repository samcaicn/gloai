package com.yunke.live.business.director.liveplayer;
public final class InteractionPlayer implements c3.a {
    public c3.b a;
    public com.yunke.api.live.e b;
    public boolean c;

    public InteractionPlayer()
    {
        return;
    }

    public void a()
    {
        this.c = 0;
        String v1_0 = this.b;
        if (v1_0 != null) {
            v1_0.onStop();
        }
        this.b = 0;
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.k("onFinished", v0_1);
        return;
    }

    public void b()
    {
        this.c = 0;
        String v1_0 = this.b;
        if (v1_0 != null) {
            v1_0.onStop();
        }
        this.b = 0;
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.k("onDecodeFinished", v0_1);
        return;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final void d()
    {
        this.c = 0;
        try {
            int v0_1 = this.a;
        } catch (int v0_2) {
            timber.log.Timber.a.s(v0_2);
            this.a = 0;
            return;
        }
        if (v0_1 == 0) {
            this.a = 0;
            return;
        } else {
            v0_1.e();
            this.a = 0;
            return;
        }
    }

    public final void e(String p2, com.yunke.api.live.e p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        this.b = p3;
        this.c = 1;
        if (p3 != null) {
            p3.onStart();
        }
        this.f(p2);
        return;
    }

    public final void f(String p4)
    {
        com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$1 v1_2 = new StringBuilder();
        v1_2.append("startDecode:");
        v1_2.append(p4);
        v1_2.append(" ");
        com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$2 v2_1 = new Object[0];
        timber.log.Timber.a.k(v1_2.toString(), v2_1);
        c3.b v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.e();
        }
        this.a = 0;
        c3.b v0_4 = new c3.b(com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$1.INSTANCE, com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$2.INSTANCE, this);
        v0_4.c(p4);
        this.a = v0_4;
        com.yunke.live.YKLiveService.Companion.getInstance().getThreadPool().execute(this.a);
        return;
    }
}
