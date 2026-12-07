package com.yunke.live;
public final class LiveServiceBridge extends com.yunke.api.live.LiveService {
    public k3.b a;
    public android.app.Application b;
    public final com.yunke.live.LiveServiceBridge$mConnection$1 c;

    public LiveServiceBridge()
    {
        this.c = new com.yunke.live.LiveServiceBridge$mConnection$1(this);
        return;
    }

    public static final synthetic void a(com.yunke.live.LiveServiceBridge p0)
    {
        p0.e();
        return;
    }

    public static final synthetic void b(com.yunke.live.LiveServiceBridge p0)
    {
        p0.g();
        return;
    }

    public final k3.b c()
    {
        return this.a;
    }

    public void closeLiveByRpa(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.d(new com.yunke.live.LiveServiceBridge$closeLiveByRpa$1(this, p2, p4));
        return;
    }

    public final void d(j4.a p1)
    {
        try {
            p1.invoke();
            return;
        } catch (android.os.RemoteException v0) {
            timber.log.Timber.a.s(this);
            return;
        }
    }

    public void dismissDebugWindowOneTime()
    {
        this.d(new com.yunke.live.LiveServiceBridge$dismissDebugWindowOneTime$1(this));
        return;
    }

    public final void e()
    {
        try {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.LiveServiceBridge$scheduleReconnection$1(this, 0), 3, 0);
            return;
        } catch (timber.log.Timber$b v0_1) {
            String v6_1 = v0_1;
            timber.log.Timber$b v0_3 = timber.log.Timber.a.v("LiveServiceBridge");
            Object[] v1_2 = new StringBuilder();
            v1_2.append("Failed to schedule LiveService re-connect: ");
            v1_2.append(v6_1);
            Object[] v1_4 = new Object[0];
            v0_3.r(v1_2.toString(), v1_4);
            return;
        }
    }

    public final void f(k3.b p1)
    {
        this.a = p1;
        return;
    }

    public final void g()
    {
        int v1_0 = this.b;
        android.app.Application v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("application");
            v1_0 = 0;
        }
        android.content.Intent v0_1 = new android.content.Intent(v1_0, com.yunke.live.LiveProcessService);
        int v1_1 = this.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("application");
            v1_1 = 0;
        }
        v1_1.startForegroundService(v0_1);
        int v1_2 = this.b;
        if (v1_2 != 0) {
            v2 = v1_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("application");
        }
        v2.bindService(v0_1, this.c, 1);
        return;
    }

    public int getGreenLevel()
    {
        try {
            int v1_1 = this.a;
        } catch (Exception) {
            return 40;
        }
        if (v1_1 == 0) {
            return 40;
        } else {
            return v1_1.v();
        }
    }

    public int getGreenMax()
    {
        try {
            int v1_1 = this.a;
        } catch (Throwable) {
            return 250;
        }
        if (v1_1 == 0) {
            return 250;
        } else {
            return v1_1.y();
        }
    }

    public int getGreenMin()
    {
        try {
            int v1_1 = this.a;
        } catch (Throwable) {
            return 0;
        }
        if (v1_1 == 0) {
            return 0;
        } else {
            return v1_1.H();
        }
    }

    public com.yunke.api.live.model.LiveInfo getLivingInfo()
    {
        try {
            com.yunke.api.live.model.LiveInfo v3_1 = this.a;
        } catch (com.yunke.api.live.model.LiveInfo v3_5) {
            timber.log.Timber.a.s(v3_5);
            return 0;
        }
        if (v3_1 != null) {
            com.yunke.api.live.model.LiveInfo v3_4 = v3_1.l();
            if (v3_4 != null) {
                return ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.a(v3_4, com.yunke.api.live.model.LiveInfo));
            }
        }
        return 0;
    }

    public void getRemoteTaskNow()
    {
        k2.a v0_1 = k2.b.a.a();
        if (v0_1 != null) {
            v0_1.b();
        }
        return;
    }

    public long getStartLiveTime()
    {
        try {
            android.os.RemoteException v3_1 = this.a;
        } catch (android.os.RemoteException v3_2) {
            timber.log.Timber.a.s(v3_2);
            return 0;
        }
        if (v3_1 == null) {
            return 0;
        } else {
            return v3_1.c();
        }
    }

    public void init(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        this.b = p2;
        this.g();
        return;
    }

    public void initLS()
    {
        this.d(new com.yunke.live.LiveServiceBridge$initLS$1(this));
        return;
    }

    public boolean isDebugWindowShow()
    {
        try {
            boolean v1_1 = this.a;
        } catch (Exception) {
            return 0;
        }
        if (!v1_1) {
            return 0;
        } else {
            return v1_1.s();
        }
    }

    public boolean isGreenMattingAuth()
    {
        try {
            boolean v2_1 = this.a;
        } catch (boolean v2_2) {
            timber.log.Timber.a.s(v2_2);
            return 0;
        }
        if (!v2_1) {
            return 0;
        } else {
            return v2_1.w();
        }
    }

    public boolean isLayerRenderAuth()
    {
        try {
            boolean v2_1 = this.a;
        } catch (boolean v2_2) {
            timber.log.Timber.a.s(v2_2);
            return 0;
        }
        if (!v2_1) {
            return 0;
        } else {
            return v2_1.n();
        }
    }

    public boolean isLiving()
    {
        int v0_1 = this.a;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.isLiving();
        }
    }

    public boolean isPlayOnline()
    {
        try {
            boolean v1_1 = this.a;
        } catch (Exception) {
            return 0;
        }
        if (!v1_1) {
            return 0;
        } else {
            return v1_1.e();
        }
    }

    public boolean isRoot()
    {
        try {
            boolean v1_1 = this.a;
        } catch (Exception) {
            return 0;
        }
        if (!v1_1) {
            return 0;
        } else {
            return v1_1.G();
        }
    }

    public void killProcess()
    {
        this.d(new com.yunke.live.LiveServiceBridge$killProcess$1(this));
        return;
    }

    public Object restartLiveProcess(kotlin.coroutines.c p10)
    {
        Object[] v0_2;
        if (!(p10 instanceof com.yunke.live.LiveServiceBridge$restartLiveProcess$1)) {
            v0_2 = new com.yunke.live.LiveServiceBridge$restartLiveProcess$1(this, p10);
        } else {
            v0_2 = ((com.yunke.live.LiveServiceBridge$restartLiveProcess$1) p10);
            String v1_2 = ((com.yunke.live.LiveServiceBridge$restartLiveProcess$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.LiveServiceBridge$restartLiveProcess$1) p10).label = (v1_2 - -2147483648);
            }
        }
        long v5_2;
        int v10_1 = v0_2.result;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v10_1);
            this.d(new com.yunke.live.LiveServiceBridge$restartLiveProcess$2(this));
            this.a = 0;
            v0_2.L$0 = this;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.b(800, v0_2) != v1_1) {
                v5_2 = (System.currentTimeMillis() + 15000);
                if (System.currentTimeMillis() >= v5_2) {
                    Object[] v0_3 = new Object[0];
                    timber.log.Timber.a.v("LiveServiceBridge").r("restartLiveProcess: timeout waiting for bind", v0_3);
                    return d4.a.a(0);
                } else {
                    this.g();
                    v0_2.L$0 = this;
                    v0_2.J$0 = v5_2;
                    v0_2.label = 2;
                    if (kotlinx.coroutines.DelayKt.b(400, v0_2) == v1_1) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                this = ((com.yunke.live.LiveServiceBridge) v0_2.L$0);
                kotlin.e.b(v10_1);
            } else {
                if (v2_0 != 2) {
                    Boolean v9_2 = new IllegalStateException;
                    v9_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_2;
                } else {
                    v5_2 = v0_2.J$0;
                    this = ((com.yunke.live.LiveServiceBridge) v0_2.L$0);
                    kotlin.e.b(v10_1);
                    if (this.a == null) {
                    } else {
                        return d4.a.a(1);
                    }
                }
            }
        }
        return v1_1;
    }

    public void setPlayOnline(boolean p2)
    {
        this.d(new com.yunke.live.LiveServiceBridge$setPlayOnline$1(this, p2));
        return;
    }

    public void setPrepareState(boolean p2)
    {
        com.yunke.live.LiveServiceBridge$setPrepareState$1 v0_1 = k2.b.a.a();
        if (v0_1 != null) {
            v0_1.a(p2);
        }
        this.d(new com.yunke.live.LiveServiceBridge$setPrepareState$1(this, p2));
        return;
    }

    public void showDebugWindow(boolean p2)
    {
        this.d(new com.yunke.live.LiveServiceBridge$showDebugWindow$1(this, p2));
        return;
    }

    public void showDebugWindowIfNeed()
    {
        this.d(new com.yunke.live.LiveServiceBridge$showDebugWindowIfNeed$1(this));
        return;
    }

    public boolean startLive(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        int v1_2 = this.a;
        if (v1_2 == 0) {
            return 0;
        } else {
            return v1_2.m(com.yunke.base.utils.JsonUtils.a.d(p2));
        }
    }

    public void stopCurrentLive()
    {
        try {
            android.os.RemoteException v1_1 = this.a;
        } catch (android.os.RemoteException v1_2) {
            timber.log.Timber.a.s(v1_2);
            return;
        }
        if (v1_1 != null) {
            v1_1.o();
        }
        return;
    }

    public void stopCurrentLiveWithOutRpa()
    {
        this.d(new com.yunke.live.LiveServiceBridge$stopCurrentLiveWithOutRpa$1(this));
        return;
    }

    public void stopImageHook()
    {
        this.d(new com.yunke.live.LiveServiceBridge$stopImageHook$1(this));
        return;
    }

    public void stopTask(com.yunke.api.live.model.LiveInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.LiveServiceBridge$stopTask$1(p8, this, 0), 3, 0);
        return;
    }

    public boolean useDyLivePro()
    {
        try {
            boolean v1_1 = this.a;
        } catch (Exception) {
            return 0;
        }
        if (!v1_1) {
            return 0;
        } else {
            return v1_1.q();
        }
    }

    public boolean useNewInteractionService()
    {
        try {
            boolean v1_1 = this.a;
        } catch (Exception) {
            return 0;
        }
        if (!v1_1) {
            return 0;
        } else {
            return v1_1.E();
        }
    }
}
