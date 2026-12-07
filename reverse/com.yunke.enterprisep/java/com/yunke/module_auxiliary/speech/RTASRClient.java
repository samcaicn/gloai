package com.yunke.module_auxiliary.speech;
public class RTASRClient implements com.yunke.module_auxiliary.speech.SpeechToText {
    private static final String AUDIO_ENCODE = "pcm_s16le";
    private static final int AUDIO_FRAME_SIZE = 1280;
    private static final int FRAME_INTERVAL_MS = 40;
    private static final String LANG = "autodialect";
    private static final String SAMPLERATE = "16000";
    private static final String TAG = "CallingService:RTASRClient";
    private final String accessKeyId;
    private final String accessKeySecret;
    private final String appId;
    private final String baseWsUrl;
    private final java.util.concurrent.ExecutorService executor;
    private final java.util.concurrent.atomic.AtomicBoolean isConnected;
    private final java.util.concurrent.atomic.AtomicBoolean isSendingAudio;
    private com.yunke.module_auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sSerialAudioExecutor;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sSerialExecutor;
    private String sessionId;
    private org.java_websocket.client.WebSocketClient webSocketClient;

    public RTASRClient()
    {
        this.appId = "d7410f25";
        this.accessKeyId = "cefbef64efe102f089c35b8033c21d74";
        this.accessKeySecret = "YzYyYzAxNjg1YjAyMjE2NjBjZDgwZGM0";
        this.baseWsUrl = "wss://office-api-ast-dx.iflyaisol.com/ast/communicate/v1";
        this.isConnected = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.isSendingAudio = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.sSerialExecutor = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        this.sSerialAudioExecutor = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        this.executor = java.util.concurrent.Executors.newSingleThreadExecutor();
        return;
    }

    public static bridge synthetic java.util.concurrent.ExecutorService a(com.yunke.module_auxiliary.speech.RTASRClient p0)
    {
        return p0.executor;
    }

    public static bridge synthetic java.util.concurrent.atomic.AtomicBoolean b(com.yunke.module_auxiliary.speech.RTASRClient p0)
    {
        return p0.isConnected;
    }

    private String buildParamsString(java.util.Map p5)
    {
        StringBuilder v0_1 = new StringBuilder();
        String v5_3 = p5.entrySet().iterator();
        int v1_9 = 1;
        while (v5_3.hasNext()) {
            String v2_1 = ((java.util.Map$Entry) v5_3.next());
            if (v1_9 == 0) {
                v0_1.append("&");
            }
            try {
                v0_1.append(java.net.URLEncoder.encode(((String) v2_1.getKey()), java.nio.charset.StandardCharsets.UTF_8.name()));
                v0_1.append("=");
                v0_1.append(java.net.URLEncoder.encode(((String) v2_1.getValue()), java.nio.charset.StandardCharsets.UTF_8.name()));
            } catch (int v1_8) {
                v1_8.printStackTrace();
            }
            v1_9 = 0;
        }
        return v0_1.toString();
    }

    public static bridge synthetic com.yunke.module_auxiliary.speech.SpeechTranscriberListener c(com.yunke.module_auxiliary.speech.RTASRClient p0)
    {
        return p0.mTranscriberListener;
    }

