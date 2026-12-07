package com.yunke.helper.mqtt;
public class j extends okhttp3.WebSocketListener {
    private static volatile com.yunke.helper.mqtt.j m = None;
    private static final int n = 5;
    private static final long[] o;
    private okhttp3.OkHttpClient a;
    private okhttp3.WebSocket b;
    private String c;
    private final Object d;
    private final String e;
    private volatile com.yunke.helper.mqtt.j$a f;
    private int g;
    private final android.os.Handler h;
    private java.util.concurrent.atomic.AtomicBoolean i;
    private String j;
    private int k;
    private long l;

    static j()
    {
        long[] v0_1 = new long[5];
        v0_1 = {1.482e-320, 2.4703e-320, 4.9407e-320, 1.4822e-319, 2.9644e-319};
        com.yunke.helper.mqtt.j.o = v0_1;
        return;
    }

    private j()
    {
        this.b = 0;
        this.c = "";
        this.d = new Object();
        this.e = "WebSocketManager";
        this.f = com.yunke.helper.mqtt.j$a.a;
        this.g = 0;
        this.h = new android.os.Handler(android.os.Looper.getMainLooper());
        this.i = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.j = "";
        this.k = 0;
        this.l = 0;
        this.p();
        return;
    }

    public static synthetic void a(com.yunke.helper.mqtt.j p2)
    {
        p2.i.set(0);
        p2.j();
        return;
    }

    public static synthetic void b(com.yunke.helper.mqtt.j p4)
    {
        if (p4.f == com.yunke.helper.mqtt.j$a.c) {
            android.os.Handler v0_3 = new com.yunke.helper.mqtt.e();
            v0_3.f("cellphone");
            v0_3.j("USER_ONLINE_STATUS");
            v0_3.g(p4.r(com.yunke.common.utils.y.g(com.yunke.common.i.c().a()).a()));
            com.yunke.helper.mqtt.h v1_8 = p4.r(com.yunke.login.l0.C().getCompanyCode());
            long v2_0 = p4.m();
            if (!android.text.TextUtils.isEmpty(v1_8)) {
                v0_3.h(v1_8);
            }
            if (!android.text.TextUtils.isEmpty(v2_0)) {
                v0_3.i(v2_0);
            }
            android.os.Handler v0_2 = com.blankj.utilcode.util.k0.v(v0_3);
            if ((!android.text.TextUtils.isEmpty(v1_8)) && ((!android.text.TextUtils.isEmpty(v2_0)) && (!p4.w(v0_2)))) {
                com.yunke.util.j.c("WebSocketManager", "WebSocket在线状态发送失败，5秒后重试");
                p4.h.postDelayed(new com.yunke.helper.mqtt.h(p4), 5000);
            }
        }
        return;
    }

    public static synthetic okhttp3.Response c(okhttp3.Interceptor$Chain p6)
    {
        String v0_0 = p6.request();
        okhttp3.Response v6_2 = p6.proceed(v0_0);
        if ("websocket".equalsIgnoreCase(v0_0.header("Upgrade"))) {
            if (!"close".equalsIgnoreCase(v6_2.header("Connection"))) {
                boolean v2_2 = v6_2.headers("Connection");
                if ((v2_2.size() > 1) && (v2_2.contains("close"))) {
                    v6_2 = v6_2.newBuilder().removeHeader("Connection").addHeader("Connection", "Upgrade").build();
                }
            } else {
                return v6_2.newBuilder().removeHeader("Connection").addHeader("Connection", "Upgrade").build();
            }
        }
        return v6_2;
    }

    public static synthetic void d(com.yunke.helper.mqtt.j p0)
    {
        p0.x();
        return;
    }

