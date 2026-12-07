package com.yunke.tts;
public final class VolcanTTSClient implements com.yunke.tts.ITTSClient {
    public static final com.yunke.tts.VolcanTTSClient$Companion Companion;
    public final String a;
    public final String b;
    public final String c;
    public final okhttp3.OkHttpClient d;

    static VolcanTTSClient()
    {
        com.yunke.tts.VolcanTTSClient.Companion = new com.yunke.tts.VolcanTTSClient$Companion(0);
        return;
    }

    public VolcanTTSClient(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "accessKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "resourceId");
        this.a = p3;
        this.b = p4;
        this.c = p5;
        java.util.concurrent.TimeUnit v4_1 = java.util.concurrent.TimeUnit.SECONDS;
        this.d = new okhttp3.OkHttpClient$a().e(30, v4_1).R(60, v4_1).c();
        return;
    }

    public static final synthetic String b(com.yunke.tts.VolcanTTSClient p0, String p1, com.yunke.tts.ITTSClient$TTSConfig p2)
    {
        return p0.i(p1, p2);
    }

    public static final synthetic long c(com.yunke.tts.VolcanTTSClient p0, byte[] p1, String p2, int p3)
    {
        return p0.j(p1, p2, p3);
    }

    public static final synthetic String d(com.yunke.tts.VolcanTTSClient p0)
    {
        return p0.b;
    }

    public static final synthetic String e(com.yunke.tts.VolcanTTSClient p0)
    {
        return p0.a;
    }

    public static final synthetic okhttp3.OkHttpClient f(com.yunke.tts.VolcanTTSClient p0)
    {
        return p0.d;
    }

    public static final synthetic String g(com.yunke.tts.VolcanTTSClient p0)
    {
        return p0.c;
    }

    public static final synthetic byte[] h(com.yunke.tts.VolcanTTSClient p0, java.util.List p1)
    {
        return p0.k(p1);
    }

    public Object a(String p4, com.yunke.tts.ITTSClient$TTSConfig p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.tts.VolcanTTSClient$synthesize$3(this, p4, p5, 0), p6);
    }

    public final String i(String p6, com.yunke.tts.ITTSClient$TTSConfig p7)
    {
        String v5_0 = new org.json.JSONObject;
        v5_0();
        org.json.JSONObject v0_3 = new org.json.JSONObject();
        String v1_10 = System.currentTimeMillis();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("live_broadcast_");
        v3_1.append(v1_10);
        v0_3.put("uid", v3_1.toString());
        v5_0.put("user", v0_3);
        org.json.JSONObject v0_1 = new org.json.JSONObject();
        v0_1.put("text", p6);
        v0_1.put("speaker", p7.getSpeakerId());
        String v6_3 = new org.json.JSONObject();
        v6_3.put("format", p7.getFormat());
        v6_3.put("sample_rate", p7.getSampleRate());
        v6_3.put("speech_rate", p7.getSpeechRate());
        v6_3.put("loudness_rate", p7.getLoudnessRate());
        v6_3.put("enable_timestamp", p7.getEnableTimestamp());
        String v1_9 = p7.getEmotion();
        if (v1_9 != null) {
            v6_3.put("emotion", v1_9);
        }
        String v1_11 = p7.getEmotionScale();
        if (v1_11 != null) {
            v6_3.put("emotion_scale", v1_11.intValue());
        }
        v0_1.put("audio_params", v6_3);
        String v6_5 = new org.json.JSONObject();
        if (p7.getSilenceDuration() > 0) {
            v6_5.put("silence_duration", p7.getSilenceDuration());
        }
        if (p7.getDisableMarkdownFilter()) {
            v6_5.put("disable_markdown_filter", 1);
        }
        String v7_1 = p7.getExplicitLanguage();
        if (v7_1 != null) {
            v6_5.put("explicit_language", v7_1);
        }
        if (v6_5.length() > 0) {
            v0_1.put("additions", v6_5.toString());
        }
        v5_0.put("req_params", v0_1);
        String v5_1 = v5_0.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "toString(...)");
        return v5_1;
    }

    public final long j(byte[] p4, String p5, int p6)
    {
        if (p4.length != 0) {
            long v3_12 = p5.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "toLowerCase(...)");
            long v5_11 = v3_12.hashCode();
            if (v5_11 == 108272) {
                if (v3_12.equals("mp3")) {
                    return ((((long) p4.length) * 1000) / ((long) 16000));
                }
            } else {
                if (v5_11 == 110810) {
                    if (v3_12.equals("pcm")) {
                        return ((((long) p4.length) * 1000) / ((long) (p6 * 2)));
                    }
                } else {
                    if ((v5_11 == 141972719) && (v3_12.equals("ogg_opus"))) {
                        return ((((long) p4.length) * 1000) / ((long) 8000));
                    }
                }
            }
            return ((((long) p4.length) * 1000) / ((long) (p6 * 2)));
        } else {
            return 0;
        }
    }

    public final byte[] k(java.util.List p7)
    {
        if (!p7.isEmpty()) {
            if (p7.size() != 1) {
                byte[] v6_8 = p7.iterator();
                int v1_0 = 0;
                while (v6_8.hasNext()) {
                    v1_0 += ((byte[]) v6_8.next()).length;
                }
                if ((v1_0 % 2) != 0) {
                    v1_0--;
                }
                byte[] v6_2 = new byte[v1_0];
                java.util.Iterator v7_1 = p7.iterator();
                int v2_1 = 0;
                while (v7_1.hasNext()) {
                    byte[] v3_2 = ((byte[]) v7_1.next());
                    int v4_1 = Math.min(v3_2.length, (v1_0 - v2_1));
                    if (v4_1 > 0) {
                        System.arraycopy(v3_2, 0, v6_2, v2_1, v4_1);
                        v2_1 += v4_1;
                    }
                    if (v2_1 >= v1_0) {
                        break;
                    }
                }
                return v6_2;
            } else {
                java.util.Iterator v7_5;
                byte[] v6_4 = ((byte[]) p7.get(0));
                if ((v6_4.length % 2) != 0) {
                    v7_5 = (v6_4.length - 1);
                } else {
                    v7_5 = v6_4.length;
                }
                if (v7_5 != v6_4.length) {
                    byte[] v6_6 = java.util.Arrays.copyOf(v6_4, v7_5);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "copyOf(...)");
                    return v6_6;
                } else {
                    return v6_4;
                }
            }
        } else {
            byte[] v6_7 = new byte[0];
            return v6_7;
        }
    }

    public void release()
    {
        return;
    }
}
