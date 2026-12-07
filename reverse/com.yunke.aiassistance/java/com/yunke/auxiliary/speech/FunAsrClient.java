package com.yunke.auxiliary.speech;
public class FunAsrClient implements com.yunke.auxiliary.speech.SpeechToText {
    private static final String API_KEY = "sk-854432c7b95347c6a6a5f3c1ef157ef8";
    private static final int AUDIO_CHUNK_BYTES = 3200;
    private static final String AUDIO_FORMAT = "pcm";
    private static final String MODEL = "fun-asr-realtime";
    private static final int SAMPLE_RATE = 16000;
    private static final String TAG = "CallingService:FunAsrClient";
    private static final String WS_URL = "wss://dashscope.aliyuncs.com/api-ws/v1/inference";
    private static final java.util.concurrent.atomic.AtomicBoolean isRunning;
    private static org.java_websocket.client.WebSocketClient mClient;
    private com.yunke.auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private java.io.File sFunAsrAudioFile;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sSerialExecutor;
    private volatile String taskId;

    public static synthetic void $r8$lambda$xRzf6kfUeEXOncE12yP7527lEVI(com.yunke.auxiliary.speech.FunAsrClient p0, byte[] p1)
    {
        p0.lambda$produceAudio$0(p1);
        return;
    }

    static bridge synthetic com.yunke.auxiliary.speech.SpeechTranscriberListener -$$Nest$fgetmTranscriberListener(com.yunke.auxiliary.speech.FunAsrClient p0)
    {
        return p0.mTranscriberListener;
    }

    static bridge synthetic java.io.File -$$Nest$fgetsFunAsrAudioFile(com.yunke.auxiliary.speech.FunAsrClient p0)
    {
        return p0.sFunAsrAudioFile;
    }

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.SerialExecutor -$$Nest$fgetsSerialExecutor(com.yunke.auxiliary.speech.FunAsrClient p0)
    {
        return p0.sSerialExecutor;
    }

    static bridge synthetic void -$$Nest$fputsFunAsrAudioFile(com.yunke.auxiliary.speech.FunAsrClient p0, java.io.File p1)
    {
        p0.sFunAsrAudioFile = p1;
        return;
    }

    static bridge synthetic void -$$Nest$fputtaskId(com.yunke.auxiliary.speech.FunAsrClient p0, String p1)
    {
        p0.taskId = p1;
        return;
    }

    static bridge synthetic void -$$Nest$msendRunTask(com.yunke.auxiliary.speech.FunAsrClient p0)
    {
        p0.sendRunTask();
        return;
    }

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$sfgetisRunning()
    {
        return com.yunke.auxiliary.speech.FunAsrClient.isRunning;
    }

