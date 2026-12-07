package com.yunke.helper.service;
public final class TaskManagerService$pushAutoTaskLog$1 extends com.yunke.net.a {

    TaskManagerService$pushAutoTaskLog$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        String v3_2;
        super.onError(p3);
        if (p3 == null) {
            v3_2 = 0;
        } else {
            v3_2 = p3.getMessage();
        }
        String v3_3 = com.yunke.util.GsonUtils.a.d(v3_2);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("pushAutoTaskLog----任务状态上传onError---");
        v0_2.append(v3_3);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.util.j.d("pushAutoTaskLog----任务状态上传成功---");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("pushAutoTaskLog----任务状态上传onFailure---");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
