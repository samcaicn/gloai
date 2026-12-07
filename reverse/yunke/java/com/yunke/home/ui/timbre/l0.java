package com.yunke.home.ui.timbre;
public abstract class l0 {

    public static final String a(int p2)
    {
        String v2_5 = kotlin.ranges.a.d(p2, 0);
        String v2_4 = String.format(java.util.Locale.getDefault(), "%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf((v2_5 / 60)), Integer.valueOf((v2_5 % 60))}), 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "format(...)");
        return v2_4;
    }
}
