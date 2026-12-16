package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: LiveDynamicSRConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010&\u001a\u00020\u0004J\u0006\u0010'\u001a\u00020\u0004J\u0006\u0010(\u001a\u00020\u0004J\u0006\u0010)\u001a\u00020\u0004J\u0006\u0010*\u001a\u00020\u0004J\u0006\u0010+\u001a\u00020\u0004J\u0006\u0010,\u001a\u00020\u0004J\u0006\u0010-\u001a\u00020\u0004J\u0006\u0010.\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001e\u0010\u0018\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u0016\u0010\u001e\u001a\u00020\n8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\fR&\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\n0!j\b\u0012\u0004\u0012\u00020\n`\"8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006/"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/LiveDynamicSRConfig;", "", "()V", "aiServiceSrEnable", "", "getAiServiceSrEnable", "()Z", "setAiServiceSrEnable", "(Z)V", "dynamicSrMode", "", "getDynamicSrMode", "()I", "setDynamicSrMode", "(I)V", "dynamicSrPredictEventName", "", "getDynamicSrPredictEventName", "()Ljava/lang/String;", "setDynamicSrPredictEventName", "(Ljava/lang/String;)V", "dynamicSrPredictInterval", "getDynamicSrPredictInterval", "setDynamicSrPredictInterval", "dynamicSrPredictMode", "getDynamicSrPredictMode", "setDynamicSrPredictMode", "previewEnableSr", "getPreviewEnableSr", "setPreviewEnableSr", "scheduleMode", "getScheduleMode", "scheduleTimeInterval", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getScheduleTimeInterval", "()Ljava/util/ArrayList;", "isBackgroundDSRPredictEnable", "isDSREnable", "isDSRPredictEnable", "isFirstFrameDSREnable", "isFirstFrameDSRPredictEnable", "isLogEventDSRPredictEnable", "isPlayingDSREnable", "isRepeat", "isRoomEnterDSRPredictEnable", "isStartPullDSRPredictEnable", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveDynamicSRConfig {
    private boolean aiServiceSrEnable;

    @SerializedName("dynamic_sr_mode")
    private int dynamicSrMode;

    @SerializedName("dynamic_sr_predict_mode")
    private int dynamicSrPredictMode;
    private boolean previewEnableSr;

    @SerializedName("schedule_mode")
    private final int scheduleMode;

    @SerializedName("dynamic_sr_predict_event_name")
    private String dynamicSrPredictEventName = "";

    @SerializedName("dynamic_sr_predict_interval")
    private int dynamicSrPredictInterval = 5;

    @SerializedName("schedule_time_interval")
    private final ArrayList<Integer> scheduleTimeInterval = s.d(new Integer[]{5, 15});

    public final int getDynamicSrMode() {
        return this.dynamicSrMode;
    }

    public final void setDynamicSrMode(int i) {
        this.dynamicSrMode = i;
    }

    public final boolean getAiServiceSrEnable() {
        return this.aiServiceSrEnable;
    }

    public final void setAiServiceSrEnable(boolean z) {
        this.aiServiceSrEnable = z;
    }

    public final boolean getPreviewEnableSr() {
        return this.previewEnableSr;
    }

    public final void setPreviewEnableSr(boolean z) {
        this.previewEnableSr = z;
    }

    public final boolean isDSREnable() {
        return this.dynamicSrMode != 0;
    }

    public final boolean isFirstFrameDSREnable() {
        return this.dynamicSrMode == 1;
    }

    public final boolean isPlayingDSREnable() {
        return this.dynamicSrMode == 2;
    }

    public final int getDynamicSrPredictMode() {
        return this.dynamicSrPredictMode;
    }

    public final void setDynamicSrPredictMode(int i) {
        this.dynamicSrPredictMode = i;
    }

    public final boolean isDSRPredictEnable() {
        return this.dynamicSrPredictMode != 0;
    }

    public final boolean isFirstFrameDSRPredictEnable() {
        return this.dynamicSrPredictMode == 1;
    }

    public final boolean isRoomEnterDSRPredictEnable() {
        return this.dynamicSrPredictMode == 2;
    }

    public final boolean isLogEventDSRPredictEnable() {
        return this.dynamicSrPredictMode == 3;
    }

    public final boolean isBackgroundDSRPredictEnable() {
        return this.dynamicSrPredictMode == 4;
    }

    public final boolean isStartPullDSRPredictEnable() {
        return this.dynamicSrPredictMode == 5;
    }

    public final String getDynamicSrPredictEventName() {
        return this.dynamicSrPredictEventName;
    }

    public final void setDynamicSrPredictEventName(String str) {
        this.dynamicSrPredictEventName = str;
    }

    public final int getDynamicSrPredictInterval() {
        return this.dynamicSrPredictInterval;
    }

    public final void setDynamicSrPredictInterval(int i) {
        this.dynamicSrPredictInterval = i;
    }

    public final ArrayList<Integer> getScheduleTimeInterval() {
        return this.scheduleTimeInterval;
    }

    public final int getScheduleMode() {
        return this.scheduleMode;
    }

    public final boolean isRepeat() {
        return this.scheduleMode != 0;
    }
}
