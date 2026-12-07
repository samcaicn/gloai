package com.yunke.live;
final class YKLiveService$initMqtt$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.YKLiveService this$0;

    public YKLiveService$initMqtt$1(com.yunke.live.YKLiveService p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.YKLiveService$initMqtt$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.YKLiveService$initMqtt$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p8);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(8000, this) != v0_0) {
                Object[] v8_3 = com.yunke.base.data.d.a.j(1);
                if ((v8_3 != null) && (v8_3.length() != 0)) {
                    Object[] v8_6 = com.yunke.live.YKLiveService.access$getLiveRepository(this.this$0);
                    this.label = 2;
                    p8 = v8_6.b(this);
                    if (p8 == v0_0) {
                        return v0_0;
                    }
                } else {
                    Object[] v8_7 = new Object[0];
                    timber.log.Timber.a.k("无可用登录 token，不启动 MQTT", v8_7);
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1 != 2) {
                    kotlin.l v7_3 = new IllegalStateException;
                    v7_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_3;
                } else {
                    kotlin.e.b(p8);
                }
            }
        }
        if (((Boolean) p8).booleanValue()) {
            com.yunke.mqtt.f.i.c();
            return kotlin.l.a;
        } else {
            Object[] v8_10 = new Object[0];
            timber.log.Timber.a.k("账号准入未通过，不启动 MQTT", v8_10);
            return kotlin.l.a;
        }
    }
}
