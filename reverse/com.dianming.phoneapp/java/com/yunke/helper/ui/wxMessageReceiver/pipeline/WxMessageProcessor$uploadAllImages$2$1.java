package com.yunke.helper.ui.wxMessageReceiver.pipeline;
final class WxMessageProcessor$uploadAllImages$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor b;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage c;

    WxMessageProcessor$uploadAllImages$2$1(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p1, com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadAllImages$2$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadAllImages$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_10 = this.b;
            StringBuilder v1_5 = this.c;
            this.a = 1;
            p4 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.g(v4_10, v1_5, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        if (((String) p4) == null) {
            this.c.Q("");
            kotlin.Unit v4_6 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.b);
            String v0_4 = this.c.L();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("图片上传失败: svrid=");
            v1_2.append(v0_4);
            com.yunke.util.j.c(v4_6, v1_2.toString());
        } else {
            this.c.Q(((String) p4));
            kotlin.Unit v4_8 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.b);
            String v0_8 = this.c.L();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("图片上传成功: svrid=");
            v1_4.append(v0_8);
            com.yunke.util.j.a(v4_8, v1_4.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
