package com.yunke.helper.mqtt;
final class AiTaskQueueManager$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;

    AiTaskQueueManager$c(String p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(com.yunke.helper.mqtt.AiTaskEntity p2)
    {
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p2.x(), this.a));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.mqtt.AiTaskEntity) p1));
    }
}
