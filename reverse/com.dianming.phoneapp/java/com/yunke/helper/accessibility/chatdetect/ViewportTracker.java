package com.yunke.helper.accessibility.chatdetect;
public final class ViewportTracker {
    public static final int b = 8;
    private com.yunke.helper.accessibility.chatdetect.ViewportState a;

    static ViewportTracker()
    {
        return;
    }

    public ViewportTracker()
    {
        return;
    }

    public final com.yunke.helper.accessibility.chatdetect.ViewportState a(int p11, int p12, int p13)
    {
        com.yunke.helper.accessibility.chatdetect.ViewportMode v0_2;
        com.yunke.helper.accessibility.chatdetect.ViewportMode v0_0 = this.a;
        if ((p13 <= 0) || (p12 < (p13 - 1))) {
            if ((v0_0 == null) || ((p11 != v0_0.h()) || ((p12 != v0_0.l()) || (p13 != v0_0.i())))) {
                if ((v0_0 == null) || (v0_0.i() == p13)) {
                    if ((v0_0 == null) || ((p11 >= v0_0.h()) && (p12 >= v0_0.l()))) {
                        v0_2 = com.yunke.helper.accessibility.chatdetect.ViewportMode.c;
                    } else {
                        v0_2 = com.yunke.helper.accessibility.chatdetect.ViewportMode.b;
                    }
                } else {
                    v0_2 = com.yunke.helper.accessibility.chatdetect.ViewportMode.c;
                }
            } else {
                v0_2 = v0_0.j();
            }
        } else {
            v0_2 = com.yunke.helper.accessibility.chatdetect.ViewportMode.a;
        }
        int v1_5 = new com.yunke.helper.accessibility.chatdetect.ViewportState(p11, p12, p13, v0_2, 0, 16, 0);
        this.a = v1_5;
        return v1_5;
    }

    public final void b()
    {
        this.a = 0;
        return;
    }

    public final com.yunke.helper.accessibility.chatdetect.ViewportState c(boolean p10, int p11, int p12)
    {
        int v3;
        if (p11 <= 0) {
            v3 = p12;
        } else {
            v3 = p11;
        }
        com.yunke.helper.accessibility.chatdetect.ViewportState v0_0;
        if (p10 == 0) {
            v0_0 = new com.yunke.helper.accessibility.chatdetect.ViewportState(-1, -1, v3, com.yunke.helper.accessibility.chatdetect.ViewportMode.b, 0, 16, 0);
        } else {
            v0_0 = new com.yunke.helper.accessibility.chatdetect.ViewportState(kotlin.ranges.RangesKt.coerceAtLeast((v3 - p12), 0), (v3 - 1), v3, com.yunke.helper.accessibility.chatdetect.ViewportMode.a, 0, 16, 0);
        }
        this.a = v0_0;
        return v0_0;
    }
}
