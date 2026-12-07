package com.yunke.module_auxiliary.speech;
public class VolcanoEngineAsrRealtimeUsage implements com.yunke.module_auxiliary.speech.SpeechToText {
    private static final String ACCESS_KEY = "Svkxust7cw8kPca-g_VGjAhNoPOny3pg";
    private static final String APP_ID = "2939355319";
    private static final int AUDIO_CHUNK_BYTES = 3200;
    private static final String BASE_URL = "wss://openspeech.bytedance.com/api/v3/sauc/bigmodel_async";
    private static final byte CLIENT_AUDIO_ONLY_REQUEST = 0x2;
    private static final byte CLIENT_FULL_REQUEST = 0x1;
    private static final String CORPUS_ID = "64f1b483-7e35-40e0-9b1a-ce23a288d517";
    private static final byte DEFAULT_HEADER_SIZE = 0x1;
    private static final byte GZIP = 0x1;
    private static final byte JSON = 0x1;
    private static final byte NEG_WITH_SEQUENCE = 0x3;
    private static final byte POS_SEQUENCE = 0x1;
    private static final byte PROTOCOL_VERSION = 0x1;
    private static final String RESOURCE_ID = "volc.seedasr.sauc.duration";
    private static final byte SERVER_ERROR_RESPONSE = 0xf;
    private static final byte SERVER_FULL_RESPONSE = 0x9;
    private static final String TAG = "VolcanoEngineAsrRealtimeUsage";
    private byte[] acc;
    private int accLen;
    private final Object audioLock;
    private final java.util.concurrent.atomic.AtomicBoolean isConnected;
    private final java.util.concurrent.atomic.AtomicBoolean isRunning;
    private int lastDefiniteEndTime;
    private String lastDefiniteText;
    private okhttp3.OkHttpClient mClient;
    private volatile com.yunke.module_auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private volatile java.io.File mVolcanoAudioFile;
    private volatile okhttp3.WebSocket mWebSocket;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sAudioSerial;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sSerialExecutor;
    private int seq;

    public VolcanoEngineAsrRealtimeUsage()
    {
        this.sSerialExecutor = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        this.sAudioSerial = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        this.isRunning = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.isConnected = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.audioLock = new Object();
        String v0_6 = new byte[6400];
        this.acc = v0_6;
        this.accLen = 0;
        this.seq = 0;
        this.lastDefiniteEndTime = -1;
        this.lastDefiniteText = "";
        return;
    }

