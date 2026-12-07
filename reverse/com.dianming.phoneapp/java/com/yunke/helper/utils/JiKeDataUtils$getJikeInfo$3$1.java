package com.yunke.helper.utils;
public final class JiKeDataUtils$getJikeInfo$3$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    JiKeDataUtils$getJikeInfo$3$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        kotlinx.coroutines.CancellableContinuation v3_5 = com.yunke.util.GsonUtils.a.d(p3);
        Object v0_5 = new StringBuilder();
        v0_5.append("--getJikeInfo---onError--");
        v0_5.append(v3_5);
        com.yunke.util.j.c("getJikeInfo", v0_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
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
        kotlinx.coroutines.CancellableContinuation v2_5 = p3.getMessage();
        Object v3_5 = new StringBuilder();
        v3_5.append("--getJikeInfo---onFailure--");
        v3_5.append(v2_5);
        com.yunke.util.j.c("getJikeInfo", v3_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlinx.coroutines.CancellableContinuation v0_4 = com.yunke.util.GsonUtils.a.d(p4);
        kotlin.Result$Companion v1_2 = new StringBuilder();
        v1_2.append("--getJikeInfo---onSuccess--");
        v1_2.append(v0_4);
        com.yunke.util.j.c("getJikeInfo", v1_2.toString());
        if (this.a.isActive()) {
            Object v4_3;
            kotlinx.coroutines.CancellableContinuation v0_3 = this.a;
            if (p4 == null) {
                v4_3 = 0;
            } else {
                Object v4_2 = ((com.yunke.common.net.entity.JiKeInfoEntity) p4.getData());
                if (v4_2 == null) {
                } else {
                    v4_3 = v4_2.getValue();
                }
            }
            v0_3.resumeWith(kotlin.Result.constructor-impl(v4_3));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
