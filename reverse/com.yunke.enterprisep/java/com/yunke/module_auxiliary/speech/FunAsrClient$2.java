package com.yunke.module_auxiliary.speech;
 class FunAsrClient$2 extends org.java_websocket.client.WebSocketClient {
    final synthetic com.yunke.module_auxiliary.speech.FunAsrClient this$0;

    public FunAsrClient$2(com.yunke.module_auxiliary.speech.FunAsrClient p1, java.net.URI p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onClose(int p2, String p3, boolean p4)
    {
        StringBuilder v4_1 = new StringBuilder("Connection closed: ");
        v4_1.append(p2);
        v4_1.append(" - ");
        v4_1.append(p3);
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", v4_1.toString());
        com.yunke.module_auxiliary.speech.FunAsrClient.g(this.this$0);
        return;
    }

    public void onError(Exception p3)
    {
        String v0_1 = new StringBuilder("Error: ");
        v0_1.append(p3.getMessage());
        com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", v0_1.toString());
        return;
    }

    public void onMessage(String p13)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "onMessage.");
        try {
            int v6_0;
            StringBuilder v2_6 = new org.json.JSONObject(p13);
            com.yunke.module_auxiliary.speech.SpeechTranscriberListener v4_4 = v2_6.optJSONObject("header");
            org.json.JSONObject v5 = 0;
        } catch (String v0_6) {
            String v1_2 = new StringBuilder("Failed to parse message: ");
            v1_2.append(p13);
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", v1_2.toString(), v0_6);
            return;
        } catch (Throwable) {
            return;
        }
        if (v4_4 == null) {
            v6_0 = 0;
        } else {
            v6_0 = v4_4.optString("event");
        }
        if (!android.text.TextUtils.isEmpty(v6_0)) {
            int v6_3;
            switch (v6_0.hashCode()) {
                case -486706246:
                    if (!v6_0.equals("task-finished")) {
                        v6_3 = -1;
                    } else {
                        v6_3 = 2;
                    }
                case 224360837:
                    if (!v6_0.equals("task-failed")) {
                    } else {
                        v6_3 = 3;
                    }
                    break;
                case 396329951:
                    if (!v6_0.equals("result-generated")) {
                    } else {
                        v6_3 = 1;
                    }
                    break;
                case 1849623609:
                    if (!v6_0.equals("task-started")) {
                    } else {
                        v6_3 = 0;
                    }
                    break;
                default:
            }
            if (v6_3 == 0) {
                com.yunke.module_auxiliary.speech.FunAsrClient.i().set(1);
                return;
            } else {
                if (v6_3 == 1) {
                    String v1_5;
                    String v1_4 = v2_6.optJSONObject("payload");
                    if (v1_4 == null) {
                        v1_5 = 0;
                    } else {
                        v1_5 = v1_4.optJSONObject("output");
                    }
                    if (v1_5 != null) {
                        v5 = v1_5.optJSONObject("sentence");
                    }
                    if (v5 != null) {
                        if (!v5.optBoolean("heartbeat", 0)) {
                            String v1_9 = v5.optString("text", "");
                            StringBuilder v2_10 = v5.optBoolean("sentence_end", 0);
                            if (android.text.TextUtils.isEmpty(v1_9)) {
                                return;
                            } else {
                                com.yunke.module_auxiliary.speech.FunAsrClient.c(this.this$0).onTranscriberResult(v1_9, v2_10);
                                if (v2_10 == null) {
                                    return;
                                } else {
                                    StringBuilder v2_12 = new StringBuilder("识别结果: ");
                                    v2_12.append(v1_9);
                                    com.yunke.module_auxiliary.util.LogUtil.w("CallingService:FunAsrClient", v2_12.toString());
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
                    if (v6_3 == 2) {
                        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "onMessage—：task-finished");
                        com.yunke.module_auxiliary.speech.FunAsrClient.i().set(0);
                        this.close(1000, "task finished");
                        return;
                    } else {
                        if (v6_3 == 3) {
                            com.yunke.module_auxiliary.speech.FunAsrClient.i().set(0);
                            String v0_3 = v4_4.optString("error_message");
                            StringBuilder v2_1 = new StringBuilder("onMessage—：task-failed");
                            v2_1.append(v0_3);
                            com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", v2_1.toString());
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
        com.yunke.module_auxiliary.speech.FunAsrClient.e(this.this$0).execute(new com.yunke.module_auxiliary.speech.FunAsrClient$2$1(this));
        return;
    }
}
