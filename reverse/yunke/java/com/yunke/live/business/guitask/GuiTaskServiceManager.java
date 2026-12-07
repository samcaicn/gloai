package com.yunke.live.business.guitask;
public final class GuiTaskServiceManager {
    public static final com.yunke.live.business.guitask.GuiTaskServiceManager$Companion Companion;
    public static volatile com.yunke.live.business.guitask.GuiTaskServiceManager r;
    public final Object a;
    public android.content.Context b;
    public com.yunke.guitask.service.b c;
    public android.os.IBinder d;
    public boolean e;
    public android.content.ServiceConnection f;
    public com.yunke.guitask.service.c g;
    public com.yunke.live.business.guitask.GuiTaskServiceManager$a h;
    public final kotlinx.coroutines.flow.q i;
    public final kotlinx.coroutines.flow.y j;
    public final kotlinx.coroutines.flow.q k;
    public final kotlinx.coroutines.flow.y l;
    public final kotlinx.coroutines.flow.q m;
    public final kotlinx.coroutines.flow.y n;
    public final kotlinx.coroutines.sync.a o;
    public com.yunke.guitask.service.TaskResult p;
    public final android.os.IBinder$DeathRecipient q;

    static GuiTaskServiceManager()
    {
        com.yunke.live.business.guitask.GuiTaskServiceManager.Companion = new com.yunke.live.business.guitask.GuiTaskServiceManager$Companion(0);
        return;
    }

    private GuiTaskServiceManager()
    {
        this.a = new Object();
        int v1_4 = kotlinx.coroutines.flow.z.a(0);
        this.i = v1_4;
        this.j = v1_4;
        int v1_0 = kotlinx.coroutines.flow.z.a(0);
        this.k = v1_0;
        this.l = v1_0;
        int v1_2 = kotlinx.coroutines.flow.z.a(Boolean.FALSE);
        this.m = v1_2;
        this.n = v1_2;
        this.o = kotlinx.coroutines.sync.MutexKt.b(0, 1, 0);
        this.q = new com.yunke.live.business.guitask.a(this);
        return;
    }

