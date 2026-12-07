package com.yunke.auxiliary.speech;
public class VolcanoEngineAsrRealtimeUsage implements com.yunke.auxiliary.speech.SpeechToText {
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
    private volatile com.yunke.auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private volatile java.io.File mVolcanoAudioFile;
    private volatile okhttp3.WebSocket mWebSocket;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sAudioSerial;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor sSerialExecutor;
    private int seq;

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$fgetisConnected(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        return p0.isConnected;
    }

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$fgetisRunning(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        return p0.isRunning;
    }

    static bridge synthetic com.yunke.auxiliary.speech.SpeechTranscriberListener -$$Nest$fgetmTranscriberListener(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        return p0.mTranscriberListener;
    }

    static bridge synthetic void -$$Nest$mcloseInner(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        p0.closeInner();
        return;
    }

    static bridge synthetic void -$$Nest$mhandleBinary(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0, byte[] p1)
    {
        p0.handleBinary(p1);
        return;
    }

    static bridge synthetic void -$$Nest$msendAudio(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0, byte[] p1)
    {
        p0.sendAudio(p1);
        return;
    }

    static bridge synthetic void -$$Nest$msendFullRequest(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0, okhttp3.WebSocket p1)
    {
        p0.sendFullRequest(p1);
        return;
    }