    private String e()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("ws://netty.yunkecn.com:80/netty/ws");
        v0_1.append("?compnayCode=");
        v0_1.append(this.r(com.yunke.login.l0.C().getCompanyCode()));
        v0_1.append("&userId=");
        v0_1.append(this.m());
        v0_1.append("&imei=");
        v0_1.append(com.yunke.common.utils.y.f().e());
        v0_1.append("&appVersion=");
        v0_1.append(this.r(com.yunke.common.utils.y.g(com.yunke.common.i.c().a()).a()));
        v0_1.append("&appId=weixiaozhu&timestamp=");
        v0_1.append(System.currentTimeMillis());
        return v0_1.toString();
    }

    private boolean f()
    {
        return 1;
    }

    private void h(okhttp3.WebSocket p3)
    {
        if (p3 != null) {
            try {
                p3.close(1000, "正常关闭");
                return;
            } catch (String v3_3) {
                String v0_3 = new StringBuilder();
                v0_3.append("WebSocket关闭连接时异常: ");
                v0_3.append(v3_3.getMessage());
                com.yunke.util.j.c("WebSocketManager", v0_3.toString());
            }
        }
        return;
    }

    public static com.yunke.helper.mqtt.j k()
    {
        if (com.yunke.helper.mqtt.j.m == null) {
            if (com.yunke.helper.mqtt.j.m == null) {
                com.yunke.helper.mqtt.j.m = new com.yunke.helper.mqtt.j();
            }
        }
        return com.yunke.helper.mqtt.j.m;
    }

    private String m()
    {
        return com.yunke.login.l0.C().getUserId();
    }

    private declared_synchronized void n(Throwable p5)
    {
        try {
            this.f = com.yunke.helper.mqtt.j$a.d;
            String v1_4 = new StringBuilder();
            v1_4.append("WebSocket连接失败: ");
            v1_4.append(p5.getMessage());
            com.yunke.util.j.c("WebSocketManager", v1_4.toString());
        } catch (int v5_3) {
            throw v5_3;
        }
        this.h(this.b);
        if (this.k <= 3) {
            this.o();
            return;
        } else {
            long v0_6 = new StringBuilder();
            v0_6.append("相同错误连续出现");
            v0_6.append(this.k);
            v0_6.append("次，增加重连等待时间");
            com.yunke.util.j.c("WebSocketManager", v0_6.toString());
            int v5_8 = com.yunke.helper.mqtt.j.o;
            this.v((v5_8[Math.min(this.g, (v5_8.length - 1))] + ((long) Math.min((this.k * 10000), 60000))));
            this.g = (this.g + 1);
            return;
        }
    }

    private void o()
    {
        if (!this.i.get()) {
            if (this.f()) {
                if ((System.currentTimeMillis() - this.l) < 1000) {
                    this.g = Math.min((this.g + 1), 4);
                }
                long[] v0_7 = this.g;
                if (v0_7 >= 5) {
                    long[] v0_8 = com.yunke.helper.mqtt.j.o;
                    this.v(v0_8[(v0_8.length - 1)]);
                    return;
                } else {
                    this.v(com.yunke.helper.mqtt.j.o[v0_7]);
                    this.g = (this.g + 1);
                    return;
                }
            } else {
                return;
            }
        } else {
            com.yunke.util.j.c("WebSocketManager", "已有重连任务在进行中，跳过");
            return;
        }
    }

    private void p()
    {
        int v1_3 = java.util.concurrent.TimeUnit.SECONDS;
        this.a = new okhttp3.OkHttpClient$Builder().readTimeout(30, v1_3).writeTimeout(30, v1_3).connectTimeout(15, v1_3).pingInterval(180, v1_3).addInterceptor(new com.yunke.helper.mqtt.g()).retryOnConnectionFailure(1).build();
        return;
    }

    private String r(String p1)
    {
        if (p1 == null) {
            p1 = "";
        }
        return p1;
    }

    private void t(org.json.JSONObject p4, java.util.Map p5)
    {
        try {
            String v4_3 = p4.optJSONObject("extra");
        } catch (String v4_1) {
            String v5_2 = new StringBuilder();
            v5_2.append("解析WebSocket消息extra字段异常: ");
            v5_2.append(v4_1.getMessage());
            com.yunke.util.j.c("WebSocketManager", v5_2.toString());
            return;
        }
        if ((v4_3 == null) || (v4_3.keys() == null)) {
            return;
        } else {
            java.util.Iterator v0_3 = v4_3.keys();
            while (v0_3.hasNext()) {
                String v1_2 = ((String) v0_3.next());
                p5.put(v1_2, v4_3.getString(v1_2));
            }
            return;
        }
    }

    private void u()
    {
        this.g = 0;
        this.i.set(0);
        this.h.removeCallbacksAndMessages(0);
        return;
    }

    private void v(long p6)
    {
        if (!this.i.get()) {
            this.i.set(1);
            android.os.Handler v0_6 = new StringBuilder();
            v0_6.append("将在");
            v0_6.append((p6 / 1000));
            v0_6.append("秒后尝试重连WebSocket（第");
            v0_6.append((this.g + 1));
            v0_6.append("次）");
            com.yunke.util.j.c("WebSocketManager", v0_6.toString());
            this.h.postDelayed(new com.yunke.helper.mqtt.i(this), p6);
            return;
        } else {
            com.yunke.util.j.c("WebSocketManager", "已有重连任务在进行中，跳过本次重连调度");
            return;
        }
    }

    private void x()
    {
        this.h.postDelayed(new com.yunke.helper.mqtt.f(this), 1000);
        return;
    }

    public boolean g()
    {
        try {
            int v0_0 = this.f;
            String v1_2 = new StringBuilder();
            v1_2.append("WebSocket状态: ");
            v1_2.append(v0_0);
            v1_2.append(", 网络状态: ");
            v1_2.append(com.blankj.utilcode.util.NetworkUtils.A());
            com.yunke.util.j.c("WebSocketManager", v1_2.toString());
            return this.w("USER_HEARET_STATUS");
        } catch (Exception) {
            return 0;
        }
    }

    public void i()
    {
        this.u();
        this.h(this.b);
        this.b = 0;
        this.h.removeCallbacksAndMessages(0);
        com.yunke.util.j.c("WebSocketManager", "WebSocket已主动关闭");
        return;
    }

    public declared_synchronized void j()
    {
        java.util.concurrent.atomic.AtomicBoolean v1_0 = com.yunke.helper.mqtt.j$a.b;
        if (this.f != v1_0) {
            if (this.f != com.yunke.helper.mqtt.j$a.c) {
                if (!this.i.get()) {
                    if (this.f()) {
                        this.i.set(1);
                        try {
                            this.f = v1_0;
                            this.c = this.e();
                            String v2_2 = new StringBuilder();
                            v2_2.append("WebSocket URL: ");
                            v2_2.append(this.c);
                            com.yunke.util.j.c("WebSocketManager", v2_2.toString());
                            java.util.concurrent.atomic.AtomicBoolean v1_9 = new okhttp3.Request$Builder().url(this.c).header("Connection", "Upgrade").header("Upgrade", "websocket").header("Sec-WebSocket-Version", "13").build();
                        } catch (java.util.concurrent.atomic.AtomicBoolean v1_13) {
                            this.n(v1_13);
                            java.util.concurrent.atomic.AtomicBoolean v1_15 = this.i;
                            v1_15.set(0);
                            return;
                        } catch (java.util.concurrent.atomic.AtomicBoolean v1_14) {
                            this.i.set(0);
                            throw v1_14;
                        }
                        this.h(this.b);
                        this.b = this.a.newWebSocket(v1_9, this);
                        String v2_10 = new StringBuilder();
                        v2_10.append("正在建立WebSocket连接: ");
                        v2_10.append(this.c);
                        com.yunke.util.j.c("WebSocketManager", v2_10.toString());
                        v1_15 = this.i;
                    } else {
                        return;
                    }
                } else {
                    com.yunke.util.j.c("WebSocketManager", "WebSocket正在进行重连操作，跳过当前连接请求");
                    return;
                }
            } else {
            }
        }
        com.yunke.util.j.c("WebSocketManager", "WebSocket已有连接正在进行，放弃本次连接");
        return;
    }

    public com.yunke.helper.mqtt.j$a l()
    {
        return this.f;
    }

    public void onClosing(okhttp3.WebSocket p3, int p4, String p5)
    {
        this.f = com.yunke.helper.mqtt.j$a.d;
        int v3_4 = new StringBuilder();
        v3_4.append("WebSocket正在关闭: code=");
        v3_4.append(p4);
        v3_4.append(", reason=");
        v3_4.append(p5);
        com.yunke.util.j.c("WebSocketManager", v3_4.toString());
        this.l = System.currentTimeMillis();
        if (p4 != 1000) {
            this.o();
        }
        return;
    }

    public void onFailure(okhttp3.WebSocket p4, Throwable p5, okhttp3.Response p6)
    {
        long v1_0;
        this.f = com.yunke.helper.mqtt.j$a.d;
        int v4_8 = new StringBuilder();
        v4_8.append("WebSocket连接失败: ");
        String v0_1 = "Unknown Error";
        if (p5 == null) {
            v1_0 = "Unknown Error";
        } else {
            v1_0 = p5.getMessage();
        }
        v4_8.append(v1_0);
        com.yunke.util.j.c("WebSocketManager", v4_8.toString());
        int v4_2 = "";
        if (p5 != null) {
            String v2_1 = new StringBuilder();
            v2_1.append("");
            v2_1.append(", Throwable Type: ");
            v2_1.append(p5.getClass().getName());
            int v4_7 = v2_1.toString();
            String v2_3 = new StringBuilder();
            v2_3.append(v4_7);
            v2_3.append(", Message: ");
            v2_3.append(p5.getMessage());
            v4_2 = v2_3.toString();
        }
        if (p6 != 0) {
            String v2_5 = new StringBuilder();
            v2_5.append(v4_2);
            v2_5.append(", Response Code: ");
            v2_5.append(p6.code());
            int v4_13 = v2_5.toString();
            String v2_7 = new StringBuilder();
            v2_7.append(v4_13);
            v2_7.append(", Response Message: ");
            v2_7.append(p6.message());
            v4_2 = v2_7.toString();
        }
        int v6_2 = new StringBuilder();
        v6_2.append("WebSocket onFailure details:");
        v6_2.append(v4_2);
        com.yunke.util.j.c("WebSocketManager", v6_2.toString());
        this.l = System.currentTimeMillis();
        if (p5 != null) {
            v0_1 = p5.getMessage();
        }
        if ((v0_1 == null) || (!v0_1.equals(this.j))) {
            this.k = 1;
            this.j = v0_1;
        } else {
            this.k = (this.k + 1);
        }
        this.n(p5);
        return;
    }

    public void onMessage(okhttp3.WebSocket p1, String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            this.s(p2);
        }
        return;
    }

    public void onOpen(okhttp3.WebSocket p1, okhttp3.Response p2)
    {
        this.f = com.yunke.helper.mqtt.j$a.c;
        this.u();
        this.j = "";
        this.k = 0;
        this.x();
        return;
    }

    public boolean q(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            try {
                new org.json.JSONObject(p3);
                return 1;
            } catch (org.json.JSONException) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public void s(String p5)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("接收WebSocket消息：");
        v0_1.append(p5);
        com.yunke.util.j.c("WebSocketManager", v0_1.toString());
        try {
            if (this.q(p5)) {
                String v5_4 = com.blankj.utilcode.util.n0.w(p5, "data");
                String v0_7 = com.blankj.utilcode.util.n0.w(v5_4, "PushType");
                com.yunke.helper.mqtt.MqttPushReceiver v2_2 = new StringBuilder();
                v2_2.append("WebSocket消息: pushType=");
                v2_2.append(v0_7);
                v2_2.append("----pushType=");
                v2_2.append(v5_4);
                com.yunke.util.j.c("WebSocketManager", v2_2.toString());
                com.yunke.helper.mqtt.MqttPushReceiver.a.D(v0_7, v5_4, 1);
                return;
            }
        } catch (String v5_1) {
            String v0_4 = new StringBuilder();
            v0_4.append("WebSocket消息处理异常: ");
            v0_4.append(v5_1.getMessage());
            com.yunke.util.j.c("WebSocketManager", v0_4.toString());
        }
        return;
    }

    public boolean w(String p6)
    {
        try {
            if ((this.b != null) && (this.f == com.yunke.helper.mqtt.j$a.c)) {
                try {
                    String v6_8 = this.b.send(p6);
                } catch (String v6_1) {
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("WebSocket发送数据异常: ");
                    v3_1.append(v6_1.getMessage());
                    com.yunke.util.j.c("WebSocketManager", v3_1.toString());
                    this.o();
                    return 0;
                }
                if (v6_8 == null) {
                    com.yunke.util.j.c("WebSocketManager", "WebSocket数据发送失败，触发重连");
                    this.o();
                }
                return v6_8;
            } else {
                com.yunke.util.j.c("WebSocketManager", "WebSocket尝试在非连接状态发送数据");
                if (!this.i.get()) {
                    this.j();
                }
                return 0;
            }
        } catch (String v6_7) {
            throw v6_7;
        }
    }
}
