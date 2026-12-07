package com.yunke.helper.mqtt;
final class AggregateChatManager$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.mqtt.AggregateChatManager a;

    AggregateChatManager$c(com.yunke.helper.mqtt.AggregateChatManager p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.util.j.c("聚合聊天", "---初始化---isStarting = false");
        com.yunke.helper.mqtt.AggregateChatManager.d(this.a).set(0);
        return;
    }
}
