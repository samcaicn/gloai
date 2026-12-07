package com.yunke.api.live;
public final class a {
    public static final com.yunke.api.live.a a;
    public static final String b;
    public static android.accessibilityservice.AccessibilityService c;
    public static boolean d;
    public static android.accessibilityservice.GestureDescription$StrokeDescription e;
    public static float f;
    public static float g;
    public static float h;
    public static float i;
    public static int j;

    static a()
    {
        com.yunke.api.live.a.a = new com.yunke.api.live.a();
        String v0_3 = com.yunke.api.live.a.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getSimpleName(...)");
        com.yunke.api.live.a.b = v0_3;
        return;
    }

    private a()
    {
        return;
    }

    public static final synthetic String a()
    {
        return com.yunke.api.live.a.b;
    }

    public static final synthetic void b(android.accessibilityservice.GestureDescription$StrokeDescription p0)
    {
        com.yunke.api.live.a.e = p0;
        return;
    }

    public static synthetic void i(com.yunke.api.live.a p0, float p1, float p2, long p3, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 1500;
        }
        p0.h(p1, p2, p3);
        return;
    }

    public final void c(android.accessibilityservice.AccessibilityService p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "service");
        com.yunke.api.live.a.c = p1;
        return;
    }

    public final void d()
    {
        com.yunke.api.live.a.c = 0;
        this.l();
        return;
    }

    public final boolean e()
    {
        return com.yunke.api.live.a.d;
    }

    public final boolean f()
    {
        int v1_0 = com.yunke.api.live.a.c;
        if (v1_0 == 0) {
            return 0;
        } else {
            return v1_0.performGlobalAction(1);
        }
    }

    public final void g(float p8, float p9)
    {
        if (com.yunke.api.live.a.c != null) {
            timber.log.Timber$b v0_7 = new android.accessibilityservice.GestureDescription$Builder();
            String v2_3 = new android.graphics.Path();
            v2_3.moveTo(p8, p9);
            v0_7.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_3, 0, 100));
            android.accessibilityservice.GestureDescription vtmp2 = v0_7.build();
            StringBuilder v1_1 = com.yunke.api.live.a.c;
            if (v1_1 != null) {
                v1_1.dispatchGesture(vtmp2, 0, 0);
            }
            timber.log.Timber$b v0_3 = timber.log.Timber.a.v(com.yunke.api.live.a.b);
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("执行点击手势 x=");
            v1_4.append(p8);
            v1_4.append(" y=");
            v1_4.append(p9);
            Object[] v9_1 = new Object[0];
            v0_3.a(v1_4.toString(), v9_1);
        }
        return;
    }

    public final void h(float p8, float p9, long p10)
    {
        if (com.yunke.api.live.a.c != null) {
            String v0_5 = new android.accessibilityservice.GestureDescription$Builder();
            android.graphics.Path v2_1 = new android.graphics.Path();
            v2_1.moveTo(p8, p9);
            v0_5.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_1, 0, p10));
            timber.log.Timber$b v10_1 = v0_5.build();
            StringBuilder v11_0 = com.yunke.api.live.a.c;
            if (v11_0 != null) {
                v11_0.dispatchGesture(v10_1, 0, 0);
            }
            timber.log.Timber$b v10_3 = timber.log.Timber.a.v(com.yunke.api.live.a.b);
            StringBuilder v11_3 = new StringBuilder();
            v11_3.append("执行长按手势 x=");
            v11_3.append(p8);
            v11_3.append(" y=");
            v11_3.append(p9);
            v11_3.append(" duration=");
            v11_3.append(p10);
            Object[] v9_1 = new Object[0];
            v10_3.a(v11_3.toString(), v9_1);
        }
        return;
    }

    public final boolean j()
    {
        int v1_0 = com.yunke.api.live.a.c;
        if (v1_0 == 0) {
            return 0;
        } else {
            return v1_0.performGlobalAction(2);
        }
    }

    public final void k(float p10, float p11)
    {
        try {
            this.l();
            com.yunke.api.live.a.d = 1;
            com.yunke.api.live.a.f = p10;
            com.yunke.api.live.a.g = p11;
            com.yunke.api.live.a.h = p10;
            com.yunke.api.live.a.i = p11;
            com.yunke.api.live.a.j = (com.yunke.api.live.a.j + 1);
            com.yunke.api.live.a.e = 0;
        } catch (String v0_0) {
            com.yunke.api.live.a$a v11_5 = new Object[0];
            timber.log.Timber.a.v(com.yunke.api.live.a.b).t(v0_0, "startDrag error", v11_5);
            com.yunke.api.live.a.e = 0;
            return;
        }
        if (com.yunke.api.live.a.c != null) {
            android.accessibilityservice.GestureDescription v9_2 = new android.accessibilityservice.GestureDescription$Builder;
            v9_2();
            android.graphics.Path v3_1 = new android.graphics.Path();
            v3_1.moveTo(p10, p11);
            android.accessibilityservice.GestureDescription$StrokeDescription v2_1 = new android.accessibilityservice.GestureDescription$StrokeDescription(v3_1, 0, 20, 1);
            com.yunke.api.live.a.e = v2_1;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            v9_2.addStroke(v2_1);
            android.accessibilityservice.GestureDescription v9_4 = v9_2.build();
            timber.log.Timber$b v10_1 = com.yunke.api.live.a.c;
            if (v10_1 != null) {
                v10_1.dispatchGesture(v9_4, new com.yunke.api.live.a$a(), 0);
                return;
            }
        } else {
        }
        return;
    }

    public final void l()
    {
        if (com.yunke.api.live.a.d) {
            if (com.yunke.api.live.a.e != null) {
                if (com.yunke.api.live.a.c != null) {
                    Object[] v3_0 = new Object[0];
                    timber.log.Timber.a.v(com.yunke.api.live.a.b).a("强制结束连续手势", v3_0);
                    android.graphics.Path v5_1 = new android.graphics.Path();
                    v5_1.moveTo(com.yunke.api.live.a.h, com.yunke.api.live.a.i);
                    v5_1.lineTo(com.yunke.api.live.a.h, com.yunke.api.live.a.i);
                    android.accessibilityservice.GestureDescription$StrokeDescription v4_0 = com.yunke.api.live.a.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                    android.accessibilityservice.GestureDescription v0_4 = v4_0.continueStroke(v5_1, 0, 50, 0);
                    android.accessibilityservice.AccessibilityService v2_4 = new android.accessibilityservice.GestureDescription$Builder();
                    v2_4.addStroke(v0_4);
                    android.accessibilityservice.GestureDescription v0_5 = v2_4.build();
                    android.accessibilityservice.AccessibilityService v2_5 = com.yunke.api.live.a.c;
                    if (v2_5 != null) {
                        v2_5.dispatchGesture(v0_5, 0, 0);
                    }
                }
                com.yunke.api.live.a.d = 0;
                com.yunke.api.live.a.e = 0;
                return;
            } else {
                com.yunke.api.live.a.d = 0;
                return;
            }
        } else {
            return;
        }
    }

    public final void m(float p10, float p11)
    {
        if (com.yunke.api.live.a.d) {
            if (com.yunke.api.live.a.e != null) {
                if (com.yunke.api.live.a.c != null) {
                    android.graphics.Path v3_1 = new android.graphics.Path();
                    v3_1.moveTo(com.yunke.api.live.a.h, com.yunke.api.live.a.i);
                    v3_1.lineTo(p10, p11);
                    android.accessibilityservice.GestureDescription$StrokeDescription v2_1 = com.yunke.api.live.a.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    android.accessibilityservice.GestureDescription v10_1 = v2_1.continueStroke(v3_1, 0, 100, 0);
                    android.accessibilityservice.AccessibilityService v11_2 = new android.accessibilityservice.GestureDescription$Builder();
                    v11_2.addStroke(v10_1);
                    android.accessibilityservice.GestureDescription v10_2 = v11_2.build();
                    android.accessibilityservice.AccessibilityService v11_3 = com.yunke.api.live.a.c;
                    if (v11_3 != null) {
                        v11_3.dispatchGesture(v10_2, new com.yunke.api.live.a$b(), 0);
                    }
                }
                com.yunke.api.live.a.d = 0;
                com.yunke.api.live.a.e = 0;
                return;
            } else {
                com.yunke.api.live.a.d = 0;
                return;
            }
        } else {
            return;
        }
    }

    public final void n(float p8, float p9)
    {
        try {
            if (com.yunke.api.live.a.d) {
                if (com.yunke.api.live.a.e != null) {
                    if (com.yunke.api.live.a.c == null) {
                        com.yunke.api.live.a.h = p8;
                        com.yunke.api.live.a.i = p9;
                        return;
                    } else {
                        android.accessibilityservice.AccessibilityService v1_0 = new android.graphics.Path();
                        v1_0.moveTo(com.yunke.api.live.a.h, com.yunke.api.live.a.i);
                        v1_0.lineTo(p8, p9);
                        android.accessibilityservice.GestureDescription v0_1 = com.yunke.api.live.a.e;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                        android.accessibilityservice.GestureDescription$StrokeDescription v7_3 = v0_1.continueStroke(v1_0, 0, 20, 1);
                        android.accessibilityservice.GestureDescription v0_3 = new android.accessibilityservice.GestureDescription$Builder();
                        v0_3.addStroke(v7_3);
                        android.accessibilityservice.GestureDescription v0_4 = v0_3.build();
                        android.accessibilityservice.AccessibilityService v1_1 = com.yunke.api.live.a.c;
                        if (v1_1 != null) {
                            v1_1.dispatchGesture(v0_4, new com.yunke.api.live.a$c(), 0);
                        }
                        com.yunke.api.live.a.e = v7_3;
                        com.yunke.api.live.a.h = p8;
                        com.yunke.api.live.a.i = p9;
                        return;
                    }
                } else {
                    com.yunke.api.live.a.h = p8;
                    com.yunke.api.live.a.i = p9;
                    return;
                }
            } else {
                return;
            }
        } catch (android.accessibilityservice.GestureDescription v0_5) {
            Object[] v9_3 = new Object[0];
            timber.log.Timber.a.v(com.yunke.api.live.a.b).t(v0_5, "updateDrag error", v9_3);
            return;
        }
    }
}
