package com.yunke.helper.autoTask;
public final class AutoTaskScriptUtil {
    public static final com.yunke.helper.autoTask.AutoTaskScriptUtil a;
    public static final int b;

    static AutoTaskScriptUtil()
    {
        com.yunke.helper.autoTask.AutoTaskScriptUtil.a = new com.yunke.helper.autoTask.AutoTaskScriptUtil();
        return;
    }

    private AutoTaskScriptUtil()
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.autoTask.AutoTaskScriptUtil p0, String p1, com.yunke.repository.db.table.NotificationMessageModel p2, boolean p3, int p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        if ((p5 & 8) != 0) {
            p4 = 1;
        }
        p0.a(p1, p2, p3, p4);
        return;
    }

    public final void a(String p8, com.yunke.repository.db.table.NotificationMessageModel p9, boolean p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "userId");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AutoTaskScriptUtil$a(p10, p9, p11, 0), 3, 0);
        return;
    }
}
