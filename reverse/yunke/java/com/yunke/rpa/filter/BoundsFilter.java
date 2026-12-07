package com.yunke.rpa.filter;
public final class BoundsFilter implements o3.c {
    public static final com.yunke.rpa.filter.BoundsFilter$Companion Companion;
    public final android.graphics.Rect a;
    public final int b;

    static BoundsFilter()
    {
        com.yunke.rpa.filter.BoundsFilter.Companion = new com.yunke.rpa.filter.BoundsFilter$Companion(0);
        return;
    }

    public BoundsFilter(android.graphics.Rect p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mBounds");
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "node");
        com.yunke.rpa.util.b v0_2 = this.b;
        if (v0_2 == null) {
            return kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.util.b.a.a(p5), this.a);
        } else {
            if (v0_2 == 1) {
                if (this.a.width() != com.yunke.rpa.util.b.a.a(p5).width()) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if (v0_2 == 2) {
                    if (this.a.height() != com.yunke.rpa.util.b.a.a(p5).height()) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    if (v0_2 == 3) {
                        return this.a.contains(com.yunke.rpa.util.b.a.a(p5));
                    } else {
                        if (v0_2 == 4) {
                            return com.yunke.rpa.util.b.a.a(p5).contains(this.a);
                        } else {
                            return 0;
                        }
                    }
                }
            }
        }
    }

    public String toString()
    {
        String v1_0;
        String v0_0 = java.util.Locale.getDefault();
        String v1_1 = this.b;
        if (v1_1 == null) {
            v1_0 = "Equals";
        } else {
            if (v1_1 == 1) {
                v1_0 = "Equals-Width";
            } else {
                if (v1_1 == 2) {
                    v1_0 = "Equals-Height";
                } else {
                    if (v1_1 == 3) {
                        v1_0 = "Inside";
                    } else {
                        if (v1_1 == 4) {
                            v1_0 = "Contains";
                        } else {
                            v1_0 = "";
                        }
                    }
                }
            }
        }
        String v5_6 = String.format(v0_0, "bounds%s(%d, %d, %d, %d)", java.util.Arrays.copyOf(new Object[] {v1_0, Integer.valueOf(this.a.left), Integer.valueOf(this.a.top), Integer.valueOf(this.a.right), Integer.valueOf(this.a.bottom)}), 5));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "format(...)");
        return v5_6;
    }
}