    static bridge synthetic void -$$Nest$mstartListeningInner(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p0)
    {
        p0.startListeningInner();
        return;
    }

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
                        com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("关闭流失败: ").append(v7_4.getMessage()).toString(), v7_4);
                        return 1;
                    }
                } catch (java.io.IOException v7_1) {
                    v4_0 = v5_0;
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("追加字节数据失败: ").append(v7_1.getMessage()).toString(), v7_1);
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v7_3) {
                            com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("关闭流失败: ").append(v7_3.getMessage()).toString(), v7_3);
                        }
                    }
                    return 0;
                } catch (java.io.IOException v7_2) {
                    v4_0 = v5_0;
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (java.io.IOException v8_5) {
                            com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("关闭流失败: ").append(v8_5.getMessage()).toString(), v8_5);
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
            com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", "追加的数据为空");
            return 0;
        }
    }

    private static int bytesToInt(byte[] p2)
    {
        if ((p2 == 0) || (p2.length != 4)) {
            throw new IllegalArgumentException("Invalid byte array for int conversion");
        } else {
            return ((p2[3] & 255) | ((((p2[0] & 255) << 24) | ((p2[1] & 255) << 16)) | ((p2[2] & 255) << 8)));
        }
    }

    private void closeInner()
    {
        com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", "closeInner 开始！");
        this.isRunning.set(0);
        this.isConnected.set(0);
        String v0_14 = this.mWebSocket;
        StringBuilder v2_0 = 0;
        this.mWebSocket = 0;
        String v3_0 = this.mClient;
        this.mClient = 0;
        if (v0_14 != null) {
            try {
            } catch (String v1_2) {
                com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("closeInner flush/send last packet failed: ").append(v1_2).toString());
                try {
                    v0_14.close(1000, "ASR completed");
                } catch (String v0_2) {
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("closeInner webSocket.close failed: ").append(v0_2).toString());
                }
            }
            int v5_0 = this.accLen;
            if (v5_0 > 0) {
                v2_0 = new byte[v5_0];
                System.arraycopy(this.acc, 0, v2_0, 0, v5_0);
                this.accLen = 0;
            }
            if ((v2_0 != null) && (v2_0.length > 0)) {
                this.sendAudioFrame(v0_14, v2_0, 0);
            }
            String v1_5 = new byte[0];
            this.sendAudioFrame(v0_14, v1_5, 1);
        }
        if (v3_0 != null) {
            try {
                v3_0.dispatcher().executorService().shutdown();
                try {
                    v3_0.connectionPool().evictAll();
                } catch (String v0_12) {
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("closeInner evict okhttp connections failed: ").append(v0_12).toString());
                }
            } catch (String v0_7) {
                com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("closeInner shutdown okhttp dispatcher failed: ").append(v0_7).toString());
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

    private static byte[] getHeader(byte p1, byte p2, byte p3, byte p4, byte p5)
    {
        int v1_5 = ((byte) ((p1 << 4) | p2));
        byte v2_3 = ((byte) ((p3 << 4) | p4));
        byte[] v3_1 = new byte[4];
        v3_1[0] = 17;
        v3_1[1] = v1_5;
        v3_1[2] = v2_3;
        v3_1[3] = p5;
        return v3_1;
    }

    private static byte[] gzipCompress(byte[] p1)
    {
        int v0;
        if (p1 == null) {
            v0 = 0;
        } else {
            v0 = p1.length;
        }
        return com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipCompress(p1, v0);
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

    private void handleBinary(byte[] p11)
    {
        if ((p11 != null) && (p11.length >= 4)) {
            com.yunke.auxiliary.bean.CodeEnum v0_2 = 0;
            byte v5 = p11[1];
            int v6_1 = ((v5 >> 4) & 15);
            int v7_1 = p11[2];
            int v8_1 = ((v7_1 >> 4) & 15);
            int v7_2 = (v7_1 & 15);
            com.yunke.auxiliary.speech.SpeechTranscriberListener v11_1 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(p11, ((p11[0] & 15) * 4), p11.length);
            if (((v5 & 1) != 0) && (v11_1.length >= 4)) {
                v11_1 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 4, v11_1.length);
            }
            if (v6_1 != 9) {
                if (v6_1 != 15) {
                    return;
                } else {
                    if (v11_1.length >= 8) {
                        v0_2 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.bytesToInt(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 0, 4));
                        v11_1 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 8, v11_1.length);
                    }
                }
            } else {
                if (v11_1.length >= 4) {
                    v11_1 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.slice(v11_1, 4, v11_1.length);
                }
            }
            if (v7_2 == 1) {
                v11_1 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipDecompress(v11_1);
            }
            if ((v8_1 == 1) && (v11_1 != null)) {
                String v1_3 = new String(v11_1);
                if (v0_2 == null) {
                    this.handleResultJson(v1_3);
                } else {
                    com.yunke.auxiliary.speech.SpeechTranscriberListener v11_2 = this.mTranscriberListener;
                    if (v11_2 != null) {
                        v11_2.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v1_3);
                        return;
                    }
                }
            }
        }
        return;
    }

    private void handleResultJson(String p9)
    {
        if ((p9 != null) && (!p9.isEmpty())) {
            com.yunke.auxiliary.speech.SpeechTranscriberListener v2_1 = this.mTranscriberListener;
            if (v2_1 != null) {
                try {
                    org.json.JSONArray v9_2 = new org.json.JSONObject(p9).optJSONObject("result");
                } catch (org.json.JSONArray v9_4) {
                    com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", new StringBuilder("handleResultJson failed: ").append(v9_4).toString());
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
                    }
                } else {
                }
            }
        }
        return;
    }

    private static byte[] intToBytes(int p5)
    {
        byte v1_2 = ((byte) ((p5 >> 16) & 255));
        byte v2_2 = ((byte) ((p5 >> 8) & 255));
        byte v5_1 = ((byte) (p5 & 255));
        byte[] v3_1 = new byte[4];
        v3_1[0] = ((byte) ((p5 >> 24) & 255));
        v3_1[1] = v1_2;
        v3_1[2] = v2_2;
        v3_1[3] = v5_1;
        return v3_1;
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
                com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.appendBytesToFile(this.mVolcanoAudioFile, p7);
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
        okio.ByteString v7_1 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipCompress(p7);
        byte[] v1_2 = new byte[(v7_1.length + 12)];
        System.arraycopy(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.getHeader(2, v8_6, 1, 1, 0), 0, v1_2, 0, 4);
        System.arraycopy(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v0_0), 0, v1_2, 4, 4);
        System.arraycopy(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v7_1.length), 0, v1_2, 8, 4);
        System.arraycopy(v7_1, 0, v1_2, 12, v7_1.length);
        p6.send(okio.ByteString.of(v1_2));
        return;
    }

    private void sendFullRequest(okhttp3.WebSocket p11)
    {
        try {
            com.yunke.auxiliary.bean.CodeEnum v1_1 = this.nextSeq();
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
            StringBuilder v2_6 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.gzipCompress(v6_14.toString().getBytes());
            byte[] v5_7 = new byte[(v2_6.length + 12)];
            System.arraycopy(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.getHeader(1, 1, 1, 1, 0), 0, v5_7, 0, 4);
            System.arraycopy(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v1_1), 0, v5_7, 4, 4);
            System.arraycopy(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.intToBytes(v2_6.length), 0, v5_7, 8, 4);
            System.arraycopy(v2_6, 0, v5_7, 12, v2_6.length);
            p11.send(okio.ByteString.of(v5_7));
            com.elvishew.xlog.XLog$Log.i("VolcanoEngineAsrRealtimeUsage", new StringBuilder("sent full request, seq=").append(v1_1).toString());
            return;
        } catch (String v11_1) {
            com.yunke.auxiliary.speech.SpeechTranscriberListener v0_2 = this.mTranscriberListener;
            if (v0_2 != null) {
                v0_2.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v11_1.getMessage());
            }
            return;
        }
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
        if ((!"2939355319".isEmpty()) && (!"Svkxust7cw8kPca-g_VGjAhNoPOny3pg".isEmpty())) {
            okhttp3.WebSocket v0_5 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "yunke/VolcanoEngine/");
            if (!v0_5.isDirectory()) {
                v0_5.mkdirs();
            }
            this.mVolcanoAudioFile = new java.io.File(v0_5, new StringBuilder().append(new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", java.util.Locale.CHINA).format(new java.util.Date(System.currentTimeMillis()))).append(".pcm").toString());
            com.elvishew.xlog.XLog$Log.d("VolcanoEngineAsrRealtimeUsage", new StringBuilder("create file: ").append(this.mVolcanoAudioFile.getAbsolutePath()).toString());
            this.isRunning.set(1);
            this.isConnected.set(0);
            this.seq = 0;
            this.lastDefiniteEndTime = -1;
            this.lastDefiniteText = "";
            this.accLen = 0;
            this.mClient = new okhttp3.OkHttpClient$Builder().pingInterval(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(0, java.util.concurrent.TimeUnit.MILLISECONDS).build();
            okhttp3.WebSocket v0_2 = new okhttp3.Request$Builder().url("wss://openspeech.bytedance.com/api/v3/sauc/bigmodel_async").header("X-Api-App-Key", "2939355319").header("X-Api-Access-Key", "Svkxust7cw8kPca-g_VGjAhNoPOny3pg").header("X-Api-Resource-Id", "volc.seedasr.sauc.duration").header("X-Api-Connect-Id", java.util.UUID.randomUUID().toString()).build();
            com.elvishew.xlog.XLog$Log.d("VolcanoEngineAsrRealtimeUsage", "Connecting: wss://openspeech.bytedance.com/api/v3/sauc/bigmodel_async");
            this.mWebSocket = this.mClient.newWebSocket(v0_2, new com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage$2(this));
            return;
        } else {
            okhttp3.WebSocket v0_4 = this.mTranscriberListener;
            if (v0_4 != null) {
                v0_4.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR, "Volcano appId/accessKey is empty");
            }
            return;
        }
    }

    public void destroy()
    {
        com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", "destroy 开始！");
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage$4(this));
        return;
    }

    public void init(android.content.Context p1, String p2, int p3)
    {
        return;
    }

    public void produceAudio(byte[] p3)
    {
        this.sAudioSerial.execute(new com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage$3(this, p3));
        return;
    }

    public void setSpeechListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        this.sSerialExecutor.execute(new com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage$1(this));
        return;
    }

    public void stopListening()
    {
        com.elvishew.xlog.XLog$Log.e("VolcanoEngineAsrRealtimeUsage", "stopListening 开始！");
        this.destroy();
        return;
    }
}
