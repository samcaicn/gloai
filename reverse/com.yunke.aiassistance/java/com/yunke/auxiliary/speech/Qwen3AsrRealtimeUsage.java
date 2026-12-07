package com.yunke.auxiliary.speech;
public class Qwen3AsrRealtimeUsage implements com.yunke.auxiliary.speech.SpeechToText {
    private static final String API_KEY = "sk-854432c7b95347c6a6a5f3c1ef157ef8";
    private static final String MODEL = "qwen3-asr-flash-realtime";
    private static final String TAG = "CallingService:QwenASRRealtimeClient";
    private static org.java_websocket.client.WebSocketClient client = None;
    private static final boolean enableServerVad = True;
    private static final java.util.concurrent.atomic.AtomicBoolean isRunning;
    private com.yunke.auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private long sLastTime;
    private java.io.File sQwenAudioFile;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sSerialExecutor;

    public static synthetic void $r8$lambda$cM5xcWnztxIDxIq3Benb5Ghkvoo(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage p0, byte[] p1)
    {
        p0.lambda$produceAudio$0(p1);
        return;
    }

    static bridge synthetic com.yunke.auxiliary.speech.SpeechTranscriberListener -$$Nest$fgetmTranscriberListener(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage p0)
    {
        return p0.mTranscriberListener;
    }

    static bridge synthetic java.io.File -$$Nest$fgetsQwenAudioFile(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage p0)
    {
        return p0.sQwenAudioFile;
    }

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.SerialExecutor -$$Nest$fgetsSerialExecutor(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage p0)
    {
        return p0.sSerialExecutor;
    }

    static bridge synthetic void -$$Nest$fputsQwenAudioFile(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage p0, java.io.File p1)
    {
        p0.sQwenAudioFile = p1;
        return;
    }

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$sfgetisRunning()
    {
        return com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.isRunning;
    }

    static bridge synthetic void -$$Nest$smsendSessionUpdate()
    {
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.sendSessionUpdate();
        return;
    }