    public synthetic GuiTaskServiceManager(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void a(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        com.yunke.live.business.guitask.GuiTaskServiceManager.x(p0);
        return;
    }

    public static final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager$b b(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        p0.getClass();
        return 0;
    }

    public static final synthetic Object c(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.guitask.service.TaskResult d(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        return p0.p;
    }

    public static final synthetic kotlinx.coroutines.sync.a e(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        return p0.o;
    }

    public static final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager$c f(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        p0.getClass();
        return 0;
    }

    public static final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager g()
    {
        return com.yunke.live.business.guitask.GuiTaskServiceManager.r;
    }

    public static final synthetic kotlinx.coroutines.flow.q h(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        return p0.m;
    }

    public static final synthetic kotlinx.coroutines.flow.q i(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        return p0.i;
    }

    public static final synthetic void j(com.yunke.live.business.guitask.GuiTaskServiceManager p0, android.os.IBinder p1)
    {
        p0.z(p1);
        return;
    }

    public static final synthetic void k(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        p0.A();
        return;
    }

    public static final synthetic void l(com.yunke.live.business.guitask.GuiTaskServiceManager p0, com.yunke.guitask.service.TaskResult p1)
    {
        p0.p = p1;
        return;
    }

    public static final synthetic void m(com.yunke.live.business.guitask.GuiTaskServiceManager p0, com.yunke.guitask.service.b p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void n(com.yunke.live.business.guitask.GuiTaskServiceManager p0, android.os.IBinder p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void o(com.yunke.live.business.guitask.GuiTaskServiceManager p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void p(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        com.yunke.live.business.guitask.GuiTaskServiceManager.r = p0;
        return;
    }

    public static final synthetic void q(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        p0.D();
        return;
    }

    public static final synthetic void r(com.yunke.live.business.guitask.GuiTaskServiceManager p0)
    {
        p0.E();
        return;
    }

    public static final void x(com.yunke.live.business.guitask.GuiTaskServiceManager p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        Boolean v2_2 = new Object[0];
        timber.log.Timber.a.v("GuiTaskServiceManager").r("Service died", v2_2);
        try {
            p4.c = 0;
            p4.d = 0;
            p4.e = 0;
            p4.m.setValue(Boolean.FALSE);
            p4.E();
            return;
        } catch (Throwable v4_1) {
            throw v4_1;
        }
    }

    public final void A()
    {
        try {
            timber.log.Timber$b v1_0 = this.c;
        } catch (kotlin.l v6_3) {
            throw v6_3;
        }
        if (v1_0 != null) {
            try {
                String v3_5 = new com.yunke.live.business.guitask.GuiTaskServiceManager$a(this);
                this.g = v3_5;
                v1_0.C(v3_5);
                Object[] v5 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").a("registerTaskResultCallbackInternal success", v5);
                this.h = v3_5;
            } catch (kotlin.l v6_2) {
                Object[] v2_2 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v6_2, "registerTaskResultCallbackInternal RemoteException", v2_2);
            } catch (kotlin.l v6_1) {
                Object[] v2_0 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v6_1, "registerTaskResultCallbackInternal error", v2_0);
            }
            return;
        } else {
            return;
        }
    }

    public final boolean B(String p6, String p7, boolean p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskTitle");
        timber.log.Timber$a v0_2 = timber.log.Timber.a;
        Object v1_1 = v0_2.v("GuiTaskServiceManager");
        com.yunke.guitask.service.b v2_3 = new StringBuilder();
        v2_3.append("startTask: taskDescription=");
        v2_3.append(p6);
        v2_3.append(", taskTitle=");
        v2_3.append(p7);
        v2_3.append(", showFloatingWindow=");
        v2_3.append(p8);
        v2_3.append(", maxRounds=");
        v2_3.append(p9);
        boolean v3_4 = 0;
        Object[] v4 = new Object[0];
        v1_1.a(v2_3.toString(), v4);
        try {
            com.yunke.guitask.service.b v2_1 = this.c;
        } catch (kotlinx.coroutines.flow.q v5_3) {
            throw v5_3;
        }
        if (v2_1 != null) {
            try {
                timber.log.Timber$b v6_1 = v2_1.x(p6, p7, p8, p9);
                String v7_2 = v0_2.v("GuiTaskServiceManager");
                Object[] v8_2 = new StringBuilder();
                v8_2.append("startTask result: ");
                v8_2.append(v6_1);
                Object[] v9_2 = new Object[0];
                v7_2.a(v8_2.toString(), v9_2);
            } catch (kotlinx.coroutines.flow.q v5_2) {
                Object[] v8_5 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_2, "startTask RemoteException", v8_5);
                return v3_4;
            } catch (kotlinx.coroutines.flow.q v5_1) {
                Object[] v8_4 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_1, "startTask error", v8_4);
                return v3_4;
            }
            if (v6_1 != null) {
                this.p = 0;
                this.i.setValue(0);
            }
            v3_4 = v6_1;
            return v3_4;
        } else {
            String v7_8 = new Object[0];
            v0_2.v("GuiTaskServiceManager").r("startTask: Service not connected", v7_8);
            return 0;
        }
    }

    public final boolean C()
    {
        timber.log.Timber$b v0_0 = timber.log.Timber.a;
        String v3_9 = new Object[0];
        v0_0.v("GuiTaskServiceManager").a("stopTask", v3_9);
        try {
            Exception v5_7 = this.c;
        } catch (Exception v5_4) {
            throw v5_4;
        }
        if (v5_7 != null) {
            try {
                Exception v5_1 = v5_7.f();
                timber.log.Timber$b v0_1 = v0_0.v("GuiTaskServiceManager");
                String v3_2 = new StringBuilder();
                v3_2.append("stopTask result: ");
                v3_2.append(v5_1);
                Object[] v4_1 = new Object[0];
                v0_1.a(v3_2.toString(), v4_1);
                boolean v2_0 = v5_1;
            } catch (Exception v5_3) {
                Object[] v4_3 = new Object[v2_0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_3, "stopTask RemoteException", v4_3);
            } catch (Exception v5_2) {
                Object[] v4_2 = new Object[v2_0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_2, "stopTask error", v4_2);
            }
            return v2_0;
        } else {
            String v3_8 = new Object[0];
            v0_0.v("GuiTaskServiceManager").r("stopTask: Service not connected", v3_8);
            return 0;
        }
    }

    public final void D()
    {
        Object[] v1_0 = this.d;
        if (v1_0 != null) {
            try {
                v1_0.unlinkToDeath(this.q, 0);
                Object[] v3 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").a("unregisterDeathRecipient success", v3);
                return;
            } catch (Exception v4_1) {
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v4_1, "unregisterDeathRecipient error", v1_2);
            }
        }
        return;
    }

