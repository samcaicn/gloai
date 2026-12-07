package com.yunke.helper.newScript.wechat;
final class SyncWechatLabelScript$g$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.SyncWechatLabelScript b;
    final synthetic com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity c;

    SyncWechatLabelScript$g$c(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p1, com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g$c(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g$c) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            IllegalStateException v10_4 = this.b;
            String v3 = this.c.getTags();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "customer.tags");
            java.util.List v1_3 = kotlin.text.StringsKt.split$default(v3, new String[] {","}), 0, 0, 6, 0);
            this.a = 1;
            IllegalStateException v10_1 = com.yunke.helper.newScript.wechat.SyncWechatLabelScript.O(v10_4, v1_3, this);
            if (v10_1 != v0_0) {
                return v10_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            }
        }
    }
}