    static Qwen3AsrRealtimeUsage()
    {
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.isRunning = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public Qwen3AsrRealtimeUsage()
    {
        this.sSerialExecutor = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        return;
    }

    public static boolean appendBytesToFile(java.io.File p7, byte[] p8)
    {
        if ((p8 != null) && (p8.length != 0)) {
            java.io.FileOutputStream v4_0 = 0;
            try {
                java.io.FileOutputStream v5_0 = new java.io.FileOutputStream(p7, 1);
                try {
                    v5_0.write(p8);
                    v5_0.flush();
                    try {
                        v5_0.close();
                        return 1;
                    } catch (java.io.IOException v7_4) {
                        com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", new StringBuilder("关闭流失败: ").append(v7_4.getMessage()).toString(), v7_4);
                        return 1;
                    }
                } catch (java.io.IOException v7_1) {
                    v4_0 = v5_0;
                    com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", new StringBuilder("追加字节数据失败: ").append(v7_1.getMessage()).toString(), v7_1);
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v7_3) {
                            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", new StringBuilder("关闭流失败: ").append(v7_3.getMessage()).toString(), v7_3);
                        }
                    }
                    return 0;
                } catch (java.io.IOException v7_2) {
                    v4_0 = v5_0;
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v8_5) {
                            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", new StringBuilder("关闭流失败: ").append(v8_5.getMessage()).toString(), v8_5);
                        }
                    }
                    throw v7_2;
                }
                v5_0.close();
                return 1;
            } catch (java.io.IOException v7_1) {
            } catch (java.io.IOException v7_2) {
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "追加的数据为空");
            return 0;
        }
    }

    private synthetic void lambda$produceAudio$0(byte[] p3)
    {
        try {
            this.sendAudio(p3);
            return;
        } catch (String v3_2) {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", new StringBuilder("Audio sending thread error: ").append(v3_2.getMessage()).toString());
            return;
        }
    }

    private void sendAudio(byte[] p8)
    {
        int v0_2 = (System.currentTimeMillis() - this.sLastTime);
        if ((v0_2 > 0) && (v0_2 < 20)) {
            android.os.SystemClock.sleep(v0_2);
        }
        int v1 = 0;
        while ((com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.isRunning.get()) && (v1 < p8.length)) {
            String v2_6 = Math.min(3200, (p8.length - v1));
            String v3_1 = new byte[v2_6];
            System.arraycopy(p8, v1, v3_1, 0, v2_6);
            com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.appendBytesToFile(this.sQwenAudioFile, v3_1);
            v1 += v2_6;
            String v2_7 = com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client;
            if ((v2_7 == null) || (!v2_7.isOpen())) {
                break;
            }
            String v2_13 = new org.json.JSONObject().put("event_id", new StringBuilder("event_").append(System.currentTimeMillis()).toString()).put("type", "input_audio_buffer.append").put("audio", java.util.Base64.getEncoder().encodeToString(v3_1));
            com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client.send(v2_13.toString());
            com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", new StringBuilder("Sending audio event: ").append(v2_13.getString("event_id")).toString());
        }
        return;
    }

    private static void sendSessionUpdate()
    {
        String v0_1 = new com.alibaba.fastjson.JSONObject();
        v0_1.put("event_id", "event_123");
        v0_1.put("type", "session.update");
        String v5_2 = new com.alibaba.fastjson.JSONObject();
        String v7_0 = new String[1];
        v7_0[0] = "text";
        v5_2.put("modalities", v7_0);
        v5_2.put("input_audio_format", "pcm");
        Integer v12_1 = Integer.valueOf(16000);
        v5_2.put("sample_rate", v12_1);
        String v14_1 = new com.alibaba.fastjson.JSONObject();
        v14_1.put("language", "zh");
        v5_2.put("input_audio_transcription", v14_1);
        v5_2.put("turn_detection", 0);
        v0_1.put("session", v5_2);
        String v0_3 = new com.alibaba.fastjson.JSONObject();
        v0_3.put("event_id", "event_123");
        v0_3.put("type", "session.update");
        org.java_websocket.client.WebSocketClient v1_2 = new com.alibaba.fastjson.JSONObject();
        String v2_2 = new String[1];
        v2_2[0] = "text";
        v1_2.put("modalities", v2_2);
        v1_2.put("input_audio_format", "pcm");
        v1_2.put("sample_rate", v12_1);
        String v2_4 = new com.alibaba.fastjson.JSONObject();
        v2_4.put("language", "zh");
        v2_4.put("corpus", new com.alibaba.fastjson.JSONObject());
        v1_2.put("input_audio_transcription", v2_4);
        String v2_6 = new com.alibaba.fastjson.JSONObject();
        v2_6.put("type", "server_vad");
        v2_6.put("threshold", Double.valueOf(4605380978949069210));
        v2_6.put("silence_duration_ms", Integer.valueOf(800));
        v1_2.put("turn_detection", v2_6);
        v0_3.put("session", v1_2);
        System.out.println(new StringBuilder("Sending event (VAD):\n").append(com.alibaba.fastjson.JSON.toJSONString(v0_3)).toString());
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client.send(v0_3.toJSONString());
        return;
    }

    public void destroy()
    {
        this.stopListeningInner();
        return;
    }

    public void init(android.content.Context p1, String p2, int p3)
    {
        return;
    }

    public void produceAudio(byte[] p3)
    {
        new Thread(new com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage$$ExternalSyntheticLambda0(this, p3)).start();
        return;
    }

    public void setSpeechListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage$1(this));
        return;
    }

    public void startListeningInner()
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", "Connecting to server: wss://dashscope.aliyuncs.com/api-ws/v1/realtime?model=qwen3-asr-flash-realtime");
        Throwable v0_5 = new com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage$2(this, new java.net.URI("wss://dashscope.aliyuncs.com/api-ws/v1/realtime?model=qwen3-asr-flash-realtime"));
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client = v0_5;
        v0_5.addHeader("Authorization", "Bearer sk-854432c7b95347c6a6a5f3c1ef157ef8");
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client.addHeader("OpenAI-Beta", "realtime=v1");
        try {
            com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client.connectBlocking();
            return;
        } catch (Throwable v0_3) {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "connectBlocking cause error: ", v0_3);
            return;
        }
    }

    public void stopListening()
    {
        com.elvishew.xlog.XLog$Log.i("CallingService:QwenASRRealtimeClient", "stopListening start");
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage$3(this));
        return;
    }

    public void stopListeningInner()
    {
        try {
            java.util.concurrent.atomic.AtomicBoolean v3_3 = com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client;
        } catch (java.util.concurrent.atomic.AtomicBoolean v3_1) {
            try {
                com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "stopListening cause error: ", v3_1);
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.isRunning.set(0);
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client = 0;
                return;
            } catch (Throwable v0_2) {
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.isRunning.set(0);
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client = 0;
                throw v0_2;
            }
        }
        if ((v3_3 != null) && (v3_3.isOpen())) {
            com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client.close(1000, "ASR completed");
            com.elvishew.xlog.XLog$Log.i("CallingService:QwenASRRealtimeClient", "stopListening end");
        }
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.isRunning.set(0);
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.client = 0;
        return;
    }
}
