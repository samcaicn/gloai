package com.yunke.helper.mqtt;
public class a {
    private static java.util.concurrent.atomic.AtomicLong a;

    static a()
    {
        com.yunke.helper.mqtt.a.a = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    public a()
    {
        return;
    }

    public static void a()
    {
        if (com.yunke.helper.mqtt.j.k() != null) {
            com.yunke.helper.mqtt.j.k().i();
        }
        return;
    }

    public static void b()
    {
        com.yunke.helper.mqtt.j v0_0 = System.currentTimeMillis();
        String v2_3 = com.yunke.helper.mqtt.a.a.get();
        if ((v0_0 - v2_3) >= 3000) {
            if (!com.yunke.helper.mqtt.a.a.compareAndSet(v2_3, v0_0)) {
                com.yunke.util.j.a("Socket", "打印下连接处理  其他线程已抢占执行");
                return;
            } else {
                try {
                    if (com.umeng.commonsdk.utils.UMUtils.isMainProgress(com.yunke.helper.UiApp.mContext)) {
                        com.yunke.util.j.a("Socket", "打印下连接处理  startConnect");
                        com.yunke.helper.mqtt.j.k().g();
                        return;
                    }
                } catch (com.yunke.helper.mqtt.j v0_5) {
                    com.yunke.helper.mqtt.a.a.set(0);
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("打印下连接处理 = ");
                    v1_2.append(v0_5);
                    com.yunke.util.j.a("Socket", v1_2.toString());
                }
                return;
            }
        } else {
            com.yunke.util.j.a("Socket", "打印下连接处理  Already connecting, skip.");
            return;
        }
    }
}
