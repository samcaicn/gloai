package com.yunke.helper.compose.theme;
public final class ViewStyles$MiniSwitchStyle {
    public static final int i;
    private final float a;
    private final float b;
    private final float c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final int h;

    static ViewStyles$MiniSwitchStyle()
    {
        return;
    }

    private ViewStyles$MiniSwitchStyle(float p1, float p2, float p3, long p4, long p6, long p8, long p10, int p12)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p6;
        this.f = p8;
        this.g = p10;
        this.h = p12;
        return;
    }

    public synthetic ViewStyles$MiniSwitchStyle(float p14, float p15, float p16, long p17, long p19, long p21, long p23, int p25, int p26, kotlin.jvm.internal.DefaultConstructorMarker p27)
    {
        float v1_1;
        if ((p26 & 1) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = com.yunke.helper.compose.theme.AppDimensions.a.pf();
        }
        float v2_1;
        if ((p26 & 2) == 0) {
            v2_1 = p15;
        } else {
            v2_1 = com.yunke.helper.compose.theme.AppDimensions.a.ef();
        }
        float v3_1;
        if ((p26 & 4) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = com.yunke.helper.compose.theme.AppDimensions.a.Af();
        }
        long v4_1;
        if ((p26 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU();
        }
        long v9;
        if ((p26 & 16) == 0) {
            v9 = p19;
        } else {
            v9 = androidx.compose.ui.graphics.ColorKt.Color(4279662591);
        }
        long v11_0;
        if ((p26 & 32) == 0) {
            v11_0 = p21;
        } else {
            v11_0 = androidx.compose.ui.graphics.ColorKt.Color(4293848814);
        }
        long v6_3;
        if ((p26 & 64) == 0) {
            v6_3 = p23;
        } else {
            v6_3 = androidx.compose.ui.graphics.ColorKt.Color(4279662591);
        }
        int v0_2;
        if ((p26 & 128) == 0) {
            v0_2 = p25;
        } else {
            v0_2 = 150;
        }
        this(v1_1, v2_1, v3_1, v4_1, v9, v11_0, v6_3, v0_2, 0);
        return;
    }

    public synthetic ViewStyles$MiniSwitchStyle(float p1, float p2, float p3, long p4, long p6, long p8, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        this(p1, p2, p3, p4, p6, p8, p10, p12);
        return;
    }

    public static synthetic com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle j(com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle p0, float p1, float p2, float p3, long p4, long p6, long p8, long p10, int p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p13 & 16) != 0) {
            p6 = p0.e;
        }
        if ((p13 & 32) != 0) {
            p8 = p0.f;
        }
        if ((p13 & 64) != 0) {
            p10 = p0.g;
        }
        if ((p13 & 128) != 0) {
            p12 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p6, p8, p10, p12);
    }

    public final float a()
    {
        return this.a;
    }

    public final float b()
    {
        return this.b;
    }

    public final float c()
    {
        return this.c;
    }

    public final long d()
    {
        return this.d;
    }

    public final long e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle)) {
                if (androidx.compose.ui.unit.Dp.equals-impl0(this.a, ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).a)) {
                    if (androidx.compose.ui.unit.Dp.equals-impl0(this.b, ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).b)) {
                        if (androidx.compose.ui.unit.Dp.equals-impl0(this.c, ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).c)) {
                            if (androidx.compose.ui.graphics.Color.equals-impl0(this.d, ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).d)) {
                                if (androidx.compose.ui.graphics.Color.equals-impl0(this.e, ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).e)) {
                                    if (androidx.compose.ui.graphics.Color.equals-impl0(this.f, ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).f)) {
                                        if (androidx.compose.ui.graphics.Color.equals-impl0(this.g, ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).g)) {
                                            if (this.h == ((com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle) p8).h) {
                                                return 1;
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long f()
    {
        return this.f;
    }

    public final long g()
    {
        return this.g;
    }

    public final int h()
    {
        return this.h;
    }

    public int hashCode()
    {
        return ((((((((((((((androidx.compose.ui.unit.Dp.hashCode-impl(this.a) * 31) + androidx.compose.ui.unit.Dp.hashCode-impl(this.b)) * 31) + androidx.compose.ui.unit.Dp.hashCode-impl(this.c)) * 31) + androidx.compose.ui.graphics.Color.hashCode-impl(this.d)) * 31) + androidx.compose.ui.graphics.Color.hashCode-impl(this.e)) * 31) + androidx.compose.ui.graphics.Color.hashCode-impl(this.f)) * 31) + androidx.compose.ui.graphics.Color.hashCode-impl(this.g)) * 31) + Integer.hashCode(this.h));
    }

    public final com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle i(float p15, float p16, float p17, long p18, long p20, long p22, long p24, int p26)
    {
        return new com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle(p15, p16, p17, p18, p20, p22, p24, p26, 0);
    }

    public final int k()
    {
        return this.h;
    }

    public final long l()
    {
        return this.e;
    }

    public final long m()
    {
        return this.d;
    }

    public final float n()
    {
        return this.c;
    }

    public final float o()
    {
        return this.b;
    }

    public final long p()
    {
        return this.g;
    }

    public final float q()
    {
        return this.a;
    }

    public final long r()
    {
        return this.f;
    }

    public String toString()
    {
        String v0_1 = androidx.compose.ui.unit.Dp.toString-impl(this.a);
        String v1_1 = androidx.compose.ui.unit.Dp.toString-impl(this.b);
        String v2_1 = androidx.compose.ui.unit.Dp.toString-impl(this.c);
        String v3_0 = androidx.compose.ui.graphics.Color.toString-impl(this.d);
        String v4_1 = androidx.compose.ui.graphics.Color.toString-impl(this.e);
        String v5_1 = androidx.compose.ui.graphics.Color.toString-impl(this.f);
        String v6_1 = androidx.compose.ui.graphics.Color.toString-impl(this.g);
        int v7 = this.h;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("MiniSwitchStyle(trackWidth=");
        v8_1.append(v0_1);
        v8_1.append(", trackHeight=");
        v8_1.append(v1_1);
        v8_1.append(", thumbRadius=");
        v8_1.append(v2_1);
        v8_1.append(", thumbColor=");
        v8_1.append(v3_0);
        v8_1.append(", checkedTrackColor=");
        v8_1.append(v4_1);
        v8_1.append(", uncheckedTrackColor=");
        v8_1.append(v5_1);
        v8_1.append(", trackTransitionColor=");
        v8_1.append(v6_1);
        v8_1.append(", animationDuration=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
