package com.yunke.rpa.business.interaction.dataengine;
public final class o0 extends com.yunke.rpa.business.interaction.dataengine.x {
    public final com.yunke.rpa.data.h c;
    public final com.yunke.rpa.data.d d;
    public kotlinx.coroutines.u1 e;
    public kotlinx.coroutines.u1 f;
    public boolean g;
    public com.yunke.rpa.business.websocket.i h;
    public com.yunke.rpa.business.interaction.dataengine.i0 i;
    public final kotlin.c j;
    public final kotlin.c k;

    public o0(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.c = new com.yunke.rpa.data.h();
        super.d = new com.yunke.rpa.data.d();
        super.j = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$wssMsgParser$2(p4, p2, super));
        super.k = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$hookMsgParser$2(p2, super));
        return;
    }

    public final void a()
    {
        this.g = 1;
        com.yunke.api.live.d v1 = com.yunke.api.live.d.a;
        if (v1.a()) {
            String v2_7 = this.a;
            if ((v2_7 != null) && (v2_7.length() != 0)) {
                this.h = new com.yunke.rpa.business.websocket.i();
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$requestWssInfo$1(this, this.a, 0), 3, 0);
            } else {
                return;
            }
        }
        String v2_4 = this.e;
        if (v2_4 != null) {
            kotlinx.coroutines.u1$a.b(v2_4, 0, 1, 0);
        }
        String v2_5 = this.f;
        if (v2_5 != null) {
            kotlinx.coroutines.u1$a.b(v2_5, 0, 1, 0);
        }
        if (!v1.a()) {
            com.yunke.api.live.YKDanmakuHookManager.Companion.getInstance().b();
            this.e = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$2(this, 0), 3, 0);
            this.f = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$3(this, 0), 3, 0);
            return;
        } else {
            this.e = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$1(this, 0), 3, 0);
            return;
        }
    }

    public final void b()
    {
        this.g = 0;
        int v0_1 = this.h;
        if (v0_1 != 0) {
            v0_1.l();
        }
        this.h = 0;
        Throwable v1_5 = this.e;
        if (v1_5 != null) {
            kotlinx.coroutines.u1$a.b(v1_5, 0, 1, 0);
        }
        this.e = 0;
        Throwable v1_0 = this.f;
        if (v1_0 != null) {
            kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
        }
        this.f = 0;
        if (this.i != null) {
            try {
                com.yunke.base.YKAppContext.Companion.getContext().unregisterReceiver(this.i);
            } catch (Throwable v1_4) {
                timber.log.Timber.a.s(v1_4);
            }
        }
        this.i = 0;
        return;
    }
}
