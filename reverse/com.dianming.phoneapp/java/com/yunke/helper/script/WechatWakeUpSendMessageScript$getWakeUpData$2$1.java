package com.yunke.helper.script;
public final class WechatWakeUpSendMessageScript$getWakeUpData$2$1 extends com.yunke.net.a {
    final synthetic kotlin.coroutines.Continuation a;

    WechatWakeUpSendMessageScript$getWakeUpData$2$1(kotlin.coroutines.Continuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getWakeUpData--onError---");
        this.a.resumeWith(kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.emptyList()));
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
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getWakeUpData--onFailure---");
        this.a.resumeWith(kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.emptyList()));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        java.util.List v1_0;
        Integer v0_0 = 0;
        if (p7 == 0) {
            v1_0 = 0;
        } else {
            java.util.List v1_2 = ((com.yunke.entity.YunKeNewListEntity) p7.getData());
            if (v1_2 == null) {
            } else {
                v1_0 = v1_2.getList();
            }
        }
        if (v1_0 == null) {
            v1_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        Integer v4_2;
        String v2_1 = com.yunke.helper.script.Script.a.n();
        String v3_0 = v1_0.size();
        if (p7 == 0) {
            v4_2 = 0;
        } else {
            Integer v4_1 = ((com.yunke.entity.YunKeNewListEntity) p7.getData());
            if (v4_1 == null) {
            } else {
                v4_2 = Integer.valueOf(v4_1.getPages());
            }
        }
        if (p7 != 0) {
            int v7_2 = ((com.yunke.entity.YunKeNewListEntity) p7.getData());
            if (v7_2 != 0) {
                v0_0 = Integer.valueOf(v7_2.getCount());
            }
        }
        int v7_5 = new StringBuilder();
        v7_5.append("---getWakeUpData--onSuccess---");
        v7_5.append(v3_0);
        v7_5.append("---pages--");
        v7_5.append(v4_2);
        v7_5.append("---count--");
        v7_5.append(v0_0);
        com.yunke.util.j.c(v2_1, v7_5.toString());
        this.a.resumeWith(kotlin.Result.constructor-impl(v1_0));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
