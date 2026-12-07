package com.yunke.helper.autoTask.entity;
public final class FailedTaskEntity$Companion {

    private FailedTaskEntity$Companion()
    {
        return;
    }

    public synthetic FailedTaskEntity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic String a(com.yunke.helper.autoTask.entity.FailedTaskEntity$Companion p0)
    {
        return p0.b();
    }

    private final String b()
    {
        String v0_2 = new java.text.SimpleDateFormat("MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "sdf.format(Date())");
        return v0_2;
    }
}
