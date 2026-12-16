package com.bytedance.android.livesdk.config;

import com.bytedance.android.livehostapi.platform.base.IBaseHostPerformanceMonitor;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* compiled from: PerfLogConstraintConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001e¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/config/PerfLogConstraintConfig;", "", "()V", "anchorList", "", "", "getAnchorList", "()Ljava/util/Set;", "setAnchorList", "(Ljava/util/Set;)V", "atLeastSecond", "", "getAtLeastSecond", "()I", "setAtLeastSecond", "(I)V", "audienceUIDList", "getAudienceUIDList", "setAudienceUIDList", "maxCpuRate", "", "getMaxCpuRate", "()D", "setMaxCpuRate", "(D)V", "maxGPUUsage", "", "getMaxGPUUsage", "()F", "setMaxGPUUsage", "(F)V", "maxMemory", "", "getMaxMemory", "()J", "setMaxMemory", "(J)V", "minFPS", "getMinFPS", "setMinFPS", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.bc, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PerfLogConstraintConfig {

    @SerializedName(IBaseHostPerformanceMonitor.CPU_RATE)
    private double a;

    @SerializedName("avg_fps")
    private float b;

    @SerializedName("pss_app_usage")
    private long c;

    @SerializedName("gpu_usage")
    private float d;

    @SerializedName("anchor_uid_list")
    private Set<String> e = SetsKt.emptySet();

    @SerializedName("audience_uid_list")
    private Set<String> f = SetsKt.emptySet();

    @SerializedName("at_least_time")
    private int g;

    /* renamed from: a, reason: from getter */
    public final double getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final float getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final long getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final float getD() {
        return this.d;
    }

    public final Set<String> e() {
        return this.e;
    }

    public final Set<String> f() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final int getG() {
        return this.g;
    }
}
