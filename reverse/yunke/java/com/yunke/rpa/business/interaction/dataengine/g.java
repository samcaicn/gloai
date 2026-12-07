package com.yunke.rpa.business.interaction.dataengine;
public final class g extends com.yunke.rpa.business.interaction.dataengine.x {
    public kotlinx.coroutines.u1 c;
    public kotlinx.coroutines.u1 d;
    public final com.yunke.rpa.data.d e;
    public final kotlin.c f;

    public g(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.e = new com.yunke.rpa.data.d();
        super.f = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$msgParser$2(p2, super));
        return;
    }

    public final void a()
    {
        this.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$1(this, 0), 3, 0);
        this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2(this, 0), 3, 0);
        return;
    }

    public final void b()
    {
        kotlinx.coroutines.u1 v0 = this.c;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        kotlinx.coroutines.u1 v3_1 = this.d;
        if (v3_1 != null) {
            kotlinx.coroutines.u1$a.b(v3_1, 0, 1, 0);
        }
        return;
    }
}