    public static bridge synthetic java.util.concurrent.atomic.AtomicBoolean a(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        return p0.isConnected;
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
                    } catch (java.io.IOException v7_4) {
                        java.io.IOException v8_9 = new StringBuilder("关闭流失败: ");
                        v8_9.append(v7_4.getMessage());
                        com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v8_9.toString(), v7_4);
                    }
                    return 1;
                } catch (java.io.IOException v7_1) {
                    v4_0 = v5_0;
                    java.io.IOException v8_2 = new StringBuilder("追加字节数据失败: ");
                    v8_2.append(v7_1.getMessage());
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v8_2.toString(), v7_1);
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v7_3) {
                            java.io.IOException v8_6 = new StringBuilder("关闭流失败: ");
                            v8_6.append(v7_3.getMessage());
                            com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v8_6.toString(), v7_3);
                        }
                    }
                    return 0;
                } catch (java.io.IOException v7_2) {
                    v4_0 = v5_0;
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v8_4) {
                            StringBuilder v1_3 = new StringBuilder("关闭流失败: ");
                            v1_3.append(v8_4.getMessage());
                            com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v1_3.toString(), v8_4);
                        }
                    }
                    throw v7_2;
                }
            } catch (java.io.IOException v7_1) {
            } catch (java.io.IOException v7_2) {
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", "追加的数据为空");
            return 0;
        }
    }

    public static bridge synthetic java.util.concurrent.atomic.AtomicBoolean b(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        return p0.isRunning;
    }

    private static int bytesToInt(byte[] p2)
    {
        if ((p2 == 0) || (p2.length != 4)) {
            throw new IllegalArgumentException("Invalid byte array for int conversion");
        } else {
            return ((p2[3] & 255) | ((((p2[0] & 255) << 24) | ((p2[1] & 255) << 16)) | ((p2[2] & 255) << 8)));
        }
    }

    public static bridge synthetic com.yunke.module_auxiliary.speech.SpeechTranscriberListener c(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        return p0.mTranscriberListener;
    }

    private void closeInner()
    {
        this.isRunning.set(0);
        this.isConnected.set(0);
        String v0_4 = this.mWebSocket;
        StringBuilder v2_0 = 0;
        this.mWebSocket = 0;
        String v3_1 = this.mClient;
        this.mClient = 0;
        if (v0_4 != null) {
            try {
            } catch (String v1_2) {
                int v4_2 = new StringBuilder("closeInner flush/send last packet failed: ");
                v4_2.append(v1_2);
                com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v4_2.toString());
                try {
                    v0_4.close(1000, "ASR completed");
                } catch (String v0_2) {
                    StringBuilder v2_5 = new StringBuilder("closeInner webSocket.close failed: ");
                    v2_5.append(v0_2);
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v2_5.toString());
                }
            }
            int v5_0 = this.accLen;
            if (v5_0 > 0) {
                v2_0 = new byte[v5_0];
                System.arraycopy(this.acc, 0, v2_0, 0, v5_0);
                this.accLen = 0;
            }
            if ((v2_0 != null) && (v2_0.length > 0)) {
                this.sendAudioFrame(v0_4, v2_0, 0);
            }
            String v1_4 = new byte[0];
            this.sendAudioFrame(v0_4, v1_4, 1);
        }
        if (v3_1 != null) {
            try {
                v3_1.dispatcher().executorService().shutdown();
                try {
                    v3_1.connectionPool().evictAll();
                } catch (String v0_10) {
                    StringBuilder v2_9 = new StringBuilder("closeInner evict okhttp connections failed: ");
                    v2_9.append(v0_10);
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v2_9.toString());
                }
            } catch (String v0_7) {
                StringBuilder v2_7 = new StringBuilder("closeInner shutdown okhttp dispatcher failed: ");
                v2_7.append(v0_7);
                com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v2_7.toString());
            }
        }
        return;
    }

    public static bridge synthetic void d(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        p0.closeInner();
        return;
    }

    public static bridge synthetic void e(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0, byte[] p1)
    {
        p0.handleBinary(p1);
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

    public static bridge synthetic void f(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0, byte[] p1)
    {
        p0.sendAudio(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0, okhttp3.WebSocket p1)
    {
        p0.sendFullRequest(p1);
        return;
    }

    private static byte[] getHeader(byte p4, byte p5, byte p6, byte p7, byte p8)
    {
        byte[] v1 = new byte[4];
        v1[0] = 17;
        v1[1] = ((byte) ((p4 << 4) | p5));
        v1[2] = ((byte) ((p6 << 4) | p7));
        v1[3] = p8;
        return v1;
    }

    private static byte[] gzipCompress(byte[] p1)
    {
        int v0;
        if (p1 == null) {
            v0 = 0;
        } else {
            v0 = p1.length;
        }
        return com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipCompress(p1, v0);
    }

    private static byte[] gzipCompress(byte[] p3, int p4)
    {
        if (p3 != null) {
            java.io.ByteArrayOutputStream v1_1 = new java.io.ByteArrayOutputStream();
            try {
                java.util.zip.GZIPOutputStream v2_1 = new java.util.zip.GZIPOutputStream(v1_1);
            } catch (Throwable v3_1) {
                v3_1.printStackTrace();
                Throwable v3_2 = new byte[0];
                return v3_2;
            }
            if (p4 > null) {
                try {
                    v2_1.write(p3, 0, p4);
                } catch (Throwable v3_5) {
                    try {
                        v2_1.close();
                    } catch (Throwable v4_1) {
                        v3_5.addSuppressed(v4_1);
                    }
                    throw v3_5;
                }
            }
            v2_1.close();
            return v1_1.toByteArray();
        } else {
            Throwable v3_4 = new byte[0];
            return v3_4;
        }
    }

    private static byte[] gzipDecompress(byte[] p5)
    {
        try {
            if ((p5 != null) && (p5.length != 0)) {
                Throwable v1_3 = new java.io.ByteArrayOutputStream();
                Throwable v5_4 = new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(p5));
                try {
                    byte[] v2_1 = new byte[256];
                } catch (Throwable v1_0) {
                    try {
                        v5_4.close();
                    } catch (Throwable v5_1) {
                        v1_0.addSuppressed(v5_1);
                    }
                    throw v1_0;
                }
                while(true) {
                    int v3 = v5_4.read(v2_1);
                    if (v3 <= 0) {
                        break;
                    }
                    v1_3.write(v2_1, 0, v3);
                }
                v5_4.close();
                return v1_3.toByteArray();
            } else {
                return 0;
            }
        } catch (java.io.IOException) {
            return 0;
        }
    }

    public static bridge synthetic void h(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        p0.startListeningInner();
        return;
    }

    private void handleBinary(byte[] p11)
    {
        if ((p11 != null) && (p11.length >= 4)) {
            com.yunke.module_auxiliary.bean.CodeEnum v0_2 = 0;
            int v5_1 = p11[1];
            int v6_1 = ((v5_1 >> 4) & 15);
            int v5_0 = (v5_1 & 15);
            int v7_1 = p11[2];
            int v8_1 = ((v7_1 >> 4) & 15);
            int v7_2 = (v7_1 & 15);
            com.yunke.module_auxiliary.speech.SpeechTranscriberListener v11_1 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(p11, ((p11[0] & 15) * 4), p11.length);
            if (((v5_0 & 1) != 0) && (v11_1.length >= 4)) {
                v11_1 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 4, v11_1.length);
            }
            if (v6_1 != 9) {
                if (v6_1 != 15) {
                    return;
                } else {
                    if (v11_1.length >= 8) {
                        v0_2 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.bytesToInt(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 0, 4));
                        v11_1 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 8, v11_1.length);
                    }
                }
            } else {
                if (v11_1.length >= 4) {
                    v11_1 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 4, v11_1.length);
                }
            }
            if (v7_2 == 1) {
                v11_1 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipDecompress(v11_1);
            }
            if ((v8_1 == 1) && (v11_1 != null)) {
                String v1_3 = new String(v11_1);
                if (v0_2 == null) {
                    this.handleResultJson(v1_3);
                } else {
                    com.yunke.module_auxiliary.speech.SpeechTranscriberListener v11_2 = this.mTranscriberListener;
                    if (v11_2 != null) {
                        v11_2.onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v1_3);
                    }
                    return;
                }
            }
        }
        return;
    }

    private void handleResultJson(String p9)
    {
        if ((p9 != null) && (!p9.isEmpty())) {
            com.yunke.module_auxiliary.speech.SpeechTranscriberListener v2_1 = this.mTranscriberListener;
            if (v2_1 != null) {
                try {
                    org.json.JSONArray v9_2 = new org.json.JSONObject(p9).optJSONObject("result");
                } catch (org.json.JSONArray v9_4) {
                    String v0_2 = new StringBuilder("handleResultJson failed: ");
                    v0_2.append(v9_4);
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", v0_2.toString());
                }
                if (v9_2 != null) {
                    int v3_0 = v9_2.optString("text", "");
                    if ((v3_0 != 0) && (!v3_0.trim().isEmpty())) {
                        v2_1.onTranscriberResult(v3_0.trim(), 0);
                    }
                    org.json.JSONArray v9_3 = v9_2.optJSONArray("utterances");
                    if (v9_3 != null) {
                        int v3_3 = 0;
                        while (v3_3 < v9_3.length()) {
                            String v5_3 = v9_3.optJSONObject(v3_3);
                            if (v5_3 != null) {
                                if (v5_3.optBoolean("definite", 0)) {
                                    int v6_3 = v5_3.optInt("end_time", -1);
                                    String v5_5 = v5_3.optString("text", "").trim();
                                    if (!v5_5.isEmpty()) {
                                        if ((v6_3 < 0) || ((v6_3 != this.lastDefiniteEndTime) || (!v5_5.equals(this.lastDefiniteText)))) {
                                            this.lastDefiniteEndTime = v6_3;
                                            this.lastDefiniteText = v5_5;
                                            v2_1.onTranscriberResult(v5_5, 1);
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                            v3_3++;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        return;
    }

    private static byte[] intToBytes(int p3)
    {
        byte[] v0_1 = new byte[4];
        v0_1[0] = ((byte) ((p3 >> 24) & 255));
        v0_1[1] = ((byte) ((p3 >> 16) & 255));
        v0_1[2] = ((byte) ((p3 >> 8) & 255));
        v0_1[3] = ((byte) (p3 & 255));
        return v0_1;
    }

    private int nextSeq()
    {
        int v0_1 = (this.seq + 1);
        this.seq = v0_1;
        return v0_1;
    }

    private void sendAudio(byte[] p7)
    {
        if ((p7 != null) && (p7.length != 0)) {
            okhttp3.WebSocket v0_5 = this.isRunning.get();
            if ((v0_5 != null) && (this.mVolcanoAudioFile != null)) {
                com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.appendBytesToFile(this.mVolcanoAudioFile, p7);
            }
            if ((v0_5 != null) && (this.isConnected.get())) {
                okhttp3.WebSocket v0_3 = this.mWebSocket;
                if (v0_3 != null) {
                    try {
                        this.ensureAccCapacity((this.accLen + p7.length));
                        System.arraycopy(p7, 0, this.acc, this.accLen, p7.length);
                        this.accLen = (this.accLen + p7.length);
                    } catch (byte[] v7_8) {
                        throw v7_8;
                    }
                    while ((this.accLen >= 3200) && ((this.isRunning.get()) && (this.isConnected.get()))) {
                        byte[] v7_7 = new byte[3200];
                        System.arraycopy(this.acc, 0, v7_7, 0, 3200);
                        int v3_4 = (this.accLen - 3200);
                        if (v3_4 > 0) {
                            System.arraycopy(this.acc, 3200, this.acc, 0, v3_4);
                        }
                        this.accLen = v3_4;
                        this.sendAudioFrame(v0_3, v7_7, 0);
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        return;
    }

    private void sendAudioFrame(okhttp3.WebSocket p6, byte[] p7, boolean p8)
    {
        int v0_0 = this.nextSeq();
        if (p8 != 0) {
            v0_0 = (- v0_0);
        }
        int v8_6;
        if (p8 == 0) {
            v8_6 = 1;
        } else {
            v8_6 = 3;
        }
        if (p7 == null) {
            p7 = new byte[0];
        }
        okio.ByteString v7_1 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipCompress(p7);
        byte[] v1_2 = new byte[(v7_1.length + 12)];
        System.arraycopy(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.getHeader(2, v8_6, 1, 1, 0), 0, v1_2, 0, 4);
        System.arraycopy(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v0_0), 0, v1_2, 4, 4);
        System.arraycopy(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v7_1.length), 0, v1_2, 8, 4);
        System.arraycopy(v7_1, 0, v1_2, 12, v7_1.length);
        p6.send(okio.ByteString.of(v1_2));
        return;
    }

    private void sendFullRequest(okhttp3.WebSocket p11)
    {
        try {
            com.yunke.module_auxiliary.bean.CodeEnum v1_1 = this.nextSeq();
            StringBuilder v2_1 = new org.json.JSONObject();
            v2_1.put("uid", "yunke_uid");
            int v3_3 = new org.json.JSONObject();
            v3_3.put("format", "pcm");
            v3_3.put("codec", "raw");
            v3_3.put("rate", 16000);
            v3_3.put("bits", 16);
            v3_3.put("channel", 1);
            int v4_6 = new org.json.JSONObject();
            v4_6.put("model_name", "bigmodel");
            v4_6.put("enable_itn", 1);
            v4_6.put("enable_punc", 1);
            v4_6.put("enable_ddc", 1);
            v4_6.put("show_utterances", 1);
            v4_6.put("enable_nonstream", 1);
            v4_6.put("end_window_size", 800);
            v4_6.put("force_to_speech_time", 1);
            v4_6.put("result_type", "single");
            v4_6.put("enable_accelerate_text", 1);
            v4_6.put("accelerate_score", 12);
            int v6_12 = new org.json.JSONObject();
            v6_12.put("boosting_table_id", "64f1b483-7e35-40e0-9b1a-ce23a288d517");
            v4_6.put("corpus", v6_12);
            int v6_14 = new org.json.JSONObject();
            v6_14.put("user", v2_1);
            v6_14.put("audio", v3_3);
            v6_14.put("request", v4_6);
            StringBuilder v2_6 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipCompress(v6_14.toString().getBytes());
            byte[] v5_7 = new byte[(v2_6.length + 12)];
            System.arraycopy(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.getHeader(1, 1, 1, 1, 0), 0, v5_7, 0, 4);
            System.arraycopy(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v1_1), 0, v5_7, 4, 4);
            System.arraycopy(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v2_6.length), 0, v5_7, 8, 4);
            System.arraycopy(v2_6, 0, v5_7, 12, v2_6.length);
            p11.send(okio.ByteString.of(v5_7));
            StringBuilder v2_9 = new StringBuilder("sent full request, seq=");
            v2_9.append(v1_1);
            com.elvishew.xlog.XLog$Log.i("VolcanoEngineAsrRealtimeUsage", v2_9.toString());
        } catch (String v11_1) {
            com.yunke.module_auxiliary.speech.SpeechTranscriberListener v0_2 = this.mTranscriberListener;
            if (v0_2 == null) {
            } else {
                v0_2.onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v11_1.getMessage());
            }
        }
        return;
    }

    private static byte[] slice(byte[] p2, int p3, int p4)
    {
        if (p3 < 0) {
            p3 = 0;
        }
        if (p4 > p2.length) {
            p4 = p2.length;
        }
        if (p4 > p3) {
            int v4_1 = (p4 - p3);
            byte[] v1_1 = new byte[v4_1];
            System.arraycopy(p2, p3, v1_1, 0, v4_1);
            return v1_1;
        } else {
            byte[] v2_1 = new byte[0];
            return v2_1;
        }
    }

    private void startListeningInner()
    {
        okhttp3.WebSocket v0_4 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "yunke/VolcanoEngine/");
        if (!v0_4.isDirectory()) {
            v0_4.mkdirs();
        }
        this.mVolcanoAudioFile = new java.io.File(v0_4, g.B(new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", java.util.Locale.CHINA).format(new java.util.Date(System.currentTimeMillis())), ".pcm"));
        Throwable v1_5 = new StringBuilder("create file: ");
        v1_5.append(this.mVolcanoAudioFile.getAbsolutePath());
        com.elvishew.xlog.XLog$Log.d("VolcanoEngineAsrRealtimeUsage", v1_5.toString());
        this.isRunning.set(1);
        this.isConnected.set(0);
        this.seq = 0;
        this.lastDefiniteEndTime = -1;
        this.lastDefiniteText = "";
        this.accLen = 0;
        this.mClient = new okhttp3.OkHttpClient$Builder().pingInterval(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(0, java.util.concurrent.TimeUnit.MILLISECONDS).build();
        okhttp3.WebSocket v0_19 = new okhttp3.Request$Builder().url("wss://openspeech.bytedance.com/api/v3/sauc/bigmodel_async").header("X-Api-App-Key", "2939355319").header("X-Api-Access-Key", "Svkxust7cw8kPca-g_VGjAhNoPOny3pg").header("X-Api-Resource-Id", "volc.seedasr.sauc.duration").header("X-Api-Connect-Id", java.util.UUID.randomUUID().toString()).build();
        com.elvishew.xlog.XLog$Log.d("VolcanoEngineAsrRealtimeUsage", "Connecting: wss://openspeech.bytedance.com/api/v3/sauc/bigmodel_async");
        this.mWebSocket = this.mClient.newWebSocket(v0_19, new com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage$2(this));
        return;
    }

    public void destroy()
    {
        this.sSerialExecutor.execute(new com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage$4(this));
        return;
    }

    public void init(android.content.Context p1, String p2, int p3)
    {
        return;
    }

    public void produceAudio(byte[] p3)
    {
        this.sAudioSerial.execute(new com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage$3(this, p3));
        return;
    }

    public void setSpeechListener(com.yunke.module_auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        this.sSerialExecutor.execute(new com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage$1(this));
        return;
    }

    public void stopListening()
    {
        this.destroy();
        return;
    }
}
