package com.yunke.helper.ui.wxMessageReceiver.pipeline;
final class WxMessageProcessor$uploadFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage b;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor c;

    WxMessageProcessor$uploadFile$2(com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p1, com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = this.a;
        try {
            if (v1_3 == null) {
                kotlin.ResultKt.throwOnFailure(p9);
                Object v9_1 = new java.io.File(this.b.B());
                if (v9_1.exists()) {
                    if (v9_1.length() != 0) {
                        Object v9_2 = kotlin.io.FilesKt.readBytes(v9_1);
                        String v1_5 = this.b.A();
                        if (v1_5.length() == 0) {
                            v1_5 = String.valueOf(this.b.L());
                        }
                        long v4_4 = (com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.a(this.c) * 1000);
                        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2$1 v6_3 = new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2$1(v1_5, v9_2, this.c, 0);
                        this.a = 1;
                        p9 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(v4_4, v6_3, this);
                        if (p9 != v0_0) {
                        } else {
                            return v0_0;
                        }
                    } else {
                    }
                }
                Object v9_4 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.c);
                String v0_2 = this.b.L();
                String v1_8 = this.b.B();
                String v2_2 = new StringBuilder();
                v2_2.append("文件不存在或为空，跳过: svrid=");
                v2_2.append(v0_2);
                v2_2.append(", path=");
                v2_2.append(v1_8);
                com.yunke.util.j.c(v9_4, v2_2.toString());
                return 0;
            } else {
                if (v1_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p9);
                }
            }
        } catch (Object v9_9) {
            String v0_7 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.c);
            Object v9_10 = v9_9.getMessage();
            String v1_11 = new StringBuilder();
            v1_11.append("文件上传流程异常: ");
            v1_11.append(v9_10);
            com.yunke.util.j.c(v0_7, v1_11.toString());
            return 0;
        }
        return ((String) p9);
    }
}
