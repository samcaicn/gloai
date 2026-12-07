package com.yunke.util;
public final class StellarActionHelper {
    public static final com.yunke.util.StellarActionHelper a = None;
    private static final String b = "StellarActionHelper";
    private static final String c = "StellarActionHelper has not been initialized";
    private static final String d = "StellarActionHelper has no stellar permission";
    private static volatile com.yunke.util.StellarHostBridge e;
    private static volatile boolean f;

    static StellarActionHelper()
    {
        com.yunke.util.StellarActionHelper.a = new com.yunke.util.StellarActionHelper();
        return;
    }

    private StellarActionHelper()
    {
        return;
    }

    public static final void a(String p1, com.yunke.util.InjectSdkHelper$ActionResultCallback p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "callback");
        com.yunke.util.StellarActionHelper.s(p1, 4, p2);
        return;
    }

    public static final boolean b(String p3, String p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.StellarHostBridge v0_4 = com.yunke.util.StellarActionHelper.a;
        if (v0_4.i()) {
            com.yunke.util.StellarHostBridge v0_1 = v0_4.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.clearAndInputText(p3, p4, new com.yunke.util.StellarActionHelper$a(p5));
            }
        } else {
            return 0;
        }
    }

    public static final boolean c(String p3, int p4, int p5, com.yunke.util.InjectSdkHelper$ActionResultCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        com.yunke.util.StellarHostBridge v0_3 = com.yunke.util.StellarActionHelper.a;
        if (v0_3.i()) {
            com.yunke.util.StellarHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.click(p3, p4, p5, new com.yunke.util.StellarActionHelper$b(p6));
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.util.StellarHostBridge d()
    {
        return com.yunke.util.StellarActionHelper.e;
    }

    public static final boolean e(String p3, int p4, int p5, com.yunke.util.InjectSdkHelper$ActionResultCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        com.yunke.util.StellarHostBridge v0_3 = com.yunke.util.StellarActionHelper.a;
        if (v0_3.i()) {
            com.yunke.util.StellarHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.doubleClick(p3, p4, p5, new com.yunke.util.StellarActionHelper$c(p6));
            }
        } else {
            return 0;
        }
    }

    public static final declared_synchronized void f(com.yunke.util.StellarHostBridge p2, android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "hostBridge");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if ((com.yunke.util.StellarActionHelper.a.d() == null) || (!com.yunke.util.StellarActionHelper.f)) {
            com.yunke.util.StellarActionHelper.t(p2);
            com.yunke.util.StellarActionHelper.k(p3);
            return;
        } else {
            return;
        }
    }

    public static final int g()
    {
        int v0_0 = com.yunke.util.StellarActionHelper.a;
        com.yunke.util.StellarHostBridge v1 = v0_0.d();
        if (v1 != null) {
            return v1.getScreenHeight();
        } else {
            v0_0.o();
            return 0;
        }
    }

    public static final int h()
    {
        int v0_0 = com.yunke.util.StellarActionHelper.a;
        com.yunke.util.StellarHostBridge v1 = v0_0.d();
        if (v1 != null) {
            return v1.getScreenWidth();
        } else {
            v0_0.o();
            return 0;
        }
    }

    private final boolean i()
    {
        String v1_2 = this.d();
        if (v1_2 != null) {
            try {
                String v1_3 = v1_2.a();
            } catch (String v1_4) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("hasStellarPermission error: ");
                v2_2.append(v1_4.getMessage());
                com.yunke.util.j.c("StellarActionHelper", v2_2.toString());
                return 0;
            }
            if (v1_3 != null) {
                return v1_3;
            } else {
                com.yunke.util.j.c("StellarActionHelper", "StellarActionHelper has no stellar permission");
                return v1_3;
            }
        } else {
            return this.o();
        }
    }

    public static final boolean j()
    {
        int v0_0 = com.yunke.util.StellarActionHelper.a;
        String v1_1 = v0_0.d();
        if (v1_1 != null) {
            try {
                return v1_1.a();
            } catch (int v0_6) {
                String v1_3 = new StringBuilder();
                v1_3.append("hasStellarPermission error: ");
                v1_3.append(v0_6.getMessage());
                com.yunke.util.j.c("StellarActionHelper", v1_3.toString());
                return 0;
            }
        } else {
            return v0_0.o();
        }
    }

    public static final declared_synchronized void k(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (!com.yunke.util.StellarActionHelper.f) {
            String v1_4 = com.yunke.util.StellarActionHelper.a;
            com.yunke.util.StellarHostBridge v2 = v1_4.d();
            if (v2 != null) {
                String v3_1 = p3.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "context.applicationContext");
                v2.init(v3_1);
                com.yunke.util.StellarActionHelper.f = 1;
                com.yunke.util.j.c("StellarActionHelper", "StellarActionHelper init success");
                return;
            } else {
                v1_4.o();
                return;
            }
        } else {
            return;
        }
    }

    public static final boolean l(String p9, int p10, int p11, String p12, com.yunke.util.InjectSdkHelper$ActionResultCallback p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "callback");
        com.yunke.util.StellarActionHelper v0_3 = com.yunke.util.StellarActionHelper.a;
        if (v0_3.i()) {
            com.yunke.util.StellarHostBridge v3 = v0_3.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.inputTextAt(p9, p10, p11, p12, new com.yunke.util.StellarActionHelper$d(p13));
            }
        } else {
            return 0;
        }
    }

    public static final boolean m(String p3, String p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.StellarHostBridge v0_4 = com.yunke.util.StellarActionHelper.a;
        if (v0_4.i()) {
            com.yunke.util.StellarHostBridge v0_1 = v0_4.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.inputText(p3, p4, new com.yunke.util.StellarActionHelper$e(p5));
            }
        } else {
            return 0;
        }
    }

    public static final boolean n()
    {
        String v0_4 = com.yunke.util.StellarActionHelper.a.d();
        if (v0_4 != null) {
            if (com.yunke.util.StellarActionHelper.f) {
                try {
                    return v0_4.a();
                } catch (String v0_1) {
                    String v2_1 = new StringBuilder();
                    v2_1.append("isReady error: ");
                    v2_1.append(v0_1.getMessage());
                    com.yunke.util.j.c("StellarActionHelper", v2_1.toString());
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean o()
    {
        com.yunke.util.j.c("StellarActionHelper", "StellarActionHelper has not been initialized");
        return 0;
    }

    public static final boolean p(String p10, int p11, int p12, long p13, com.yunke.util.InjectSdkHelper$ActionResultCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "callback");
        com.yunke.util.StellarActionHelper v0_2 = com.yunke.util.StellarActionHelper.a;
        if (v0_2.i()) {
            com.yunke.util.StellarHostBridge v3 = v0_2.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.longClick(p10, p11, p12, p13, new com.yunke.util.StellarActionHelper$g(p15));
            }
        } else {
            return 0;
        }
    }

    public static final boolean q(String p3, int p4, int p5, com.yunke.util.InjectSdkHelper$ActionResultCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        com.yunke.util.StellarHostBridge v0_3 = com.yunke.util.StellarActionHelper.a;
        if (v0_3.i()) {
            com.yunke.util.StellarHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.longClick(p3, p4, p5, new com.yunke.util.StellarActionHelper$f(p6));
            }
        } else {
            return 0;
        }
    }

    public static final boolean r(String p3, int[] p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keyCodes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.StellarHostBridge v0_4 = com.yunke.util.StellarActionHelper.a;
        if (v0_4.i()) {
            com.yunke.util.StellarHostBridge v0_1 = v0_4.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.pressKeyCombo(p3, p4, new com.yunke.util.StellarActionHelper$h(p5));
            }
        } else {
            return 0;
        }
    }

    public static final boolean s(String p3, int p4, com.yunke.util.InjectSdkHelper$ActionResultCallback p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.util.StellarHostBridge v0_3 = com.yunke.util.StellarActionHelper.a;
        if (v0_3.i()) {
            com.yunke.util.StellarHostBridge v0_1 = v0_3.d();
            if (v0_1 == null) {
                return 0;
            } else {
                return v0_1.pressKey(p3, p4, new com.yunke.util.StellarActionHelper$i(p5));
            }
        } else {
            return 0;
        }
    }

    public static final declared_synchronized void t(com.yunke.util.StellarHostBridge p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "hostBridge");
        com.yunke.util.StellarActionHelper.e = p2;
        com.yunke.util.StellarActionHelper.f = 0;
        return;
    }

    public static final boolean u(String p10, int[] p11, int[] p12, long p13, com.yunke.util.InjectSdkHelper$ActionResultCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "xPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "yPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "callback");
        com.yunke.util.StellarActionHelper v0_4 = com.yunke.util.StellarActionHelper.a;
        if (v0_4.i()) {
            com.yunke.util.StellarHostBridge v3 = v0_4.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.swipePath(p10, p11, p12, p13, new com.yunke.util.StellarActionHelper$j(p15));
            }
        } else {
            return 0;
        }
    }

    public static final boolean v(String p11, int p12, int p13, int p14, int p15, long p16, com.yunke.util.InjectSdkHelper$ActionResultCallback p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "callback");
        com.yunke.util.StellarActionHelper v1_2 = com.yunke.util.StellarActionHelper.a;
        if (v1_2.i()) {
            com.yunke.util.StellarHostBridge v2_0 = v1_2.d();
            if (v2_0 == null) {
                return 0;
            } else {
                return v2_0.swipe(p11, p12, p13, p14, p15, p16, new com.yunke.util.StellarActionHelper$l(p18));
            }
        } else {
            return 0;
        }
    }

    public static final boolean w(String p10, int p11, int p12, int p13, int p14, com.yunke.util.InjectSdkHelper$ActionResultCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "callback");
        com.yunke.util.StellarActionHelper v0_2 = com.yunke.util.StellarActionHelper.a;
        if (v0_2.i()) {
            com.yunke.util.StellarHostBridge v3 = v0_2.d();
            if (v3 == null) {
                return 0;
            } else {
                return v3.swipe(p10, p11, p12, p13, p14, new com.yunke.util.StellarActionHelper$k(p15));
            }
        } else {
            return 0;
        }
    }
}
