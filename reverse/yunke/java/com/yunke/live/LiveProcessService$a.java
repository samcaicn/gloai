package com.yunke.live;
public final class LiveProcessService$a extends k3.b$a {

    public LiveProcessService$a()
    {
        return;
    }

    public void A()
    {
        com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLiveWithOutRpa();
        return;
    }

    public void D()
    {
        com.yunke.live.YKLiveService.Companion.getInstance().initLS();
        return;
    }

    public boolean E()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().useNewInteractionService();
    }

    public void F()
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().showDebugWindowIfNeed();
        return;
    }

    public boolean G()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().isRoot();
    }

    public int H()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().getGreenMin();
    }

    public void J(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        com.yunke.api.live.model.LiveInfo v1_3 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.b(p2, com.yunke.api.live.model.LiveInfo));
        if (v1_3 != null) {
            com.yunke.live.YKLiveService.Companion.getInstance().stopTask(v1_3);
            return;
        } else {
            return;
        }
    }

    public void L(boolean p1)
    {
        com.yunke.api.live.LiveConfig.a.E0(p1);
        return;
    }

    public void a(boolean p1)
    {
        com.yunke.live.YKLiveService.Companion.getInstance().setPrepareState(p1);
        return;
    }

    public void b()
    {
        com.yunke.live.YKLiveService.Companion.getInstance().stopImageHook();
        return;
    }

    public long c()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().getStartLiveTime();
    }

    public void d(long p1, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveTaskId");
        com.yunke.live.YKLiveService.Companion.getInstance().closeLiveByRpa(p1, p3);
        return;
    }

    public boolean e()
    {
        return com.yunke.api.live.LiveConfig.a.y();
    }

    public void h()
    {
        com.yunke.live.YKLiveService.Companion.getInstance().killProcess();
        return;
    }

    public boolean isLiving()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().isLiving();
    }

    public void k()
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().dismissDebugWindowOneTime();
        return;
    }

    public String l()
    {
        int v1_3 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
        if (v1_3 != 0) {
            int v1_4 = com.yunke.base.utils.JsonUtils.a.d(v1_3);
            if (v1_4 != 0) {
                return v1_4;
            }
        }
        return 0;
    }

    public boolean m(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveInfo");
        boolean v3_1 = timber.log.Timber.a;
        String v0_5 = new StringBuilder();
        v0_5.append("liveInfo:");
        v0_5.append(p4);
        String v2_0 = new Object[0];
        v3_1.a(v0_5.toString(), v2_0);
        com.yunke.api.live.model.LiveInfo v4_2 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.b(p4, com.yunke.api.live.model.LiveInfo));
        if (v4_2 != null) {
            String v0_2 = new StringBuilder();
            v0_2.append("currentLiveInfo:");
            v0_2.append(v4_2);
            Object[] v1_1 = new Object[0];
            v3_1.a(v0_2.toString(), v1_1);
            return com.yunke.live.YKLiveService.Companion.getInstance().startLive(v4_2);
        } else {
            return 0;
        }
    }

    public boolean n()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().isLayerRenderAuth();
    }

    public void o()
    {
        com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
        return;
    }

    public boolean q()
    {
        return com.yunke.api.live.LiveConfig.a.B();
    }

    public boolean s()
    {
        return com.yunke.rpa.YKRpaService.Companion.getInstance().isDebugWindowShow();
    }

    public void t()
    {
        com.yunke.live.YKLiveService.Companion.getInstance().getRemoteTaskNow();
        return;
    }

    public void u(boolean p1)
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().showDebugWindow(p1);
        return;
    }

    public int v()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().getGreenLevel();
    }

    public boolean w()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().isGreenMattingAuth();
    }

    public int y()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance().getGreenMax();
    }

    public void z(k3.a p1)
    {
        com.yunke.live.YKLiveService.Companion.getInstance().setHomeUICallback(p1);
        return;
    }
}
