package com.yunke.auxiliary.speech;
public class Qwen3AsrRealtimeUsage2 implements com.yunke.auxiliary.speech.SpeechToText {
    private static final String API_KEY = "sk-854432c7b95347c6a6a5f3c1ef157ef8";
    private static final String MODEL = "qwen3-asr-flash-realtime";
    private static final String TAG = "CallingService:QwenASRRealtimeClient";
    private static final java.util.concurrent.atomic.AtomicBoolean isRunning;
    com.alibaba.dashscope.audio.omni.OmniRealtimeConversation conversation;
    private com.yunke.auxiliary.speech.SpeechTranscriberListener mTranscriberListener;

    public static synthetic void $r8$lambda$iocQfhEmX0uiP7MfJkeNNDgNPBQ(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2 p0, byte[] p1)
    {
        p0.lambda$produceAudio$0(p1);
        return;
    }

    static bridge synthetic com.yunke.auxiliary.speech.SpeechTranscriberListener -$$Nest$fgetmTranscriberListener(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2 p0)
    {
        return p0.mTranscriberListener;
    }

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$sfgetisRunning()
    {
        return com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.isRunning;
    }

    static Qwen3AsrRealtimeUsage2()
    {
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.isRunning = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public Qwen3AsrRealtimeUsage2()
    {
        this.conversation = 0;
        return;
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

    private void sendAudio(byte[] p5)
    {
        int v1 = 0;
        while ((com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.isRunning.get()) && (v1 < p5.length)) {
            String v2_1 = Math.min(3200, (p5.length - v1));
            String v3_1 = new byte[v2_1];
            System.arraycopy(p5, v1, v3_1, 0, v2_1);
            v1 += v2_1;
            this.conversation.appendAudio(java.util.Base64.getEncoder().encodeToString(v3_1));
            this.conversation.commit();
            this.conversation.createResponse(0, 0);
            com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", "Sending audio event: ");
        }
        return;
    }

    public void destroy()
    {
        return;
    }

    public void init(android.content.Context p1, String p2, int p3)
    {
        return;
    }

    public void produceAudio(byte[] p3)
    {
        new Thread(new com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2$$ExternalSyntheticLambda0(this, p3)).start();
        return;
    }

    public void setSpeechListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        try {
            this.startListeningInner();
            return;
        } catch (Throwable v0) {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "startListening cause error: ", v0);
            return;
        }
    }

    public void startListeningInner()
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", "Connecting to server: wss://dashscope.aliyuncs.com/api-ws/v1/realtime?model=qwen3-asr-flash-realtime");
        com.alibaba.dashscope.exception.NoApiKeyException v0_3 = com.alibaba.dashscope.audio.omni.OmniRealtimeParam.builder().model("qwen3-asr-flash-realtime").apikey("sk-854432c7b95347c6a6a5f3c1ef157ef8").url("wss://dashscope.aliyuncs.com/api-ws/v1/realtime").build();
        RuntimeException v1_3 = new java.util.concurrent.atomic.AtomicReference(0);
        java.util.List v2_2 = new com.alibaba.dashscope.audio.omni.OmniRealtimeConversation(v0_3, new com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2$1(this));
        this.conversation = v2_2;
        v1_3.set(v2_2);
        try {
            this.conversation.connect();
            com.alibaba.dashscope.exception.NoApiKeyException v0_6 = new com.alibaba.dashscope.audio.omni.OmniRealtimeTranscriptionParam();
            v0_6.setLanguage("zh");
            v0_6.setInputAudioFormat("pcm");
            v0_6.setInputSampleRate(Integer.valueOf(16000));
            v0_6.setCorpusText("岚图、岚图汽车、东风、FREE、FREE 318、FREE+、岚图梦想家、乾崑版、鲲鹏版、知音、追光、追光L、泰山、问界M7、理想L7、理想L6、问界M5、星纪元ET、领克08、阿维塔07、小鹏G9、蔚来ES6、小鹏G6、小鹏G7、比亚迪宋PLUS EV、特斯拉Model Y、极氪7X、智界R7、智己LS6、腾势D9、比亚迪夏、塞纳、传祺M8、别克GL8、小鹏X9、极氪009、本田奥德赛、丰田阿尔法、魏牌高山、传祺E8、比亚迪汉、极氪001、宝马3系、宝马i3、蔚来ET5、小鹏P7、小鹏P7+、问界M8、问界M9、理想L9、极氪9X、领克900、腾势N9、增程版、纯电版、空气悬挂、空悬、魔毯、魔毯空悬、智驾、华为乾崑智驾、ADS、AR-HUD、抬显、抬头显示、岚擎模式、鸿蒙座舱、哨兵模式、零重力座椅、座椅按摩、座椅通风");
            this.conversation.updateSession(com.alibaba.dashscope.audio.omni.OmniRealtimeConfig.builder().modalities(java.util.Collections.singletonList(com.alibaba.dashscope.audio.omni.OmniRealtimeModality.TEXT)).transcriptionConfig(v0_6).build());
            return;
        } catch (com.alibaba.dashscope.exception.NoApiKeyException v0_10) {
            throw new RuntimeException(v0_10);
        }
    }

    public void stopListening()
    {
        com.elvishew.xlog.XLog$Log.i("CallingService:QwenASRRealtimeClient", "stopListening start");
        try {
            java.util.concurrent.atomic.AtomicBoolean v2_1 = this.conversation;
        } catch (java.util.concurrent.atomic.AtomicBoolean v2_3) {
            try {
                com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", "stopListening cause error: ", v2_3);
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.isRunning.set(0);
                return;
            } catch (Throwable v1_2) {
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.isRunning.set(0);
                throw v1_2;
            }
        }
        if (v2_1 != null) {
            v2_1.close();
            com.elvishew.xlog.XLog$Log.i("CallingService:QwenASRRealtimeClient", "stopListening end");
        }
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.isRunning.set(0);
        return;
    }
}
