package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$getWxWindowShowLatestTask$1 extends com.yunke.net.a {

    MainViewModel$getWxWindowShowLatestTask$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        com.yunke.util.j.d("---onError首页清空弹窗SP");
        com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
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
            com.yunke.util.j.d("---首页清空弹窗SP");
            com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
            return;
        } else {
            com.yunke.common.utils.b0.s("key_new_wx_task_json", new com.google.gson.Gson().toJson(p4.getData()));
            int v4_2 = new com.google.gson.Gson().toJson(p4.getData());
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append("---首页设置新的弹窗SP");
            v0_7.append(v4_2);
            com.yunke.util.j.d(v0_7.toString());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