    private String calculateSignature(java.util.Map p7)
    {
        try {
            java.nio.charset.Charset v1_1 = new StringBuilder();
            String v7_5 = p7.entrySet().iterator();
            int v2_10 = 1;
        } catch (String v7_6) {
            throw new RuntimeException("计算签名失败", v7_6);
        }
        while (v7_5.hasNext()) {
            byte[] v3_3 = ((java.util.Map$Entry) v7_5.next());
            java.nio.charset.Charset v4_2 = ((String) v3_3.getKey());
            byte[] v3_5 = ((String) v3_3.getValue());
            if (!"signature".equals(v4_2)) {
                if (v3_5 != null) {
                    if (!v3_5.trim().isEmpty()) {
                        if (v2_10 == 0) {
                            v1_1.append("&");
                        }
                        v1_1.append(java.net.URLEncoder.encode(v4_2, java.nio.charset.StandardCharsets.UTF_8.name()));
                        v1_1.append("=");
                        v1_1.append(java.net.URLEncoder.encode(v3_5, java.nio.charset.StandardCharsets.UTF_8.name()));
                        v2_10 = 0;
                    } else {
                    }
                }
            } else {
            }
        }
        String v7_1 = javax.crypto.Mac.getInstance("HmacSHA1");
        v7_1.init(new javax.crypto.spec.SecretKeySpec("YzYyYzAxNjg1YjAyMjE2NjBjZDgwZGM0".getBytes(java.nio.charset.StandardCharsets.UTF_8), "HmacSHA1"));
        return java.util.Base64.getEncoder().encodeToString(v7_1.doFinal(v1_1.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)));
    }

    private boolean connect()
    {
        try {
            String v3_7 = this.buildParamsString(this.generateAuthParams());
            StringBuilder v4_1 = new StringBuilder("wss://office-api-ast-dx.iflyaisol.com/ast/communicate/v1?");
            v4_1.append(v3_7);
            StringBuilder v2_0 = v4_1.toString();
            String v3_1 = new StringBuilder("【连接信息】完整URL：");
            v3_1.append(v2_0);
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v3_1.toString());
            String v1_3 = new com.yunke.module_auxiliary.speech.RTASRClient$2(this, new java.net.URI(v2_0));
            this.webSocketClient = v1_3;
            v1_3.connectBlocking(15, java.util.concurrent.TimeUnit.SECONDS);
            int v0_1 = this.isConnected.get();
            return v0_1;
        } catch (String v1_5) {
            StringBuilder v2_4 = new StringBuilder("【连接失败】");
            v2_4.append(v1_5.getMessage());
            com.elvishew.xlog.XLog$Log.e(v0_1, v2_4.toString());
            return 0;
        }
    }

    public static bridge synthetic String d(com.yunke.module_auxiliary.speech.RTASRClient p0)
    {
        return p0.sessionId;
    }

    public static bridge synthetic void e(com.yunke.module_auxiliary.speech.RTASRClient p0, String p1)
    {
        p0.sessionId = p1;
        return;
    }

    public static bridge synthetic void f(com.yunke.module_auxiliary.speech.RTASRClient p0)
    {
        p0.connect();
        return;
    }

    public static bridge synthetic String g(com.yunke.module_auxiliary.speech.RTASRClient p0, org.json.JSONObject p1)
    {
        return p0.getContent(p1);
    }

    private java.util.Map generateAuthParams()
    {
        java.util.TreeMap v0_1 = new java.util.TreeMap();
        v0_1.put("audio_encode", "pcm_s16le");
        v0_1.put("lang", "autodialect");
        v0_1.put("samplerate", "16000");
        v0_1.put("accessKeyId", "cefbef64efe102f089c35b8033c21d74");
        v0_1.put("appId", "d7410f25");
        v0_1.put("uuid", java.util.UUID.randomUUID().toString().replaceAll("-", ""));
        v0_1.put("utc", this.getUtcTime());
        v0_1.put("signature", this.calculateSignature(v0_1));
        return v0_1;
    }

    private String getContent(org.json.JSONObject p13)
    {
        StringBuilder v0_1 = new StringBuilder();
        try {
            String v13_4 = p13.optJSONObject("data");
        } catch (Exception) {
            return 0;
        }
        if (v13_4 != null) {
            String v13_6 = v13_4.optJSONObject("cn");
            if (v13_6 != null) {
                String v13_1 = v13_6.getJSONObject("st");
                if (!android.text.TextUtils.equals(v13_1.optString("type"), "1")) {
                    String v13_2 = v13_1.getJSONArray("rt");
                    int v3_1 = 0;
                    while (v3_1 < v13_2.length()) {
                        org.json.JSONArray v4_2 = v13_2.optJSONObject(v3_1).getJSONArray("ws");
                        int v5_1 = 0;
                        while (v5_1 < v4_2.length()) {
                            org.json.JSONArray v6_2 = v4_2.getJSONObject(v5_1).getJSONArray("cw");
                            int v7_1 = 0;
                            while (v7_1 < v6_2.length()) {
                                org.json.JSONObject v8_1 = v6_2.getJSONObject(v7_1);
                                String v9_1 = v8_1.getString("w");
                                String vtmp17 = v8_1.getString("wp");
                                if ((v7_1 != 0) || (!android.text.TextUtils.equals(vtmp17, "p"))) {
                                    v8_1.getString("wb");
                                    v8_1.getString("we");
                                    v0_1.append(v9_1);
                                } else {
                                }
                                v7_1++;
                            }
                            v5_1++;
                        }
                        v3_1++;
                    }
                    return v0_1.toString();
                } else {
                    return "";
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private String getUtcTime()
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ssZ");
        v0_2.setTimeZone(java.util.TimeZone.getTimeZone("GMT+8"));
        return v0_2.format(new java.util.Date());
    }

    public static bridge synthetic void h(com.yunke.module_auxiliary.speech.RTASRClient p0)
    {
        p0.receiveMessages();
        return;
    }

    private void receiveMessages()
    {
        while ((this.isConnected.get()) && (this.webSocketClient != null)) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception v0_5) {
                String v2_1 = new StringBuilder("【接收异常】");
                v2_1.append(v0_5.getMessage());
                com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v2_1.toString());
                v0_5.printStackTrace();
                this.close();
                break;
            }
        }
        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", "【接收线程】连接已关闭，退出接收循环");
        return;
    }

    public void close()
    {
        if ((!this.isConnected.get()) || (this.webSocketClient == null)) {
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", "【连接关闭】WebSocket已断开或未初始化");
        } else {
            try {
                java.util.concurrent.atomic.AtomicBoolean v2_1 = new org.json.JSONObject();
                v2_1.put("end", 1);
                StringBuilder v4_1 = this.sessionId;
            } catch (String v0_1) {
                java.util.concurrent.atomic.AtomicBoolean v2_4 = new StringBuilder("【发送结束】已发送标准JSON结束标记异常：");
                v2_4.append(v0_1);
                com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v2_4.toString());
                try {
                    this.webSocketClient.close();
                } catch (java.util.concurrent.atomic.AtomicBoolean v2_8) {
                    try {
                        StringBuilder v4_9 = new StringBuilder("webSocketClient断连异常：");
                        v4_9.append(v2_8);
                        com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v4_9.toString());
                    } catch (Throwable v1_2) {
                        this.isConnected.set(0);
                        throw v1_2;
                    }
                }
                this.isConnected.set(0);
                com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", "【连接关闭】WebSocket已安全关闭");
            }
            if ((v4_1 != null) && (!v4_1.isEmpty())) {
                v2_1.put("sessionId", this.sessionId);
            }
            java.util.concurrent.atomic.AtomicBoolean v2_5 = v2_1.toString();
            this.webSocketClient.send(v2_5);
            StringBuilder v4_7 = new StringBuilder("【发送结束】已发送标准JSON结束标记：");
            v4_7.append(v2_5);
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v4_7.toString());
        }
        this.executor.shutdown();
        try {
            if (!this.executor.awaitTermination(1, java.util.concurrent.TimeUnit.SECONDS)) {
                this.executor.shutdownNow();
            }
        } catch (InterruptedException) {
            this.executor.shutdownNow();
        }
        return;
    }

    public void destroy()
    {
        this.sSerialExecutor.execute(new com.yunke.module_auxiliary.speech.RTASRClient$3(this));
        return;
    }

    public void init(android.content.Context p1, String p2, int p3)
    {
        return;
    }

    public void produceAudio(byte[] p3)
    {
        this.sSerialAudioExecutor.execute(new com.yunke.module_auxiliary.speech.RTASRClient$4(this, p3));
        return;
    }

    public void sendAudio(byte[] p12)
    {
        if ((this.isConnected.get()) && ((this.webSocketClient != null) && (!this.isSendingAudio.get()))) {
            this.isSendingAudio.set(1);
            Long v2_1 = 0;
            int v3 = 0;
            int v4 = 0;
            try {
                while ((this.isConnected.get()) && (v3 < p12.length)) {
                    int v5_5 = Math.min(1280, (p12.length - v3));
                    byte[] v6_1 = new byte[v5_5];
                    System.arraycopy(p12, v3, v6_1, 0, v5_5);
                    v3 += v5_5;
                    if (v2_1 == null) {
                        v2_1 = Long.valueOf(System.currentTimeMillis());
                    }
                    long v7_3 = ((v2_1.longValue() + ((long) (v4 * 40))) - System.currentTimeMillis());
                    if (v7_3 > 1) {
                        Thread.sleep(v7_3);
                    }
                    this.webSocketClient.send(v6_1);
                    if ((v4 % 10) == 0) {
                        System.currentTimeMillis();
                    }
                    v4++;
                }
            } catch (java.util.concurrent.atomic.AtomicBoolean v12_6) {
                try {
                    com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", "【发送失败】音频文件不存在：", v12_6);
                } catch (java.util.concurrent.atomic.AtomicBoolean v12_7) {
                    this.isSendingAudio.set(0);
                    throw v12_7;
                }
                this.isSendingAudio.set(0);
                return;
            }
            java.util.concurrent.atomic.AtomicBoolean v12_2 = new StringBuilder();
            v12_2.append("【发送完成】所有音频帧发送完毕（共");
            v12_2.append(v4);
            v12_2.append("帧）");
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", v12_2.toString());
            this.isSendingAudio.set(0);
            return;
        } else {
            com.elvishew.xlog.XLog$Log.e("CallingService:RTASRClient", "【发送失败】WebSocket未连接或已有发送任务");
            return;
        }
    }

    public void setSpeechListener(com.yunke.module_auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        this.sSerialExecutor.execute(new com.yunke.module_auxiliary.speech.RTASRClient$1(this));
        return;
    }

    public void stopListening()
    {
        this.destroy();
        return;
    }
}
