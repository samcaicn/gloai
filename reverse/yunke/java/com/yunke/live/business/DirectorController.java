package com.yunke.live.business;
public final class DirectorController {
    public static final com.yunke.live.business.DirectorController$Companion Companion;
    public com.yunke.live.business.a a;
    public d3.a b;
    public com.yunke.live.business.director.studio.StudioDirectorManager c;
    public com.yunke.live.business.director.studio.StudioDirectorNoRenderManager d;
    public com.yunke.live.business.d e;
    public com.yunke.api.live.model.LiveInfo f;
    public long g;
    public kotlinx.coroutines.u1 h;
    public kotlinx.coroutines.u1 i;
    public android.os.PowerManager$WakeLock j;
    public final java.util.concurrent.atomic.AtomicBoolean k;
    public final java.util.concurrent.atomic.AtomicBoolean l;
    public boolean m;
    public boolean n;
    public com.yunke.live.business.director.lanso.YKLayerRenderWrapper o;

    static DirectorController()
    {
        com.yunke.live.business.DirectorController.Companion = new com.yunke.live.business.DirectorController$Companion(0);
        return;
    }

    public DirectorController()
    {
        this.k = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.l = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public static synthetic void G(com.yunke.live.business.DirectorController p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.F(p1);
        return;
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo a(com.yunke.live.business.DirectorController p0)
    {
        return p0.f;
    }

    public static final synthetic android.os.PowerManager$WakeLock b(com.yunke.live.business.DirectorController p0)
    {
        return p0.j;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean c(com.yunke.live.business.DirectorController p0)
    {
        return p0.k;
    }

    public static final synthetic void d(com.yunke.live.business.DirectorController p0, boolean p1)
    {
        p0.m = p1;
        return;
    }

    public final void A(com.yunke.api.live.model.LiveInfo p17)
    {
        kotlinx.coroutines.u1 v0_0 = this.h;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        kotlinx.coroutines.u1 v0_5 = p17.getTaskInfo().getRemainStopTime();
        com.yunke.api.live.model.LiveInfo v2_1 = new kotlin.jvm.internal.Ref$LongRef();
        int v6_0 = (v0_5 - 10000);
        v2_1.element = v6_0;
        if (v6_0 <= 0) {
            v2_1.element = 0;
        }
        this.u(v0_5);
        this.h = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.DirectorController$scheduleStopLive$1(v2_1, p17, 10000, this, 0), 3, 0);
        return;
    }

    public final int B(int p4)
    {
        int v3_1 = this.c;
        if (v3_1 == 0) {
            return 0;
        } else {
            return com.yunke.live.business.director.studio.StudioDirectorManager.G(v3_1, p4, 0, 2, 0);
        }
    }

    public final Object C(com.yunke.api.live.model.LiveInfo p12, kotlin.coroutines.c p13)
    {
        com.yunke.live.business.probe.LiveProbeController v0_6;
        if (!(p13 instanceof com.yunke.live.business.DirectorController$startLive$1)) {
            v0_6 = new com.yunke.live.business.DirectorController$startLive$1(this, p13);
        } else {
            v0_6 = ((com.yunke.live.business.DirectorController$startLive$1) p13);
            Object v1_2 = ((com.yunke.live.business.DirectorController$startLive$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.DirectorController$startLive$1) p13).label = (v1_2 - -2147483648);
            }
        }
        Object v13_2 = v0_6.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_6.label;
        if (v2_0 == null) {
            kotlin.e.b(v13_2);
            Object v13_7 = timber.log.Timber.a;
            int v6_1 = v13_7.v("DirectorController");
            int v7_1 = p12.getTaskInfo();
            com.yunke.live.business.DirectorController$startLive$2 v8_3 = new StringBuilder();
            v8_3.append("任务信息：");
            v8_3.append(v7_1);
            com.yunke.live.business.DirectorController$startLive$2 v8_4 = new Object[0];
            v6_1.a(v8_3.toString(), v8_4);
            if (p12.getTaskInfo().isLiveStudio()) {
                p12.setComponents(p12.syncContentToComponents());
            }
            int v6_5 = v13_7.v("DirectorController");
            int v7_4 = com.yunke.base.utils.JsonUtils.a.d(p12.getComponents());
            com.yunke.live.business.DirectorController$startLive$2 v8_7 = new StringBuilder();
            v8_7.append("任务信息components ：");
            v8_7.append(v7_4);
            com.yunke.live.business.DirectorController$startLive$2 v8_8 = new Object[0];
            v6_5.a(v8_7.toString(), v8_8);
            int v6_6 = v13_7.v("DirectorController");
            int v7_6 = p12.getDurationByComponentId();
            com.yunke.live.business.DirectorController$startLive$2 v8_10 = new StringBuilder();
            v8_10.append("任务信息durationByComponentId ：");
            v8_10.append(v7_6);
            com.yunke.live.business.DirectorController$startLive$2 v8_11 = new Object[0];
            v6_6.a(v8_10.toString(), v8_11);
            if (p12.isLiveTask()) {
                Object v13_8 = v13_7.v("DirectorController");
                String v2_3 = p12.getShopCarRule();
                int v6_9 = new StringBuilder();
                v6_9.append("商品切换：");
                v6_9.append(v2_3);
                int v6_10 = new Object[0];
                v13_8.a(v6_9.toString(), v6_10);
                this.n = p12.isAllowDirectPlayMode();
                this.m = p12.isNeedReplaceImage();
                com.yunke.base.utils.r.a.b();
                if ((p12.isNewInfo()) || (!this.m)) {
                    this.f = p12;
                    this.g = System.currentTimeMillis();
                    Object v13_6 = new com.yunke.live.business.e(p12.getTaskInfo());
                    this.o(p12.getTaskInfo());
                    this.m(p12);
                    this.n(v13_6, p12);
                    this.p(v13_6, p12);
                    com.yunke.live.business.probe.LiveProbeController v0_4 = com.yunke.live.business.probe.LiveProbeController.a;
                    v0_4.q(p12);
                    v13_6.k();
                    this.A(p12);
                    this.a = v13_6;
                    this.l.set(1);
                    com.yunke.live.business.LiveStateManager.a.b();
                    v0_4.n();
                    if (com.yunke.base.utils.DeviceBrandUtil.a.h()) {
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.DirectorController$startLive$2(0), 3, 0);
                    }
                    return d4.a.a(1);
                } else {
                    v0_6.L$0 = this;
                    v0_6.L$1 = p12;
                    v0_6.label = 2;
                    v13_2 = this.q(p12, v0_6);
                    if (v13_2 != v1_1) {
                        if (!((Boolean) v13_2).booleanValue()) {
                            return d4.a.a(0);
                        }
                    }
                }
            } else {
                v0_6.label = 1;
                Boolean v11_1 = this.D(p12, v0_6);
                if (v11_1 != v1_1) {
                    return v11_1;
                }
            }
            return v1_1;
        } else {
            if (v2_0 == 1) {
                kotlin.e.b(v13_2);
                return v13_2;
            } else {
                if (v2_0 != 2) {
                    Boolean v11_2 = new IllegalStateException;
                    v11_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_2;
                } else {
                    p12 = ((com.yunke.api.live.model.LiveInfo) v0_6.L$1);
                    this = ((com.yunke.live.business.DirectorController) v0_6.L$0);
                    kotlin.e.b(v13_2);
                }
            }
        }
    }

