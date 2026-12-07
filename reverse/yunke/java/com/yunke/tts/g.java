package com.yunke.tts;
public final class g {
    public static final com.yunke.tts.g a;

    static g()
    {
        com.yunke.tts.g.a = new com.yunke.tts.g();
        return;
    }

    private g()
    {
        return;
    }

    public final com.yunke.tts.ITTSClient a(com.yunke.tts.ITTSClient$TransportType p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "transportType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "accessKey");
        com.yunke.tts.VolcanTTSWebSocketClient v2_9 = timber.log.Timber.a.v("TTSClientFactory");
        String v0_1 = new StringBuilder();
        v0_1.append("Creating TTS client: type=");
        v0_1.append(p3);
        Object[] v1_2 = new Object[0];
        v2_9.a(v0_1.toString(), v1_2);
        com.yunke.tts.VolcanTTSWebSocketClient v2_3 = com.yunke.tts.g$a.a[p3.ordinal()];
        if (v2_3 == 1) {
            if (p6 == null) {
                p6 = "seed-icl-1.0";
            }
            com.yunke.tts.VolcanTTSWebSocketClient v2_4 = new com.yunke.tts.VolcanTTSClient;
            v2_4(p4, p5, p6);
            return v2_4;
        } else {
            if (v2_3 != 2) {
                com.yunke.tts.VolcanTTSWebSocketClient v2_5 = new kotlin.NoWhenBranchMatchedException;
                v2_5();
                throw v2_5;
            } else {
                if (p6 == null) {
                    p6 = "volc.service_type.10029";
                }
                com.yunke.tts.VolcanTTSWebSocketClient v2_6 = new com.yunke.tts.VolcanTTSWebSocketClient;
                v2_6(p4, p5, p6);
                return v2_6;
            }
        }
    }

    public final String b(com.yunke.tts.ITTSClient$TransportType p1, boolean p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "transportType");
        String v0_11 = com.yunke.tts.g$a.a[p1.ordinal()];
        if (v0_11 == 1) {
            if ((!p2) || (!p3)) {
                if (!p2) {
                    if (!p3) {
                        return "seed-tts-2.0";
                    } else {
                        return "seed-tts-1.0-concurr";
                    }
                } else {
                    return "seed-icl-1.0";
                }
            } else {
                return "seed-icl-1.0-concurr";
            }
        } else {
            if (v0_11 != 2) {
                String v0_6 = new kotlin.NoWhenBranchMatchedException;
                v0_6();
                throw v0_6;
            } else {
                if ((!p2) || (!p3)) {
                    if (!p2) {
                        if (!p3) {
                            return "volc.service_type.10029";
                        } else {
                            return "volc.service_type.10048";
                        }
                    } else {
                        return "volc.megatts.default";
                    }
                } else {
                    return "volc.megatts.concurr";
                }
            }
        }
    }
}
