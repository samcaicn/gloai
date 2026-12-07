package com.yunke.base.utils;
public abstract class h {

    public static final String a(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<this>");
        String v0_2 = new java.io.StringWriter();
        p2.printStackTrace(new java.io.PrintWriter(v0_2));
        String v2_1 = v0_2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "toString(...)");
        return v2_1;
    }
}
