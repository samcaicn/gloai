package com.yunke.helper.appwidget.widget;
public final class GroupWidgetThree$Companion {

    private GroupWidgetThree$Companion()
    {
        return;
    }

    public synthetic GroupWidgetThree$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final java.util.Map a()
    {
        return com.yunke.helper.appwidget.widget.GroupWidgetThree.c();
    }

    public final String b(String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "<this>");
        try {
            String v0_3 = java.security.MessageDigest.getInstance("MD5");
            byte[] v1_1 = p13.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "this as java.lang.String).getBytes(charset)");
            byte[] v3 = v0_3.digest(v1_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "md.digest(toByteArray())");
            String v13_1 = kotlin.collections.ArraysKt.joinToString$default(v3, "", 0, 0, 0, 0, com.yunke.helper.appwidget.widget.GroupWidgetThree$Companion$a.a, 30, 0);
            return v13_1;
        } catch (Exception) {
            return String.valueOf(v13_1.hashCode());
        }
    }
}
