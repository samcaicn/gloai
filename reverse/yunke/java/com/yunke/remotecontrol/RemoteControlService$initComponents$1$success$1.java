package com.yunke.remotecontrol;
final class RemoteControlService$initComponents$1$success$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.remotecontrol.RemoteControlService this$0;

    public RemoteControlService$initComponents$1$success$1(com.yunke.remotecontrol.RemoteControlService p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((byte[]) p1));
        return kotlin.l.a;
    }

    public final void invoke(byte[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "encodedData");
        if (this.this$0.b != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "encodedData");
            if (p4.length != 0) {
                try {
                    Exception v3_1 = new org.eclipse.paho.client.mqttv3.MqttMessage;
                    v3_1();
                    v3_1.setPayload(p4);
                    v3_1.setQos(0);
                    v3_1.setRetained(0);
                    com.yunke.mqtt.f.a(com.yunke.mqtt.f.i, com.yunke.remotecontrol.d.a(), v3_1);
                    return;
                } catch (Exception v3_3) {
                    Object[] v0_1 = new Object[0];
                    timber.log.Timber.a.v("RemoteDataTransfer").t(v3_3, "发送视频数据失败", v0_1);
                }
            } else {
                timber.log.Timber$b v4_4 = new Object[0];
                timber.log.Timber.a.v("RemoteDataTransfer").r("编码数据为空", v4_4);
                return;
            }
        }
        return;
    }
}
