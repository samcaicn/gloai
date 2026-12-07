package com.yunke.rpa.business.interaction.dataengine;
public final class d0 extends com.yunke.rpa.business.interaction.dataengine.x {
    public final com.yunke.rpa.data.h c;
    public final com.yunke.rpa.data.d d;
    public kotlinx.coroutines.u1 e;
    public kotlinx.coroutines.u1 f;
    public boolean g;
    public final kotlin.c h;

    public d0(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.c = new com.yunke.rpa.data.h();
        super.d = new com.yunke.rpa.data.d();
        super.h = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$msgParser$2(p2, super));
        return;
    }

    public final void a()
    {
        this.g = 1;
        kotlinx.coroutines.u1 v1_0 = this.a;
        if ((v1_0 != null) && (v1_0.length() != 0)) {
            com.yunke.rpa.business.websocket.e.m.l = this;
            this.e = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$requestWssInfo$1(this, this.a, 0), 3, 0);
            kotlinx.coroutines.u1 v1_2 = this.f;
            if (v1_2 != null) {
                kotlinx.coroutines.u1$a.b(v1_2, 0, 1, 0);
            }
            this.f = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$listenMessage$1(this, 0), 3, 0);
        }
        return;
    }

    public final void b()
    {
        this.g = 0;
        kotlinx.coroutines.u1 v0_1 = com.yunke.rpa.business.websocket.e.m;
        v0_1.l = 0;
        v0_1.l();
        kotlinx.coroutines.u1 v0_2 = this.e;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        kotlinx.coroutines.u1 v3_1 = this.f;
        if (v3_1 != null) {
            kotlinx.coroutines.u1$a.b(v3_1, 0, 1, 0);
        }
        return;
    }

    public final void c()
    {
        kotlinx.coroutines.u1 v0_0 = this.a;
        if ((v0_0 != null) && (v0_0.length() > 0)) {
            this.e = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$requestWssInfo$1(this, this.a, 0), 3, 0);
        }
        return;
    }
}
