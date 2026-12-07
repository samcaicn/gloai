package com.yunke.helper.ui.wxMessageReceiver;
final class WxMessageDispatcher$drainAndProcessBatch$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.Map b;

    WxMessageDispatcher$drainAndProcessBatch$1(java.util.Map p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher$drainAndProcessBatch$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher$drainAndProcessBatch$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_1 = this.a;
        try {
            if (!v1_1) {
                kotlin.ResultKt.throwOnFailure(p8);
                kotlin.Unit v8_1 = com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.f();
                boolean v1_0 = this.b;
                this.a = 1;
                if (v8_1.m(v1_0, this) != v0_0) {
                    kotlin.Unit v8_8 = com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.a;
                    com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.i(0);
                    if (!com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.g().e()) {
                        com.yunke.util.j.a("WxMessageDispatcher", "批处理完成，会话池已清空，定时器停止");
                    } else {
                        com.yunke.util.j.a("WxMessageDispatcher", "批处理完成，会话池仍有数据，继续调度");
                        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.h(v8_8);
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        } catch (kotlin.Unit v8_5) {
            kotlin.Unit v8_6 = v8_5.getMessage();
            com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher v0_3 = new StringBuilder();
            v0_3.append("批处理异常: ");
            v0_3.append(v8_6);
            com.yunke.util.j.c("WxMessageDispatcher", v0_3.toString());
            v8_8 = com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.a;
            com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.i(0);
            if (!com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.g().e()) {
            }
        } catch (kotlin.Unit v8_9) {
            com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.i(0);
            if (!com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.g().e()) {
                com.yunke.util.j.a("WxMessageDispatcher", "批处理完成，会话池已清空，定时器停止");
            } else {
                com.yunke.util.j.a("WxMessageDispatcher", "批处理完成，会话池仍有数据，继续调度");
                com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.h(com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.a);
            }
            throw v8_9;
        }
        return kotlin.Unit.INSTANCE;
    }
}
