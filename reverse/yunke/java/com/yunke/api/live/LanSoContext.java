package com.yunke.api.live;
public final class LanSoContext {
    public static final com.yunke.api.live.LanSoContext a;
    public static final java.util.concurrent.atomic.AtomicBoolean b;
    public static final java.util.concurrent.atomic.AtomicBoolean c;
    public static final java.util.concurrent.atomic.AtomicLong d;
    public static int e;
    public static final java.util.concurrent.atomic.AtomicBoolean f;
    public static long g;

    static LanSoContext()
    {
        com.yunke.api.live.LanSoContext.a = new com.yunke.api.live.LanSoContext();
        com.yunke.api.live.LanSoContext.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.api.live.LanSoContext.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.api.live.LanSoContext.d = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.api.live.LanSoContext.f = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    private LanSoContext()
    {
        return;
    }

    public static synthetic void a(int p0, String p1)
    {
        com.yunke.api.live.LanSoContext.r(p0, p1);
        return;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean b()
    {
        return com.yunke.api.live.LanSoContext.f;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicLong c()
    {
        return com.yunke.api.live.LanSoContext.d;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean d()
    {
        return com.yunke.api.live.LanSoContext.b;
    }

    public static final synthetic Object e(com.yunke.api.live.LanSoContext p0, android.app.Application p1, boolean p2, kotlin.coroutines.c p3)
    {
        return p0.k(p1, p2, p3);
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean f()
    {
        return com.yunke.api.live.LanSoContext.c;
    }

    public static final synthetic void g(com.yunke.api.live.LanSoContext p0)
    {
        p0.p();
        return;
    }

    public static final synthetic Object h(com.yunke.api.live.LanSoContext p0, android.app.Application p1, boolean p2, kotlin.coroutines.c p3)
    {
        return p0.q(p1, p2, p3);
    }

    public static final synthetic void i(com.yunke.api.live.LanSoContext p0, android.app.Application p1)
    {
        p0.t(p1);
        return;
    }

    public static synthetic void m(com.yunke.api.live.LanSoContext p0, android.app.Application p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        p0.l(p1, p2, p3);
        return;
    }

    public static final void r(int p3, String p4)
    {
        if ((p4 != null) && (kotlin.text.StringsKt__StringsKt.K(p4, "this code has requested in 24 hours", 0, 2, 0))) {
            com.yunke.api.live.LanSoContext v3_1 = timber.log.Timber.a.v("LanSo");
            Object[] v0_1 = new StringBuilder();
            v0_1.append("检测到24小时限制错误: ");
            v0_1.append(p4);
            Object[] v0_2 = new Object[0];
            v3_1.d(v0_1.toString(), v0_2);
            com.yunke.api.live.LanSoContext.a.s();
        }
        return;
    }

    public final String j(android.app.Application p8)
    {
        y.d v7_5 = android.provider.Settings$Secure.getString(p8.getContentResolver(), "android_id");
        if ((v7_5 != null) && (v7_5.length() != 0)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_5);
            return v7_5;
        } else {
            y.d v7_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().g();
            String v0_0 = v7_4.b("base_lanso_device_code");
            if ((v0_0 != null) && (v0_0.length() != 0)) {
                return v0_0;
            } else {
                String v1_1 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "toString(...)");
                String v0_3 = kotlin.text.t.B(v1_1, "-", "", 0, 4, 0);
                v7_4.putString("base_lanso_device_code", v0_3);
                return v0_3;
            }
        }
    }

    public final Object k(android.app.Application p12, boolean p13, kotlin.coroutines.c p14)
    {
        com.yunke.api.live.LanSoContext$handleInitializationError$1 v0_2;
        if (!(p14 instanceof com.yunke.api.live.LanSoContext$handleInitializationError$1)) {
            v0_2 = new com.yunke.api.live.LanSoContext$handleInitializationError$1(this, p14);
        } else {
            v0_2 = ((com.yunke.api.live.LanSoContext$handleInitializationError$1) p14);
            Object v1_2 = ((com.yunke.api.live.LanSoContext$handleInitializationError$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.api.live.LanSoContext$handleInitializationError$1) p14).label = (v1_2 - -2147483648);
            }
        }
        Object v14_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v14_1);
            Object v14_3 = (com.yunke.api.live.LanSoContext.e + 1);
            com.yunke.api.live.LanSoContext.e = v14_3;
            if (v14_3 >= 3) {
                Object[] v13_1 = new Object[0];
                timber.log.Timber.a.v("LanSo").d("SDK初始化重试次数已达上限，停止重试", v13_1);
                com.yunke.api.live.LanSoContext.e = 0;
            } else {
                long v6_1 = (((long) v14_3) * 30000);
                Object v14_5 = timber.log.Timber.a.v("LanSo");
                String v8_2 = (v6_1 / ((long) 1000));
                Object[] v5_2 = new StringBuilder();
                v5_2.append("SDK初始化失败，将在");
                v5_2.append(v8_2);
                v5_2.append("秒后进行第");
                v5_2.append(com.yunke.api.live.LanSoContext.e);
                v5_2.append(" 次重试");
                Object[] v5_3 = new Object[0];
                v14_5.r(v5_2.toString(), v5_3);
                v0_2.L$0 = this;
                v0_2.L$1 = p12;
                v0_2.Z$0 = p13;
                v0_2.label = 1;
                if (kotlinx.coroutines.DelayKt.b(v6_1, v0_2) != v1_1) {
                    this.l(p12, 0, p13);
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v11_3 = new IllegalStateException;
                v11_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_3;
            } else {
                p13 = v0_2.Z$0;
                p12 = ((android.app.Application) v0_2.L$1);
                this = ((com.yunke.api.live.LanSoContext) v0_2.L$0);
                kotlin.e.b(v14_1);
            }
        }
        return kotlin.l.a;
    }

    public final void l(android.app.Application p7, boolean p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "application");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.live.LanSoContext$init$1(p8, p7, p9, 0), 3, 0);
        return;
    }

    public final boolean n()
    {
        boolean v0 = com.lansosdk.box.LanSoEditor.isGreenMattingAuth();
        String v2_1 = new StringBuilder();
        v2_1.append("isGreenMattingAuth:");
        v2_1.append(v0);
        Object[] v3_1 = new Object[0];
        timber.log.Timber.a.k(v2_1.toString(), v3_1);
        if (!v0) {
            this.u();
        }
        return v0;
    }

    public final boolean o()
    {
        boolean v0 = com.lansosdk.box.LanSoEditor.isLayerRenderAuth();
        String v2_1 = new StringBuilder();
        v2_1.append("isLayerRenderAuth:");
        v2_1.append(v0);
        Object[] v3_1 = new Object[0];
        timber.log.Timber.a.k(v2_1.toString(), v3_1);
        if (!v0) {
            this.u();
        }
        return v0;
    }

    public final void p()
    {
        com.yunke.api.live.LanSoContext.f.set(1);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.v("LanSo").k("SDK初始化成功，应用运行期间不再重复初始化", v0_3);
        return;
    }

    public final Object q(android.app.Application p11, boolean p12, kotlin.coroutines.c p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.api.live.LanSoContext$performInitialization$1)) {
            v0_2 = new com.yunke.api.live.LanSoContext$performInitialization$1(this, p13);
        } else {
            v0_2 = ((com.yunke.api.live.LanSoContext$performInitialization$1) p13);
            Object[] v1_2 = ((com.yunke.api.live.LanSoContext$performInitialization$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.api.live.LanSoContext$performInitialization$1) p13).label = (v1_2 - -2147483648);
            }
        }
        timber.log.Timber$b v13_1 = v0_2.result;
        Object[] v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v13_1);
            timber.log.Timber$b v13_3 = new byte[592];
            v13_3 = {27, -83, -12, -54, -95, -79, 53, -41, -82, -10, -51, -114, 20, 5, 92, 124, 40, 21, 77, 24, 19, -73, 40, 24, -111, -60, -37, 99, 2, 31, 44, 76, -87, 15, -15, 24, -59, -90, 109, -75, -126, 52, -94, -80, -6, -69, 0, 104, 92, 64, -118, 93, 92, -57, -103, -85, 22, 13, 52, 65, 0, 63, 6, 96, 24, 4, -4, 98, -92, -82, 59, 2, -78, -20, -120, 44, 71, -76, 112, -83, -2, 42, 19, 108, -45, -46, -81, -26, 41, -32, 82, 87, 28, -44, 101, -109, 51, 110, 43, 117, 118, -123, 45, 93, 5, 66, -23, -24, -44, 56, 52, -37, -46, 101, -52, 109, 83, 72, -3, 39, 31, 22, -15, -3, 25, -99, 111, 45, 109, 96, -23, 23, 32, -35, -51, -112, 120, -19, -19, -43, 123, -108, -104, 75, -110, 50, -48, -124, 82, -92, 99, 81, -34, -85, -97, -34, -68, -47, -48, 64, -17, 60, -65, 63, 2, -77, 35, -18, -36, 40, 92, 21, -43, -114, 47, -70, 114, -88, -15, -122, -19, 13, 91, -122, 83, 31, -67, -86, 113, -12, 86, -9, -15, -35, -107, -37, -21, -30, 51, 110, -128, 93, 121, 75, -34, -89, 62, 37, 105, 8, -87, -71, 36, -123, 76, 103, -28, -51, 106, -93, -59, -101, 108, 31, -93, 101, -25, -69, -47, -4, -67, 108, -85, -116, -24, 105, -105, -97, -80, 22, -44, 114, -56, 84, -120, -34, 123, 55, -6, 50, -48, 0, -12, 105, -90, -20, -53, 118, 19, 38, 41, 114, -71, -97, 7, 97, 55, 85, 109, 0, -51, 116, -80, 86, 10, 10, 94, -45, -89, -3, -12, -126, 110, 3, -6, -123, -118, -118, 113, -22, 71, 118, 4, 22, -75, 105, -83, 3, 1, 118, -106, 12, 25, 100, -25, -102, 7, -76, 25, 42, 64, 22, -99, -114, 109, -93, 116, -125, -34, 127, -64, -78, -125, 29, -20, -107, -48, -110, -17, 7, -50, 87, 46, -24, 85, -120, 37, -32, 71, -46, 64, 37, 2, -44, 9, 28, 103, -124, 55, 56, 87, 121, -128, -15, 100, 126, -57, 42, -121, -70, -120, -126, -98, -110, 49, -104, 28, -57, 47, 30, 36, -32, 61, -53, -67, 11, -103, -93, 72, -46, 51, 99, 21, 81, 16, 75, 33, -53, 34, -83, -116, -126, 44, 66, -124, 20, -51, -16, -46, 28, 58, -6, -52, -78, -9, 20, 49, 47, 74, -99, -49, 65, -85, -96, -86, 55, 125, -98, -27, 23, -112, -67, 17, 36, 53, -16, 80, 42, -30, -35, 126, 36, 56, -32, -94, -51, 108, 73, -50, -59, -107, 61, 125, -120, -114, -82, -100, -16, -61, -72, -65, -85, 12, 52, 62, -4, 106, -107, -101, 39, -121, -81, 113, 6, -45, -12, 72, 5, -14, -59, -77, -51, -41, 12, 13, -93, -35, -104, 69, -78, 108, -11, 104, 43, -64, 81, -31, -61, 6, 16, -118, -39, -80, -118, -33, -104, -93, -53, -110, -102, 51, 109, -12, -78, -16, 46, -49, -97, -32, -47, 63, -78, 76, -19, -122, 49, -92, -4, -64, 41, 71, 113, 95, 21, -86, -26, 65, -70, 16, 86, -121, -114, -56, -105, 81, 102, -63, -93, -98, -62, 99, 83, 7, -57, 44, -87, -73, 33, -71, -2, -120, -81, -10, -120, 14, 39, 63, -101, -91, 127, 76, 106, 104, 40, -119, 62, -82, -16, 98, -9, -94, 23, -71, 66, -106, -119, 41, -50, -127, 48, 54, -29, -107, -47, -27, -82, 105, 15, 95, 42, 90, -110};
            String v2_2 = com.yunke.base.utils.j.a.b();
            if (v2_2.length() == 0) {
                v2_2 = com.yunke.api.live.LanSoContext.a.j(p11);
            }
            Boolean v6_2 = timber.log.Timber.a.v("LanSo");
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("initSDKV2 SN:");
            v8_1.append(v2_2);
            v8_1.append(", force=");
            v8_1.append(p12);
            v8_1.append(", retry:");
            v8_1.append(com.yunke.api.live.LanSoContext.e);
            Object[] v7_1 = new Object[0];
            v6_2.a(v8_1.toString(), v7_1);
            com.yunke.api.live.LanSoContext.d.set(System.currentTimeMillis());
            com.lansosdk.box.LanSoEditor.initSDKV2(p11, v13_3, v2_2, 0, d4.a.a(0));
            com.lansosdk.box.LanSoEditor.setDebugMode(0);
            com.lansosdk.box.LanSoEditor.setSDKLogOutListener(new com.yunke.api.live.f());
            v0_2.L$0 = this;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.b(15000, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                this = ((com.yunke.api.live.LanSoContext) v0_2.L$0);
                kotlin.e.b(v13_1);
            }
        }
        boolean v11_6 = this.o();
        boolean v12_5 = this.n();
        timber.log.Timber$b v13_5 = timber.log.Timber.a.v("LanSo");
        String v0_5 = new StringBuilder();
        v0_5.append("SDK初始化完成 - LayerAuth: ");
        v0_5.append(v11_6);
        v0_5.append(", GreenAuth: ");
        v0_5.append(v12_5);
        Object[] v1_5 = new Object[0];
        v13_5.k(v0_5.toString(), v1_5);
        if ((v11_6) || (v12_5)) {
            com.yunke.api.live.LanSoContext.e = 0;
            this.p();
        }
        this.u();
        return kotlin.l.a;
    }

    public final void s()
    {
        com.yunke.api.live.LanSoContext.g = System.currentTimeMillis();
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.v("LanSo").r("记录24小时错误时间，将在25小时后可重试", v0_3);
        return;
    }

    public final void t(android.app.Application p7)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.live.LanSoContext$registerNetworkChanged$1(p7, 0), 3, 0);
        return;
    }

    public final void u()
    {
        return;
    }
}
