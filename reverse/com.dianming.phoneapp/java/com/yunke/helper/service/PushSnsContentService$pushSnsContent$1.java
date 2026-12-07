package com.yunke.helper.service;
public final class PushSnsContentService$pushSnsContent$1 extends com.yunke.net.a {

    PushSnsContentService$pushSnsContent$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v3_3 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-----上产分析内容--onError");
        v0_2.append(v3_3);
        com.yunke.util.j.d(v0_2.toString());
        com.yunke.helper.task.TaskId.stop("上传内容异常");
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
        com.yunke.util.j.d("-----上产分析内容--onFailure");
        com.yunke.helper.task.TaskId.stop("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        com.yunke.helper.task.TaskId v0_5 = com.yunke.util.GsonUtils.a.d(p4);
        String v1_4 = new StringBuilder();
        v1_4.append("-----上产分析内容--onSuccess");
        v1_4.append(v0_5);
        com.yunke.util.j.d(v1_4.toString());
        if ((p4 != null) && ((p4.getData() != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.StringIdBatchIdEntity) p4.getData()).getBatchId())))) {
            com.yunke.helper.task.TaskId.get().taskCreateUUID = ((com.yunke.common.net.entity.StringIdBatchIdEntity) p4.getData()).getBatchId();
            com.yunke.helper.task.data.m0.G(((com.yunke.common.net.entity.StringIdBatchIdEntity) p4.getData()).getBatchId());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
