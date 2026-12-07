package com.yunke.helper.script.wechat;
final class WechatSendMoneyScript$getNewMoneyData$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.model.BtyxQueueIdBody b;

    WechatSendMoneyScript$getNewMoneyData$2(com.yunke.repository.model.BtyxQueueIdBody p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.wechat.WechatSendMoneyScript$getNewMoneyData$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatSendMoneyScript$getNewMoneyData$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CompletableDeferred v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            kotlinx.coroutines.CompletableDeferred v1_1 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(0, 1, 0);
            try {
                com.yunke.common.net.d.witchNewWxz().X(this.b).enqueue(new com.yunke.helper.script.wechat.WechatSendMoneyScript$getNewMoneyData$2$1(v1_1));
            } catch (String v3_2) {
                String v4_4 = com.yunke.helper.script.Script.a.n();
                String v3_3 = v3_2.getMessage();
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("--getNewMoneyData-exception--");
                v5_1.append(v3_3);
                com.yunke.util.j.c(v4_4, v5_1.toString());
                v1_1.complete(0);
            }
            this.a = 1;
            Object v8_1 = v1_1.await(this);
            if (v8_1 != v0_0) {
                return v8_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
                return p8;
            }
        }
    }
}
