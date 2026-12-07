package com.yunke.helper.mqtt;
final class AiTaskQueueManager$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.mqtt.AiTaskQueueManager$a a;

    static AiTaskQueueManager$a()
    {
        com.yunke.helper.mqtt.AiTaskQueueManager$a.a = new com.yunke.helper.mqtt.AiTaskQueueManager$a();
        return;
    }

    AiTaskQueueManager$a()
    {
        super(1);
        return;
    }

    public final Boolean a(com.yunke.helper.mqtt.AiTaskEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        return Boolean.valueOf(com.yunke.helper.mqtt.AiTaskQueueManager.a(com.yunke.helper.mqtt.AiTaskQueueManager.a, p3));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.mqtt.AiTaskEntity) p1));
    }
}
