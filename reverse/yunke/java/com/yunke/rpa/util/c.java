package com.yunke.rpa.util;
public final class c {
    public static final com.yunke.rpa.util.c a;

    static c()
    {
        com.yunke.rpa.util.c.a = new com.yunke.rpa.util.c();
        return;
    }

    private c()
    {
        return;
    }

    public static synthetic boolean m(com.yunke.rpa.util.c p0, float p1, float p2, long p3, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 1500;
        }
        return p0.l(p1, p2, p3);
    }

    public final boolean a(String p5)
    {
        if (p5.length() != 0) {
            if (this.c("input keyevent 123")) {
                int v4_1 = p5.length();
                int v5_1 = 0;
                while (v5_1 < v4_1) {
                    if (com.yunke.rpa.util.c.a.c("input keyevent 67")) {
                        android.os.SystemClock.sleep(20);
                        v5_1++;
                    } else {
                        return 0;
                    }
                }
                return 1;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String b(String p5)
    {
        if (p5.length() != 0) {
            StringBuilder v0_1 = new StringBuilder(p5.length());
            int v4_3 = 0;
            while (v4_3 < p5.length()) {
                String v1_0 = p5.charAt(v4_3);
                if (v1_0 != 32) {
                    if ((v1_0 != 34) && ((v1_0 != 92) && ((v1_0 != 36) && ((v1_0 != 38) && ((v1_0 != 124) && ((v1_0 != 60) && ((v1_0 != 62) && ((v1_0 != 59) && ((v1_0 != 40) && ((v1_0 != 41) && (v1_0 != 96))))))))))) {
                        v0_1.append(v1_0);
                    } else {
                        v0_1.append(92);
                        v0_1.append(v1_0);
                    }
                } else {
                    v0_1.append("%s");
                }
                v4_3++;
            }
            int v4_1 = v0_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "toString(...)");
            return v4_1;
        } else {
            return p5;
        }
    }

    public final boolean c(String p2)
    {
        if (com.yunke.rpa.util.RootUtils.e() != com.yunke.rpa.util.RootUtils$RootMethod.NONE) {
            com.yunke.rpa.util.RootUtils.c(p2);
            return 1;
        } else {
            return 0;
        }
    }

    public final android.app.Application d()
    {
        try {
            android.app.Application v0_4 = Class.forName("android.app.ActivityThread").getMethod("currentApplication", 0).invoke(0, 0);
        } catch (Exception) {
            return 0;
        }
        if (!(v0_4 instanceof android.app.Application)) {
            return 0;
        } else {
            return ((android.app.Application) v0_4);
        }
    }

    public final boolean e(String p3)
    {
        if (p3.length() != 0) {
            if (!this.j(p3)) {
                String v3_2 = this.b(p3);
                StringBuilder v0_3 = new StringBuilder();
                v0_3.append("input text ");
                v0_3.append(v3_2);
                return this.c(v0_3.toString());
            } else {
                return this.f(p3);
            }
        } else {
            return 1;
        }
    }

    public final boolean f(String p3)
    {
        if (this.h(p3)) {
            android.os.SystemClock.sleep(100);
            return this.c("input keyevent 279");
        } else {
            return 0;
        }
    }

    public final boolean g(android.graphics.Rect p4, String p5, String p6)
    {
        if (this.k(((float) p4.centerX()), ((float) p4.centerY()))) {
            android.os.SystemClock.sleep(100);
            if (this.a(p5)) {
                if (p6.length() != 0) {
                    return this.e(p6);
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean h(String p4)
    {
        try {
            int v3_5;
            int v3_4 = this.d();
            android.content.ClipboardManager v1_1 = 0;
        } catch (Exception) {
            return 0;
        }
        if (v3_4 == 0) {
            v3_5 = 0;
        } else {
            v3_5 = v3_4.getSystemService("clipboard");
        }
        if ((v3_5 instanceof android.content.ClipboardManager)) {
            v1_1 = ((android.content.ClipboardManager) v3_5);
        }
        if (v1_1 != null) {
            v1_1.setPrimaryClip(android.content.ClipData.newPlainText("rpa_input", p4));
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean i(android.view.accessibility.AccessibilityNodeInfo p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        if (p4 != null) {
            try {
                android.graphics.Rect v1_1 = new android.graphics.Rect();
                p4.getBoundsInScreen(v1_1);
            } catch (Exception) {
                return 0;
            }
            if (!v1_1.isEmpty()) {
                String v4_2;
                String v4_1 = p4.getText();
                if (v4_1 == null) {
                    v4_2 = 0;
                } else {
                    v4_2 = v4_1.toString();
                }
                if (v4_2 == null) {
                    v4_2 = "";
                }
                return this.g(v1_1, v4_2, p5);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean j(String p4)
    {
        int v0 = 0;
        while (v0 < p4.length()) {
            if (p4.charAt(v0) <= 127) {
                v0++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public final boolean k(float p1, float p2)
    {
        return this.o(k4.b.b(p1), k4.b.b(p2));
    }

    public final boolean l(float p8, float p9, long p10)
    {
        return this.n(k4.b.b(p8), k4.b.b(p9), k4.b.b(p8), k4.b.b(p9), p10);
    }

    public final boolean n(int p3, int p4, int p5, int p6, long p7)
    {
        long v7_1 = kotlin.ranges.a.e(p7, 50);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("input swipe ");
        v0_2.append(p3);
        v0_2.append(" ");
        v0_2.append(p4);
        v0_2.append(" ");
        v0_2.append(p5);
        v0_2.append(" ");
        v0_2.append(p6);
        v0_2.append(" ");
        v0_2.append(v7_1);
        return this.c(v0_2.toString());
    }

    public final boolean o(int p3, int p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("input tap ");
        v0_1.append(p3);
        v0_1.append(" ");
        v0_1.append(p4);
        return this.c(v0_1.toString());
    }
}
