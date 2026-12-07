package com.yunke.yunxiaozhi.speech;
public class XzVoiceRecognizer {
    private static final String API_KEY = "369305819b8275379c9acf14116bbb06";
    private static final String API_SECRET = "YmQ1Mjg3YzA1Y2RjYmY2YTA5M2M1ODFk";
    private static final String APP_ID = "f70fd065";
    private static final int AUDIO_FORMAT = 2;
    private static final int CHANNELS = 16;
    private static final int FRAME_SIZE = 1280;
    private static final String HOST = "iat-api.xfyun.cn";
    private static final int SAMPLE_RATE = 16000;
    private static final String TAG = "讯飞语音";
    private android.media.AudioRecord audioRecord;
    private com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$Callback callback;
    private final android.content.Context context;
    private final okhttp3.OkHttpClient httpClient;
    private volatile boolean isFinished;
    private volatile boolean isRecording;
    private final android.os.Handler mainHandler;
    private Thread recordingThread;
    private final java.util.LinkedHashMap resultsCache;
    private okhttp3.WebSocket webSocket;

    public XzVoiceRecognizer(android.content.Context p3)
    {
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.isRecording = 0;
        this.isFinished = 0;
        this.resultsCache = new java.util.LinkedHashMap();
        this.context = p3.getApplicationContext();
        this.httpClient = new okhttp3.OkHttpClient$Builder().build();
        return;
    }

    static synthetic boolean access$100(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0)
    {
        return p0.isFinished;
    }

    static synthetic boolean access$102(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0, boolean p1)
    {
        p0.isFinished = p1;
        return p1;
    }

    static synthetic void access$200(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0)
    {
        p0.startRecordingThread();
        return;
    }

    static synthetic void access$300(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0, String p1, String p2)
    {
        p0.notifyError(p1, p2);
        return;
    }

    static synthetic java.util.LinkedHashMap access$400(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0)
    {
        return p0.resultsCache;
    }

    static synthetic String access$500(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0, org.json.JSONArray p1)
    {
        return p0.parseWsResult(p1);
    }

    static synthetic String access$600(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0)
    {
        return p0.buildFullText();
    }

    static synthetic void access$700(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0, String p1, boolean p2)
    {
        p0.notifyResult(p1, p2);
        return;
    }

    static synthetic void access$800(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p0)
    {
        p0.notifyEnd();
        return;
    }

    private static String buildAuthUrl()
    {
        String v0_2 = new java.text.SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", java.util.Locale.US);
        v0_2.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
        String v0_1 = v0_2.format(new java.util.Date());
        String v1_5 = new StringBuilder("host: iat-api.xfyun.cn\ndate: ").append(v0_1).append("\nGET /v2/iat HTTP/1.1").toString();
        String v3_0 = javax.crypto.Mac.getInstance("HmacSHA256");
        v3_0.init(new javax.crypto.spec.SecretKeySpec("YmQ1Mjg3YzA1Y2RjYmY2YTA5M2M1ODFk".getBytes(java.nio.charset.StandardCharsets.UTF_8), "HmacSHA256"));
        String v1_8 = android.util.Base64.encodeToString(v3_0.doFinal(v1_5.getBytes(java.nio.charset.StandardCharsets.UTF_8)), 2);
        String v3_2 = new Object[4];
        v3_2[0] = "369305819b8275379c9acf14116bbb06";
        v3_2[1] = "hmac-sha256";
        v3_2[2] = "host date request-line";
        v3_2[3] = v1_8;
        return new StringBuilder("wss://iat-api.xfyun.cn/v2/iat?authorization=").append(java.net.URLEncoder.encode(android.util.Base64.encodeToString(String.format("api_key=\"%s\", algorithm=\"%s\", headers=\"%s\", signature=\"%s\"", v3_2).getBytes(java.nio.charset.StandardCharsets.UTF_8), 2), "UTF-8")).append("&date=").append(java.net.URLEncoder.encode(v0_1, "UTF-8")).append("&host=").append(java.net.URLEncoder.encode("iat-api.xfyun.cn", "UTF-8")).toString();
    }

