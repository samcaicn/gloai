package com.yunke.helper.mqtt;
final class MqttPushReceiver$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;

    MqttPushReceiver$c(String p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(com.yunke.common.net.entity.TaskEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(this.a, p2.getTaskKey()));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.TaskEntity) p1));
    }
}
