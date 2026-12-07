package com.yunke.helper.service;
public final class BackgroundRefreshService$getWxWindowShowLatestTask$1 extends com.yunke.net.a {

    BackgroundRefreshService$getWxWindowShowLatestTask$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        super.onError(p5);
        com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
        String v1_3 = p5.getMessage();
        StringBuilder v2_0 = new StringBuilder();
        v2_0.append("---getWxWindowShowLatestTask---3333");
        v2_0.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_0.toString());
        String v5_1 = p5.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-------getTask____onError");
        v0_2.append(v5_1);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        if (p5.getData() == null) {
            com.yunke.util.LogUtils.a.c("---getWxWindowShowLatestTask---2222");
            com.yunke.util.j.d("-------getTask____1111异常清空");
            com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
            return;
        } else {
            String v0_2 = com.yunke.util.GsonUtils.a.d(p5.getData());
            String v2_2 = new StringBuilder();
            v2_2.append("-------getTask____1111");
            v2_2.append(v0_2);
            com.yunke.util.j.d(v2_2.toString());
            com.yunke.util.LogUtils.a.c("---getWxWindowShowLatestTask---1111");
            com.yunke.common.utils.b0.s("key_new_wx_task_json", new com.google.gson.Gson().toJson(p5.getData()));
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
