package com.yunke.mqtt;
public final enum class MqttConnectionState extends java.lang.Enum {
    public static final enum com.yunke.mqtt.MqttConnectionState a;
    public static final enum com.yunke.mqtt.MqttConnectionState b;
    public static final enum com.yunke.mqtt.MqttConnectionState c;
    public static final enum com.yunke.mqtt.MqttConnectionState d;
    public static final enum com.yunke.mqtt.MqttConnectionState e;
    public static final enum com.yunke.mqtt.MqttConnectionState f;
    public static final synthetic com.yunke.mqtt.MqttConnectionState[] g;
    public static final synthetic kotlin.enums.EnumEntries h;

    static MqttConnectionState()
    {
        kotlin.enums.EnumEntries v0_1 = new com.yunke.mqtt.MqttConnectionState("DISCONNECTED", 0);
        com.yunke.mqtt.MqttConnectionState.a = v0_1;
        com.yunke.mqtt.MqttConnectionState.b = new com.yunke.mqtt.MqttConnectionState("CONNECTING", 1);
        com.yunke.mqtt.MqttConnectionState.c = new com.yunke.mqtt.MqttConnectionState("CONNECTED", 2);
        com.yunke.mqtt.MqttConnectionState.d = new com.yunke.mqtt.MqttConnectionState("RECONNECTING", 3);
        com.yunke.mqtt.MqttConnectionState.e = new com.yunke.mqtt.MqttConnectionState("CONNECTION_FAILED", 4);
        com.yunke.mqtt.MqttConnectionState v5_3 = new com.yunke.mqtt.MqttConnectionState("CONNECTION_LOST", 5);
        com.yunke.mqtt.MqttConnectionState.f = v5_3;
        kotlin.enums.EnumEntries v0_2 = new com.yunke.mqtt.MqttConnectionState[] {v0_1, v5_3});
        com.yunke.mqtt.MqttConnectionState.g = v0_2;
        com.yunke.mqtt.MqttConnectionState.h = kotlin.enums.EnumEntriesKt.enumEntries(v0_2);
        return;
    }

    public static com.yunke.mqtt.MqttConnectionState valueOf(String p1)
    {
        return ((com.yunke.mqtt.MqttConnectionState) Enum.valueOf(com.yunke.mqtt.MqttConnectionState, p1));
    }

    public static com.yunke.mqtt.MqttConnectionState[] values()
    {
        return ((com.yunke.mqtt.MqttConnectionState[]) com.yunke.mqtt.MqttConnectionState.g.clone());
    }
}