    public final void E()
    {
        try {
            Exception v1_0 = this.c;
            timber.log.Timber$b v2_3 = this.g;
        } catch (kotlin.l v5_1) {
            throw v5_1;
        }
        if ((v1_0 != null) && (v2_3 != null)) {
            try {
                v1_0.j(v2_3);
                String v4_0 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").a("unregisterTaskResultCallbackInternal success", v4_0);
            } catch (Exception v1_3) {
                Object[] v3_1 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v1_3, "unregisterTaskResultCallbackInternal RemoteException", v3_1);
            } catch (Exception v1_2) {
                Object[] v3_0 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v1_2, "unregisterTaskResultCallbackInternal error", v3_0);
            }
        }
        this.g = 0;
        this.h = 0;
        return;
    }

    public final Object F(long p4, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.business.guitask.GuiTaskServiceManager$waitForTaskResult$2(this, p4, 0), p6);
    }

    public final boolean s()
    {
        String v0_0 = timber.log.Timber.a;
        StringBuilder v3_5 = new Object[0];
        v0_0.v("GuiTaskServiceManager").a("connectService", v3_5);
        try {
            if ((!this.e) || (this.c == null)) {
                StringBuilder v3_3 = this.b;
                if (v3_3 != null) {
                    try {
                        String v4_2 = new android.content.Intent("com.yunke.guitask.service.IGuiTaskService");
                        Object[] v5_1 = com.yunke.guitask.service.a.a;
                        v4_2.setClass(v3_3, v5_1.b());
                        int v6_2 = v0_0.v("GuiTaskServiceManager");
                        Object[] v5_3 = v5_1.b().getSimpleName();
                        Object[] v7_1 = new StringBuilder();
                        v7_1.append("bindService service=");
                        v7_1.append(v5_3);
                        Object[] v7_2 = new Object[0];
                        v6_2.a(v7_1.toString(), v7_2);
                        Object[] v5_6 = new com.yunke.live.business.guitask.GuiTaskServiceManager$d(this);
                        this.f = v5_6;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_6);
                        StringBuilder v3_4 = v3_3.bindService(v4_2, v5_6, 65);
                        String v0_4 = v0_0.v("GuiTaskServiceManager");
                        String v4_5 = new StringBuilder();
                        v4_5.append("bindService result: ");
                        v4_5.append(v3_4);
                        Object[] v5_8 = new Object[0];
                        v0_4.a(v4_5.toString(), v5_8);
                    } catch (String v0_8) {
                        Object[] v5_10 = new Object[0];
                        timber.log.Timber.a.v("GuiTaskServiceManager").t(v0_8, "connectService SecurityException", v5_10);
                        String v0_9 = v0_8.getMessage();
                        StringBuilder v3_13 = new StringBuilder();
                        v3_13.append("Security exception: ");
                        v3_13.append(v0_9);
                        this.y(v3_13.toString());
                        return 0;
                    } catch (String v0_5) {
                        Object[] v5_9 = new Object[0];
                        timber.log.Timber.a.v("GuiTaskServiceManager").t(v0_5, "connectService error", v5_9);
                        String v0_6 = v0_5.getMessage();
                        StringBuilder v3_9 = new StringBuilder();
                        v3_9.append("Exception: ");
                        v3_9.append(v0_6);
                        this.y(v3_9.toString());
                        return 0;
                    }
                    if (v3_4 == null) {
                        this.y("Failed to bind service - service may not be available");
                    }
                    return v3_4;
                } else {
                    String v4_0 = new Object[0];
                    v0_0.v("GuiTaskServiceManager").r("Context not initialized", v4_0);
                    this.y("Context not initialized");
                    return 0;
                }
            } else {
                Object[] v2_0 = new Object[0];
                v0_0.v("GuiTaskServiceManager").a("Service already connected", v2_0);
                return 1;
            }
        } catch (int v9_4) {
            throw v9_4;
        }
    }

    public final com.yunke.guitask.service.TaskResult t()
    {
        try {
            timber.log.Timber$b v1_0 = this.c;
            com.yunke.guitask.service.TaskResult v2 = 0;
        } catch (kotlinx.coroutines.flow.q v5_2) {
            throw v5_2;
        }
        if (v1_0 != null) {
            try {
                timber.log.Timber$b v1_6 = v1_0.K();
            } catch (kotlinx.coroutines.flow.q v5_1) {
                Object[] v3_1 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_1, "getTaskResult RemoteException", v3_1);
                return v2;
            } catch (kotlinx.coroutines.flow.q v5_6) {
                Object[] v3_0 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_6, "getTaskResult error", v3_0);
                return v2;
            }
            if (v1_6 != null) {
                this.i.setValue(v1_6);
            }
            v2 = v1_6;
            return v2;
        } else {
            Object[] v3_3 = new Object[0];
            timber.log.Timber.a.v("GuiTaskServiceManager").r("getTaskResult: Service not connected", v3_3);
            return 0;
        }
    }

    public final com.yunke.guitask.service.TaskStatus u()
    {
        try {
            timber.log.Timber$b v1_0 = this.c;
        } catch (Exception v5_3) {
            throw v5_3;
        }
        if (v1_0 != null) {
            try {
                timber.log.Timber$b v1_7 = v1_0.B();
                this.k.setValue(v1_7);
                com.yunke.guitask.service.TaskStatus v2_1 = v1_7;
            } catch (Exception v5_2) {
                Object[] v3_1 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_2, "getTaskStatus RemoteException", v3_1);
            } catch (Exception v5_1) {
                Object[] v3_0 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v5_1, "getTaskStatus error", v3_0);
            }
            return v2_1;
        } else {
            Object[] v3_3 = new Object[0];
            timber.log.Timber.a.v("GuiTaskServiceManager").r("getTaskStatus: Service not connected", v3_3);
            return 0;
        }
    }

    public final void v(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (this.b == null) {
            this.b = p3.getApplicationContext();
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.v("GuiTaskServiceManager").a("initialize", v1_1);
        }
        return;
    }

    public final boolean w()
    {
        try {
            if ((!this.e) || (this.c == null)) {
                int v2_3 = 0;
            } else {
                v2_3 = 1;
            }
        } catch (int v2_1) {
            throw v2_1;
        }
        return v2_3;
    }

    public final void y(String p1)
    {
        return;
    }

    public final void z(android.os.IBinder p4)
    {
        this.D();
        if (p4 != null) {
            try {
                p4.linkToDeath(this.q, 0);
                Object[] v2 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").a("registerDeathRecipient success", v2);
                return;
            } catch (android.os.RemoteException v3_1) {
                Object[] v0_1 = new Object[0];
                timber.log.Timber.a.v("GuiTaskServiceManager").t(v3_1, "registerDeathRecipient error", v0_1);
            }
        }
        return;
    }
}
