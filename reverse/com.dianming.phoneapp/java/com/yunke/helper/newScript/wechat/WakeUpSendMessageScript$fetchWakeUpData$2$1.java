package com.yunke.helper.newScript.wechat;
public final class WakeUpSendMessageScript$fetchWakeUpData$2$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.newScript.wechat.WakeUpSendMessageScript a;
    final synthetic kotlin.coroutines.Continuation b;

    WakeUpSendMessageScript$fetchWakeUpData$2$1(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.util.j.c(this.a.v(), "获取数据失败");
        this.b.resumeWith(kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.emptyList()));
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
        com.yunke.util.j.c(this.a.v(), "获取数据网络错误");
        this.b.resumeWith(kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.emptyList()));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        Object v5_1;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            Object v5_4 = ((com.yunke.entity.YunKeNewListEntity) p5.getData());
            if (v5_4 == null) {
            } else {
                v5_1 = v5_4.getList();
            }
        }
        if (v5_1 == null) {
            v5_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        kotlin.coroutines.Continuation v0_1 = this.a.v();
        kotlin.Result$Companion v1_0 = v5_1.size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("获取数据成功: ");
        v2_1.append(v1_0);
        v2_1.append(" 条");
        com.yunke.util.j.c(v0_1, v2_1.toString());
        this.b.resumeWith(kotlin.Result.constructor-impl(v5_1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
