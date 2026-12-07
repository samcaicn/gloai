package com.yunke.live.business.probe;
public final class EncoderReportSink {
    public static final com.yunke.live.business.probe.EncoderReportSink$Companion e;
    public volatile String a;
    public com.yunke.base.probe.ProbeCsvWriter b;
    public com.yunke.base.probe.ProbeCsvWriter c;
    public long d;

    static EncoderReportSink()
    {
        com.yunke.live.business.probe.EncoderReportSink.e = new com.yunke.live.business.probe.EncoderReportSink$Companion(0);
        return;
    }

    public EncoderReportSink()
    {
        return;
    }

    public final void a(String p3, java.io.File p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "sessionDir");
        this.a = p3;
        this.b = new com.yunke.base.probe.ProbeCsvWriter(new java.io.File(p4, "encoder/encoder.csv"), "session_id,stage,source_pkg,ts_ms,instance_id,codec,mime,cfg_w,cfg_h,out_w,out_h,cfg_fps,cfg_bitrate_bps,out_fps,out_fps_pts,out_bitrate_bps,bytes_delta,frames_delta,keyframes_delta,bytes_total,frames_total,flags,key_bytes_delta,frame_bytes_max,gop_ms_max,keys_total,last_pts_us");
        this.c = new com.yunke.base.probe.ProbeCsvWriter(new java.io.File(p4, "encoder/events.csv"), "session_id,stage,ts_ms,event,from,to,detail");
        this.d = 0;
        return;
    }

    public final void b()
    {
        this.a = 0;
        com.yunke.base.probe.ProbeCsvWriter v1_0 = this.b;
        if (v1_0 != null) {
            v1_0.close();
        }
        com.yunke.base.probe.ProbeCsvWriter v1_1 = this.c;
        if (v1_1 != null) {
            v1_1.close();
        }
        this.b = 0;
        this.c = 0;
        String v0_1 = this.d;
        if (v0_1 > 0) {
            String v4_2 = new StringBuilder;
            v4_2();
            v4_2.append("dropped ");
            v4_2.append(v0_1);
            v4_2.append(" stale encoder reports");
            android.util.Log.w("EncoderReportSink", v4_2.toString());
        }
        return;
    }

    public final void c(String p12)
    {
        String v3 = this.a;
        if ((v3 != null) && ((p12 != null) && (p12.length() != 0))) {
            try {
                com.yunke.base.probe.g v2_3 = new org.json.JSONObject(p12);
                Object[] v12_2 = v2_3.optString("session");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_2);
            } catch (int v0_2) {
                com.yunke.base.probe.ProbeCsvWriter v11_3 = v0_2.getMessage();
                Object[] v12_8 = new StringBuilder();
                v12_8.append("bad encoder event: ");
                v12_8.append(v11_3);
                android.util.Log.w("EncoderReportSink", v12_8.toString());
            }
            if ((v12_2.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v12_2, v3))) {
                com.yunke.base.probe.ProbeCsvWriter v11_1 = this.c;
                if (v11_1 != null) {
                    Object[] v12_4 = v2_3;
                    long v5_1 = v12_4.optLong("ts", System.currentTimeMillis());
                    String v7_1 = v12_4.optString("event", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "optString(...)");
                    String v8_1 = v12_4.optString("from", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "optString(...)");
                    String v9_1 = v12_4.optString("to", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "optString(...)");
                    String v10_1 = v12_4.optString("detail", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "optString(...)");
                    Object[] v12_5 = com.yunke.base.probe.g.a.b(v3, "C", v5_1, v7_1, v8_1, v9_1, v10_1);
                    v11_1.y(java.util.Arrays.copyOf(v12_5, v12_5.length));
                    return;
                }
            } else {
            }
        }
        return;
    }

    public final void d(String p56)
    {
        int v5_5 = this.a;
        if ((v5_5 != 0) && ((p56 != null) && (p56.length() != 0))) {
            try {
                int v4_1 = new org.json.JSONObject(p56);
                String v1_2 = v4_1.optString("session");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            } catch (Object[] v0_3) {
                Object[] v0_4 = v0_3.getMessage();
                String v1_8 = new StringBuilder();
                v1_8.append("bad encoder stats: ");
                v1_8.append(v0_4);
                android.util.Log.w("EncoderReportSink", v1_8.toString());
            }
            if ((v1_2.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_2, v5_5))) {
                String v44;
                String v46_1;
                String v11_0;
                String v3_0;
                String v1_3;
                Object[] v47;
                int v48_1;
                long v55_2;
                String v10_2 = v4_1.optString("mime", "");
                String v11_2 = v4_1.optLong("lastPtsUs", 0);
                Object[] v0_6 = this.b;
                if (v0_6 == null) {
                    v55_2 = "dFrames";
                    v47 = v4_1;
                    v1_3 = 0;
                    v46_1 = "dBytes";
                    v3_0 = "inst";
                    v44 = v11_2;
                    v48_1 = "ts";
                    v11_0 = v10_2;
                } else {
                    com.yunke.live.business.avsync.a v6_9 = v4_1.optString("pkg", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "optString(...)");
                    int v14_2 = v4_1.optLong("ts", System.currentTimeMillis());
                    String v18 = v5_5;
                    int v9_2 = v4_1.optInt("inst", 0);
                    String v3_5 = v4_1.optString("codec", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "optString(...)");
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_2);
                    v44 = v11_2;
                    v11_0 = v10_2;
                    v55_2 = "dFrames";
                    v1_3 = 0;
                    v3_0 = "inst";
                    v47 = v4_1;
                    v46_1 = "dBytes";
                    v48_1 = "ts";
                    int v4_3 = com.yunke.base.probe.g.a.a(v18, v6_9, v14_2, v9_2, v3_5, v11_0, v4_1.optInt("cfgW", 0), v4_1.optInt("cfgH", 0), v4_1.optInt("outW", 0), v4_1.optInt("outH", 0), v4_1.optInt("cfgFps", 0), v4_1.optLong("cfgBitrate", 0), v4_1.optDouble("outFps", 0), v4_1.optDouble("outFpsPts", 0), v4_1.optLong("outBitrate", 0), v4_1.optLong("dBytes", 0), v4_1.optLong("dFrames", 0), v4_1.optLong("dKey", 0), v4_1.optLong("bytes", 0), v4_1.optLong("frames", 0), v4_1.optInt("flags", 0), v4_1.optLong("dKeyBytes", 0), v4_1.optLong("frameBytesMax", 0), v4_1.optLong("gopMsMax", 0), v4_1.optLong("keys", 0), v44);
                    v0_6.y(java.util.Arrays.copyOf(v4_3, v4_3.length));
                }
                if (v44 > v1_3) {
                    Object[] v0_2 = v47;
                    long v7_1 = v0_2.optLong(v48_1, v1_3);
                    int v9_0 = v0_2.optInt(v3_0, 0);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v11_0);
                    com.yunke.live.business.avsync.a.a.e(v7_1, v9_0, v11_0, v44, v0_2.optLong(v55_2, v1_3), v0_2.optLong(v46_1, v1_3));
                    return;
                }
            } else {
                this.d = (this.d + 1);
                return;
            }
        }
        return;
    }
}
