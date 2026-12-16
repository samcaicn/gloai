package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LiveKtvConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001e\u0010\u001b\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001e\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveKtvConfig;", "", "()V", "ktvEnabled", "", "getKtvEnabled", "()I", "setKtvEnabled", "(I)V", "ktvGuideText", "", "getKtvGuideText", "()Ljava/lang/String;", "setKtvGuideText", "(Ljava/lang/String;)V", "ktvScoreEnabled", "getKtvScoreEnabled", "setKtvScoreEnabled", "liveKtvNewStyle", "", "getLiveKtvNewStyle", "()Z", "setLiveKtvNewStyle", "(Z)V", "liveKtvTuningEnable", "getLiveKtvTuningEnable", "setLiveKtvTuningEnable", "randomDisable", "getRandomDisable", "setRandomDisable", "sugHotDisable", "getSugHotDisable", "setSugHotDisable", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.af, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveKtvConfig {

    @SerializedName("ktv_enabled")
    private int a;

    @SerializedName("live_ktv_guide_text")
    private String b = "点歌让直播间high起来吧！";

    @SerializedName("ktv_random_disable")
    private boolean c;

    @SerializedName("ktv_sug_hot_disable")
    private boolean d;

    @SerializedName("live_ktv_score_enabled")
    private int e;

    @SerializedName("live_ktv_new_style")
    private boolean f;

    @SerializedName("live_ktv_tuning_enable")
    private boolean g;

    /* renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF() {
        return this.f;
    }
}
