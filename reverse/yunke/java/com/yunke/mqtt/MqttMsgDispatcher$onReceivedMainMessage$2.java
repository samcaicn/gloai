package com.yunke.mqtt;
final class MqttMsgDispatcher$onReceivedMainMessage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public MqttMsgDispatcher$onReceivedMainMessage$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_8 = new IllegalStateException;
            v1_8("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_8;
        } else {
            kotlin.e.b(p2);
            kotlin.l v1_3 = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController();
            if (v1_3.e()) {
                if (!v1_3.w()) {
                    Object[] v2_2 = new Object[0];
                    timber.log.Timber.a.a("暂停数字人失败，请稍后再试", v2_2);
                } else {
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.a("数字人已暂停", v2_3);
                }
                return kotlin.l.a;
            } else {
                Object[] v2_4 = new Object[0];
                timber.log.Timber.a.a("当前没有可暂停的数字人", v2_4);
                return kotlin.l.a;
            }
        }
    }
}
