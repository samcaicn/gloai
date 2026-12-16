package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PlayerBlackScreenMonitorConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerBlackScreenMonitorConfig;", "", "blackScreenNormalReleaseCheckTime", "", "blackScreenKeepAliveInterval", "", "blackScreenMaxKeepAliveDetectCount", "(IJJ)V", "getBlackScreenKeepAliveInterval", "()J", "getBlackScreenMaxKeepAliveDetectCount", "getBlackScreenNormalReleaseCheckTime", "()I", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerBlackScreenMonitorConfig {

    @SerializedName("black_screen_keep_alive_interval_secs")
    private final long blackScreenKeepAliveInterval;

    @SerializedName("black_screen_max_keep_alive_detect_count")
    private final long blackScreenMaxKeepAliveDetectCount;

    @SerializedName("black_screen_normal_release_check_time_millis")
    private final int blackScreenNormalReleaseCheckTime;

    public PlayerBlackScreenMonitorConfig() {
        this(0, 0L, 0L, 7, null);
    }

    public PlayerBlackScreenMonitorConfig(int i, long j, long j2) {
        this.blackScreenNormalReleaseCheckTime = i;
        this.blackScreenKeepAliveInterval = j;
        this.blackScreenMaxKeepAliveDetectCount = j2;
    }

    public final int getBlackScreenNormalReleaseCheckTime() {
        return this.blackScreenNormalReleaseCheckTime;
    }

    public final long getBlackScreenKeepAliveInterval() {
        return this.blackScreenKeepAliveInterval;
    }

    public /* synthetic */ PlayerBlackScreenMonitorConfig(int i, long j, long j2, int i2, g gVar) {
        this((i2 & 1) != 0 ? 2000 : i, (i2 & 2) != 0 ? 5L : j, (i2 & 4) != 0 ? 60L : j2);
    }

    public final long getBlackScreenMaxKeepAliveDetectCount() {
        return this.blackScreenMaxKeepAliveDetectCount;
    }
}
