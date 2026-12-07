package com.yunke.rpa;
public final class YKRpaService {
    public static final com.yunke.rpa.YKRpaService$Companion Companion;
    private static final com.yunke.rpa.YKRpaService instance;
    private final kotlinx.coroutines.flow.q _debugWindowFlow;
    private final kotlinx.coroutines.flow.q _liveStateFlow;

    static YKRpaService()
    {
        com.yunke.rpa.YKRpaService.Companion = new com.yunke.rpa.YKRpaService$Companion(0);
        com.yunke.rpa.YKRpaService.instance = com.yunke.rpa.a.a;
        return;
    }

    public YKRpaService()
    {
        kotlinx.coroutines.flow.q v0_0 = Boolean.FALSE;
        this._liveStateFlow = kotlinx.coroutines.flow.z.a(v0_0);
        this._debugWindowFlow = kotlinx.coroutines.flow.z.a(v0_0);
        return;
    }

    public static final synthetic com.yunke.rpa.YKRpaService access$getInstance$cp()
    {
        return com.yunke.rpa.YKRpaService.instance;
    }

    public static final synthetic kotlinx.coroutines.flow.q access$get_debugWindowFlow$p(com.yunke.rpa.YKRpaService p0)
    {
        return p0._debugWindowFlow;
    }

    private final kotlinx.coroutines.flow.y getDebugWindowFlow()
    {
        return this._debugWindowFlow;
    }

    private final kotlinx.coroutines.flow.y getLiveStateFlow()
    {
        return this._liveStateFlow;
    }

    public final void changeGoodsExplain(com.yunke.api.live.model.LivePlatform p1, int p2, int p3, j4.a p4, j4.a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "livePlatform");
        com.yunke.rpa.business.d.d(p1, p2, p3, p4, p5);
        return;
    }

    public final void dismissDebugWindowOneTime()
    {
        com.yunke.rpa.business.d.a();
        return;
    }

    public final void init(android.app.Application p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "application");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.YKRpaService$init$1(this, 0), 3, 0);
        return;
    }

    public final boolean isDebugWindowShow()
    {
        return ((Boolean) this._debugWindowFlow.getValue()).booleanValue();
    }

    public final boolean isLiving()
    {
        return ((Boolean) this._liveStateFlow.getValue()).booleanValue();
    }

    public final void setLiving(boolean p2)
    {
        this._liveStateFlow.setValue(Boolean.valueOf(p2));
        if (!p2) {
            com.yunke.live.business.LiveStateManager.a.e();
            return;
        } else {
            com.yunke.live.business.LiveStateManager.a.d();
            return;
        }
    }

    public final void showDebugWindow(boolean p7)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.YKRpaService$showDebugWindow$1(p7, this, 0), 3, 0);
        return;
    }

    public final void showDebugWindowIfNeed()
    {
        com.yunke.rpa.business.d.h();
        return;
    }

    public final void startLive(com.yunke.api.live.model.LiveInfo p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "liveInfo");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.YKRpaService$startLive$1(p7, 0), 3, 0);
        return;
    }

    public final void stopLive(Long p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        com.yunke.rpa.business.d.f(p1, p2);
        return;
    }

    public final void stopLiveManual(com.yunke.api.live.model.LiveInfo p2)
    {
        com.yunke.rpa.business.scripts.f.b();
        try {
            int v2_0 = com.yunke.rpa.windows.i.a;
        } catch (int v2_2) {
            timber.log.Timber.a.s(v2_2);
            e1.g.i("task_execute_log");
            e1.g.E("task_execute_log");
            com.yunke.rpa.windows.i.a = 0;
            String v0_0 = com.yunke.rpa.windows.f.c;
            if (v0_0 != null) {
                v0_0.cancel();
            }
            com.yunke.rpa.windows.f.c = 0;
            String v0_1 = com.yunke.rpa.windows.f.a;
            if (v0_1 != null) {
                v0_1.h();
            }
            e1.g.i("task_execute_suspend");
            e1.g.E("task_execute_suspend");
            com.yunke.rpa.windows.f.a = 0;
            com.yunke.rpa.windows.f.b = 0;
            this.showDebugWindowIfNeed();
            com.yunke.rpa.business.d.e(0);
            return;
        }
        if (v2_0 == 0) {
        } else {
            v2_0.h();
        }
    }

    public final kotlinx.coroutines.flow.y subscribeDebugWindowChanged()
    {
        return this.getDebugWindowFlow();
    }

    public final kotlinx.coroutines.flow.y subscribeLiveState()
    {
        return this.getLiveStateFlow();
    }
}
