package com.yunke.mqtt;
final class MqttMsgDispatcher$onReceivedMainMessage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $msg;
    private synthetic Object L$0;
    int label;

    public MqttMsgDispatcher$onReceivedMainMessage$1(String p1, kotlin.coroutines.c p2)
    {
        this.$msg = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$1 v0_1 = new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$1(this.$msg, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.data.UploadLogRepository v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p6);
                com.yunke.live.model.info.UploadLogParam v6_1 = com.android.lib.base.utils.e.e(this.$msg, "data");
                Class v3_1 = new StringBuilder();
                v3_1.append("data:");
                v3_1.append(v6_1);
                Object[] v4_2 = new Object[0];
                timber.log.Timber.a.a(v3_1.toString(), v4_2);
                if (v6_1 != null) {
                    if (v6_1.length() != 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                        com.yunke.live.model.info.UploadLogParam v6_3 = ((com.yunke.live.model.info.UploadLogParam) com.yunke.base.utils.JsonUtils.a.a(v6_1, com.yunke.live.model.info.UploadLogParam));
                        if (v6_3 != null) {
                            com.yunke.live.data.UploadLogRepository v1_6 = new com.yunke.live.data.UploadLogRepository();
                            this.label = 1;
                            if (v1_6.f(v6_3, this) != v0) {
                                kotlin.Result.constructor-impl(kotlin.l.a);
                            } else {
                                return v0;
                            }
                        } else {
                            return kotlin.l.a;
                        }
                    } else {
                    }
                }
                return kotlin.l.a;
            } else {
                if (v1_2 != 1) {
                    Object v5_4 = new IllegalStateException;
                    v5_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_4;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (Object v5_6) {
            kotlin.Result.constructor-impl(kotlin.e.a(v5_6));
        }
        return kotlin.l.a;
    }
}
