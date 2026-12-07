package com.yunke.auxiliary.speech;
public class YunkeMeteringAsrClient implements com.yunke.auxiliary.speech.SpeechToText {
    private static final int AUDIO_CHUNK_BYTES = 3200;
    private static final int AUDIO_FILE_RETENTION_DAYS = 15;
    private static final String AUDIO_FORMAT = "pcm";
    private static final String ERROR_MSG_CODE = "START_REJECTED";
    private static final String INSUFFICIENT_BALANCE_CODE = "INSUFFICIENT_BALANCE";
    private static final int SAMPLE_RATE = 16000;
    private static final String TAG = "CallingService:YunkeMeteringAsrClient";
    private static final String WS_TEST_URL = "wss://middleware.yunke.ai/api/v1/audio/streaming-asr";
    private byte[] acc;
    private int accLen;
    private final Object audioLock;
    private final java.util.concurrent.atomic.AtomicBoolean isConnected;
    private final java.util.concurrent.atomic.AtomicBoolean isRunning;
    private volatile String mApiKey;
    private volatile java.io.File mAudioFile;
    private okhttp3.OkHttpClient mClient;
    private volatile com.yunke.auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private volatile okhttp3.WebSocket mWebSocket;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sAudioSerial;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sSerialExecutor;

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$fgetisConnected(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0)
    {
        return p0.isConnected;
    }

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$fgetisRunning(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0)
    {
        return p0.isRunning;
    }

    static bridge synthetic com.yunke.auxiliary.speech.SpeechTranscriberListener -$$Nest$fgetmTranscriberListener(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0)
    {
        return p0.mTranscriberListener;
    }

    static bridge synthetic void -$$Nest$mcloseInner(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0)
    {
        p0.closeInner();
        return;
    }

    static bridge synthetic void -$$Nest$mhandleMessage(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0, String p1)
    {
        p0.handleMessage(p1);
        return;
    }

    static bridge synthetic void -$$Nest$msendAudio(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0, byte[] p1)
    {
        p0.sendAudio(p1);
        return;
    }

    static bridge synthetic void -$$Nest$msendStartMessage(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0, okhttp3.WebSocket p1)
    {
        p0.sendStartMessage(p1);
        return;
    }

    static bridge synthetic void -$$Nest$mstartListeningInner(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p0)
    {
        p0.startListeningInner();
        return;
    }

    public YunkeMeteringAsrClient()
    {
        this.sSerialExecutor = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        this.sAudioSerial = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        this.isRunning = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.isConnected = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.audioLock = new Object();
        byte[] v0_6 = new byte[6400];
        this.acc = v0_6;
        this.accLen = 0;
        return;
    }

