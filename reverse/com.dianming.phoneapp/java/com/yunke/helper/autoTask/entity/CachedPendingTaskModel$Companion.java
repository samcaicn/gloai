package com.yunke.helper.autoTask.entity;
public final class CachedPendingTaskModel$Companion {

    private CachedPendingTaskModel$Companion()
    {
        return;
    }

    public synthetic CachedPendingTaskModel$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.helper.autoTask.entity.CachedPendingTaskModel b(com.yunke.helper.autoTask.entity.CachedPendingTaskModel$Companion p1, com.yunke.repository.db.table.PendingTasksModel p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        return p1.a(p2, p3, p4, p5);
    }

    public final com.yunke.helper.autoTask.entity.CachedPendingTaskModel a(com.yunke.repository.db.table.PendingTasksModel p13, String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "failureReason");
        return new com.yunke.helper.autoTask.entity.CachedPendingTaskModel(p13, 0, 0, 0, p14, p15, p16, 14, 0);
    }

    public final String c()
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "sdf.format(Date())");
        return v0_2;
    }

    public final String d()
    {
        String v0_2 = new java.text.SimpleDateFormat("MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "sdf.format(Date())");
        return v0_2;
    }
}
