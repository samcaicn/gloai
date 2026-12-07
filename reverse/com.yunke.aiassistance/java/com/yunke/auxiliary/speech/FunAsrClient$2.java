package com.yunke.auxiliary.speech;
 class FunAsrClient$2 extends org.java_websocket.client.WebSocketClient {
    final synthetic com.yunke.auxiliary.speech.FunAsrClient this$0;

    FunAsrClient$2(com.yunke.auxiliary.speech.FunAsrClient p1, java.net.URI p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onClose(int p3, String p4, boolean p5)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", new StringBuilder("Connection closed: ").append(p3).append(" - ").append(p4).toString());
        com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fputtaskId(this.this$0, 0);
        com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$sfgetisRunning().set(0);
        if ((com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fgetmTranscriberListener(this.this$0) != null) && (p3 != 1000)) {
            com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fgetmTranscriberListener(this.this$0).onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, new StringBuilder("WebSocket连接关闭,请重试:").append(p4).toString());
        }
        return;
    }

    public void onError(Exception p3)
    {
        com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("Error: ").append(p3.getMessage()).toString());
        return;
    }

    public void onMessage(String p12)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "onMessage.");
        try {
            int v5_0;
            String v1_6 = new org.json.JSONObject(p12);
            StringBuilder v3_9 = v1_6.optJSONObject("header");
            com.yunke.auxiliary.speech.SpeechTranscriberListener v4_0 = 0;
        } catch (String v0_6) {
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("Failed to parse message: ").append(p12).toString(), v0_6);
            return;
        } catch (Throwable) {
            return;
        }
        if (v3_9 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v3_9.optString("event");
        }
        if (!android.text.TextUtils.isEmpty(v5_0)) {
            int v5_3;
            switch (v5_0.hashCode()) {
                case -486706246:
                    if (!v5_0.equals("task-finished")) {
                        v5_3 = -1;
                    } else {
                        v5_3 = 2;
                    }
                case 224360837:
                    if (!v5_0.equals("task-failed")) {
                    } else {
                        v5_3 = 3;
                    }
                    break;
                case 396329951:
                    if (!v5_0.equals("result-generated")) {
                    } else {
                        v5_3 = 1;
                    }
                    break;
                case 1849623609:
                    if (!v5_0.equals("task-started")) {
                    } else {
                        v5_3 = 0;
                    }
                    break;
                default:
            }
            if (v5_3 == 0) {
                com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$sfgetisRunning().set(1);
                return;
            } else {
                if (v5_3 == 1) {
                    String v1_8;
                    String v1_7 = v1_6.optJSONObject("payload");
                    if (v1_7 == null) {
                        v1_8 = 0;
                    } else {
                        v1_8 = v1_7.optJSONObject("output");
                    }
                    if (v1_8 != null) {
                        v4_0 = v1_8.optJSONObject("sentence");
                    }
                    if (v4_0 != null) {
                        if (!v4_0.optBoolean("heartbeat", 0)) {
                            String v1_12 = v4_0.optString("text", "");
                            StringBuilder v3_8 = v4_0.optBoolean("sentence_end", 0);
                            if (android.text.TextUtils.isEmpty(v1_12)) {
                                return;
                            } else {
                                com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fgetmTranscriberListener(this.this$0).onTranscriberResult(v1_12, v3_8);
                                if (v3_8 == null) {
                                    return;
                                } else {
                                    com.yunke.auxiliary.util.LogUtil.w("CallingService:FunAsrClient", new StringBuilder("识别结果: ").append(v1_12).toString());
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    if (v5_3 == 2) {
                        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "onMessage—：task-finished");
                        com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$sfgetisRunning().set(0);
                        this.close(1000, "task finished");
                        return;
                    } else {
                        if (v5_3 == 3) {
                            com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "onMessage—：task-failed");
                            com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$sfgetisRunning().set(0);
                            com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fgetmTranscriberListener(this.this$0).onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v3_9.optString("error_message"));
                            this.close(1002, "task failed");
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        } else {
            return;
        }
    }

    public void onOpen(org.java_websocket.handshake.ServerHandshake p2)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "Connected to server onOpen.");
        com.yunke.auxiliary.speech.FunAsrClient.-$$Nest$fgetsSerialExecutor(this.this$0).execute(new com.yunke.auxiliary.speech.FunAsrClient$2$1(this));
        return;
    }
}
