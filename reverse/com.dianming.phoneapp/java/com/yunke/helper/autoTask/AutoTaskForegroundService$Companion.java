package com.yunke.helper.autoTask;
public final class AutoTaskForegroundService$Companion {

    private AutoTaskForegroundService$Companion()
    {
        return;
    }

    public synthetic AutoTaskForegroundService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(android.content.Context p4, android.content.Intent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "targetIntent");
        try {
            com.yunke.util.j.c("AutoTaskForegroundService", "准备启动前台服务");
            String v1_5 = new android.content.Intent(p4, com.yunke.helper.autoTask.AutoTaskForegroundService);
            v1_5.putExtra("extra_target_intent", p5);
            p4.startForegroundService(v1_5);
            com.yunke.util.j.c("AutoTaskForegroundService", "已调用 startForegroundService");
            return;
        } catch (String v4_2) {
            String v4_3 = v4_2.getMessage();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("启动前台服务失败: ");
            v5_2.append(v4_3);
            com.yunke.util.j.c("AutoTaskForegroundService", v5_2.toString());
            return;
        }
    }
}
