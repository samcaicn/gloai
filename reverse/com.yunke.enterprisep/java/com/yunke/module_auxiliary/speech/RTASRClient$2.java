package com.yunke.module_auxiliary.speech;
 class RTASRClient$2 extends org.java_websocket.client.WebSocketClient {
    final synthetic com.yunke.module_auxiliary.speech.RTASRClient this$0;

    public RTASRClient$2(com.yunke.module_auxiliary.speech.RTASRClient p1, java.net.URI p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public static synthetic void a(com.yunke.module_auxiliary.speech.RTASRClient$2 p0)
    {
        p0.lambda$onOpen$0();
        return;
    }

    private synthetic void lambda$onOpen$0()
    {
        com.yunke.module_auxiliary.speech.RTASRClient.h(this.this$0);
        return;
    }

    public void onClose(int p2, String p3, boolean p4)
    {
        com.yunke.module_auxiliary.speech.RTASRClient.b(this.this$0).set(0);
        StringBuilder v4_3 = new StringBuilder("【连接关闭】代码：");
        v4_3.append(p2);
        v4_3.append("，原因：");
        v4_3.append(p3);
        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v4_3.toString());
        return;
    }

    public void onError(Exception p3)
    {
        String v0_1 = new StringBuilder("【WebSocket错误】");
        v0_1.append(p3.getMessage());
        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v0_1.toString());
        return;
    }

    public void onMessage(String p9)
    {
        try {
            org.json.JSONObject v5_1 = new org.json.JSONObject(p9);
        } catch (Exception) {
            String v0_12 = Math.min(50, p9.length());
            String v1_18 = new StringBuilder("【接收异常】非JSON文本消息：");
            v1_18.append(p9.substring(0, v0_12));
            v1_18.append("...");
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v1_18.toString());
            return;
        }
        if (!"result".equals(v5_1.optString("msg_type"))) {
            if (!"action".equals(v5_1.optString("msg_type"))) {
                return;
            } else {
                String v1_4 = new StringBuilder("【接收消息】");
                v1_4.append(v5_1.toString());
                com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v1_4.toString());
                String v1_7 = v5_1.optJSONObject("data");
                if ((v1_7 == null) || (!v1_7.has("sessionId"))) {
                    return;
                } else {
                    com.yunke.module_auxiliary.speech.RTASRClient.e(this.this$0, v1_7.getString("sessionId"));
                    String v0_3 = new StringBuilder("【会话信息】已获取sessionId：");
                    v0_3.append(com.yunke.module_auxiliary.speech.RTASRClient.d(this.this$0));
                    com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v0_3.toString());
                    return;
                }
            }
        } else {
            String v0_6 = new StringBuilder("【接收消息】");
            v0_6.append(v5_1.toString());
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v0_6.toString());
            String v0_9 = com.yunke.module_auxiliary.speech.RTASRClient.g(this.this$0, v5_1);
            if (android.text.TextUtils.isEmpty(v0_9)) {
                return;
            } else {
                com.yunke.module_auxiliary.speech.RTASRClient.c(this.this$0).onTranscriberResult(v0_9, 1);
                String v1_15 = new StringBuilder("识别结果: ");
                v1_15.append(v0_9);
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService:RTASRClient", v1_15.toString());
                return;
            }
        }
    }

    public void onOpen(org.java_websocket.handshake.ServerHandshake p3)
    {
        com.yunke.module_auxiliary.speech.RTASRClient.b(this.this$0).set(1);
        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", "【连接成功】WebSocket握手完成，等待服务端就绪（1.5秒）...");
        com.yunke.module_auxiliary.speech.RTASRClient.a(this.this$0).submit(new com.yunke.module_auxiliary.speech.a(this));
        try {
            Thread.sleep(1500);
        } catch (InterruptedException) {
            Thread.currentThread().interrupt();
        }
        return;
    }
}
