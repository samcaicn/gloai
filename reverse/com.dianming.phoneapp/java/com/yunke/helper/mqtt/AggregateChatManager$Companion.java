package com.yunke.helper.mqtt;
public final class AggregateChatManager$Companion {

    private AggregateChatManager$Companion()
    {
        return;
    }

    public synthetic AggregateChatManager$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private static synthetic void a()
    {
        return;
    }

    public final com.yunke.helper.mqtt.AggregateChatManager b(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.helper.mqtt.AggregateChatManager v0_3 = com.yunke.helper.mqtt.AggregateChatManager.b();
        if (v0_3 != null) {
            return v0_3;
        } else {
            try {
                com.yunke.helper.mqtt.AggregateChatManager v0_2 = com.yunke.helper.mqtt.AggregateChatManager.b();
            } catch (com.yunke.helper.mqtt.AggregateChatManager$Companion v3_1) {
                throw v3_1;
            }
            if (v0_2 == null) {
                v0_2 = new com.yunke.helper.mqtt.AggregateChatManager(p3, 0);
                com.yunke.helper.mqtt.AggregateChatManager.e(v0_2);
            }
            return v0_2;
        }
    }
}