    static FunAsrClient()
    {
        com.yunke.auxiliary.speech.FunAsrClient.isRunning = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public FunAsrClient()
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
                        com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("关闭流失败: ").append(v7_4.getMessage()).toString(), v7_4);
                        return 1;
                    }
                } catch (java.io.IOException v7_1) {
                    v4_0 = v5_0;
                    com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("追加字节数据失败: ").append(v7_1.getMessage()).toString(), v7_1);
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v7_3) {
                            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("关闭流失败: ").append(v7_3.getMessage()).toString(), v7_3);
                        }
                    }
                    return 0;
                } catch (java.io.IOException v7_2) {
                    v4_0 = v5_0;
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v8_5) {
                            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("关闭流失败: ").append(v8_5.getMessage()).toString(), v8_5);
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
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", "追加的数据为空");
            return 0;
        }
    }

    private String getVocabularyId()
    {
        try {
            boolean v5_1 = new com.alibaba.dashscope.audio.asr.vocabulary.VocabularyService("sk-854432c7b95347c6a6a5f3c1ef157ef8");
            com.google.gson.JsonArray v6_3 = v5_1.listVocabulary("testpfx");
        } catch (String v0_14) {
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("getVocabularyId exception: ").append(v0_14.getMessage()).toString());
            return "";
        }
        if ((v6_3 == null) || (v6_3.length <= 0)) {
            com.google.gson.JsonArray v6_1 = new com.google.gson.JsonArray();
            String v4_5 = ((java.util.List) java.util.Arrays.stream("全球首款800V智能超混MPV,62.5度5C超充大电池,尊贵迎宾,AI零重力按摩舱,二排娱乐屏+隐私遮阳帘,HIFI级殿堂音响,智能车载冰箱,180mm超宽中央过道,1330mm车内高度,三排云柔温感座椅+手动遮阳帘,双侧电动吸合门,鸿蒙座舱,29英寸AR-HUD,岚海智能超混,百万底盘,智能魔毯底盘,智能后轮转向,全维防碰撞系统CAS 4.0,智驾硬件,P2P车位到车位,智能泊车,超远距离代客泊车(AVP),7㎡超级大平层,宽适车内空间,SPA级零重力座椅,双开门冰箱,二排超清娱乐屏,三排平权,全景环绕殿堂音响,AR-HUD,乾昆智驾,电吸门,大面积软包,鸿蒙座舱,22扬声器剧院级音响,冷暖箱,女王副驾,192线激光雷达,4D毫米波雷达,CAS4.0全向防碰撞,P2P车位到车位,全铝四球节双叉臂,100mm可调空悬,魔毯底盘,岚擎模式,乾昆智驾,豪华设计,水击三千日行灯,白栓木饰板,主驾豪华云朵座椅,头枕音响,副驾零重力座椅,智能冷暖冰箱,尊享后排空间,后排扶手控制屏,岚海智能超混,百万底盘,智能魔毯底盘,智能后轮转向,全维防碰撞系统CAS 4.0,乾昆智驾,鸿蒙座舱,乾昆智驾,鸿蒙座舱,硬核三电,岚擎模式,得房率,冷暖箱,AR-HUD,零重力座椅,12层云感零压座椅,超大面积软包,Vsound全景环绕音响,前排电吸门,二排大沙发,电动遮阳帘,娱乐屏&小桌板,魔术空间,副驾收纳盒+化妆镜,四激光雷达方案,三腔空悬,双向16°后轮独立转向,大境天成设计理念,HUAWEI XPIXEL,智慧投影大灯,智能感应电动门,主驾AI自适应座椅,二排右侧AI云舒座椅,邻靠/大四座模式,二排21.4英寸娱乐吸顶屏,13L智能冷暖双开车载冰箱,32扬声器天籁全景声场,鸿蒙座舱5.0,乾昆智驾ADS4Max超阶版,乾昆智驾ADS4,Ultra旗舰版,800V超混系统,EDC智能魔毯".split(",")).map(new com.yunke.auxiliary.speech.FunAsrClient$$ExternalSyntheticLambda1()).collect(java.util.stream.Collectors.toList())).iterator();
            while (v4_5.hasNext()) {
                Integer v7_7 = ((com.yunke.auxiliary.bean.HotwordBean) v4_5.next());
                com.google.gson.JsonObject v8_1 = new com.google.gson.JsonObject();
                v8_1.addProperty("text", v7_7.text);
                v8_1.addProperty("weight", Integer.valueOf(v7_7.weight));
                v6_1.add(v8_1);
            }
            String v0_4 = v5_1.createVocabulary("fun-asr", "testpfx", v6_1);
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder().append("getVocabularyId: ").append(v0_4.getVocabularyId()).toString());
            return v0_4.getVocabularyId();
        } else {
            String v0_6 = v6_3.length;
            int v3_6 = 0;
            while (v3_6 < v0_6) {
                String v4_10 = v6_3[v3_6];
                if (v4_10 != null) {
                    String v4_9 = v4_10.getVocabularyId();
                    if (!android.text.TextUtils.isEmpty(v4_9)) {
                        com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder().append("getVocabularyId 列表: ").append(java.util.Arrays.toString(v6_3)).append(", vocabularyId=").append(v4_9).toString());
                        return v4_9;
                    }
                } else {
                }
                v3_6++;
            }
            v4_9 = "";
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder().append("getVocabularyId 列表: ").append(java.util.Arrays.toString(v6_3)).append(", vocabularyId=").append(v4_9).toString());
            return v4_9;
        }
    }

    static synthetic com.yunke.auxiliary.bean.HotwordBean lambda$getVocabularyId$1(String p2)
    {
        return new com.yunke.auxiliary.bean.HotwordBean(p2.trim(), 4);
    }

    private synthetic void lambda$produceAudio$0(byte[] p4)
    {
        try {
            com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "produceAudio sendAudio");
            this.sendAudio(p4);
            return;
        } catch (Exception v4_1) {
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", new StringBuilder("Audio sending thread error: ").append(v4_1.getMessage()).toString(), v4_1);
            return;
        }
    }

    private void sendAudio(byte[] p5)
    {
        if ((p5 != null) && (p5.length != 0)) {
            if ((this.sFunAsrAudioFile != null) && (com.yunke.auxiliary.speech.FunAsrClient.isRunning.get())) {
                com.yunke.auxiliary.speech.FunAsrClient.appendBytesToFile(this.sFunAsrAudioFile, p5);
            }
            int v0_1 = com.yunke.auxiliary.speech.FunAsrClient.mClient;
            if ((v0_1 != 0) && ((v0_1.isOpen()) && (com.yunke.auxiliary.speech.FunAsrClient.isRunning.get()))) {
                int v1 = 0;
                while ((com.yunke.auxiliary.speech.FunAsrClient.isRunning.get()) && (v1 < p5.length)) {
                    org.java_websocket.client.WebSocketClient v2_5 = Math.min(3200, (p5.length - v1));
                    byte[] v3_1 = new byte[v2_5];
                    System.arraycopy(p5, v1, v3_1, 0, v2_5);
                    v1 += v2_5;
                    com.yunke.auxiliary.speech.FunAsrClient.mClient.send(v3_1);
                }
            }
        }
        return;
    }

    private void sendFinishTask()
    {
        String v0_0 = this.taskId;
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            String v1_7 = new org.json.JSONObject();
            v1_7.put("action", "finish-task");
            v1_7.put("task_id", v0_0);
            v1_7.put("streaming", "duplex");
            String v2_2 = new org.json.JSONObject();
            v2_2.put("input", new org.json.JSONObject());
            org.json.JSONObject v3_4 = new org.json.JSONObject();
            v3_4.put("header", v1_7);
            v3_4.put("payload", v2_2);
            com.yunke.auxiliary.speech.FunAsrClient.mClient.send(v3_4.toString());
            com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", new StringBuilder("finish-task sent task_id=").append(v0_0).toString());
            return;
        } else {
            return;
        }
    }

    private void sendRunTask()
    {
        String v0_2 = java.util.UUID.randomUUID().toString().replace("-", "");
        if (v0_2.length() > 32) {
            v0_2 = v0_2.substring(0, 32);
        }
        this.taskId = v0_2;
        String v1_2 = new org.json.JSONObject();
        v1_2.put("action", "run-task");
        v1_2.put("task_id", v0_2);
        v1_2.put("streaming", "duplex");
        org.json.JSONObject v3_5 = new org.json.JSONObject();
        v3_5.put("format", "pcm");
        v3_5.put("sample_rate", 16000);
        v3_5.put("vocabulary_id", this.getVocabularyId());
        v3_5.put("semantic_punctuation_enabled", 0);
        v3_5.put("max_sentence_silence", 800);
        v3_5.put("multi_threshold_mode_enabled", 0);
        v3_5.put("heartbeat", 1);
        String v2_3 = new org.json.JSONArray();
        v2_3.put("zh");
        v2_3.put("en");
        v3_5.put("language_hints", v2_3);
        v3_5.put("speech_noise_threshold", 4604480258916220928);
        String v2_7 = new org.json.JSONObject();
        v2_7.put("task_group", "audio");
        v2_7.put("task", "asr");
        v2_7.put("function", "recognition");
        v2_7.put("model", "fun-asr-realtime");
        v2_7.put("parameters", v3_5);
        v2_7.put("input", new org.json.JSONObject());
        org.json.JSONObject v3_9 = new org.json.JSONObject();
        v3_9.put("header", v1_2);
        v3_9.put("payload", v2_7);
        String v1_5 = com.yunke.auxiliary.speech.FunAsrClient.mClient;
        if (v1_5 != null) {
            v1_5.send(v3_9.toString());
        }
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", new StringBuilder("run-task sent task_id=").append(v0_2).append(" msg=").append(v3_9).toString());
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
        new Thread(new com.yunke.auxiliary.speech.FunAsrClient$$ExternalSyntheticLambda0(this, p3)).start();
        return;
    }

    public void setSpeechListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.FunAsrClient$1(this));
        return;
    }

    public void startListeningInner()
    {
        com.yunke.auxiliary.speech.FunAsrClient.isRunning.set(0);
        this.taskId = 0;
        com.elvishew.xlog.XLog$Log.d("CallingService:FunAsrClient", "Connecting to server: wss://dashscope.aliyuncs.com/api-ws/v1/inference");
        java.util.concurrent.atomic.AtomicBoolean v0_1 = new com.yunke.auxiliary.speech.FunAsrClient$2(this, new java.net.URI("wss://dashscope.aliyuncs.com/api-ws/v1/inference"));
        com.yunke.auxiliary.speech.FunAsrClient.mClient = v0_1;
        v0_1.addHeader("Authorization", "Bearer sk-854432c7b95347c6a6a5f3c1ef157ef8");
        try {
            com.yunke.auxiliary.speech.FunAsrClient.mClient.connectBlocking();
            return;
        } catch (java.util.concurrent.atomic.AtomicBoolean v0_3) {
            com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", "connectBlocking cause error: ", v0_3);
            com.yunke.auxiliary.speech.FunAsrClient.isRunning.set(0);
            return;
        }
    }

    public void stopListening()
    {
        com.elvishew.xlog.XLog$Log.i("CallingService:FunAsrClient", "stopListening start");
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.FunAsrClient$3(this));
        return;
    }

    public void stopListeningInner()
    {
        try {
            java.util.concurrent.atomic.AtomicBoolean v3_3 = com.yunke.auxiliary.speech.FunAsrClient.mClient;
        } catch (java.util.concurrent.atomic.AtomicBoolean v3_1) {
            try {
                com.elvishew.xlog.XLog$Log.e("CallingService:FunAsrClient", "stopListening cause error: ", v3_1);
                com.yunke.auxiliary.speech.FunAsrClient.isRunning.set(0);
                com.yunke.auxiliary.speech.FunAsrClient.mClient = 0;
                return;
            } catch (Throwable v0_2) {
                com.yunke.auxiliary.speech.FunAsrClient.isRunning.set(0);
                com.yunke.auxiliary.speech.FunAsrClient.mClient = 0;
                throw v0_2;
            }
        }
        if ((v3_3 != null) && (v3_3.isOpen())) {
            this.sendFinishTask();
            com.yunke.auxiliary.speech.FunAsrClient.mClient.close(1000, "ASR completed");
            com.elvishew.xlog.XLog$Log.i("CallingService:FunAsrClient", "stopListening end");
        }
        com.yunke.auxiliary.speech.FunAsrClient.isRunning.set(0);
        com.yunke.auxiliary.speech.FunAsrClient.mClient = 0;
        return;
    }
}
