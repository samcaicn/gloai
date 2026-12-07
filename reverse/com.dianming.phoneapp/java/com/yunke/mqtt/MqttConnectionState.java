package com.yunke.mqtt;
public final enum class MqttConnectionState extends java.lang.Enum {
    public static final enum com.yunke.mqtt.MqttConnectionState a;
    public static final enum com.yunke.mqtt.MqttConnectionState b;
    public static final enum com.yunke.mqtt.MqttConnectionState c;
    public static final enum com.yunke.mqtt.MqttConnectionState d;
    public static final enum com.yunke.mqtt.MqttConnectionState e;
    public static final enum com.yunke.mqtt.MqttConnectionState f;
    private static final synthetic com.yunke.mqtt.MqttConnectionState[] g;

    static MqttConnectionState()
    {
        com.yunke.mqtt.MqttConnectionState.a = new com.yunke.mqtt.MqttConnectionState("DISCONNECTED", 0);
        com.yunke.mqtt.MqttConnectionState.b = new com.yunke.mqtt.MqttConnectionState("CONNECTING", 1);
        com.yunke.mqtt.MqttConnectionState.c = new com.yunke.mqtt.MqttConnectionState("CONNECTED", 2);
        com.yunke.mqtt.MqttConnectionState.d = new com.yunke.mqtt.MqttConnectionState("RECONNECTING", 3);
        com.yunke.mqtt.MqttConnectionState.e = new com.yunke.mqtt.MqttConnectionState("CONNECTION_FAILED", 4);
        com.yunke.mqtt.MqttConnectionState.f = new com.yunke.mqtt.MqttConnectionState("CONNECTION_LOST", 5);
        com.yunke.mqtt.MqttConnectionState.g = com.yunke.mqtt.MqttConnectionState.a();
        return;
    }

    private MqttConnectionState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.mqtt.MqttConnectionState[] a()
    {
        com.yunke.mqtt.MqttConnectionState v2 = com.yunke.mqtt.MqttConnectionState.c;
        com.yunke.mqtt.MqttConnectionState v4 = com.yunke.mqtt.MqttConnectionState.e;
        return new com.yunke.mqtt.MqttConnectionState[] {com.yunke.mqtt.MqttConnectionState.a, com.yunke.mqtt.MqttConnectionState.f});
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
