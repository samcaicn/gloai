package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PreviewAutoEnterConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/config/PreviewAutoEnterConfig;", "", "playTimeSeconds", "", "countDownSeconds", "noAutoEnterHours", "frequencyCount", "noAutoEnterDays", "(IIIII)V", "getCountDownSeconds", "()I", "setCountDownSeconds", "(I)V", "getFrequencyCount", "setFrequencyCount", "getNoAutoEnterDays", "setNoAutoEnterDays", "getNoAutoEnterHours", "setNoAutoEnterHours", "getPlayTimeSeconds", "setPlayTimeSeconds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PreviewAutoEnterConfig {

    @SerializedName("count_down_seconds")
    private int countDownSeconds;

    @SerializedName("frequency_count")
    private int frequencyCount;

    @SerializedName("no_auto_enter_days")
    private int noAutoEnterDays;

    @SerializedName("no_auto_enter_hours")
    private int noAutoEnterHours;

    @SerializedName("play_time_seconds")
    private int playTimeSeconds;

    public PreviewAutoEnterConfig() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ PreviewAutoEnterConfig copy$default(PreviewAutoEnterConfig previewAutoEnterConfig, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = previewAutoEnterConfig.playTimeSeconds;
        }
        if ((i6 & 2) != 0) {
            i2 = previewAutoEnterConfig.countDownSeconds;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = previewAutoEnterConfig.noAutoEnterHours;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = previewAutoEnterConfig.frequencyCount;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = previewAutoEnterConfig.noAutoEnterDays;
        }
        return previewAutoEnterConfig.copy(i, i7, i8, i9, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPlayTimeSeconds() {
        return this.playTimeSeconds;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCountDownSeconds() {
        return this.countDownSeconds;
    }

    /* renamed from: component3, reason: from getter */
    public final int getNoAutoEnterHours() {
        return this.noAutoEnterHours;
    }

    /* renamed from: component4, reason: from getter */
    public final int getFrequencyCount() {
        return this.frequencyCount;
    }

    /* renamed from: component5, reason: from getter */
    public final int getNoAutoEnterDays() {
        return this.noAutoEnterDays;
    }

    public final PreviewAutoEnterConfig copy(int playTimeSeconds, int countDownSeconds, int noAutoEnterHours, int frequencyCount, int noAutoEnterDays) {
        return new PreviewAutoEnterConfig(playTimeSeconds, countDownSeconds, noAutoEnterHours, frequencyCount, noAutoEnterDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PreviewAutoEnterConfig.class)) {
            return false;
        }
        PreviewAutoEnterConfig previewAutoEnterConfig = (PreviewAutoEnterConfig) ZeusTransformUtils.preCheckCast(other, PreviewAutoEnterConfig.class, "com.byted.broadcast.lite");
        return this.playTimeSeconds == previewAutoEnterConfig.playTimeSeconds && this.countDownSeconds == previewAutoEnterConfig.countDownSeconds && this.noAutoEnterHours == previewAutoEnterConfig.noAutoEnterHours && this.frequencyCount == previewAutoEnterConfig.frequencyCount && this.noAutoEnterDays == previewAutoEnterConfig.noAutoEnterDays;
    }

    public int hashCode() {
        return (((((((this.playTimeSeconds * 31) + this.countDownSeconds) * 31) + this.noAutoEnterHours) * 31) + this.frequencyCount) * 31) + this.noAutoEnterDays;
    }

    public String toString() {
        return "PreviewAutoEnterConfig(playTimeSeconds=" + this.playTimeSeconds + ", countDownSeconds=" + this.countDownSeconds + ", noAutoEnterHours=" + this.noAutoEnterHours + ", frequencyCount=" + this.frequencyCount + ", noAutoEnterDays=" + this.noAutoEnterDays + ")";
    }

    public PreviewAutoEnterConfig(int i, int i2, int i3, int i4, int i5) {
        this.playTimeSeconds = i;
        this.countDownSeconds = i2;
        this.noAutoEnterHours = i3;
        this.frequencyCount = i4;
        this.noAutoEnterDays = i5;
    }

    public final int getPlayTimeSeconds() {
        return this.playTimeSeconds;
    }

    public final void setPlayTimeSeconds(int i) {
        this.playTimeSeconds = i;
    }

    public final int getCountDownSeconds() {
        return this.countDownSeconds;
    }

    public final void setCountDownSeconds(int i) {
        this.countDownSeconds = i;
    }

    public final int getNoAutoEnterHours() {
        return this.noAutoEnterHours;
    }

    public final void setNoAutoEnterHours(int i) {
        this.noAutoEnterHours = i;
    }

    public final int getFrequencyCount() {
        return this.frequencyCount;
    }

    public final void setFrequencyCount(int i) {
        this.frequencyCount = i;
    }

    public /* synthetic */ PreviewAutoEnterConfig(int i, int i2, int i3, int i4, int i5, int i6, kotlin.jvm.internal.g gVar) {
        this((i6 & 1) != 0 ? 10 : i, (i6 & 2) != 0 ? 5 : i2, (i6 & 4) != 0 ? 24 : i3, (i6 & 8) != 0 ? 20 : i4, (i6 & 16) == 0 ? i5 : 5);
    }

    public final int getNoAutoEnterDays() {
        return this.noAutoEnterDays;
    }

    public final void setNoAutoEnterDays(int i) {
        this.noAutoEnterDays = i;
    }
}
