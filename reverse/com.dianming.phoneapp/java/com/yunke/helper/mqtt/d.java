package com.yunke.helper.mqtt;
public class d {
    private static final String h = "MqttClientManagerJar";
    private static volatile com.yunke.helper.mqtt.d i;
    private com.yunke.mqtt.YunkeMqttClient a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private final Object g;

    private d()
    {
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = new Object();
        return;
    }

    public static synthetic void a(com.yunke.helper.mqtt.d p0, String p1, org.eclipse.paho.client.mqttv3.MqttMessage p2)
    {
        p0.j(p1, p2);
        return;
    }

    public static com.yunke.helper.mqtt.d g()
    {
        if (com.yunke.helper.mqtt.d.i == null) {
            if (com.yunke.helper.mqtt.d.i == null) {
                com.yunke.helper.mqtt.d.i = new com.yunke.helper.mqtt.d();
            }
        }
        return com.yunke.helper.mqtt.d.i;
    }

    private String i(String p1)
    {
        if (p1 == null) {
            p1 = "";
        }
        return p1;
    }

    private void j(String p3, org.eclipse.paho.client.mqttv3.MqttMessage p4)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("收到消息0000:  on topic: ");
        v0_1.append(p3);
        v0_1.append(", payload: ");
        v0_1.append(p4);
        com.yunke.util.j.a("MqttClientManagerJar", v0_1.toString());
        if ((p4 != null) && (!android.text.TextUtils.equals("offline", p4.toString()))) {
            com.yunke.util.j.a("MqttClientManagerJar", "收到消息1111:");
            if (!android.text.TextUtils.isEmpty(p4.toString())) {
                if (!"checkMqttStatus".equals(p4.toString())) {
                    com.yunke.helper.mqtt.MqttPushReceiver v3_9 = com.blankj.utilcode.util.n0.w(p4.toString(), "PushType");
                    if (android.text.TextUtils.isEmpty(v3_9)) {
                        com.yunke.helper.mqtt.MqttPushReceiver v3_10 = com.yunke.util.LogUtils.a;
                        v3_10.c("--333---");
                        String v0_8 = com.blankj.utilcode.util.n0.w(p4.toString(), "businessType");
                        if (!android.text.TextUtils.isEmpty(v0_8)) {
                            v3_10.c("--444---");
                            com.yunke.helper.mqtt.MqttPushReceiver.a.a(v0_8, p4.toString());
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("--222---");
                        com.yunke.helper.mqtt.MqttPushReceiver.a.D(v3_9, p4.toString(), 0);
                        return;
                    }
                } else {
                    com.yunke.util.j.d("----checkMqttStatus--");
                    return;
                }
            }
        }
        return;
    }

    public void b()
    {
        return;
    }

    public void c()
    {
        String v1_0 = this.a;
        if (v1_0 != null) {
            v1_0.Y();
            com.yunke.util.j.a("MqttClientManagerJar", "MQTT客户端release");
            this.a = 0;
        }
        this.b = "";
        this.c = "";
        com.yunke.util.j.a("MqttClientManagerJar", "MQTT客户端资源清理完成");
        return;
    }

    public void d()
    {
        try {
            if (this.a != null) {
                this.a.G();
                com.yunke.util.j.a("MqttClientManagerJar", "MQTT连接请求已发送");
            } else {
                com.yunke.util.j.c("MqttClientManagerJar", "MQTT客户端未初始化，先进行初始化");
                this.h();
                if (this.a != null) {
                } else {
                    com.yunke.util.j.c("MqttClientManagerJar", "MQTT客户端初始化失败");
                    com.yunke.helper.ui.workmanager.MqttWorkManger.a.d("");
                    return;
                }
            }
        } catch (com.yunke.helper.ui.workmanager.MqttWorkManger$Companion v1_4) {
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("连接异常: ");
            v3_1.append(v1_4.getMessage());
            com.yunke.util.j.c("MqttClientManagerJar", v3_1.toString());
        } catch (com.yunke.helper.ui.workmanager.MqttWorkManger$Companion v1_8) {
            throw v1_8;
        }
        return;
    }

    public void e()
    {
        com.yunke.helper.ui.workmanager.MqttWorkManger.a.d("");
        this.c();
        com.yunke.util.j.a("mqtt退出", "退出登录，mqtt删除");
        return;
    }

    public String f()
    {
        return this.b;
    }

    public void h()
    {
        String v0_0 = com.yunke.login.l0.C();
        if (!android.text.TextUtils.isEmpty(v0_0.userId)) {
            if (!android.text.TextUtils.isEmpty(v0_0.getCompanyCode())) {
                if (android.text.TextUtils.equals(this.b, v0_0.userId)) {
                    return;
                } else {
                    if (this.a != null) {
                        this.c();
                    }
                    this.b = v0_0.userId;
                    if (android.text.TextUtils.isEmpty(this.d)) {
                        this.d = this.i(com.yunke.common.utils.y.g(com.yunke.helper.UiApp.mContext).e());
                    }
                    if (android.text.TextUtils.isEmpty(this.e)) {
                        this.e = this.i(com.blankj.utilcode.util.h.n());
                    }
                    if (android.text.TextUtils.isEmpty(this.f)) {
                        this.f = this.i(com.yunke.common.utils.y.g(com.yunke.helper.UiApp.mContext).a());
                    }
                    String v0_18 = com.yunke.mqtt.YunkeMqttClient.s.c(com.yunke.helper.UiApp.mContext, "wxz", this.b, this.e, this.f, this.d);
                    this.a = v0_18;
                    v0_18.d0(new com.yunke.helper.mqtt.c(this));
                    String v2_10 = new StringBuilder();
                    v2_10.append("MQTT客户端初始化成功，用户: ");
                    v2_10.append(this.b);
                    com.yunke.util.j.a("MqttClientManagerJar", v2_10.toString());
                    return;
                }
            } else {
            }
        }
        com.yunke.util.j.c("MqttClientManagerJar", "用户信息不完整，无法初始化MQTT");
        return;
    }
}
