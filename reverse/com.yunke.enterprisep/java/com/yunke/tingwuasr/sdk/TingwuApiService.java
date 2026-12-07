package com.yunke.tingwuasr.sdk;
public final class TingwuApiService {
    private static final String ALGORITHM = "ACS3-HMAC-SHA256";
    private static final String API_VERSION = "2023-09-30";
    public static final com.yunke.tingwuasr.sdk.TingwuApiService INSTANCE = None;
    private static final String TAG = "TingwuApiService";
    private static final com.yunke.tingwuasr.sdk.TingwuApiService$dateFormatThreadLocal$1 dateFormatThreadLocal;

    public static TingwuApiService()
    {
        com.yunke.tingwuasr.sdk.TingwuApiService.INSTANCE = new com.yunke.tingwuasr.sdk.TingwuApiService();
        com.yunke.tingwuasr.sdk.TingwuApiService.dateFormatThreadLocal = new com.yunke.tingwuasr.sdk.TingwuApiService$dateFormatThreadLocal$1();
        return;
    }

    private TingwuApiService()
    {
        return;
    }

    public static synthetic CharSequence a(byte p0)
    {
        return com.yunke.tingwuasr.sdk.TingwuApiService.hmacSha256Hex$lambda$9(p0);
    }

    public static final synthetic String access$buildCreateTaskBody(com.yunke.tingwuasr.sdk.TingwuApiService p0, String p1, String p2)
    {
        return p0.buildCreateTaskBody(p1, p2);
    }

    public static final synthetic com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult access$parseCreateTaskResponse(com.yunke.tingwuasr.sdk.TingwuApiService p0, String p1, int p2)
    {
        return p0.parseCreateTaskResponse(p1, p2);
    }

    public static synthetic CharSequence b(byte p0)
    {
        return com.yunke.tingwuasr.sdk.TingwuApiService.sha256Hex$lambda$8(p0);
    }

