package com.yunke.helper.script.growupnew;
public final class WeChatGrowUpBaseScript$getTaskId$2$1$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    WeChatGrowUpBaseScript$getTaskId$2$1$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        super.onError(p4);
        Object v0_3 = com.yunke.helper.script.Script.a.n();
        kotlinx.coroutines.CancellableContinuation v4_7 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("getTaskId onError=");
        v1_2.append(v4_7);
        com.yunke.util.j.a(v0_3, v1_2.toString());
        if ((this.a.isActive()) && (!this.a.isCompleted())) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        kotlinx.coroutines.CancellableContinuation v3_7 = com.yunke.helper.script.Script.a.n();
        Object v4_4 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("getTaskId onFailure=");
        v0_2.append(v4_4);
        com.yunke.util.j.a(v3_7, v0_2.toString());
        if ((this.a.isActive()) && (!this.a.isCompleted())) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "body");
        kotlinx.coroutines.CancellableContinuation v0_1 = com.yunke.helper.script.Script.a;
        kotlin.Result$Companion v1_5 = v0_1.n();
        String v2_1 = com.yunke.util.GsonUtils.a;
        int v3_3 = v2_1.d(p7);
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("getTaskId onSuccess=");
        v4_1.append(v3_3);
        com.yunke.util.j.a(v1_5, v4_1.toString());
        if (kotlin.jvm.internal.Intrinsics.areEqual(p7.getCode(), "10000")) {
            Object v7_3;
            Object v7_2 = ((com.yunke.repository.model.TiktokGrowUpGetIdModel) p7.getData());
            if (v7_2 == null) {
                v7_3 = 0;
            } else {
                v7_3 = v7_2.getId();
            }
            if (!android.text.TextUtils.isEmpty(v7_3)) {
                kotlinx.coroutines.CancellableContinuation v0_2 = v0_1.n();
                kotlin.Result$Companion v1_4 = new StringBuilder();
                v1_4.append("getTaskId 成功获取id=");
                v1_4.append(v7_3);
                com.yunke.util.j.a(v0_2, v1_4.toString());
                if ((this.a.isActive()) && (!this.a.isCompleted())) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(v7_3));
                }
            } else {
                com.yunke.util.j.a(v0_1.n(), "getTaskId 返回的id为空");
                if ((this.a.isActive()) && (!this.a.isCompleted())) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(0));
                    return;
                }
            }
        } else {
            kotlinx.coroutines.CancellableContinuation v0_10 = v0_1.n();
            Object v7_11 = v2_1.d(p7);
            kotlin.Result$Companion v1_8 = new StringBuilder();
            v1_8.append("getTaskId 返回code不正确，body=");
            v1_8.append(v7_11);
            com.yunke.util.j.a(v0_10, v1_8.toString());
            if ((this.a.isActive()) && (!this.a.isCompleted())) {
                this.a.resumeWith(kotlin.Result.constructor-impl(0));
                return;
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