    private String buildFullText()
    {
        String v0_1 = new StringBuilder();
        java.util.Iterator v1_2 = this.resultsCache.values().iterator();
        while (v1_2.hasNext()) {
            String v2_1 = ((String) v1_2.next());
            if (!android.text.TextUtils.isEmpty(v2_1)) {
                v0_1.append(v2_1);
            }
        }
        return v0_1.toString();
    }

    private void notifyEnd()
    {
        this.mainHandler.post(new com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$$ExternalSyntheticLambda1(this));
        return;
    }

    private void notifyError(String p3, String p4)
    {
        this.mainHandler.post(new com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$$ExternalSyntheticLambda3(this, p3, p4));
        return;
    }

    private void notifyResult(String p3, boolean p4)
    {
        this.mainHandler.post(new com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$$ExternalSyntheticLambda2(this, p3, p4));
        return;
    }

    private String parseWsResult(org.json.JSONArray p7)
    {
        if (p7 != null) {
            StringBuilder v1_1 = new StringBuilder();
            int v3 = 0;
            while (v3 < p7.length()) {
                String v4_0 = p7.optJSONObject(v3);
                if (v4_0 != null) {
                    String v4_1 = v4_0.optJSONArray("cw");
                    if ((v4_1 != null) && (v4_1.length() > 0)) {
                        String v4_2 = v4_1.optJSONObject(0);
                        if (v4_2 != null) {
                            v1_1.append(v4_2.optString("w", ""));
                        }
                    }
                }
                v3++;
            }
            return v1_1.toString();
        } else {
            return "";
        }
    }

    private void sendAudioFrame(byte[] p5, int p6)
    {
        if (this.webSocket != null) {
            try {
                String v0_2 = new org.json.JSONObject();
            } catch (okhttp3.WebSocket v5_1) {
                com.yunke.yunxiaozhi.common.XzLog.e("讯飞语音", "发送音频帧异常", v5_1);
                return;
            }
            if (p6 == null) {
                org.json.JSONObject v1_5 = new org.json.JSONObject();
                v1_5.put("app_id", "f70fd065");
                v0_2.put("common", v1_5);
                org.json.JSONObject v1_1 = new org.json.JSONObject();
                v1_1.put("language", "zh_cn");
                v1_1.put("domain", "iat");
                v1_1.put("accent", "mandarin");
                v1_1.put("vad_eos", 2000);
                v1_1.put("dwa", "wpgs");
                v0_2.put("business", v1_1);
            }
            org.json.JSONObject v1_3 = new org.json.JSONObject();
            v1_3.put("status", p6);
            v1_3.put("format", "audio/L16;rate=16000");
            v1_3.put("encoding", "raw");
            v1_3.put("audio", android.util.Base64.encodeToString(p5, 2));
            v0_2.put("data", v1_3);
            this.webSocket.send(v0_2.toString());
            return;
        } else {
            return;
        }
    }

    private void startRecordingThread()
    {
        try {
            String v2_0 = new android.media.AudioRecord;
            v2_0(1, 16000, 16, 2, Math.max(android.media.AudioRecord.getMinBufferSize(16000, 16, 2), 2560));
            this.audioRecord = v2_0;
        } catch (String v2_8) {
            com.yunke.yunxiaozhi.common.XzLog.e("讯飞语音", "启动录音失败", v2_8);
            this.notifyError(new StringBuilder("启动录音失败: ").append(v2_8.getMessage()).toString(), "not-allowed");
            return;
        }
        if (v2_0.getState() == 1) {
            this.audioRecord.startRecording();
            this.isRecording = 1;
            com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", "AudioRecord 开始采音 (16kHz 16bit 单声道)");
            Thread v0_2 = new Thread(new com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$$ExternalSyntheticLambda0(this), "xf-recorder");
            this.recordingThread = v0_2;
            v0_2.start();
            return;
        } else {
            com.yunke.yunxiaozhi.common.XzLog.e("讯飞语音", "AudioRecord 初始化失败，请检查麦克风权限");
            this.notifyError("麦克风初始化失败", "not-allowed");
            return;
        }
    }

    private declared_synchronized void stopAudioRecord()
    {
        try {
            android.media.AudioRecord v0_0 = this.audioRecord;
        } catch (android.media.AudioRecord v0_2) {
            throw v0_2;
        }
        if (v0_0 != null) {
            if (v0_0.getRecordingState() == 3) {
                this.audioRecord.stop();
            }
            this.audioRecord.release();
            this.audioRecord = 0;
        }
        return;
    }

