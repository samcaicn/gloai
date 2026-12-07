package com.yunke.helper.service;
public final class BackgroundRefreshService$getWwWindowShowLatestTask$1 extends com.yunke.net.a {

    BackgroundRefreshService$getWwWindowShowLatestTask$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        if (p4.getData() == null) {
            com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
            return;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("12", ((com.yunke.common.net.entity.TaskEntity) p4.getData()).getTaskType())) {
                com.yunke.common.utils.b0.s("key_new_ww_task_json", new com.google.gson.Gson().toJson(p4.getData()));
                return;
            } else {
                com.yunke.util.j.c("wxz", "BackgroundRefreshService：获取企业微信最新任务  自动化群发不添加到最新任务中");
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
