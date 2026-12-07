package com.yunke.helper.ui.workmanager;
final class MqttWorkManger$performDetection$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.workmanager.MqttWorkManger b;

    MqttWorkManger$performDetection$2$1(com.yunke.helper.ui.workmanager.MqttWorkManger p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.workmanager.MqttWorkManger$performDetection$2$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.workmanager.MqttWorkManger$performDetection$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                com.yunke.helper.ui.workmanager.MqttScheduler.a.d(1);
                if (com.yunke.helper.autoTask.AiAutoDBUtil.a.E()) {
                    String v5_2 = this.b;
                    this.a = 1;
                    p5 = com.yunke.helper.ui.workmanager.MqttWorkManger.a(v5_2, this);
                    if (p5 != v0_0) {
                        if (((Boolean) p5).booleanValue()) {
                            if (com.yunke.helper.service.NotificationService.Companion.a()) {
                                com.yunke.util.j.a("通知权限检查", "权限已授予且服务已连接");
                            } else {
                                com.yunke.util.j.a("通知权限检查", "权限已授予但服务未连接，尝试重启服务");
                                String v5_10 = this.b;
                                this.a = 2;
                                if (com.yunke.helper.ui.workmanager.MqttWorkManger.f(v5_10, this) == v0_0) {
                                    return v0_0;
                                }
                            }
                        } else {
                            com.yunke.util.j.a("通知权限检查", "权限未授予，需要用户手动开启");
                        }
                    } else {
                        return v0_0;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(p5);
                } else {
                    if (v1_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p5);
                    }
                }
            }
        } catch (String v5_15) {
            String v5_16 = v5_15.getMessage();
            String v0_3 = new StringBuilder();
            v0_3.append("MQTT检测异常: ");
            v0_3.append(v5_16);
            com.yunke.util.j.c("MqttHelper", v0_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
