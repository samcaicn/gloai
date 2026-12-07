package com.yunke.mqtt;
final class MqttMsgDispatcher$handleAccountBlocked$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public MqttMsgDispatcher$handleAccountBlocked$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.mqtt.MqttMsgDispatcher$handleAccountBlocked$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttMsgDispatcher$handleAccountBlocked$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_5 = new IllegalStateException;
            v2_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_5;
        } else {
            kotlin.e.b(p3);
            try {
                kotlin.l v2_6 = com.yunke.live.YKLiveService.Companion;
            } catch (kotlin.l v2_2) {
                Object[] v0_1 = new Object[0];
                timber.log.Timber.a.t(v2_2, "停止直播失败", v0_1);
                return kotlin.l.a;
            }
            if (!v2_6.getInstance().isLiving()) {
                return kotlin.l.a;
            } else {
                v2_6.getInstance().stopCurrentLiveWithOutRpa();
                return kotlin.l.a;
            }
        }
    }
}
