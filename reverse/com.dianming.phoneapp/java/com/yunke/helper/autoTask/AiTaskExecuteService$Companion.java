package com.yunke.helper.autoTask;
public final class AiTaskExecuteService$Companion {

    private AiTaskExecuteService$Companion()
    {
        return;
    }

    public synthetic AiTaskExecuteService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.autoTask.AiTaskExecuteService$Companion p0, com.yunke.helper.mqtt.AiTaskEntity p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.a(p1, p2);
        return;
    }

    public final void a(com.yunke.helper.mqtt.AiTaskEntity p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.putExtra("aiTaskEntity", com.yunke.util.GsonUtils.a.d(p4));
        v1_1.putExtra("isFromMqtt", p5);
        v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AiTaskExecuteService);
        com.yunke.helper.UiApp.mContext.startService(v1_1);
        return;
    }
}
