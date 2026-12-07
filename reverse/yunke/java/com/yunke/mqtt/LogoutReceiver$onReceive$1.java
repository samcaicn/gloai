package com.yunke.mqtt;
final class LogoutReceiver$onReceive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LogoutReceiver$onReceive$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.mqtt.LogoutReceiver$onReceive$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.LogoutReceiver$onReceive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.base.data.d.a;
            v6_3.b();
            v6_3.C(0, "workbench");
            com.yunke.mqtt.f.i.d();
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(2000, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        kotlin.l v5_4 = com.yunke.base.data.d.a.j(1);
        if ((v5_4 != null) && (v5_4.length() != 0)) {
            com.yunke.mqtt.f.i.c();
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
