package com.yunke.base.utils;
public abstract class v {

    public static final boolean a(okio.d p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "<this>");
        try {
            okio.d v2_1 = new okio.d();
            p7.G(v2_1, 0, kotlin.ranges.a.i(p7.size(), 64));
            int v7_1 = 0;
        } catch (java.io.EOFException) {
            return 0;
        }
        while (v7_1 < 16) {
            if (!v2_1.t()) {
                boolean v1_3 = v2_1.V();
                if ((!Character.isISOControl(v1_3)) || (Character.isWhitespace(v1_3))) {
                    v7_1++;
                } else {
                    return 0;
                }
            } else {
                break;
            }
        }
        return 1;
    }
}
