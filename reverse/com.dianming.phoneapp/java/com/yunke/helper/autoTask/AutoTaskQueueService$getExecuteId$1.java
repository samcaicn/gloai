package com.yunke.helper.autoTask;
public final class AutoTaskQueueService$getExecuteId$1 implements com.yunke.helper.autoTask.AiNetUtil$TaskCallback {
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService a;

    AutoTaskQueueService$getExecuteId$1(com.yunke.helper.autoTask.AutoTaskQueueService p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "action");
        if ((!android.text.TextUtils.isEmpty(p4)) && (kotlin.jvm.internal.Intrinsics.areEqual("handleTaskOther", p4))) {
            com.yunke.helper.autoTask.AutoTaskQueueService.f(this.a, p2);
        }
        return;
    }
}
