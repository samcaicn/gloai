package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PlayerMonitorConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerMonitorConfig;", "", "enableAppLog", "", "anchorLogUseAppLog", "audienceLogUseAppLog", "enableBlackScreenMonitor", "enableTrafficMonitor", "enableStallMonitor", "enableVqosLogger", "enableALogger", "enableExceptionLogger", "enableSpmLoggerLogger", "enableOuterLogger", "enableUniformLogger", "enable", "(ZZZZZZZZZZZZZ)V", "getAnchorLogUseAppLog", "()Z", "getAudienceLogUseAppLog", "getEnable", "getEnableALogger", "getEnableAppLog", "getEnableBlackScreenMonitor", "getEnableExceptionLogger", "getEnableOuterLogger", "getEnableSpmLoggerLogger", "getEnableStallMonitor", "getEnableTrafficMonitor", "getEnableUniformLogger", "getEnableVqosLogger", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerMonitorConfig {

    @SerializedName("anchor_monitor_log_use_app_log")
    private final boolean anchorLogUseAppLog;

    @SerializedName("audience_monitor_log_use_app_log")
    private final boolean audienceLogUseAppLog;

    @SerializedName("enable")
    private final boolean enable;

    @SerializedName("enable_alogger")
    private final boolean enableALogger;

    @SerializedName("enable_app_log")
    private final boolean enableAppLog;

    @SerializedName("enable_black_screen_monitor")
    private final boolean enableBlackScreenMonitor;

    @SerializedName("enable_exception_logger")
    private final boolean enableExceptionLogger;

    @SerializedName("enable_outer_logger")
    private final boolean enableOuterLogger;

    @SerializedName("enable_spmLogger_logger")
    private final boolean enableSpmLoggerLogger;

    @SerializedName("enable_stall_monitor")
    private final boolean enableStallMonitor;

    @SerializedName("enable_traffic_monitor")
    private final boolean enableTrafficMonitor;

    @SerializedName("enable_uniform_logger")
    private final boolean enableUniformLogger;

    @SerializedName("enable_vqos_logger")
    private final boolean enableVqosLogger;

    public PlayerMonitorConfig() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, 8191, null);
    }

    public PlayerMonitorConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.enableAppLog = z;
        this.anchorLogUseAppLog = z2;
        this.audienceLogUseAppLog = z3;
        this.enableBlackScreenMonitor = z4;
        this.enableTrafficMonitor = z5;
        this.enableStallMonitor = z6;
        this.enableVqosLogger = z7;
        this.enableALogger = z8;
        this.enableExceptionLogger = z9;
        this.enableSpmLoggerLogger = z10;
        this.enableOuterLogger = z11;
        this.enableUniformLogger = z12;
        this.enable = z13;
    }

    public final boolean getEnableAppLog() {
        return this.enableAppLog;
    }

    public final boolean getAnchorLogUseAppLog() {
        return this.anchorLogUseAppLog;
    }

    public final boolean getAudienceLogUseAppLog() {
        return this.audienceLogUseAppLog;
    }

    public final boolean getEnableBlackScreenMonitor() {
        return this.enableBlackScreenMonitor;
    }

    public final boolean getEnableTrafficMonitor() {
        return this.enableTrafficMonitor;
    }

    public final boolean getEnableStallMonitor() {
        return this.enableStallMonitor;
    }

    public final boolean getEnableVqosLogger() {
        return this.enableVqosLogger;
    }

    public final boolean getEnableALogger() {
        return this.enableALogger;
    }

    public final boolean getEnableExceptionLogger() {
        return this.enableExceptionLogger;
    }

    public final boolean getEnableSpmLoggerLogger() {
        return this.enableSpmLoggerLogger;
    }

    public final boolean getEnableOuterLogger() {
        return this.enableOuterLogger;
    }

    public final boolean getEnableUniformLogger() {
        return this.enableUniformLogger;
    }

    public /* synthetic */ PlayerMonitorConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) == 0 ? z6 : false, (i & 64) != 0 ? true : z7, (i & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? true : z8, (i & 256) != 0 ? true : z9, (i & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) != 0 ? true : z10, (i & BytePatchException.ErrorCode.modifySameFile) != 0 ? true : z11, (i & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O) != 0 ? true : z12, (i & 4096) == 0 ? z13 : true);
    }

    public final boolean getEnable() {
        return this.enable;
    }
}
