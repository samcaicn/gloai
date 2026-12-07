package com.yunke.helper.ui.wxMessageReceiver;
final class CtripSendTaskQueue$processNext$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper b;
    final synthetic String c;
    final synthetic String d;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher e;

    CtripSendTaskQueue$processNext$1$1(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper p1, String p2, String p3, com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$processNext$1$1(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$processNext$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_5 = this.a;
        try {
            if (v1_5 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue v8_1 = com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a;
                if (!com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a(v8_1, this.b)) {
                    StringBuilder v1_4 = this.c;
                    com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher v3_0 = this.d;
                    com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher v4_1 = new StringBuilder();
                    v4_1.append("[");
                    v4_1.append(v1_4);
                    v4_1.append("] 纯文本消息，直接发送: taskId=");
                    v4_1.append(v3_0);
                    com.yunke.util.j.a("CtripSendTaskQueue", v4_1.toString());
                    StringBuilder v1_8 = this.c;
                    com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher v3_1 = this.e;
                    com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher v4_3 = new java.util.ArrayList();
                    this.a = 3;
                    if (com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.c(v8_1, v1_8, v3_1, v4_3, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue v8_10 = this.c;
                    StringBuilder v1_9 = this.d;
                    String v2_2 = new StringBuilder();
                    v2_2.append("[");
                    v2_2.append(v8_10);
                    v2_2.append("] 包含多媒体内容，开始下载: taskId=");
                    v2_2.append(v1_9);
                    com.yunke.util.j.a("CtripSendTaskQueue", v2_2.toString());
                    StringBuilder v1_11 = this.b.i();
                    this.a = 1;
                    p8 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.d(v1_11, this);
                    if (p8 != v0_0) {
                        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue v8_16 = ((java.util.ArrayList) ((kotlin.Pair) p8).component2());
                        if (!((Boolean) ((kotlin.Pair) p8).component1()).booleanValue()) {
                            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue v8_17 = this.c;
                            String v0_5 = this.d;
                            StringBuilder v1_16 = new StringBuilder();
                            v1_16.append("[");
                            v1_16.append(v8_17);
                            v1_16.append("] 任务下载失败，跳过: taskId=");
                            v1_16.append(v0_5);
                            com.yunke.util.j.c("CtripSendTaskQueue", v1_16.toString());
                            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.b(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a, this.c);
                        } else {
                            StringBuilder v1_17 = this.c;
                            String v2_3 = this.d;
                            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher v4_6 = new StringBuilder();
                            v4_6.append("[");
                            v4_6.append(v1_17);
                            v4_6.append("] 任务下载成功: taskId=");
                            v4_6.append(v2_3);
                            com.yunke.util.j.a("CtripSendTaskQueue", v4_6.toString());
                            String v2_4 = this.c;
                            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher v4_7 = this.e;
                            this.a = 2;
                            if (com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.c(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a, v2_4, v4_7, v8_16, this) == v0_0) {
                                return v0_0;
                            }
                        }
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_5 == 1) {
                    kotlin.ResultKt.throwOnFailure(p8);
                } else {
                    if ((v1_5 != 2) && (v1_5 != 3)) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p8);
                    }
                }
            }
        } catch (com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue v8_4) {
            String v0_2 = this.c;
            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue v8_5 = v8_4.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("[");
            v1_2.append(v0_2);
            v1_2.append("] 任务处理异常: ");
            v1_2.append(v8_5);
            com.yunke.util.j.c("CtripSendTaskQueue", v1_2.toString());
            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.b(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a, this.c);
        }
        return kotlin.Unit.INSTANCE;
    }
}