    public declared_synchronized void cancel()
    {
        try {
            this.isRecording = 0;
            this.isFinished = 1;
            this.callback = 0;
            okhttp3.WebSocket v1_1 = this.recordingThread;
        } catch (java.util.LinkedHashMap v0_1) {
            throw v0_1;
        }
        if (v1_1 != null) {
            v1_1.interrupt();
            this.recordingThread = 0;
        }
        this.stopAudioRecord();
        okhttp3.WebSocket v1_0 = this.webSocket;
        if (v1_0 != null) {
            v1_0.close(1000, "cancel");
            this.webSocket = 0;
        }
        this.resultsCache.clear();
        return;
    }

    public void destroy()
    {
        this.cancel();
        return;
    }

    synthetic void lambda$notifyEnd$3$com-yunke-yunxiaozhi-speech-XzVoiceRecognizer()
    {
        com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$Callback v0 = this.callback;
        if (v0 != null) {
            v0.onEnd();
        }
        return;
    }

    synthetic void lambda$notifyError$2$com-yunke-yunxiaozhi-speech-XzVoiceRecognizer(String p2, String p3)
    {
        com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$Callback v0 = this.callback;
        if (v0 != null) {
            v0.onError(p2, p3);
        }
        return;
    }

    synthetic void lambda$notifyResult$1$com-yunke-yunxiaozhi-speech-XzVoiceRecognizer(String p2, boolean p3)
    {
        com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$Callback v0 = this.callback;
        if (v0 != null) {
            v0.onResult(p2, p3);
        }
        return;
    }

    synthetic void lambda$startRecordingThread$0$com-yunke-yunxiaozhi-speech-XzVoiceRecognizer()
    {
        int v1_0 = new byte[1280];
        int v2_0 = 1;
        try {
            while ((this.isRecording) && ((!this.isFinished) && (!Thread.currentThread().isInterrupted()))) {
                int v3_2 = this.audioRecord.read(v1_0, 0, 1280);
                if ((v3_2 <= 0) || ((this.webSocket == null) || (this.isFinished))) {
                    if (v3_2 <= 0) {
                        Thread.sleep(10);
                    }
                } else {
                    int v5_3;
                    if (v3_2 >= 1280) {
                        v5_3 = v1_0;
                    } else {
                        v5_3 = new byte[v3_2];
                        System.arraycopy(v1_0, 0, v5_3, 0, v3_2);
                    }
                    this.sendAudioFrame(v5_3, (v2_0 ^ 1));
                    v2_0 = 0;
                }
            }
        } catch (InterruptedException) {
        }
        if (!this.isFinished) {
            com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", "录音线程退出，发送最后结束帧 status=2");
            byte[] v0_3 = new byte[0];
            this.sendAudioFrame(v0_3, 2);
        }
        this.stopAudioRecord();
        return;
    }

    public declared_synchronized void startListening(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$Callback p5)
    {
        try {
            this.cancel();
            this.callback = p5;
            this.isFinished = 0;
            this.resultsCache.clear();
            try {
                String v5_11 = com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.buildAuthUrl();
                com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", "创建讯飞 WebSocket 连接...");
                this.webSocket = this.httpClient.newWebSocket(new okhttp3.Request$Builder().url(v5_11).build(), new com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$XfWebSocketListener(this, 0));
            } catch (String v5_4) {
                com.yunke.yunxiaozhi.common.XzLog.e("讯飞语音", "生成鉴权 URL 失败", v5_4);
                this.notifyError(new StringBuilder("鉴权失败: ").append(v5_4.getMessage()).toString(), "network");
            }
            return;
        } catch (String v5_9) {
            throw v5_9;
        }
    }

    public declared_synchronized void stopListening()
    {
        try {
            com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", "用户松开按键，停止录音并请求最终识别");
            this.isRecording = 0;
            int v0_3 = this.recordingThread;
        } catch (int v0_1) {
            throw v0_1;
        }
        if (v0_3 != 0) {
            v0_3.interrupt();
            this.recordingThread = 0;
        }
        this.stopAudioRecord();
        return;
    }
}
