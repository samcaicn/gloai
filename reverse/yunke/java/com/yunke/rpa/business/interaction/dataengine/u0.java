package com.yunke.rpa.business.interaction.dataengine;
public final class u0 extends com.yunke.rpa.business.interaction.dataengine.x {
    public kotlinx.coroutines.u1 c;
    public final com.yunke.rpa.data.d d;
    public final kotlin.c e;

    public u0(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.d = new com.yunke.rpa.data.d();
        super.e = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$msgParser$2(p2, super));
        return;
    }

    public final void a()
    {
        com.yunke.rpa.business.scripts.mt.f.a.setValue(0);
        this.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$start$1(this, 0), 3, 0);
        return;
    }

    public final void b()
    {
        kotlinx.coroutines.u1 v2_1 = this.c;
        if (v2_1 != null) {
            kotlinx.coroutines.u1$a.b(v2_1, 0, 1, 0);
        }
        return;
    }
}
