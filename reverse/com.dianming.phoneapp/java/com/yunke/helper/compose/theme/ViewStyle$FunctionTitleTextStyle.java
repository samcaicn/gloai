package com.yunke.helper.compose.theme;
public final class ViewStyle$FunctionTitleTextStyle {
    public static final int d;
    private final long a;
    private final androidx.compose.ui.text.font.FontWeight b;
    private final long c;

    static ViewStyle$FunctionTitleTextStyle()
    {
        return;
    }

    private ViewStyle$FunctionTitleTextStyle(long p2, androidx.compose.ui.text.font.FontWeight p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fontWeight");
        this.a = p2;
        this.b = p4;
        this.c = p5;
        return;
    }

    public synthetic ViewStyle$FunctionTitleTextStyle(long p1, androidx.compose.ui.text.font.FontWeight p3, long p4, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        this(p1, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle e(com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle p6, long p7, androidx.compose.ui.text.font.FontWeight p9, long p10, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.a;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.b;
        }
        if ((p12 & 4) != 0) {
            p10 = p6.c;
        }
        return p6.d(p7, p9, p10);
    }

    public final long a()
    {
        return this.a;
    }

    public final androidx.compose.ui.text.font.FontWeight b()
    {
        return this.b;
    }

    public final long c()
    {
        return this.c;
    }

    public final com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle d(long p9, androidx.compose.ui.text.font.FontWeight p11, long p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "fontWeight");
        return new com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle(p9, p11, p12, 0);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle)) {
                if (androidx.compose.ui.unit.TextUnit.equals-impl0(this.a, ((com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle) p8).b)) {
                        if (androidx.compose.ui.graphics.Color.equals-impl0(this.c, ((com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle) p8).c)) {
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
            return 1;
        }
    }

    public final long f()
    {
        return this.c;
    }

    public final long g()
    {
        return this.a;
    }

    public final androidx.compose.ui.text.font.FontWeight h()
    {
        return this.b;
    }

    public int hashCode()
    {
        return ((((androidx.compose.ui.unit.TextUnit.hashCode-impl(this.a) * 31) + this.b.hashCode()) * 31) + androidx.compose.ui.graphics.Color.hashCode-impl(this.c));
    }

    public final androidx.compose.ui.text.TextStyle i()
    {
        return new androidx.compose.ui.text.TextStyle(this.c, this.a, this.b, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194296, 0);
    }

    public String toString()
    {
        String v0_4 = androidx.compose.ui.unit.TextUnit.toString-impl(this.a);
        androidx.compose.ui.text.font.FontWeight v1 = this.b;
        String v2_1 = androidx.compose.ui.graphics.Color.toString-impl(this.c);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("FunctionTitleTextStyle(fontSize=");
        v3_1.append(v0_4);
        v3_1.append(", fontWeight=");
        v3_1.append(v1);
        v3_1.append(", color=");
        v3_1.append(v2_1);
        v3_1.append(")");
        return v3_1.toString();
    }
}