    private static boolean appendBytesToFile(java.io.File p7, byte[] p8)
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
                    } catch (String v7_10) {
                        com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("close stream failed: ").append(v7_10.getMessage()).toString());
                        return 1;
                    }
                } catch (String v7_1) {
                    v4_0 = v5_0;
                    com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("appendBytesToFile failed: ").append(v7_1.getMessage()).toString());
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (String v7_6) {
                            com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("close stream failed: ").append(v7_6.getMessage()).toString());
                        }
                    }
                    return 0;
                } catch (String v7_2) {
                    v4_0 = v5_0;
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (String v8_3) {
                            com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("close stream failed: ").append(v8_3.getMessage()).toString());
                        }
                    }
                    throw v7_2;
                }
                v5_0.close();
                return 1;
            } catch (String v7_1) {
            } catch (String v7_2) {
            }
        } else {
            return 0;
        }
    }

    private org.json.JSONObject buildKeywordAnalysis()
    {
        return new org.json.JSONObject().put("keyword", new org.json.JSONObject().put("model_id", ""));
    }

    private static void cleanExpiredAudioFiles(java.io.File p11)
    {
        if ((p11 != null) && (p11.isDirectory())) {
            String v0_3 = System.currentTimeMillis();
            String v11_6 = p11.listFiles();
            if ((v11_6 != null) && (v11_6.length != 0)) {
                int v2_0 = v11_6.length;
                int v3 = 0;
                int v4 = 0;
                while (v3 < v2_0) {
                    String v6_0 = v11_6[v3];
                    if ((v6_0 != null) && ((v6_0.isFile()) && ((v6_0.getName().endsWith(".pcm")) && ((v0_3 - v6_0.lastModified()) > 1296000000)))) {
                        if (!v6_0.delete()) {
                            com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("Failed to delete expired audio file: ").append(v6_0.getName()).toString());
                        } else {
                            v4++;
                            com.elvishew.xlog.XLog$Log.d("CallingService:YunkeMeteringAsrClient", new StringBuilder("Deleted expired audio file: ").append(v6_0.getName()).toString());
                        }
                    }
                    v3++;
                }
                if (v4 > 0) {
                    com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", new StringBuilder("Cleaned ").append(v4).append(" expired audio files").toString());
                }
            }
        }
        return;
    }

    private void closeInner()
    {
        com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", "closeInner start");
        this.isRunning.set(0);
        this.isConnected.set(0);
        String v0_11 = this.mWebSocket;
        StringBuilder v2_0 = 0;
        this.mWebSocket = 0;
        String v3_0 = this.mClient;
        this.mClient = 0;
        if (v0_11 != null) {
            try {
            } catch (okio.ByteString v1_4) {
                com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("closeInner send stop failed: ").append(v1_4.getMessage()).toString());
                try {
                    v0_11.close(1000, "ASR completed");
                } catch (String v0_2) {
                    com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("closeInner webSocket.close failed: ").append(v0_2.getMessage()).toString());
                }
            }
            int v5_0 = this.accLen;
            if (v5_0 > 0) {
                v2_0 = new byte[v5_0];
                System.arraycopy(this.acc, 0, v2_0, 0, v5_0);
                this.accLen = 0;
            }
            if ((v2_0 != null) && (v2_0.length > 0)) {
                v0_11.send(okio.ByteString.of(v2_0));
            }
            okio.ByteString v1_10 = new org.json.JSONObject();
            v1_10.put("type", "stop");
            v0_11.send(v1_10.toString());
            com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", "Sent stop message");
        }
        if (v3_0 != null) {
            try {
                v3_0.dispatcher().executorService().shutdown();
                try {
                    v3_0.connectionPool().evictAll();
                } catch (String v0_15) {
                    com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("closeInner evict okhttp connections failed: ").append(v0_15.getMessage()).toString());
                }
            } catch (String v0_9) {
                com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("closeInner shutdown okhttp dispatcher failed: ").append(v0_9.getMessage()).toString());
            }
        }
        return;
    }

    private void ensureAccCapacity(int p4)
    {
        byte[] v0_0 = this.acc;
        if (v0_0.length < p4) {
            byte[] v0_1 = v0_0.length;
            while (v0_1 < p4) {
                v0_1 *= 2;
            }
            byte[] v4_1 = new byte[v0_1];
            System.arraycopy(this.acc, 0, v4_1, 0, this.accLen);
            this.acc = v4_1;
            return;
        } else {
            return;
        }
    }

    private void handleError(org.json.JSONObject p5)
    {
        StringBuilder v0_1 = p5.optString("code", "UNKNOWN");
        String v5_3 = p5.optString("message", "Unknown error");
        com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("Error: code=").append(v0_1).append(", message=").append(v5_3).toString());
        this.isConnected.set(0);
        this.isRunning.set(0);
        com.yunke.auxiliary.speech.SpeechTranscriberListener v1_8 = this.mTranscriberListener;
        if (v1_8 != null) {
            if ((!"START_REJECTED".equals(v0_1)) && (!"INSUFFICIENT_BALANCE".equals(v0_1))) {
                v1_8.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, new StringBuilder().append(v0_1).append(": ").append(v5_3).toString());
                return;
            } else {
                v1_8.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_ERROR_TO_HANDLE, v5_3);
            }
        }
        return;
    }

    private void handleFinalResult(org.json.JSONObject p5)
    {
        String v0_0 = this.mTranscriberListener;
        if (v0_0 != null) {
            String v1_2 = p5.optString("text", "");
            String v5_3 = p5.optString("item_id", "");
            if (!android.text.TextUtils.isEmpty(v1_2)) {
                v0_0.onTranscriberResult(v1_2, 1, v5_3);
                com.yunke.auxiliary.util.LogUtil.w("CallingService:YunkeMeteringAsrClient", new StringBuilder("Final result: ").append(v1_2).append(" item_id=").append(v5_3).toString());
            }
        }
        return;
    }

    private void handleKeywordResult(org.json.JSONObject p11)
    {
        String v0_0 = this.mTranscriberListener;
        if (v0_0 != null) {
            String v1_3 = p11.optJSONArray("keywords");
            if ((v1_3 != null) && (v1_3.length() != 0)) {
                String v11_1 = p11.optString("item_id", "");
                java.util.ArrayList v2_1 = new java.util.ArrayList();
                int v4 = 0;
                while (v4 < v1_3.length()) {
                    int v5_1 = v1_3.optJSONObject(v4);
                    if (v5_1 != 0) {
                        String v6_1 = v5_1.optString("keyword", "");
                        int v7_1 = v5_1.optInt("start", -1);
                        int v5_2 = v5_1.optInt("end", -1);
                        if ((!v6_1.isEmpty()) && ((v7_1 >= 0) && (v5_2 > v7_1))) {
                            v2_1.add(new com.yunke.auxiliary.bean.KeywordBean(v6_1, v7_1, v5_2));
                        }
                    }
                    v4++;
                }
                if (!v2_1.isEmpty()) {
                    v0_0.onKeywordResult(v11_1, v2_1);
                    com.yunke.auxiliary.util.LogUtil.w("CallingService:YunkeMeteringAsrClient", new StringBuilder("Keyword result: item_id=").append(v11_1).append(" keywords=").append(v2_1).toString());
                }
            }
        }
        return;
    }

    private void handleMessage(String p14)
    {
        if (!android.text.TextUtils.isEmpty(p14)) {
            try {
                int v6_3;
                org.json.JSONObject v5_2 = new org.json.JSONObject(p14);
                String v14_7 = v5_2.optString("type", "");
                switch (v14_7.hashCode()) {
                    case -1402931637:
                        if (!v14_7.equals("completed")) {
                            v6_3 = -1;
                            if (v6_3 == 0) {
                                this.isConnected.set(1);
                                com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", new StringBuilder("Session started, request_id=").append(v5_2.optString("request_id", "")).toString());
                                return;
                            } else {
                                if (v6_3 == 1) {
                                    this.handlePartialResult(v5_2);
                                    return;
                                } else {
                                    if (v6_3 == 2) {
                                        this.handleFinalResult(v5_2);
                                        return;
                                    } else {
                                        if (v6_3 == 3) {
                                            this.handleKeywordResult(v5_2);
                                            return;
                                        } else {
                                            if (v6_3 == 4) {
                                                com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", new StringBuilder("Session completed, audio_duration=").append(v5_2.optDouble("audio_duration_seconds", 0)).toString());
                                                this.isConnected.set(0);
                                                this.isRunning.set(0);
                                                return;
                                            } else {
                                                if (v6_3 == 5) {
                                                    this.handleError(v5_2);
                                                    return;
                                                } else {
                                                    com.elvishew.xlog.XLog$Log.d("CallingService:YunkeMeteringAsrClient", new StringBuilder("Unknown message type: ").append(v14_7).toString());
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            v6_3 = 4;
                        }
                    case -814408215:
                        if (!v14_7.equals("keyword")) {
                        } else {
                            v6_3 = 3;
                        }
                        break;
                    case -792934015:
                        if (!v14_7.equals("partial")) {
                        } else {
                            v6_3 = 1;
                        }
                        break;
                    case 2678057:
                        if (!v14_7.equals("session.started")) {
                        } else {
                            v6_3 = 0;
                        }
                        break;
                    case 96784904:
                        if (!v14_7.equals("error")) {
                        } else {
                            v6_3 = 5;
                        }
                        break;
                    case 97436022:
                        if (!v14_7.equals("final")) {
                        } else {
                            v6_3 = 2;
                        }
                        break;
                    default:
                }
            } catch (String v14_3) {
            }
            com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("Failed to parse message: ").append(v14_3.getMessage()).toString());
        }
        return;
    }

    private void handlePartialResult(org.json.JSONObject p5)
    {
        com.yunke.auxiliary.speech.SpeechTranscriberListener v0 = this.mTranscriberListener;
        if (v0 != null) {
            String v1_1 = p5.optString("text", "");
            String v5_1 = p5.optString("item_id", "");
            if (!android.text.TextUtils.isEmpty(v1_1)) {
                v0.onTranscriberResult(v1_1, 0, v5_1);
            }
        }
        return;
    }

    private void sendAudio(byte[] p7)
    {
        if ((p7 != null) && (p7.length != 0)) {
            okhttp3.WebSocket v0_5 = this.isRunning.get();
            if ((v0_5 != null) && (this.mAudioFile != null)) {
                com.yunke.auxiliary.speech.YunkeMeteringAsrClient.appendBytesToFile(this.mAudioFile, p7);
            }
            if ((v0_5 != null) && (this.isConnected.get())) {
                okhttp3.WebSocket v0_3 = this.mWebSocket;
                if (v0_3 != null) {
                    try {
                        this.ensureAccCapacity((this.accLen + p7.length));
                        System.arraycopy(p7, 0, this.acc, this.accLen, p7.length);
                        this.accLen = (this.accLen + p7.length);
                    } catch (okio.ByteString v7_9) {
                        throw v7_9;
                    }
                    while ((this.accLen >= 3200) && ((this.isRunning.get()) && (this.isConnected.get()))) {
                        okio.ByteString v7_7 = new byte[3200];
                        System.arraycopy(this.acc, 0, v7_7, 0, 3200);
                        int v3_4 = (this.accLen - 3200);
                        if (v3_4 > 0) {
                            System.arraycopy(this.acc, 3200, this.acc, 0, v3_4);
                        }
                        this.accLen = v3_4;
                        v0_3.send(okio.ByteString.of(v7_7));
                    }
                    return;
                }
            }
        }
        return;
    }

    private void sendStartMessage(okhttp3.WebSocket p6)
    {
        try {
            String v2_1 = new org.json.JSONObject();
            v2_1.put("type", "start");
            v2_1.put("business_shortcode", "ai_realtime_assist");
            v2_1.put("source", "AI 沟通实时辅助");
            v2_1.put("model_id", "yunke_streaming_asr");
            v2_1.put("format", "pcm");
            v2_1.put("sample_rate", 16000);
            v2_1.put("user_id", com.yunke.auxiliary.util.AccountUtil.getUserId());
            v2_1.put("user_name", com.yunke.auxiliary.util.AccountUtil.getUserName());
        } catch (String v6_1) {
            com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", new StringBuilder("Failed to send start message: ").append(v6_1.getMessage()).toString());
            com.yunke.auxiliary.speech.SpeechTranscriberListener v0_1 = this.mTranscriberListener;
            if (v0_1 != null) {
                v0_1.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, new StringBuilder("Failed to send start message: ").append(v6_1.getMessage()).toString());
            }
            return;
        }
        if (com.yunke.auxiliary.AuxiliaryUtil.isKeywordHighlightEnabled()) {
            v2_1.put("analysis", this.buildKeywordAnalysis());
        }
        p6.send(v2_1.toString());
        com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", new StringBuilder("Sent start message: ").append(v2_1.toString()).toString());
        return;
    }

    private void startListeningInner()
    {
        if (!android.text.TextUtils.isEmpty(this.mApiKey)) {
            okhttp3.WebSocket v0_14 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "yunke/StreamingAsr/");
            if (!v0_14.isDirectory()) {
                v0_14.mkdirs();
            }
            com.yunke.auxiliary.speech.YunkeMeteringAsrClient.cleanExpiredAudioFiles(v0_14);
            this.mAudioFile = new java.io.File(v0_14, new StringBuilder().append(new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", java.util.Locale.CHINA).format(new java.util.Date(System.currentTimeMillis()))).append(".pcm").toString());
            com.elvishew.xlog.XLog$Log.d("CallingService:YunkeMeteringAsrClient", new StringBuilder("create file: ").append(this.mAudioFile.getAbsolutePath()).toString());
            this.isRunning.set(1);
            this.isConnected.set(0);
            this.accLen = 0;
            this.mClient = new okhttp3.OkHttpClient$Builder().pingInterval(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(0, java.util.concurrent.TimeUnit.MILLISECONDS).build();
            okhttp3.WebSocket v0_16 = new okhttp3.Request$Builder().url("wss://middleware.yunke.ai/api/v1/audio/streaming-asr").header("Authorization", new StringBuilder("Bearer ").append(this.mApiKey).toString()).build();
            com.elvishew.xlog.XLog$Log.d("CallingService:YunkeMeteringAsrClient", "Connecting to: wss://middleware.yunke.ai/api/v1/audio/streaming-asr");
            this.mWebSocket = this.mClient.newWebSocket(v0_16, new com.yunke.auxiliary.speech.YunkeMeteringAsrClient$2(this));
            return;
        } else {
            okhttp3.WebSocket v0_18 = this.mTranscriberListener;
            if (v0_18 != null) {
                v0_18.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR, "API Key is empty");
            }
            return;
        }
    }

    public void destroy()
    {
        com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", "destroy start");
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.YunkeMeteringAsrClient$4(this));
        return;
    }

    public void init(android.content.Context p1, String p2, int p3)
    {
        this.mApiKey = p2;
        return;
    }

    public void produceAudio(byte[] p3)
    {
        this.sAudioSerial.execute(new com.yunke.auxiliary.speech.YunkeMeteringAsrClient$3(this, p3));
        return;
    }

    public void setSpeechListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.YunkeMeteringAsrClient$1(this));
        return;
    }

    public void stopListening()
    {
        com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", "stopListening start");
        this.destroy();
        return;
    }
}
