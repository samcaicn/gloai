package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: RtmpCacheConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b8\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001e\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001e\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001e\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001e\u00100\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001e\u00103\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u001e\u00106\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\bR\u001e\u00109\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\b¨\u0006<"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/RtmpCacheConfig;", "", "()V", "audioSendStallThreshold", "", "getAudioSendStallThreshold", "()I", "setAudioSendStallThreshold", "(I)V", "dropVideoFrameThresholdB", "getDropVideoFrameThresholdB", "setDropVideoFrameThresholdB", "dropVideoFrameThresholdI", "getDropVideoFrameThresholdI", "setDropVideoFrameThresholdI", "dropVideoFrameThresholdP", "getDropVideoFrameThresholdP", "setDropVideoFrameThresholdP", "enableFpsAdjust", "getEnableFpsAdjust", "setEnableFpsAdjust", "enableRefactorReportNetInfo", "getEnableRefactorReportNetInfo", "setEnableRefactorReportNetInfo", "enableReportStallLog", "getEnableReportStallLog", "setEnableReportStallLog", "enableRtmpStopPoll", "getEnableRtmpStopPoll", "setEnableRtmpStopPoll", "enablereportNetInfo", "getEnablereportNetInfo", "setEnablereportNetInfo", "initVideoFps", "getInitVideoFps", "setInitVideoFps", "maxInterLeaveDelta", "getMaxInterLeaveDelta", "setMaxInterLeaveDelta", "maxVideoFps", "getMaxVideoFps", "setMaxVideoFps", "minVideoFps", "getMinVideoFps", "setMinVideoFps", "openTimeOut", "getOpenTimeOut", "setOpenTimeOut", "rtmpTimeRotation", "getRtmpTimeRotation", "setRtmpTimeRotation", "rwTimeOut", "getRwTimeOut", "setRwTimeOut", "usePktInTime", "getUsePktInTime", "setUsePktInTime", "videoSendStallThreshold", "getVideoSendStallThreshold", "setVideoSendStallThreshold", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class RtmpCacheConfig {
    private int a = Integer.MAX_VALUE;

    @Serialized(name = "min_video_fps")
    private int b = Integer.MAX_VALUE;

    @Serialized(name = "max_video_fps")
    private int c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "max_interleave_delta")
    private int f838d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "drop_video_frame_threshold_I")
    private int f839e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "drop_video_frame_threshold_P")
    private int f840f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "drop_video_frame_threshold_B")
    private int f841g = Integer.MAX_VALUE;

    @Serialized(name = "audio_send_stall_threshold")
    private int h = Integer.MAX_VALUE;

    @Serialized(name = "video_send_stall_threshold")
    private int i = Integer.MAX_VALUE;

    @Serialized(name = "enable_report_stall_log")
    private int j = Integer.MAX_VALUE;

    @Serialized(name = "use_pkt_inTime")
    private int k = Integer.MAX_VALUE;

    @Serialized(name = "enable_report_net_info")
    private int l = Integer.MAX_VALUE;

    @Serialized(name = "enable_refactor_report_net_info")
    private int m = Integer.MAX_VALUE;

    @Serialized(name = "enable_fps_adjust")
    private int n = Integer.MAX_VALUE;

    @Serialized(name = "open_timeout")
    private int o = Integer.MAX_VALUE;

    @Serialized(name = "read_write_timeout")
    private int p = Integer.MAX_VALUE;

    @Serialized(name = "rtmp_time_rotation")
    private int q = Integer.MAX_VALUE;

    @Serialized(name = "enable_rtmp_stopPoll")
    private int r = Integer.MAX_VALUE;

    /* renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    public final void a(int i) {
        this.a = i;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final void b(int i) {
        this.b = i;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public final void c(int i) {
        this.c = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getF838d() {
        return this.f838d;
    }

    /* renamed from: e, reason: from getter */
    public final int getF839e() {
        return this.f839e;
    }

    /* renamed from: f, reason: from getter */
    public final int getF840f() {
        return this.f840f;
    }

    /* renamed from: g, reason: from getter */
    public final int getF841g() {
        return this.f841g;
    }

    /* renamed from: h, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* renamed from: j, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: k, reason: from getter */
    public final int getK() {
        return this.k;
    }

    /* renamed from: l, reason: from getter */
    public final int getL() {
        return this.l;
    }

    /* renamed from: m, reason: from getter */
    public final int getM() {
        return this.m;
    }

    /* renamed from: n, reason: from getter */
    public final int getN() {
        return this.n;
    }

    /* renamed from: o, reason: from getter */
    public final int getO() {
        return this.o;
    }

    /* renamed from: p, reason: from getter */
    public final int getP() {
        return this.p;
    }

    /* renamed from: q, reason: from getter */
    public final int getQ() {
        return this.q;
    }

    /* renamed from: r, reason: from getter */
    public final int getR() {
        return this.r;
    }
}
