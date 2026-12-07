package com.yunke.auxiliary.speech;
 class RTASRClient$2 extends org.java_websocket.client.WebSocketClient {
    final synthetic com.yunke.auxiliary.speech.RTASRClient this$0;

    public static synthetic void $r8$lambda$gr7Mda92y7O9CXJGydbkEs7Lbro(com.yunke.auxiliary.speech.RTASRClient$2 p0)
    {
        p0.lambda$onOpen$0();
        return;
    }

    RTASRClient$2(com.yunke.auxiliary.speech.RTASRClient p1, java.net.URI p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    private synthetic void lambda$onOpen$0()
    {
        com.yunke.auxiliary.speech.RTASRClient.-$$Nest$mreceiveMessages(this.this$0);
        return;
    }

    public void onClose(int p2, String p3, boolean p4)
    {
        com.yunke.auxiliary.speech.RTASRClient.-$$Nest$fgetisConnected(this.this$0).set(0);
        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", new StringBuilder("【连接关闭】代码：").append(p2).append("，原因：").append(p3).toString());
        return;
    }

    public void onError(Exception p3)
    {
        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", new StringBuilder("【WebSocket错误】").append(p3.getMessage()).toString());
        return;
    }

    public void onMessage(String p9)
    {
        try {
            org.json.JSONObject v5_1 = new org.json.JSONObject(p9);
        } catch (Exception) {
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", new StringBuilder("【接收异常】非JSON文本消息：").append(p9.substring(0, Math.min(50, p9.length()))).append("...").toString());
            return;
        }
        if (!"result".equals(v5_1.optString("msg_type"))) {
            if (!"action".equals(v5_1.optString("msg_type"))) {
                return;
            } else {
                com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", new StringBuilder("【接收消息】").append(v5_1.toString()).toString());
                String v1_8 = v5_1.optJSONObject("data");
                if ((v1_8 == null) || (!v1_8.has("sessionId"))) {
                    return;
                } else {
                    com.yunke.auxiliary.speech.RTASRClient.-$$Nest$fputsessionId(this.this$0, v1_8.getString("sessionId"));
                    com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", new StringBuilder("【会话信息】已获取sessionId：").append(com.yunke.auxiliary.speech.RTASRClient.-$$Nest$fgetsessionId(this.this$0)).toString());
                    return;
                }
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", new StringBuilder("【接收消息】").append(v5_1.toString()).toString());
            String v0_11 = com.yunke.auxiliary.speech.RTASRClient.-$$Nest$mgetContent(this.this$0, v5_1);
            if (android.text.TextUtils.isEmpty(v0_11)) {
                return;
            } else {
                com.yunke.auxiliary.speech.RTASRClient.-$$Nest$fgetmTranscriberListener(this.this$0).onTranscriberResult(v0_11, 1);
                com.yunke.auxiliary.util.LogUtil.w("CallingService:RTASRClient", new StringBuilder("识别结果: ").append(v0_11).toString());
                return;
            }
        }
    }

    public void onOpen(org.java_websocket.handshake.ServerHandshake p3)
    {
        com.yunke.auxiliary.speech.RTASRClient.-$$Nest$fgetisConnected(this.this$0).set(1);
        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", "【连接成功】WebSocket握手完成，等待服务端就绪（1.5秒）...");
        com.yunke.auxiliary.speech.RTASRClient.-$$Nest$fgetexecutor(this.this$0).submit(new com.yunke.auxiliary.speech.RTASRClient$2$$ExternalSyntheticLambda0(this));
        try {
            Thread.sleep(1500);
            return;
        } catch (InterruptedException) {
            Thread.currentThread().interrupt();
            return;
        }
    }
}
