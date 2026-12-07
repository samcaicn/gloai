package com.yunke.mqtt;
final class AccountLoginReceiver$onReceive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public AccountLoginReceiver$onReceive$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.mqtt.AccountLoginReceiver$onReceive$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.AccountLoginReceiver$onReceive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_9 = new IllegalStateException;
            v1_9("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_9;
        } else {
            kotlin.e.b(p2);
            kotlin.l v1_2 = com.yunke.base.data.d.a.j(1);
            if ((v1_2 != null) && (v1_2.length() != 0)) {
                Object[] v2_2 = new Object[0];
                timber.log.Timber.a.v("AccountLoginReceiver").k("收到登录成功，启动 MQTT", v2_2);
                com.yunke.mqtt.f.i.c();
                return kotlin.l.a;
            } else {
                Object[] v2_3 = new Object[0];
                timber.log.Timber.a.v("AccountLoginReceiver").k("无可用登录 token，不启动 MQTT", v2_3);
                return kotlin.l.a;
            }
        }
    }
}
