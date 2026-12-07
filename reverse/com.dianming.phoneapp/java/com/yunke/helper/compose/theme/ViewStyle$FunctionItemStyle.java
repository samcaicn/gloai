package com.yunke.helper.compose.theme;
public final class ViewStyle$FunctionItemStyle {
    public static final int g;
    private final long a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final float f;

    static ViewStyle$FunctionItemStyle()
    {
        return;
    }

    private ViewStyle$FunctionItemStyle(long p1, float p3, float p4, float p5, float p6, float p7)
    {
        this.a = p1;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic ViewStyle$FunctionItemStyle(long p1, float p3, float p4, float p5, float p6, float p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        this(p1, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle h(com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle p8, long p9, float p11, float p12, float p13, float p14, float p15, int p16, Object p17)
    {
        if ((p16 & 1) != 0) {
            p9 = p8.a;
        }
        if ((p16 & 2) != 0) {
            p11 = p8.b;
        }
        if ((p16 & 4) != 0) {
            p12 = p8.c;
        }
        if ((p16 & 8) != 0) {
            p13 = p8.d;
        }
        if ((p16 & 16) != 0) {
            p14 = p8.e;
        }
        if ((p16 & 32) != 0) {
            p15 = p8.f;
        }
        return p8.g(p9, p11, p12, p13, p14, p15);
    }

    public final long a()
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

    public final float d()
    {
        return this.d;
    }

    public final float e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle)) {
                if (androidx.compose.ui.graphics.Color.equals-impl0(this.a, ((com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle) p8).a)) {
                    if (androidx.compose.ui.unit.Dp.equals-impl0(this.b, ((com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle) p8).b)) {
                        if (androidx.compose.ui.unit.Dp.equals-impl0(this.c, ((com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle) p8).c)) {
                            if (androidx.compose.ui.unit.Dp.equals-impl0(this.d, ((com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle) p8).d)) {
                                if (androidx.compose.ui.unit.Dp.equals-impl0(this.e, ((com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle) p8).e)) {
                                    if (androidx.compose.ui.unit.Dp.equals-impl0(this.f, ((com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle) p8).f)) {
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
            return 1;
        }
    }

    public final float f()
    {
        return this.f;
    }

    public final com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle g(long p10, float p12, float p13, float p14, float p15, float p16)
    {
        return new com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle(p10, p12, p13, p14, p15, p16, 0);
    }

    public int hashCode()
    {
        return ((((((((((androidx.compose.ui.graphics.Color.hashCode-impl(this.a) * 31) + androidx.compose.ui.unit.Dp.hashCode-impl(this.b)) * 31) + androidx.compose.ui.unit.Dp.hashCode-impl(this.c)) * 31) + androidx.compose.ui.unit.Dp.hashCode-impl(this.d)) * 31) + androidx.compose.ui.unit.Dp.hashCode-impl(this.e)) * 31) + androidx.compose.ui.unit.Dp.hashCode-impl(this.f));
    }

    public final long i()
    {
        return this.a;
    }

    public final float j()
    {
        return this.b;
    }

    public final float k()
    {
        return this.f;
    }

    public final float l()
    {
        return this.e;
    }

    public final float m()
    {
        return this.c;
    }

    public final float n()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_1 = androidx.compose.ui.graphics.Color.toString-impl(this.a);
        String v1_1 = androidx.compose.ui.unit.Dp.toString-impl(this.b);
        String v2_1 = androidx.compose.ui.unit.Dp.toString-impl(this.c);
        String v3_0 = androidx.compose.ui.unit.Dp.toString-impl(this.d);
        String v4_1 = androidx.compose.ui.unit.Dp.toString-impl(this.e);
        String v5_1 = androidx.compose.ui.unit.Dp.toString-impl(this.f);
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("FunctionItemStyle(backgroundColor=");
        v6_1.append(v0_1);
        v6_1.append(", cornerRadius=");
        v6_1.append(v1_1);
        v6_1.append(", paddingStart=");
        v6_1.append(v2_1);
        v6_1.append(", paddingTop=");
        v6_1.append(v3_0);
        v6_1.append(", paddingEnd=");
        v6_1.append(v4_1);
        v6_1.append(", paddingBottom=");
        v6_1.append(v5_1);
        v6_1.append(")");
        return v6_1.toString();
    }
}
