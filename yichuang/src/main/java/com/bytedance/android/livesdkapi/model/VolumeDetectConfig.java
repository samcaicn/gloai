package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: VolumeDetectConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/VolumeDetectConfig;", "", "firstCountDownDurationMinutes", "", "detectIntervalSeconds", "volumeThreshold", "countThreshold", "pausePromptDurationMinutes", "(IIIII)V", "getCountThreshold", "()I", "getDetectIntervalSeconds", "getFirstCountDownDurationMinutes", "getPausePromptDurationMinutes", "getVolumeThreshold", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class VolumeDetectConfig {

    @SerializedName("count_threshold")
    private final int countThreshold;

    @SerializedName("detect_interval_seconds")
    private final int detectIntervalSeconds;

    @SerializedName("first_count_down_duration_minutes")
    private final int firstCountDownDurationMinutes;

    @SerializedName("pause_prompt_duration_minutes")
    private final int pausePromptDurationMinutes;

    @SerializedName("volume_threshold")
    private final int volumeThreshold;

    public VolumeDetectConfig() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ VolumeDetectConfig copy$default(VolumeDetectConfig volumeDetectConfig, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = volumeDetectConfig.firstCountDownDurationMinutes;
        }
        if ((i6 & 2) != 0) {
            i2 = volumeDetectConfig.detectIntervalSeconds;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = volumeDetectConfig.volumeThreshold;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = volumeDetectConfig.countThreshold;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = volumeDetectConfig.pausePromptDurationMinutes;
        }
        return volumeDetectConfig.copy(i, i7, i8, i9, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getFirstCountDownDurationMinutes() {
        return this.firstCountDownDurationMinutes;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDetectIntervalSeconds() {
        return this.detectIntervalSeconds;
    }

    /* renamed from: component3, reason: from getter */
    public final int getVolumeThreshold() {
        return this.volumeThreshold;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCountThreshold() {
        return this.countThreshold;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPausePromptDurationMinutes() {
        return this.pausePromptDurationMinutes;
    }

    public final VolumeDetectConfig copy(int firstCountDownDurationMinutes, int detectIntervalSeconds, int volumeThreshold, int countThreshold, int pausePromptDurationMinutes) {
        return new VolumeDetectConfig(firstCountDownDurationMinutes, detectIntervalSeconds, volumeThreshold, countThreshold, pausePromptDurationMinutes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, VolumeDetectConfig.class)) {
            return false;
        }
        VolumeDetectConfig volumeDetectConfig = (VolumeDetectConfig) ZeusTransformUtils.preCheckCast(other, VolumeDetectConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.firstCountDownDurationMinutes == volumeDetectConfig.firstCountDownDurationMinutes && this.detectIntervalSeconds == volumeDetectConfig.detectIntervalSeconds && this.volumeThreshold == volumeDetectConfig.volumeThreshold && this.countThreshold == volumeDetectConfig.countThreshold && this.pausePromptDurationMinutes == volumeDetectConfig.pausePromptDurationMinutes;
    }

    public int hashCode() {
        return (((((((this.firstCountDownDurationMinutes * 31) + this.detectIntervalSeconds) * 31) + this.volumeThreshold) * 31) + this.countThreshold) * 31) + this.pausePromptDurationMinutes;
    }

    public String toString() {
        return "VolumeDetectConfig(firstCountDownDurationMinutes=" + this.firstCountDownDurationMinutes + ", detectIntervalSeconds=" + this.detectIntervalSeconds + ", volumeThreshold=" + this.volumeThreshold + ", countThreshold=" + this.countThreshold + ", pausePromptDurationMinutes=" + this.pausePromptDurationMinutes + ")";
    }

    public VolumeDetectConfig(int i, int i2, int i3, int i4, int i5) {
        this.firstCountDownDurationMinutes = i;
        this.detectIntervalSeconds = i2;
        this.volumeThreshold = i3;
        this.countThreshold = i4;
        this.pausePromptDurationMinutes = i5;
    }

    public final int getFirstCountDownDurationMinutes() {
        return this.firstCountDownDurationMinutes;
    }

    public final int getDetectIntervalSeconds() {
        return this.detectIntervalSeconds;
    }

    public final int getVolumeThreshold() {
        return this.volumeThreshold;
    }

    public final int getCountThreshold() {
        return this.countThreshold;
    }

    public /* synthetic */ VolumeDetectConfig(int i, int i2, int i3, int i4, int i5, int i6, g gVar) {
        this((i6 & 1) != 0 ? 3 : i, (i6 & 2) != 0 ? 30 : i2, (i6 & 4) != 0 ? 2 : i3, (i6 & 8) != 0 ? 5 : i4, (i6 & 16) != 0 ? 1440 : i5);
    }

    public final int getPausePromptDurationMinutes() {
        return this.pausePromptDurationMinutes;
    }
}
