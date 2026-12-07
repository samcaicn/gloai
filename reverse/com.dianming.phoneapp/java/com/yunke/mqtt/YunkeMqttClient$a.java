package com.yunke.mqtt;
final class YunkeMqttClient$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.mqtt.YunkeMqttClient a;

    YunkeMqttClient$a(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final info.mqtt.android.service.MqttAndroidClient a()
    {
        return com.yunke.mqtt.YunkeMqttClient.o(this.a);
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
