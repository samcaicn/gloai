package com.yunke.service;
public final class TaskCompleteService extends android.app.IntentService {

    public TaskCompleteService()
    {
        super(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.service.TaskCompleteService).getSimpleName());
        return;
    }

    private final void a(com.yunke.common.net.request.TaskCompleteBody p3)
    {
        retrofit2.Call v0_1 = new StringBuilder();
        v0_1.append("TaskCompleteService--- 调用添加好友任务完成的接口, ");
        v0_1.append(com.yunke.util.GsonUtils.a.d(p3));
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.common.net.d.with().O0(p3).enqueue(new com.yunke.service.TaskCompleteService$onAddFriendSingleCompleteCheckTaskKey$1(this, p3));
        return;
    }

    protected void onHandleIntent(android.content.Intent p2)
    {
        if (p2 != null) {
            com.yunke.common.net.request.TaskCompleteBody v2_1 = p2.getSerializableExtra("data");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type com.yunke.common.net.request.TaskCompleteBody");
            this.a(((com.yunke.common.net.request.TaskCompleteBody) v2_1));
        }
        return;
    }
}
