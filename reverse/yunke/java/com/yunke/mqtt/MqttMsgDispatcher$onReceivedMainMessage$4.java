package com.yunke.mqtt;
final class MqttMsgDispatcher$onReceivedMainMessage$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;

    public MqttMsgDispatcher$onReceivedMainMessage$4(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$4;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$4) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                this.label = 1;
                if (com.yunke.rpa.business.scripts.douyin.d.a.a(this) != v0_0) {
                    Object[] v0_1 = new Object[0];
                    timber.log.Timber.a.a("已刷新团购切换讲解提示词", v0_1);
                    kotlin.l v4_5 = kotlin.Result.constructor-impl(kotlin.l.a);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v4_2 = new IllegalStateException;
                    v4_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_2;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (kotlin.l v4_3) {
            v4_5 = kotlin.Result.constructor-impl(kotlin.e.a(v4_3));
        }
        kotlin.l v4_8 = kotlin.Result.exceptionOrNull-impl(v4_5);
        if (v4_8 != null) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.t(v4_8, "刷新团购切换讲解提示词失败", v0_2);
        }
        return kotlin.l.a;
    }
}
