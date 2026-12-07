package com.yunke.rpa.business.interaction.dataengine;
public final class g0 extends com.yunke.rpa.business.interaction.dataengine.x {
    public final com.yunke.rpa.data.d c;
    public kotlinx.coroutines.u1 d;
    public final kotlin.c e;

    public g0(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.c = new com.yunke.rpa.data.d();
        super.e = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.DyRPAInteractionDataEngine$msgParser$2(p2, super));
        return;
    }

    public final void a()
    {
        if (!com.yunke.api.live.d.a.a()) {
            com.yunke.api.live.YKDanmakuHookManager.Companion.getInstance().b();
            this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.DyRPAInteractionDataEngine$start$1(this, 0), 3, 0);
            return;
        } else {
            com.yunke.rpa.business.scripts.douyin.k.a = this;
            return;
        }
    }

    public final void b()
    {
        if (!com.yunke.api.live.d.a.a()) {
            kotlinx.coroutines.u1 v0_2 = this.d;
            if (v0_2 != null) {
                kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
            }
            this.d = 0;
            return;
        } else {
            com.yunke.rpa.business.scripts.douyin.k.a = 0;
            return;
        }
    }

    public final void c(com.android.lib.base.utils.g p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "message");
        if (p8.b()) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.DyRPAInteractionDataEngine$onChanged$1(this, p8, 0), 3, 0);
        }
        return;
    }
}
