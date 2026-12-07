package com.yunke.rpa.uni.filter;
public final class BoundsFilter implements com.yunke.rpa.uni.filter.Filter {
    public static final com.yunke.rpa.uni.filter.BoundsFilter$Companion c = None;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    private final android.graphics.Rect a;
    private final int b;

    static BoundsFilter()
    {
        com.yunke.rpa.uni.filter.BoundsFilter.c = new com.yunke.rpa.uni.filter.BoundsFilter$Companion(0);
        return;
    }

    public BoundsFilter(android.graphics.Rect p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mBounds");
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "node");
        android.graphics.Rect v0_3 = this.b;
        if (v0_3 == null) {
            return kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a.b(p5), this.a);
        } else {
            if (v0_3 == 1) {
                if (this.a.width() != com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a.b(p5).width()) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if (v0_3 == 2) {
                    if (this.a.height() != com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a.b(p5).height()) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    if (v0_3 == 3) {
                        return this.a.contains(com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a.b(p5));
                    } else {
                        if (v0_3 == 4) {
                            return com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a.b(p5).contains(this.a);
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
        String v0_1 = String.format(v0_0, "bounds%s(%d, %d, %d, %d)", java.util.Arrays.copyOf(new Object[] {v1_0, Integer.valueOf(this.a.left), Integer.valueOf(this.a.top), Integer.valueOf(this.a.right), Integer.valueOf(this.a.bottom)}), 5));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "format(locale, format, *args)");
        return v0_1;
    }
}
