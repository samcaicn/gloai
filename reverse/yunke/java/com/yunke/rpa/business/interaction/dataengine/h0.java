package com.yunke.rpa.business.interaction.dataengine;
public final class h0 extends com.yunke.rpa.business.interaction.dataengine.x {
    public final com.yunke.rpa.data.d c;
    public final kotlin.c d;

    public h0(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.c = new com.yunke.rpa.data.d();
        super.d = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.FacebookRPAInteractionDataEngine$msgParser$2(p2, super));
        return;
    }

    public final void a()
    {
        com.yunke.rpa.business.scripts.facebook.d.b = 0;
        com.yunke.rpa.business.scripts.facebook.d.a = this;
        return;
    }

    public final void b()
    {
        com.yunke.rpa.business.scripts.facebook.d.b = 0;
        com.yunke.rpa.business.scripts.facebook.d.a = 0;
        return;
    }

    public final void c(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "content");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.FacebookRPAInteractionDataEngine$onBarrageChanged$1(this, p8, p9, 0), 3, 0);
        return;
    }
}
