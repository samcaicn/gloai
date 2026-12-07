package com.yunke.helper.ui;
public final class UiTestActivity$text$2 extends com.yunke.net.a {

    UiTestActivity$text$2()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-----获取大模型消息--onError");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("-----获取大模型消息--onFailure");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        x2.b v0_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("-----获取大模型消息--onSuccess");
        v1_1.append(v0_2);
        com.yunke.util.j.d(v1_1.toString());
        if ((p4 != null) && (p4.getData() != null)) {
            android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.StringIdBatchIdEntity) p4.getData()).getId());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
