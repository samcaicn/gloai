package com.yunke.helper.mqtt;
 class WebSocketService$b implements java.lang.Runnable {
    final synthetic com.yunke.helper.mqtt.WebSocketService a;

    WebSocketService$b(com.yunke.helper.mqtt.WebSocketService p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.helper.mqtt.WebSocketService$b p1)
    {
        if (com.yunke.helper.mqtt.WebSocketService.a(p1.a) != null) {
            com.yunke.helper.mqtt.WebSocketService.a(p1.a).j();
        }
        return;
    }

    public void run()
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.mqtt.l(this), 1000);
        return;
    }
}
