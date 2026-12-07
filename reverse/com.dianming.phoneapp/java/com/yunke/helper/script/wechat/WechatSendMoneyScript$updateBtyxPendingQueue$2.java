package com.yunke.helper.script.wechat;
final class WechatSendMoneyScript$updateBtyxPendingQueue$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic int c;
    final synthetic String d;

    WechatSendMoneyScript$updateBtyxPendingQueue$2(String p1, int p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.wechat.WechatSendMoneyScript$updateBtyxPendingQueue$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatSendMoneyScript$updateBtyxPendingQueue$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            Object v8_5 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(0, 1, 0);
            try {
                com.yunke.common.net.d.witchNewWxz().k2(new com.yunke.repository.model.UpdateBtyxQueueIdBody(this.b, this.c, this.d)).enqueue(new com.yunke.helper.script.wechat.WechatSendMoneyScript$updateBtyxPendingQueue$2$1(v8_5));
            } catch (Boolean v1_3) {
                String v3_5 = com.yunke.helper.script.Script.a.n();
                Boolean v1_4 = v1_3.getMessage();
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("--updateBtyxPendingQueue-exception--");
                v4_2.append(v1_4);
                com.yunke.util.j.c(v3_5, v4_2.toString());
                v8_5.complete(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
            }
            this.a = 1;
            Object v8_1 = v8_5.await(this);
            if (v8_1 != v0_0) {
                return v8_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
                return p8;
            }
        }
    }
}
