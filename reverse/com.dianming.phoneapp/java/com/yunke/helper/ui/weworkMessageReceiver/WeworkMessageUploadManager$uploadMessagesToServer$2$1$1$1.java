package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeworkMessageUploadManager$uploadMessagesToServer$2$1$1$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    WeworkMessageUploadManager$uploadMessagesToServer$2$1$1$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStringArrayEntity p4)
    {
        kotlinx.coroutines.CancellableContinuation v4_7;
        super.onError(p4);
        if (p4 == null) {
            v4_7 = 0;
        } else {
            v4_7 = p4.getData();
        }
        kotlinx.coroutines.CancellableContinuation v4_8 = com.yunke.util.GsonUtils.a.d(v4_7);
        Object v0_1 = new StringBuilder();
        v0_1.append("uploadMessagesToServer--onError--");
        v0_1.append(v4_8);
        com.yunke.util.j.c("WeworkMessageUploadManager", v0_1.toString());
        if ((this.a.isActive()) && (!this.a.isCompleted())) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void b(com.yunke.entity.YunkeStringArrayEntity p6)
    {
        if ((p6 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "10000"))) {
            kotlin.Result$Companion v1_1;
            kotlin.Result$Companion v1_14 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "body.data");
            if (v1_14.length != 0) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
            if ((v1_1 == null) && ((this.a.isActive()) && (!this.a.isCompleted()))) {
                kotlin.Result$Companion v1_11 = com.yunke.util.GsonUtils.a.d(p6.getData());
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("uploadMessagesToServer--发送记录成功--");
                v3_3.append(v1_11);
                com.yunke.util.j.c("WeworkMessageUploadManager", v3_3.toString());
                kotlinx.coroutines.CancellableContinuation v0_2 = this.a;
                Object v6_9 = p6.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "body.data");
                v0_2.resumeWith(kotlin.Result.constructor-impl(kotlin.collections.ArraysKt.toMutableList(v6_9)));
                return;
            }
        }
        Object v6_1;
        if (p6 == null) {
            v6_1 = 0;
        } else {
            v6_1 = p6.getData();
        }
        Object v6_2 = com.yunke.util.GsonUtils.a.d(v6_1);
        kotlin.Result$Companion v1_9 = new StringBuilder();
        v1_9.append("uploadMessagesToServer--发送记录失败--");
        v1_9.append(v6_2);
        com.yunke.util.j.c("WeworkMessageUploadManager", v1_9.toString());
        if ((this.a.isActive()) && (!this.a.isCompleted())) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStringArrayEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        kotlinx.coroutines.CancellableContinuation v2_7 = p3.getMessage();
        Object v3_5 = new StringBuilder();
        v3_5.append("uploadMessagesToServer--onFailure--");
        v3_5.append(v2_7);
        com.yunke.util.j.c("WeworkMessageUploadManager", v3_5.toString());
        if ((this.a.isActive()) && (!this.a.isCompleted())) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStringArrayEntity) p1));
        return;
    }
}
