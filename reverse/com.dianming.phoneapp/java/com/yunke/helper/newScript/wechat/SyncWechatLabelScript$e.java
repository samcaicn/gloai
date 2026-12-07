package com.yunke.helper.newScript.wechat;
final class SyncWechatLabelScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef b;
    final synthetic com.yunke.helper.newScript.wechat.SyncWechatLabelScript c;

    SyncWechatLabelScript$e(kotlin.jvm.internal.Ref$BooleanRef p1, com.yunke.helper.newScript.wechat.SyncWechatLabelScript p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$e(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$e) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            java.util.List v8_6 = this.b;
            if (!v8_6.element) {
                java.util.List v8_3;
                v8_6.element = 1;
                java.util.List v8_2 = com.yunke.helper.newScript.wechat.SyncWechatLabelScript.Q(this.c);
                if (v8_2 == null) {
                    v8_3 = 0;
                } else {
                    v8_3 = v8_2.friendList;
                }
                if (v8_3 == null) {
                    v8_3 = kotlin.collections.CollectionsKt.emptyList();
                }
                com.yunke.helper.newScript.core.LoopBatch v0_2 = this.c;
                Integer v1_0 = v8_3.size();
                int v2_1 = new StringBuilder();
                v2_1.append("开始处理列表数据，共 ");
                v2_1.append(v1_0);
                v2_1.append(" 条");
                com.yunke.helper.newScript.wechat.SyncWechatLabelScript.U(v0_2, v2_1.toString());
                return new com.yunke.helper.newScript.core.LoopBatch(v8_3, 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v8_3.size()));
            } else {
                return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
            }
        }
    }
}
