package com.yunke.helper.autoTask;
public final class HistoryUploadManager$uploadToServer$2$1$2 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    HistoryUploadManager$uploadToServer$2$1$2(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        kotlinx.coroutines.CancellableContinuation v3_5 = com.yunke.util.GsonUtils.a.d(p3);
        Object v0_5 = new StringBuilder();
        v0_5.append("uploadToServer--onError--");
        v0_5.append(v3_5);
        com.yunke.util.j.c("HistoryUploadManager", v0_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        kotlinx.coroutines.CancellableContinuation v3_4 = com.yunke.util.GsonUtils.a.d(p3);
        Object v0_5 = new StringBuilder();
        v0_5.append("uploadToServer--onSuccess--");
        v0_5.append(v3_4);
        com.yunke.util.j.c("HistoryUploadManager", v0_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
        }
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
        com.yunke.util.j.c("HistoryUploadManager", "uploadToServer--onFailure-");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
