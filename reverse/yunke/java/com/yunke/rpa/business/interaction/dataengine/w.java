package com.yunke.rpa.business.interaction.dataengine;
public final class w extends com.yunke.rpa.business.interaction.dataengine.x {
    public kotlinx.coroutines.u1 c;
    public final com.yunke.rpa.data.d d;
    public final kotlin.c e;

    public w(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.d = new com.yunke.rpa.data.d();
        super.e = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$msgParser$2(p2, super));
        return;
    }

    public final void a()
    {
        if (!com.yunke.api.live.d.a.a()) {
            com.yunke.api.live.YKDanmakuHookManager.Companion.getInstance().b();
            this.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$2(this, 0), 3, 0);
            return;
        } else {
            this.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$1(this, 0), 3, 0);
            return;
        }
    }

    public final void b()
    {
        kotlinx.coroutines.u1 v0 = this.c;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.c = 0;
        return;
    }
}
