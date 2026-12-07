package com.yunke.helper.ui.wxMessageReceiver.pipeline;
final class WxMessageProcessor$uploadImage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage b;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor c;

    WxMessageProcessor$uploadImage$2(com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p1, com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2$1 v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p9);
                Object v9_8 = com.yunke.helper.ui.wxMessageReceiver.WxgfImageUtil.a;
                com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2$1 v1_1 = v9_8.b(this.b.G(), this.b.F());
                if (v1_1 != null) {
                    Object v9_1 = v9_8.a(v1_1);
                    if (v9_1 != null) {
                        long v4_3 = (com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.a(this.c) * 1000);
                        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2$1 v1_5 = new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2$1(this.b, v9_1, this.c, 0);
                        this.a = 1;
                        p9 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(v4_3, v1_5, this);
                        if (p9 == v0_0) {
                            return v0_0;
                        }
                    } else {
                        Object v9_3 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.c);
                        String v0_2 = this.b.L();
                        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2$1 v1_7 = new StringBuilder();
                        v1_7.append("图片解密失败，跳过: svrid=");
                        v1_7.append(v0_2);
                        com.yunke.util.j.c(v9_3, v1_7.toString());
                        return 0;
                    }
                } else {
                    Object v9_5 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.c);
                    String v0_5 = this.b.L();
                    com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2$1 v1_9 = new StringBuilder();
                    v1_9.append("图片无可用字节，跳过: svrid=");
                    v1_9.append(v0_5);
                    com.yunke.util.j.c(v9_5, v1_9.toString());
                    return 0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p9);
                }
            }
        } catch (Object v9_9) {
            String v0_9 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.c);
            Object v9_10 = v9_9.getMessage();
            com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2$1 v1_11 = new StringBuilder();
            v1_11.append("图片上传流程异常: ");
            v1_11.append(v9_10);
            com.yunke.util.j.c(v0_9, v1_11.toString());
            return 0;
        }
        return ((String) p9);
    }
}
