package com.yunke.mqtt;
public final class b implements org.eclipse.paho.client.mqttv3.IMqttActionListener {
    public final synthetic String a;

    public b(String p1)
    {
        this.a = p1;
        return;
    }

    public final void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p3, Throwable p4)
    {
        String v3_2;
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("MqttManager");
        if (p4 == null) {
            v3_2 = 0;
        } else {
            v3_2 = p4.getMessage();
        }
        Object[] v0_3 = new StringBuilder();
        v0_3.append("connect failure: ");
        v0_3.append(v3_2);
        Object[] v0_1 = new Object[0];
        v2_1.t(p4, v0_3.toString(), v0_1);
        return;
    }

    public final void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p3)
    {
        timber.log.Timber$b v3_1 = timber.log.Timber.a.v("MqttManager");
        String v2_2 = this.a;
        Object[] v0_4 = new StringBuilder();
        v0_4.append("connect success---");
        v0_4.append(v2_2);
        Object[] v0_2 = new Object[0];
        v3_1.k(v0_4.toString(), v0_2);
        return;
    }
}
