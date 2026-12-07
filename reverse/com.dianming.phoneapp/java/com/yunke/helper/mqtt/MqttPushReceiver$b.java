package com.yunke.helper.mqtt;
final class MqttPushReceiver$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    MqttPushReceiver$b(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.mqtt.MqttPushReceiver$b(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.mqtt.MqttPushReceiver$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            long v1_3 = new android.content.Intent();
            v1_3.putExtra("id", this.b);
            v1_3.addFlags(268435456);
            v1_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity);
            com.yunke.helper.UiApp.mContext.startActivity(v1_3);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(3000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        com.hjq.window.n.m("fl_gpt_chatting_grt_content");
        com.hjq.window.n.J("fl_gpt_chatting_grt_content");
        com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "正在跳转中");
        return kotlin.Unit.INSTANCE;
    }
}
