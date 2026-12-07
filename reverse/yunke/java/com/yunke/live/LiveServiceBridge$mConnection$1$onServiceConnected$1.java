package com.yunke.live;
public final class LiveServiceBridge$mConnection$1$onServiceConnected$1 extends k3.a$a {

    public LiveServiceBridge$mConnection$1$onServiceConnected$1()
    {
        return;
    }

    public void I(long p7)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStopLive$1(p7, 0), 3, 0);
        return;
    }

    public void g(String p8)
    {
        try {
            if (p8 != null) {
                int v7_4 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.a(p8, com.yunke.api.live.model.LiveInfo));
                if (v7_4 != 0) {
                    com.yunke.base.YKAppContext v0_5 = com.yunke.base.YKAppContext.Companion;
                    v0_5.getContext().getHomeUIService().e(v0_5.getContext(), v7_4);
                    return;
                }
            }
        } catch (com.yunke.base.YKAppContext v0_1) {
            timber.log.Timber.a.v("LiveServiceBridge").s(v0_1);
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$toLiveChecker$1(p8, 0), 3, 0);
            return;
        }
        return;
    }

    public void i(String p7)
    {
        if (p7 != null) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStartLive$1(p7, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public void r()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$toMainPage$1(0), 3, 0);
        return;
    }
}
