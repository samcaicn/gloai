package com.yunke.helper.service;
public final class BackgroundRefreshService$getNotReadNum$1 extends com.yunke.net.a {

    BackgroundRefreshService$getNotReadNum$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        if (p5.getData() != null) {
            com.jeremyliao.liveeventbus.LiveEventBus.get("home_msg_state_refresh").post(p5.getData());
            String v1_0 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            String v1_2 = ((com.yunke.common.net.entity.MsgNotReadEntity) v1_0).getNotReadCount();
            String v5_2 = new com.google.gson.Gson().toJson(p5.getData());
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("------获取红点--- count=");
            v2_3.append(v1_2);
            v2_3.append("---");
            v2_3.append(v5_2);
            com.yunke.util.LogUtils.a.c(v2_3.toString());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
