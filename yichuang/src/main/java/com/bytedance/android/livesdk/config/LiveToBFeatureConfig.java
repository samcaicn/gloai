package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LiveToBFeatureConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001e\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001e\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001e\u0010\u0018\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001e\u0010\u001b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001e\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001e\u0010!\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\u001e\u0010$\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveToBFeatureConfig;", "", "()V", "appLogStateAtBg", "", "getAppLogStateAtBg", "()I", "setAppLogStateAtBg", "(I)V", "enableAsyncSetting", "", "getEnableAsyncSetting", "()Z", "setEnableAsyncSetting", "(Z)V", "enableBackgroundStop", "getEnableBackgroundStop", "setEnableBackgroundStop", "enableCloseActivityByBackground", "getEnableCloseActivityByBackground", "setEnableCloseActivityByBackground", "enableCloseActivityByScreenOff", "getEnableCloseActivityByScreenOff", "setEnableCloseActivityByScreenOff", "enableFixFirstActCheck", "getEnableFixFirstActCheck", "setEnableFixFirstActCheck", "enableFloatWindow", "getEnableFloatWindow", "setEnableFloatWindow", "enableGcVBoost", "getEnableGcVBoost", "setEnableGcVBoost", "enableLowScoreDowngrade", "getEnableLowScoreDowngrade", "setEnableLowScoreDowngrade", "enableSecPauseAtBg", "getEnableSecPauseAtBg", "setEnableSecPauseAtBg", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.LiveToBFeatureConfig, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveToBFeatureConfig {

    @SerializedName("live_tob_enable_background_stop")
    private boolean a;

    @SerializedName("live_tob_enable_float_window")
    private boolean b;

    @SerializedName("live_tob_enable_close_activity_by_background")
    private boolean c;

    @SerializedName("live_tob_enable_close_activity_by_screen_off")
    private boolean d;

    @SerializedName("live_tob_gc_vboost_enable")
    private boolean e;

    @SerializedName("live_tob_async_settings_enable")
    private boolean f;

    @SerializedName("live_tob_low_score_downgrade")
    private boolean g;

    @SerializedName("live_tob_enable_sec_pause_at_bg")
    private boolean h;

    @SerializedName("live_tob_app_log_state_at_bg")
    private int i;

    @SerializedName("live_enable_fix_first_act_bg_check")
    private boolean j = true;

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    /* renamed from: h, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getJ() {
        return this.j;
    }
}
