package com.yunke.mqtt.callback;
public interface MqttConnectionCallback {

    public abstract void a(Throwable p0);

    public abstract void b(int p0, Throwable p1);

    public abstract void c(com.yunke.mqtt.MqttConnectionState p0);

    public abstract void d(Throwable p0);

    public abstract void e(int p0);

    public abstract void f(int p0);

    public abstract void onConnected();
}
