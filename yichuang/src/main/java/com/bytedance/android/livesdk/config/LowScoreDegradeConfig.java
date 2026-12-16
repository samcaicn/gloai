package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LowScoreDegradeConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001e\u0010\u001b\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001e\u0010\u001e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/config/LowScoreDegradeConfig;", "", "()V", "enableHighScoreLimit", "", "getEnableHighScoreLimit", "()D", "setEnableHighScoreLimit", "(D)V", "enableLowScoreLimit", "getEnableLowScoreLimit", "setEnableLowScoreLimit", "hideCommerceCardAnimation", "", "getHideCommerceCardAnimation", "()Z", "setHideCommerceCardAnimation", "(Z)V", "hideCommerceIconAnimation", "getHideCommerceIconAnimation", "setHideCommerceIconAnimation", "hideGiftIconAnimation", "getHideGiftIconAnimation", "setHideGiftIconAnimation", "hideOtherDiggAnimation", "getHideOtherDiggAnimation", "setHideOtherDiggAnimation", "hideRankEntranceAnimation", "getHideRankEntranceAnimation", "setHideRankEntranceAnimation", "hideVerticalRankEntranceAnimation", "getHideVerticalRankEntranceAnimation", "setHideVerticalRankEntranceAnimation", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.av, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LowScoreDegradeConfig {

    @SerializedName("enable_high_score_limit")
    private double a = 6.0d;

    @SerializedName("enable_low_score_limit")
    private double b;

    @SerializedName("hide_other_digg_animation")
    private boolean c;

    @SerializedName("hide_vertical_rank_entrance_animation")
    private boolean d;

    @SerializedName("hide_rank_entrance_animation")
    private boolean e;

    @SerializedName("hide_gift_icon_animation")
    private boolean f;

    @SerializedName("hide_commerce_icon_animation")
    private boolean g;

    @SerializedName("hide_commerce_card_animation")
    private boolean h;

    /* renamed from: a, reason: from getter */
    public final double getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final double getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getF() {
        return this.f;
    }
}
