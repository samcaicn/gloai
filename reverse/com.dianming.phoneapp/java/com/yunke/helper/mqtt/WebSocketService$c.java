package com.yunke.helper.mqtt;
 class WebSocketService$c extends android.net.ConnectivityManager$NetworkCallback {
    final synthetic com.yunke.helper.mqtt.WebSocketService a;

    WebSocketService$c(com.yunke.helper.mqtt.WebSocketService p1)
    {
        this.a = p1;
        return;
    }

    public void onAvailable(android.net.Network p1)
    {
        super.onAvailable(p1);
        if (com.yunke.helper.mqtt.WebSocketService.a(this.a) != null) {
            com.yunke.helper.mqtt.WebSocketService.a(this.a).j();
        }
        return;
    }

    public void onLost(android.net.Network p1)
    {
        super.onLost(p1);
        if (com.yunke.helper.mqtt.WebSocketService.a(this.a) != null) {
            com.yunke.helper.mqtt.WebSocketService.a(this.a).i();
        }
        return;
    }
}
