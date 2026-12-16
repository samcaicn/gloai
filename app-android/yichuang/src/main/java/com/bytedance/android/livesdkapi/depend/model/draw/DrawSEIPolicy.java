package com.bytedance.android.livesdkapi.depend.model.draw;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DrawSEIPolicy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawSEIPolicy;", "", "()V", "blendModeThreshold", "", "getBlendModeThreshold", "()I", "setBlendModeThreshold", "(I)V", "heartBeatTimeoutThreshold", "getHeartBeatTimeoutThreshold", "setHeartBeatTimeoutThreshold", "startGameAnimationUrl", "", "getStartGameAnimationUrl", "()Ljava/lang/String;", "setStartGameAnimationUrl", "(Ljava/lang/String;)V", "timeInterval", "getTimeInterval", "setTimeInterval", "zipModeThreshold", "getZipModeThreshold", "setZipModeThreshold", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DrawSEIPolicy {

    @SerializedName("blend_mode_threshold")
    private int blendModeThreshold = 1000;

    @SerializedName("blend_mode_time_interval")
    private int timeInterval = 4;

    @SerializedName("zip_mode_threshold")
    private int zipModeThreshold = 2000;

    @SerializedName("suspend_timeout_threshold")
    private int heartBeatTimeoutThreshold = 10;

    @SerializedName("start_game_res_id")
    private String startGameAnimationUrl = "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/DY_guess_draw_loading.webp";

    public final int getBlendModeThreshold() {
        return this.blendModeThreshold;
    }

    public final void setBlendModeThreshold(int i) {
        this.blendModeThreshold = i;
    }

    public final int getTimeInterval() {
        return this.timeInterval;
    }

    public final void setTimeInterval(int i) {
        this.timeInterval = i;
    }

    public final int getZipModeThreshold() {
        return this.zipModeThreshold;
    }

    public final void setZipModeThreshold(int i) {
        this.zipModeThreshold = i;
    }

    public final int getHeartBeatTimeoutThreshold() {
        return this.heartBeatTimeoutThreshold;
    }

    public final void setHeartBeatTimeoutThreshold(int i) {
        this.heartBeatTimeoutThreshold = i;
    }

    public final String getStartGameAnimationUrl() {
        return this.startGameAnimationUrl;
    }

    public final void setStartGameAnimationUrl(String str) {
        l.d(str, "<set-?>");
        this.startGameAnimationUrl = str;
    }
}
