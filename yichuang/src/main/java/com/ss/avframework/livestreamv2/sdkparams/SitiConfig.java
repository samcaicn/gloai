package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: SitiConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/SitiConfig;", "", "()V", "extractDuration", "", "getExtractDuration", "()I", "setExtractDuration", "(I)V", "framesCountsCalcSiti", "getFramesCountsCalcSiti", "setFramesCountsCalcSiti", "periodMs", "getPeriodMs", "setPeriodMs", "threadCount", "getThreadCount", "setThreadCount", "usingArm", "", "getUsingArm", "()Z", "setUsingArm", "(Z)V", "usingGpu", "getUsingGpu", "setUsingGpu", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SitiConfig {

    @Serialized(name = "using_gpu")
    private boolean a;

    @Serialized(name = DownloadSettingKeys.SegmentConfig.THREAD_COUNT)
    private int c;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "period_ms")
    private int f842d;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "frames_counts_calc_siti")
    private int f843e;

    @Serialized(name = "using_arm")
    private boolean b = true;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "extract_duration")
    private int f844f = 1;

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final int getF842d() {
        return this.f842d;
    }

    /* renamed from: e, reason: from getter */
    public final int getF843e() {
        return this.f843e;
    }

    /* renamed from: f, reason: from getter */
    public final int getF844f() {
        return this.f844f;
    }
}
