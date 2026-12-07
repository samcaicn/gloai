package com.yunke.util;
public final class InjectSdkHelper {
    public static final com.yunke.util.InjectSdkHelper a = None;
    private static final String b = "InjectSdkHelper has not been initialized";
    private static final String c = "InjectSdkHelper has no inject permission";
    private static volatile com.yunke.util.InjectHostBridge d;
    private static volatile boolean e;

    static InjectSdkHelper()
    {
        com.yunke.util.InjectSdkHelper.a = new com.yunke.util.InjectSdkHelper();
        return;
    }

    private InjectSdkHelper()
    {
        return;
    }

    public static final boolean A(String p10, int[] p11, int[] p12, long p13, com.yunke.util.InjectSdkHelper$ActionResultCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "xPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "yPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "callback");
        com.yunke.util.InjectSdkHelper v0_4 = com.yunke.util.InjectSdkHelper.a;
        if (v0_4.m()) {
            com.yunke.util.InjectHostBridge v3 = v0_4.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.swipePath(p10, p11, p12, p13, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p15));
            }
        } else {
            return 0;
        }
    }

    public static final boolean B(String p11, int p12, int p13, int p14, int p15, long p16, com.yunke.util.InjectSdkHelper$ActionResultCallback p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "callback");
        com.yunke.util.InjectSdkHelper v1_2 = com.yunke.util.InjectSdkHelper.a;
        if (v1_2.m()) {
            com.yunke.util.InjectHostBridge v2_0 = v1_2.d();
            if (v2_0 == null) {
                return 0;
            } else {
                return v2_0.swipe(p11, p12, p13, p14, p15, p16, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p18));
            }
        } else {
            return 0;
        }
    }

    public static final boolean C(String p10, int p11, int p12, int p13, int p14, com.yunke.util.InjectSdkHelper$ActionResultCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "callback");
        com.yunke.util.InjectSdkHelper v0_2 = com.yunke.util.InjectSdkHelper.a;
        if (v0_2.m()) {
            com.yunke.util.InjectHostBridge v3 = v0_2.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.swipe(p10, p11, p12, p13, p14, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p15));
            }
        } else {
            return 0;
        }
    }

    public static final void D()
    {
        com.yunke.util.InjectSdkHelper v0 = com.yunke.util.InjectSdkHelper.a;
        com.yunke.util.InjectHostBridge v1 = v0.d();
        if (v1 != null) {
            v1.unregisterObserver();
            return;
        } else {
            v0.r();
            return;
        }
    }

    private final kotlin.jvm.functions.Function2 E(com.yunke.util.InjectSdkHelper$ActionResultCallback p2)
    {
        return new com.yunke.util.InjectSdkHelper$withResultCallback$1(p2);
    }

    public static final void a(String p1, com.yunke.util.InjectSdkHelper$ActionResultCallback p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "callback");
        com.yunke.util.InjectSdkHelper.x(p1, 4, p2);
        return;
    }

    public static final boolean b(String p3, String p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.InjectHostBridge v0_4 = com.yunke.util.InjectSdkHelper.a;
        if (v0_4.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_4.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.clearAndInputText(p3, p4, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p5));
            }
        } else {
            return 0;
        }
    }

    public static final boolean c(String p3, int p4, int p5, com.yunke.util.InjectSdkHelper$ActionResultCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        com.yunke.util.InjectHostBridge v0_3 = com.yunke.util.InjectSdkHelper.a;
        if (v0_3.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.click(p3, p4, p5, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p6));
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.util.InjectHostBridge d()
    {
        return com.yunke.util.InjectSdkHelper.d;
    }

    public static final boolean e(String p3, int p4, String p5, com.yunke.util.InjectSdkHelper$ActionResultCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        com.yunke.util.InjectHostBridge v0_4 = com.yunke.util.InjectSdkHelper.a;
        if (v0_4.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_4.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.deleteAndInputText(p3, p4, p5, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p6));
            }
        } else {
            return 0;
        }
    }

    public static final boolean f(String p3, int p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.InjectHostBridge v0_3 = com.yunke.util.InjectSdkHelper.a;
        if (v0_3.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.deleteText(p3, p4, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p5));
            }
        } else {
            return 0;
        }
    }

    public static final boolean g(String p3, int p4, int p5, com.yunke.util.InjectSdkHelper$ActionResultCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        com.yunke.util.InjectHostBridge v0_3 = com.yunke.util.InjectSdkHelper.a;
        if (v0_3.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.doubleClick(p3, p4, p5, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p6));
            }
        } else {
            return 0;
        }
    }

    public static final declared_synchronized void h(com.yunke.util.InjectHostBridge p3, android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "hostBridge");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.j.c("InjectSdkHelper", "InjectSdkHelper ensureInitialized");
        if (!com.yunke.util.InjectSdkHelper.q()) {
            com.yunke.util.j.c("InjectSdkHelper", "InjectSdkHelper ensureInitialized---111");
            com.yunke.util.InjectSdkHelper.y(p3);
            com.yunke.util.InjectSdkHelper.n(p4);
            return;
        } else {
            return;
        }
    }

    public static final Object i(com.yunke.util.InjectHostBridge p3, android.content.Context p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v3_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.util.InjectSdkHelper$a(p3, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_2;
        }
    }

    public static final int j()
    {
        int v0_0 = com.yunke.util.InjectSdkHelper.a;
        com.yunke.util.InjectHostBridge v1 = v0_0.d();
        if (v1 != null) {
            return v1.getScreenHeight();
        } else {
            v0_0.r();
            return 0;
        }
    }

    public static final int k()
    {
        int v0_0 = com.yunke.util.InjectSdkHelper.a;
        com.yunke.util.InjectHostBridge v1 = v0_0.d();
        if (v1 != null) {
            return v1.getScreenWidth();
        } else {
            v0_0.r();
            return 0;
        }
    }

    public static final boolean l()
    {
        String v1_0 = com.yunke.util.InjectSdkHelper.a;
        StringBuilder v2_3 = v1_0.d();
        if (v2_3 != null) {
            try {
                String v1_3 = v2_3.hasInjectPermission();
            } catch (String v1_4) {
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("InjectSdkHelper hasInjectPermission error: ");
                v2_1.append(v1_4.getMessage());
                com.yunke.util.j.c("InjectSdkHelper", v2_1.toString());
                return 0;
            }
            if (v1_3 != null) {
                return v1_3;
            } else {
                com.yunke.util.j.c("InjectSdkHelper", "InjectSdkHelper hasInjectPermission: no permission");
                return v1_3;
            }
        } else {
            v1_0.r();
            return 0;
        }
    }

    private final boolean m()
    {
        String v1_2 = this.d();
        if (v1_2 != null) {
            try {
                String v1_3 = v1_2.hasInjectPermission();
            } catch (String v1_4) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("InjectSdkHelper hasInjectPermission error: ");
                v2_2.append(v1_4.getMessage());
                com.yunke.util.j.c("InjectSdkHelper", v2_2.toString());
                return 0;
            }
            if (v1_3 != null) {
                return v1_3;
            } else {
                com.yunke.util.j.c("InjectSdkHelper", "InjectSdkHelper has no inject permission");
                return v1_3;
            }
        } else {
            return this.r();
        }
    }

    public static final declared_synchronized void n(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (!com.yunke.util.InjectSdkHelper.e) {
            String v1_4 = com.yunke.util.InjectSdkHelper.a;
            com.yunke.util.InjectHostBridge v2 = v1_4.d();
            if (v2 != null) {
                String v3_1 = p3.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "context.applicationContext");
                v2.init(v3_1);
                com.yunke.util.InjectSdkHelper.e = 1;
                com.yunke.util.j.c("InjectSdkHelper", "InjectSdkHelper init success");
                return;
            } else {
                v1_4.r();
                return;
            }
        } else {
            return;
        }
    }

    public static final boolean o(String p9, int p10, int p11, String p12, com.yunke.util.InjectSdkHelper$ActionResultCallback p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "callback");
        com.yunke.util.InjectSdkHelper v0_3 = com.yunke.util.InjectSdkHelper.a;
        if (v0_3.m()) {
            com.yunke.util.InjectHostBridge v3 = v0_3.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.inputTextAt(p9, p10, p11, p12, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p13));
            }
        } else {
            return 0;
        }
    }

    public static final boolean p(String p3, String p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.InjectHostBridge v0_4 = com.yunke.util.InjectSdkHelper.a;
        if (v0_4.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_4.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.inputText(p3, p4, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p5));
            }
        } else {
            return 0;
        }
    }

    public static final boolean q()
    {
        if ((com.yunke.util.InjectSdkHelper.a.d() == null) || (!com.yunke.util.InjectSdkHelper.e)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean r()
    {
        com.yunke.util.j.c("InjectSdkHelper", "InjectSdkHelper has not been initialized");
        return 0;
    }

    public static final boolean s(String p10, int p11, int p12, long p13, com.yunke.util.InjectSdkHelper$ActionResultCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "callback");
        com.yunke.util.InjectSdkHelper v0_2 = com.yunke.util.InjectSdkHelper.a;
        if (v0_2.m()) {
            com.yunke.util.InjectHostBridge v3 = v0_2.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.longClick(p10, p11, p12, p13, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p15));
            }
        } else {
            return 0;
        }
    }

    public static final boolean t(String p3, int p4, int p5, com.yunke.util.InjectSdkHelper$ActionResultCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        com.yunke.util.InjectHostBridge v0_3 = com.yunke.util.InjectSdkHelper.a;
        if (v0_3.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.longClick(p3, p4, p5, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p6));
            }
        } else {
            return 0;
        }
    }

    public static final boolean u(String p11, int p12, int p13, float p14, float p15, long p16, com.yunke.util.InjectSdkHelper$ActionResultCallback p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "callback");
        com.yunke.util.InjectSdkHelper v1_2 = com.yunke.util.InjectSdkHelper.a;
        if (v1_2.m()) {
            com.yunke.util.InjectHostBridge v2_0 = v1_2.d();
            if (v2_0 == null) {
                return 0;
            } else {
                return v2_0.pinch(p11, p12, p13, p14, p15, p16, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p18));
            }
        } else {
            return 0;
        }
    }

    public static final boolean v(String p10, int p11, int p12, float p13, float p14, com.yunke.util.InjectSdkHelper$ActionResultCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "callback");
        com.yunke.util.InjectSdkHelper v0_2 = com.yunke.util.InjectSdkHelper.a;
        if (v0_2.m()) {
            com.yunke.util.InjectHostBridge v3 = v0_2.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.pinch(p10, p11, p12, p13, p14, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p15));
            }
        } else {
            return 0;
        }
    }

    public static final boolean w(String p3, int[] p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keyCodes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.InjectHostBridge v0_4 = com.yunke.util.InjectSdkHelper.a;
        if (v0_4.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_4.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.pressKeyCombo(p3, p4, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p5));
            }
        } else {
            return 0;
        }
    }

    public static final boolean x(String p3, int p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.InjectHostBridge v0_3 = com.yunke.util.InjectSdkHelper.a;
        if (v0_3.m()) {
            com.yunke.util.InjectHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.pressKey(p3, p4, new com.yunke.util.InjectSdkHelper$withResultCallback$1(p5));
            }
        } else {
            return 0;
        }
    }

    public static final declared_synchronized void y(com.yunke.util.InjectHostBridge p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "hostBridge");
        com.yunke.util.InjectSdkHelper.d = p2;
        com.yunke.util.InjectSdkHelper.e = 0;
        return;
    }

    public static final void z()
    {
        com.yunke.util.InjectSdkHelper v0 = com.yunke.util.InjectSdkHelper.a;
        com.yunke.util.InjectHostBridge v1 = v0.d();
        if (v1 != null) {
            v1.registerObserver();
            return;
        } else {
            v0.r();
            return;
        }
    }
}