    public final Object D(com.yunke.api.live.model.LiveInfo p4, kotlin.coroutines.c p5)
    {
        this.f = p4;
        com.yunke.api.live.g.a.b(1);
        com.yunke.live.business.LiveStateManager.a.b();
        this.g = System.currentTimeMillis();
        com.yunke.live.business.e v5_1 = new com.yunke.live.business.e(p4.getTaskInfo());
        this.n(v5_1, p4);
        v5_1.k();
        this.A(p4);
        this.a = v5_1;
        this.l.set(1);
        return d4.a.a(1);
    }

    public final void E()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            v0_0.j();
            com.yunke.live.business.a v1 = this.a;
            if (v1 != null) {
                v1.g(v0_0);
            }
        }
        this.b = 0;
        return;
    }

    public final declared_synchronized void F(boolean p10)
    {
        kotlinx.coroutines.m0 v0_4 = timber.log.Timber.a.v("DirectorController");
        int v1_3 = this.l;
        int v2_2 = new StringBuilder();
        v2_2.append("stopLive: ");
        v2_2.append(p10);
        v2_2.append("，isStartLive：");
        v2_2.append(v1_3);
        com.yunke.live.business.DirectorController$stopLive$3 v3_1 = new Object[0];
        v0_4.k(v2_2.toString(), v3_1);
        if (this.l.get()) {
            this.l.set(0);
            if (p10 == null) {
                com.yunke.live.business.probe.LiveProbeController v10_1 = this.a;
                if (v10_1 != null) {
                    v10_1.h();
                }
            } else {
                com.yunke.live.business.probe.LiveProbeController v10_2 = this.a;
                if (v10_2 != null) {
                    v10_2.i();
                }
            }
            this.f = 0;
            kotlinx.coroutines.m0 v0_5 = this.h;
            if (v0_5 != null) {
                kotlinx.coroutines.u1$a.b(v0_5, 0, 1, 0);
            }
            this.h = 0;
            this.g = 0;
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().unRegisterHook();
            com.yunke.api.live.g.a.b(0);
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.DirectorController$stopLive$1(this, 0), 3, 0);
            kotlinx.coroutines.m0 v0_11 = this.e;
            if (v0_11 != null) {
                v0_11.d();
            }
            this.e = 0;
            this.a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            kotlinx.coroutines.m0 v0_12 = this.o;
            if (v0_12 != null) {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.DirectorController$stopLive$2$1(v0_12, 0), 3, 0);
            }
            this.o = 0;
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.DirectorController$stopLive$3(0), 3, 0);
            com.yunke.live.business.LiveStateManager.a.c();
            com.yunke.live.business.probe.LiveProbeController.a.o();
            return;
        } else {
            return;
        }
    }

    public final void H()
    {
        kotlinx.coroutines.u1 v0_0 = this.i;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.i = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.DirectorController$subscribeLivePlatformStopLive$1(this, 0), 3, 0);
        return;
    }

    public final boolean e()
    {
        boolean v2_1 = this.c;
        if ((!v2_1) || (v2_1.u() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final int f()
    {
        int v0_1 = this.c;
        if (v0_1 == 0) {
            return -1;
        } else {
            return v0_1.w();
        }
    }

    public final com.yunke.live.business.director.lanso.YKLayerRenderWrapper g()
    {
        return this.o;
    }

    public final com.yunke.api.live.model.LiveInfo h()
    {
        if (!((Boolean) com.yunke.live.business.LiveStateManager.a.a().getValue()).booleanValue()) {
            return 0;
        } else {
            return this.f;
        }
    }

    public final int i()
    {
        int v0_1 = this.c;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.y();
        }
    }

    public final long j()
    {
        return this.g;
    }

    public final boolean k()
    {
        boolean v0_0 = this.c;
        if ((!v0_0) || (v0_0.z() != 1)) {
            int v2_2 = this.d;
            if ((v2_2 == 0) || (v2_2.o() != 1)) {
                return 0;
            }
        }
        return 1;
    }

    public final boolean l()
    {
        boolean v2_1 = this.c;
        if ((!v2_1) || (v2_1.A() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void m(com.yunke.api.live.model.LiveInfo p4)
    {
        int v0 = 1;
        com.yunke.api.live.g.a.b(1);
        if (!p4.isNewInfo()) {
            com.yunke.live.business.hook.audio.AudioPCMHookManager v3_1 = com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager();
            if ((p4.getTaskInfo().getLiveRadio() != 1) && (!com.yunke.api.live.LiveConfig.a.K())) {
                v0 = 0;
            }
            int v4_4;
            int v4_2 = p4.getTaskInfo().getMicVolume();
            if (v4_2 == 0) {
                v4_4 = com.yunke.api.live.LiveConfig.a.x();
            } else {
                v4_4 = v4_2.floatValue();
            }
            v3_1.setPickUp(v0, v4_4);
        } else {
            com.yunke.live.business.hook.audio.AudioPCMHookManager v3_4 = com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager();
            if (p4.getTaskInfo().getLiveRadio() != 1) {
                v0 = 0;
            }
            int v4_7;
            int v4_6 = p4.getTaskInfo().getMicVolume();
            if (v4_6 == 0) {
                v4_7 = 0;
            } else {
                v4_7 = v4_6.floatValue();
            }
            v3_4.setPickUp(v0, v4_7);
        }
        com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().registerHook();
        return;
    }

    public final void n(com.yunke.live.business.e p2, com.yunke.api.live.model.LiveInfo p3)
    {
        com.yunke.live.business.d v0_1 = new com.yunke.live.business.d(p2, p3);
        v0_1.c();
        this.e = v0_1;
        return;
    }

    public final void o(com.yunke.api.live.model.TaskInfo p5)
    {
        this.k.set(0);
        boolean v5_3 = this.i;
        if (v5_3) {
            kotlinx.coroutines.u1$a.b(v5_3, 0, 1, 0);
        }
        boolean v5_1 = timber.log.Timber.a.v("DirectorController");
        String v1_0 = this.m;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("isNeedReplaceImage: ");
        v2_1.append(v1_0);
        Object[] v0_1 = new Object[0];
        v5_1.a(v2_1.toString(), v0_1);
        if (this.m) {
            this.H();
            com.yunke.live.YKLiveService.Companion.getInstance().getImageHookManager().n();
            return;
        } else {
            return;
        }
    }

    public final void p(com.yunke.live.business.e p5, com.yunke.api.live.model.LiveInfo p6)
    {
        p5.b(new com.yunke.live.business.director.DurationProgramManager(p5));
        if (p6.getComponents().isEmpty()) {
            if (!this.n) {
                if (!p6.getTaskInfo().isLiveVideo()) {
                    if (!p6.getTaskInfo().isLiveAction()) {
                        if (!p6.getTaskInfo().isLiveMix()) {
                            if (p6.getTaskInfo().isLiveGreen()) {
                                g3.a v4_9 = new g3.a;
                                v4_9(p5, p6);
                                p5.b(v4_9);
                            }
                            return;
                        } else {
                            g3.a v4_10 = new h3.a;
                            v4_10(p5, p6);
                            p5.b(v4_10);
                            return;
                        }
                    } else {
                        g3.a v4_11 = new f3.a;
                        v4_11(p5, p6);
                        p5.b(v4_11);
                        return;
                    }
                } else {
                    g3.a v4_12 = new i3.a;
                    v4_12(p5, p6);
                    p5.b(v4_12);
                    return;
                }
            } else {
                g3.a v4_13 = new com.yunke.live.business.director.lanso.directplay.a;
                v4_13(p5, p6);
                p5.b(v4_13);
                return;
            }
        } else {
            com.yunke.live.business.director.studio.StudioDirectorNoRenderManager v0_4 = timber.log.Timber.a.v("DirectorController");
            int v1_1 = this.m;
            Object[] v2_1 = new StringBuilder();
            v2_1.append("isNeedReplaceImage: ");
            v2_1.append(v1_1);
            Object[] v2_3 = new Object[0];
            v0_4.a(v2_1.toString(), v2_3);
            if (!this.m) {
                com.yunke.live.business.director.studio.StudioDirectorNoRenderManager v0_8 = new com.yunke.live.business.director.studio.StudioDirectorNoRenderManager(p5, p6);
                p5.b(v0_8);
                this.d = v0_8;
                this.c = 0;
                return;
            } else {
                com.yunke.live.business.director.studio.StudioDirectorNoRenderManager v0_10 = new com.yunke.live.business.director.studio.StudioDirectorManager(p5, p6);
                p5.b(v0_10);
                this.c = v0_10;
                this.d = 0;
                return;
            }
        }
    }

    public final Object q(com.yunke.api.live.model.LiveInfo p5, kotlin.coroutines.c p6)
    {
        com.yunke.live.business.DirectorController$initRender$1 v0_2;
        if (!(p6 instanceof com.yunke.live.business.DirectorController$initRender$1)) {
            v0_2 = new com.yunke.live.business.DirectorController$initRender$1(this, p6);
        } else {
            v0_2 = ((com.yunke.live.business.DirectorController$initRender$1) p6);
            Object v1_2 = ((com.yunke.live.business.DirectorController$initRender$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.DirectorController$initRender$1) p6).label = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v6_1);
            if (!this.m) {
                return d4.a.a(1);
            } else {
                Boolean v6_4 = new com.yunke.live.business.director.lanso.YKLayerRenderWrapper(com.yunke.base.YKAppContext.Companion.getContext(), p5);
                this.o = v6_4;
                v0_2.label = 1;
                v6_1 = v6_4.h(v0_2);
                if (v6_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                Boolean v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(v6_1);
            }
        }
        return d4.a.a(((Boolean) v6_1).booleanValue());
    }

    public final boolean r()
    {
        int v0_1 = this.b;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.k();
        }
    }

    public final boolean s(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        com.yunke.live.business.a v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.c(p2);
        }
        int v1_2 = this.e;
        if (v1_2 == 0) {
            return 0;
        } else {
            return v1_2.b(p2);
        }
    }

    public final boolean t()
    {
        return ((Boolean) com.yunke.live.business.LiveStateManager.a.a().getValue()).booleanValue();
    }

    public final void u(long p4)
    {
        android.os.PowerManager$WakeLock v0_1 = com.yunke.base.utils.ServiceManager.a.c().newWakeLock(26, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.live.business.DirectorController).getSimpleName());
        v0_1.acquire(p4);
        this.j = v0_1;
        return;
    }

    public final void v()
    {
        com.yunke.live.business.director.studio.StudioDirectorManager v0 = this.c;
        if (v0 != null) {
            v0.B();
        }
        com.yunke.live.business.director.studio.StudioDirectorNoRenderManager v1_1 = this.d;
        if (v1_1 != null) {
            v1_1.p();
        }
        return;
    }

    public final boolean w()
    {
        boolean v2_1 = this.c;
        if ((!v2_1) || (v2_1.C() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void x(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        if (!this.r()) {
            this.E();
            com.yunke.live.business.a v0_2 = this.a;
            if ((v0_2 != null) && (v0_2.d())) {
                d3.a v1_1 = new d3.a(v0_2, p3);
                v0_2.b(v1_1);
                this.b = v1_1;
            }
        }
        return;
    }

    public final void y()
    {
        com.yunke.live.business.director.studio.StudioDirectorManager v0 = this.c;
        if (v0 != null) {
            v0.D();
        }
        com.yunke.live.business.director.studio.StudioDirectorNoRenderManager v1_1 = this.d;
        if (v1_1 != null) {
            v1_1.q();
        }
        return;
    }

    public final void z()
    {
        com.yunke.live.business.director.studio.StudioDirectorManager v0_1 = this.c;
        if (v0_1 != null) {
            v0_1.E();
        }
        return;
    }
}
