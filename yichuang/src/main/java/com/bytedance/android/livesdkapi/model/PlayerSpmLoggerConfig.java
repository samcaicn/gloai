package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PlayerSpmLoggerConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerSpmLoggerConfig;", "", "simpleLog", "", "enableEventLog", "useSpmLog", "printExecuteCost", "(ZZZZ)V", "getEnableEventLog", "()Z", "getPrintExecuteCost", "getSimpleLog", "getUseSpmLog", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class PlayerSpmLoggerConfig {

    @SerializedName("enable_event_log")
    private final boolean enableEventLog;

    @SerializedName("print_execute_cost")
    private final boolean printExecuteCost;

    @SerializedName("simple_log")
    private final boolean simpleLog;

    @SerializedName("use_spm_log")
    private final boolean useSpmLog;

    public PlayerSpmLoggerConfig() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ PlayerSpmLoggerConfig copy$default(PlayerSpmLoggerConfig playerSpmLoggerConfig, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = playerSpmLoggerConfig.simpleLog;
        }
        if ((i & 2) != 0) {
            z2 = playerSpmLoggerConfig.enableEventLog;
        }
        if ((i & 4) != 0) {
            z3 = playerSpmLoggerConfig.useSpmLog;
        }
        if ((i & 8) != 0) {
            z4 = playerSpmLoggerConfig.printExecuteCost;
        }
        return playerSpmLoggerConfig.copy(z, z2, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSimpleLog() {
        return this.simpleLog;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnableEventLog() {
        return this.enableEventLog;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getUseSpmLog() {
        return this.useSpmLog;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getPrintExecuteCost() {
        return this.printExecuteCost;
    }

    public final PlayerSpmLoggerConfig copy(boolean simpleLog, boolean enableEventLog, boolean useSpmLog, boolean printExecuteCost) {
        return new PlayerSpmLoggerConfig(simpleLog, enableEventLog, useSpmLog, printExecuteCost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PlayerSpmLoggerConfig.class)) {
            return false;
        }
        PlayerSpmLoggerConfig playerSpmLoggerConfig = (PlayerSpmLoggerConfig) ZeusTransformUtils.preCheckCast(other, PlayerSpmLoggerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.simpleLog == playerSpmLoggerConfig.simpleLog && this.enableEventLog == playerSpmLoggerConfig.enableEventLog && this.useSpmLog == playerSpmLoggerConfig.useSpmLog && this.printExecuteCost == playerSpmLoggerConfig.printExecuteCost;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    public int hashCode() {
        boolean z = this.simpleLog;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        var r2 = this.enableEventLog;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        var r22 = this.useSpmLog;
        int i4 = r22;
        if (r22 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z2 = this.printExecuteCost;
        return i5 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        return "PlayerSpmLoggerConfig(simpleLog=" + this.simpleLog + ", enableEventLog=" + this.enableEventLog + ", useSpmLog=" + this.useSpmLog + ", printExecuteCost=" + this.printExecuteCost + ")";
    }

    public PlayerSpmLoggerConfig(boolean z, boolean z2, boolean z3, boolean z4) {
        this.simpleLog = z;
        this.enableEventLog = z2;
        this.useSpmLog = z3;
        this.printExecuteCost = z4;
    }

    public final boolean getSimpleLog() {
        return this.simpleLog;
    }

    public final boolean getEnableEventLog() {
        return this.enableEventLog;
    }

    public final boolean getUseSpmLog() {
        return this.useSpmLog;
    }

    public /* synthetic */ PlayerSpmLoggerConfig(boolean z, boolean z2, boolean z3, boolean z4, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? false : z4);
    }

    public final boolean getPrintExecuteCost() {
        return this.printExecuteCost;
    }
}
