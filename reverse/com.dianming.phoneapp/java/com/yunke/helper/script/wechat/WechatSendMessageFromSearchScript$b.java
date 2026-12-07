package com.yunke.helper.script.wechat;
final class WechatSendMessageFromSearchScript$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.request.TaskCompleteBody b;

    WechatSendMessageFromSearchScript$b(com.yunke.common.net.request.TaskCompleteBody p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$b(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            IllegalStateException v5_2 = com.yunke.common.net.d.with().O0(this.b).execute();
            String v0_3 = com.yunke.helper.script.Script.a.n();
            StringBuilder v1_0 = com.yunke.util.GsonUtils.a;
            String v2_1 = v1_0.d(this.b);
            IllegalStateException v5_4 = v1_0.d(v5_2.body());
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("---上传的数据---");
            v1_2.append(v2_1);
            v1_2.append("-----返回的结果---");
            v1_2.append(v5_4);
            com.yunke.util.j.c(v0_3, v1_2.toString());
            return kotlin.Unit.INSTANCE;
        }
    }
}
