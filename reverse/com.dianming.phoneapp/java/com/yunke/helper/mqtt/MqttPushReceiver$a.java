package com.yunke.helper.mqtt;
final class MqttPushReceiver$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity b;

    MqttPushReceiver$a(com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.mqtt.MqttPushReceiver$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.mqtt.MqttPushReceiver$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p13);
            if (!com.yunke.util.TaskGlobalTimesManager.p(com.yunke.util.TaskGlobalTimesManager.a, "key_last_message", 1, 0, 4, 0)) {
                com.yunke.util.j.c("辅助回复", "延迟一秒在启动");
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p13);
            }
        }
        if ((this.b.getThirdFriendNickName().length() > 0) && (this.b.getThirdFriendId().length() > 0)) {
            com.yunke.util.j.c("辅助回复", "发送EventBu-----");
            com.jeremyliao.liveeventbus.LiveEventBus.get("push_ai_last_message_result").post(this.b);
        }
        return kotlin.Unit.INSTANCE;
    }
}