    private final String buildCreateTaskBody(String p6, String p7)
    {
        String v0_1 = new org.json.JSONObject();
        v0_1.put("DiarizationEnabled", 1);
        String v1_13 = new org.json.JSONObject();
        v1_13.put("SpeakerCount", 0);
        v0_1.put("Diarization", v1_13);
        v0_1.put("RealtimeDiarizationEnabled", 1);
        v0_1.put("OutputLevel", 2);
        if (p7 != null) {
            v0_1.put("PhraseId", p7);
        }
        String v7_2 = new org.json.JSONObject();
        v7_2.put("AppKey", p6);
        String v6_2 = new org.json.JSONObject();
        v6_2.put("SourceLanguage", "cn");
        String v1_6 = System.currentTimeMillis();
        StringBuilder v3_2 = new StringBuilder("android_realtime_");
        v3_2.append(v1_6);
        v6_2.put("TaskKey", v3_2.toString());
        v6_2.put("Format", "pcm");
        v6_2.put("SampleRate", 16000);
        v7_2.put("Input", v6_2);
        String v6_4 = new org.json.JSONObject();
        v6_4.put("Transcription", v0_1);
        v7_2.put("Parameters", v6_4);
        String v6_5 = v7_2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "toString(...)");
        return v6_5;
    }

    public static synthetic String buildCreateTaskBody$default(com.yunke.tingwuasr.sdk.TingwuApiService p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.buildCreateTaskBody(p1, p2);
    }

    public static synthetic Object createRealtimeTask$default(com.yunke.tingwuasr.sdk.TingwuApiService p6, String p7, String p8, String p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.createRealtimeTask(p7, p8, p9, p10, p11);
    }

    private final String extractQueryString(String p4)
    {
        String v4_1;
        String v0_2 = kotlin.text.StringsKt.u(p4, 63, 0, 6);
        if (v0_2 < null) {
            v4_1 = "";
        } else {
            v4_1 = p4.substring((v0_2 + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "substring(...)");
        }
        return v4_1;
    }

    private final String hmacSha256Hex(String p13, String p14)
    {
        javax.crypto.Mac v1 = javax.crypto.Mac.getInstance("HmacSHA256");
        java.nio.charset.Charset v3 = kotlin.text.Charsets.UTF_8;
        String v13_4 = p13.getBytes(v3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_4, "getBytes(...)");
        v1.init(new javax.crypto.spec.SecretKeySpec(v13_4, "HmacSHA256"));
        String v13_1 = p14.getBytes(v3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "getBytes(...)");
        byte[] v5 = v1.doFinal(v13_1);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5);
        return kotlin.collections.ArraysKt.s(v5, "", 0, 0, 0, new com.yunke.tingwuasr.sdk.a(0), 30);
    }

    private static final CharSequence hmacSha256Hex$lambda$9(byte p3)
    {
        Object[] v1 = new Object[1];
        v1[0] = Byte.valueOf(p3);
        String v3_1 = String.format("%02x", java.util.Arrays.copyOf(v1, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format(...)");
        return v3_1;
    }

    private final com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult parseCreateTaskResponse(String p22, int p23)
    {
        if (!kotlin.text.StringsKt.isBlank(p22)) {
            try {
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v0_2;
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v7_1 = new org.json.JSONObject(p22);
                int v8_3 = v7_1.optString("Code", "");
                String v9_3 = v7_1.optString("Message", "");
            } catch (com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v0_6) {
                StringBuilder v3_8 = v0_6.getMessage();
                String v4_0 = new StringBuilder("parseCreateTaskResponse error: ");
                v4_0.append(v3_8);
                v4_0.append(", exception=");
                v4_0.append(v0_6);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuApiService", v4_0.toString());
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v1_1 = new com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult;
                v1_1(0, 0, 0, g.j("解析响应失败: ", v0_6.getMessage()), 6, 0);
                v0_2 = v1_1;
                return v0_2;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_3, "0")) {
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v2_4 = new StringBuilder("API error: code=");
                v2_4.append(v8_3);
                v2_4.append(", message=");
                v2_4.append(v9_3);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuApiService", v2_4.toString());
                v0_2 = new com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult;
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v2_7 = new StringBuilder("API 错误 (");
                v2_7.append(v8_3);
                v2_7.append("): ");
                v2_7.append(v9_3);
                v0_2(0, 0, 0, v2_7.toString(), 6, 0);
                return v0_2;
            } else {
                String v9_4;
                String v4_4 = v7_1.optJSONObject("Data");
                if (v4_4 == null) {
                    v9_4 = "";
                } else {
                    String v6_2 = v4_4.optString("TaskId", "");
                    if (v6_2 != null) {
                        v9_4 = v6_2;
                    } else {
                    }
                }
                String v10_5;
                if (v4_4 == null) {
                    v10_5 = "";
                } else {
                    String v4_5 = v4_4.optString("MeetingJoinUrl", "");
                    if (v4_5 != null) {
                        v10_5 = v4_5;
                    } else {
                    }
                }
                if ((kotlin.text.StringsKt.isBlank(v10_5) ^ 1) == 0) {
                    com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v2_10 = new com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult;
                    StringBuilder v3_7 = new StringBuilder("MeetingJoinUrl 为空，响应: ");
                    v3_7.append(p22);
                    v2_10(0, 0, 0, v3_7.toString(), 6, 0);
                    v0_2 = v2_10;
                    return v0_2;
                } else {
                    com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuApiService", "Task created: taskId=".concat(v9_4));
                    v0_2 = new com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult;
                    v0_2(1, v9_4, v10_5, 0, 8, 0);
                    return v0_2;
                }
            }
        } else {
            com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v0_3 = new com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult;
            v0_3(0, 0, 0, g.h("响应为空 (HTTP ", p23, ")"), 6, 0);
            return v0_3;
        }
    }

    private final String sha256Hex(String p10)
    {
        java.security.MessageDigest v0_1 = java.security.MessageDigest.getInstance("SHA-256");
        String v10_3 = p10.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "getBytes(...)");
        byte[] v2 = v0_1.digest(v10_3);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
        return kotlin.collections.ArraysKt.s(v2, "", 0, 0, 0, new com.yunke.tingwuasr.sdk.a(1), 30);
    }

    private static final CharSequence sha256Hex$lambda$8(byte p3)
    {
        Object[] v1 = new Object[1];
        v1[0] = Byte.valueOf(p3);
        String v3_1 = String.format("%02x", java.util.Arrays.copyOf(v1, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format(...)");
        return v3_1;
    }

    public final Object createRealtimeTask(String p9, String p10, String p11, String p12, kotlin.coroutines.Continuation p13)
    {
        kotlinx.coroutines.CoroutineDispatcher v0 = kotlinx.coroutines.Dispatchers.getIO();
        com.yunke.tingwuasr.sdk.TingwuApiService$createRealtimeTask$2 v7 = new com.yunke.tingwuasr.sdk.TingwuApiService$createRealtimeTask$2;
        v7(p11, p12, p9, p10, 0);
        return kotlinx.coroutines.BuildersKt.withContext(v0, v7, p13);
    }

    public final kotlin.Pair doSignedRequest$tingwu_sdk_release(String p23, String p24, String p25, String p26, String p27, String p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "accessKeyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "accessKeySecret");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "action");
        java.net.URL v14_7 = new java.net.URL(p24);
        java.net.HttpURLConnection v15_0 = v14_7.openConnection();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v15_0, "null cannot be cast to non-null type java.net.HttpURLConnection");
        java.net.HttpURLConnection v15_1 = ((java.net.HttpURLConnection) v15_0);
        try {
            String v8_4;
            v15_1.setRequestMethod(p23);
            v15_1.setConnectTimeout(15000);
            v15_1.setReadTimeout(15000);
            int v17 = 1;
        } catch (Throwable v0_13) {
            v15_1.disconnect();
            throw v0_13;
        }
        if (p25.length() <= 0) {
            v8_4 = 0;
        } else {
            v8_4 = 1;
        }
        if ((v8_4 == null) || (!kotlin.collections.CollectionsKt.listOf(new String[] {"POST", "PUT"})).contains(p23))) {
            Throwable v4_18 = 0;
        } else {
            v4_18 = 1;
        }
        v15_1.setDoOutput(v4_18);
        String v8_7 = com.yunke.tingwuasr.sdk.TingwuApiService.dateFormatThreadLocal.get();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_7);
        int v19 = v4_18;
        Throwable v4_21 = ((java.text.SimpleDateFormat) v8_7).format(new java.util.Date());
        String v8_10 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_10, "toString(...)");
        StringBuilder v9_4 = v14_7.getHost();
        v15_1.setRequestProperty("host", v9_4);
        v15_1.setRequestProperty("content-type", "application/json");
        v15_1.setRequestProperty("x-acs-action", p28);
        v15_1.setRequestProperty("x-acs-version", "2023-09-30");
        v15_1.setRequestProperty("x-acs-date", v4_21);
        v15_1.setRequestProperty("x-acs-signature-nonce", v8_10);
        java.io.BufferedReader v5_13 = this.sha256Hex(p25);
        StringBuilder v10_4 = new StringBuilder("content-type:application/json\nhost:");
        v10_4.append(v9_4);
        v10_4.append("\nx-acs-action:");
        v10_4.append(p28);
        v10_4.append("\nx-acs-date:");
        v10_4.append(v4_21);
        v10_4.append("\nx-acs-signature-nonce:");
        v10_4.append(v8_10);
        v10_4.append("\nx-acs-version:2023-09-30\n");
        Throwable v4_2 = v10_4.toString();
        Integer v2_0 = this.extractQueryString(p24);
        String v8_0 = v14_7.getPath();
        StringBuilder v9_2 = new StringBuilder();
        v9_2.append(p23);
        v9_2.append("\n");
        v9_2.append(v8_0);
        v9_2.append("\n");
        v9_2.append(v2_0);
        v9_2.append("\n");
        v9_2.append(v4_2);
        v9_2.append("\ncontent-type;host;x-acs-action;x-acs-date;x-acs-signature-nonce;x-acs-version\n");
        v9_2.append(v5_13);
        Throwable v0_1 = v9_2.toString();
        java.io.BufferedReader v5_1 = new StringBuilder("Building signed request for action=");
        v5_1.append(p28);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.d("TingwuApiService", v5_1.toString());
        Throwable v0_2 = this.sha256Hex(v0_1);
        Integer v2_3 = new StringBuilder("ACS3-HMAC-SHA256\n");
        v2_3.append(v0_2);
        Throwable v0_4 = this.hmacSha256Hex(p27, v2_3.toString());
        Integer v2_6 = new StringBuilder("ACS3-HMAC-SHA256 Credential=");
        v2_6.append(p26);
        v2_6.append(",SignedHeaders=content-type;host;x-acs-action;x-acs-date;x-acs-signature-nonce;x-acs-version,Signature=");
        v2_6.append(v0_4);
        v15_1.setRequestProperty("Authorization", v2_6.toString());
        if (v19 != 0) {
            Integer v2_9 = new java.io.OutputStreamWriter(v15_1.getOutputStream(), kotlin.text.Charsets.UTF_8);
            try {
                v2_9.write(p25);
            } catch (Throwable v0_7) {
                Throwable v3_0 = v0_7;
                try {
                    throw v3_0;
                } catch (Throwable v0_8) {
                    Throwable v4_9 = v0_8;
                    kotlin.io.CloseableKt.closeFinally(v2_9, v3_0);
                    throw v4_9;
                }
            }
            kotlin.io.CloseableKt.closeFinally(v2_9, 0);
        }
        Integer v2_10 = v15_1.getResponseCode();
        if ((200 > v2_10) || (v2_10 >= 300)) {
            v17 = 0;
        }
        Throwable v4_10;
        Throwable v3_3 = "";
        if (v17 == 0) {
            v4_10 = v15_1.getErrorStream();
            if (v4_10 != null) {
                java.io.BufferedReader v5_5 = new java.io.BufferedReader(new java.io.InputStreamReader(v4_10, kotlin.text.Charsets.UTF_8));
                try {
                    Throwable v4_11 = kotlin.io.TextStreamsKt.readText(v5_5);
                } catch (Throwable v0_9) {
                    Throwable v4_12 = v0_9;
                    try {
                        throw v4_12;
                    } catch (Throwable v0_10) {
                        Throwable v6_2 = v0_10;
                        kotlin.io.CloseableKt.closeFinally(v5_5, v4_12);
                        throw v6_2;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v5_5, 0);
                if (v4_11 != null) {
                    v3_3 = v4_11;
                }
            }
        } else {
            v4_10 = v15_1.getInputStream();
        }
        Throwable v0_12 = new kotlin.Pair(Integer.valueOf(v2_10), v3_3);
        v15_1.disconnect();
        return v0_12;
    }

    public final Object stopTask(String p4, String p5, String p6, kotlin.coroutines.Continuation p7)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.tingwuasr.sdk.TingwuApiService$stopTask$2(p6, p4, p5, 0), p7);
    }
}
