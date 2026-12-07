package com.yunke.rpa.business.interaction.dataengine;
public final class o extends com.yunke.rpa.business.interaction.dataengine.x {
    public kotlinx.coroutines.u1 c;
    public kotlinx.coroutines.u1 d;
    public final com.yunke.rpa.data.d e;
    public String f;
    public final kotlin.c g;
    public final kotlin.c h;

    public o(long p2, String p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onReceiveMsgListCallback");
        super(p4, p5);
        super.e = new com.yunke.rpa.data.d();
        super.g = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$msgParser$2(p2, super));
        super.h = kotlin.d.a(new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$hookMsgParser$2(p2, super));
        return;
    }

    public static com.yunke.api.live.model.LiveLoginInfo d()
    {
        com.yunke.api.live.model.LiveLoginInfo v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        com.yunke.base.utils.JsonUtils v1_4 = com.yunke.api.live.model.LivePlatform.TIKTOK.getValue();
        Class v2_1 = new StringBuilder();
        v2_1.append("home_platform_login_info");
        v2_1.append(v1_4);
        com.yunke.api.live.model.LiveLoginInfo v0_1 = v0_7.b(v2_1.toString());
        if ((v0_1 != null) && (v0_1.length() != 0)) {
            return ((com.yunke.api.live.model.LiveLoginInfo) com.yunke.base.utils.JsonUtils.a.a(v0_1, com.yunke.api.live.model.LiveLoginInfo));
        } else {
            return 0;
        }
    }

    public final void a()
    {
        kotlinx.coroutines.u1 v0_0 = this.c;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        kotlinx.coroutines.u1 v0_7 = this.d;
        if (v0_7 != null) {
            kotlinx.coroutines.u1$a.b(v0_7, 0, 1, 0);
        }
        if (!com.yunke.api.live.d.a.a()) {
            com.yunke.api.live.YKDanmakuHookManager.Companion.getInstance().b();
            this.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$3(this, 0), 3, 0);
            this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4(this, 0), 3, 0);
            return;
        } else {
            this.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$1(this, 0), 3, 0);
            this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$2(this, 0), 3, 0);
            return;
        }
    }

    public final void b()
    {
        this.f = 0;
        kotlinx.coroutines.u1 v1_0 = this.d;
        if (v1_0 != null) {
            kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
        }
        this.d = 0;
        kotlinx.coroutines.u1 v1_1 = this.c;
        if (v1_1 != null) {
            kotlinx.coroutines.u1$a.b(v1_1, 0, 1, 0);
        }
        this.c = 0;
        return;
    }

    public final String c()
    {
        String v0_0 = this.f;
        if ((v0_0 == null) || (v0_0.length() == 0)) {
            String v0_1;
            String v0_4 = com.yunke.rpa.business.interaction.dataengine.o.d();
            if (v0_4 == null) {
                v0_1 = "";
            } else {
                v0_1 = v0_4.getName();
                if (v0_1 == null) {
                }
            }
            this.f = v0_1;
            Object[] v2_1 = new StringBuilder();
            v2_1.append("currentUserNickname:");
            v2_1.append(v0_1);
            Object[] v2_3 = new Object[0];
            timber.log.Timber.a.a(v2_1.toString(), v2_3);
        }
        return this.f;
    }
}
