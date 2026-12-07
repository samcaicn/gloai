package com.yunke.helper.stellar;
public final class StellarManager {
    public static final com.yunke.helper.stellar.StellarManager a;
    private static final kotlinx.coroutines.flow.MutableStateFlow b;
    private static final kotlinx.coroutines.flow.StateFlow c;
    private static roro.stellar.Stellar$OnBinderReceivedListener d;
    private static roro.stellar.Stellar$OnBinderDeadListener e;
    private static roro.stellar.Stellar$OnRequestPermissionResultListener f;
    private static boolean g;
    public static final int h;

    static StellarManager()
    {
        com.yunke.helper.stellar.StellarManager.a = new com.yunke.helper.stellar.StellarManager();
        int v0_3 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(com.yunke.helper.stellar.StellarState$NotRunning.b);
        com.yunke.helper.stellar.StellarManager.b = v0_3;
        com.yunke.helper.stellar.StellarManager.c = v0_3;
        com.yunke.helper.stellar.StellarManager.h = 8;
        return;
    }

    private StellarManager()
    {
        return;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow a()
    {
        return com.yunke.helper.stellar.StellarManager.b;
    }

    public static synthetic void j(com.yunke.helper.stellar.StellarManager p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.i(p1);
        return;
    }

    public final void b(android.content.Context p5)
    {
        com.yunke.helper.stellar.StellarState$Connected v5_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        if (roro.stellar.StellarHelper.a.b(p5)) {
            com.yunke.helper.stellar.StellarState$Connected v5_4 = roro.stellar.Stellar.a;
            if (v5_4.p0()) {
                int v2 = 1;
                if (roro.stellar.Stellar.N(v5_4, 0, 1, 0)) {
                    int v1_2 = v5_4.f0();
                    if (v1_2 != 0) {
                        v2 = 0;
                    }
                    v5_2 = new com.yunke.helper.stellar.StellarState$Connected(v1_2, v2, v5_4.g0());
                } else {
                    v5_2 = com.yunke.helper.stellar.StellarState$Unauthorized.b;
                }
            } else {
                v5_2 = com.yunke.helper.stellar.StellarState$NotRunning.b;
            }
        } else {
            v5_2 = com.yunke.helper.stellar.StellarState$NotInstalled.b;
        }
        com.yunke.helper.stellar.StellarManager.b.setValue(v5_2);
        return;
    }

    public final void c()
    {
        int v0_0 = com.yunke.helper.stellar.StellarManager.d;
        if (v0_0 != 0) {
            roro.stellar.Stellar.a.s0(v0_0);
        }
        int v0_3 = com.yunke.helper.stellar.StellarManager.e;
        if (v0_3 != 0) {
            roro.stellar.Stellar.a.q0(v0_3);
        }
        int v0_4 = com.yunke.helper.stellar.StellarManager.f;
        if (v0_4 != 0) {
            roro.stellar.Stellar.a.u0(v0_4);
        }
        com.yunke.helper.stellar.StellarManager.d = 0;
        com.yunke.helper.stellar.StellarManager.e = 0;
        com.yunke.helper.stellar.StellarManager.f = 0;
        com.yunke.helper.stellar.StellarManager.g = 0;
        return;
    }

    public final Object d(String p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.stellar.StellarManager$a v0_2;
        if (!(p7 instanceof com.yunke.helper.stellar.StellarManager$a)) {
            v0_2 = new com.yunke.helper.stellar.StellarManager$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.stellar.StellarManager$a) p7);
            Object v1_2 = ((com.yunke.helper.stellar.StellarManager$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.stellar.StellarManager$a) p7).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.stellar.StellarManager$b v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            kotlin.Result v7_2 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.stellar.StellarManager$b v2_2 = new com.yunke.helper.stellar.StellarManager$b(p6, 0);
            v0_2.c = 1;
            v7_1 = kotlinx.coroutines.BuildersKt.withContext(v7_2, v2_2, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return ((kotlin.Result) v7_1).unbox-impl();
    }

    public final boolean e()
    {
        return com.yunke.helper.stellar.StellarManager.g;
    }

    public final kotlinx.coroutines.flow.StateFlow f()
    {
        return com.yunke.helper.stellar.StellarManager.c;
    }

    public final void g(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        if (!com.yunke.helper.stellar.StellarManager.g) {
            int v0_7 = new com.yunke.helper.stellar.StellarManager$c(p5);
            roro.stellar.Stellar v1 = roro.stellar.Stellar.a;
            roro.stellar.Stellar.F(v1, v0_7, 0, 2, 0);
            com.yunke.helper.stellar.StellarManager.d = v0_7;
            int v0_1 = com.yunke.helper.stellar.StellarManager$d.a;
            roro.stellar.Stellar.A(v1, v0_1, 0, 2, 0);
            com.yunke.helper.stellar.StellarManager.e = v0_1;
            int v0_3 = new com.yunke.helper.stellar.StellarManager$e(p5);
            roro.stellar.Stellar.H(v1, v0_3, 0, 2, 0);
            com.yunke.helper.stellar.StellarManager.f = v0_3;
            com.yunke.helper.stellar.StellarManager.g = 1;
            this.b(p5);
            return;
        } else {
            this.b(p5);
            return;
        }
    }

    public final boolean h(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return roro.stellar.StellarHelper.a.c(p2);
    }

    public final void i(int p4)
    {
        roro.stellar.Stellar v0 = roro.stellar.Stellar.a;
        if ((v0.p0()) && (!roro.stellar.Stellar.N(v0, 0, 1, 0))) {
            v0.y0("stellar", p4);
        }
        return;
    }

    public final boolean k()
    {
        return roro.stellar.Stellar.a.Q0();
    }

    public final Object l(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.stellar.StellarManager$f(p4, 0), p5);
    }
}
