package com.bytedance.android.livesdk.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: PKAtmosphereAnimationUrl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/model/PKAtmosphereAnimationUrl;", "", "()V", "bigLoseEmojiUrl", "", "getBigLoseEmojiUrl", "()Ljava/lang/String;", "setBigLoseEmojiUrl", "(Ljava/lang/String;)V", "bigWinEmojiUrl", "getBigWinEmojiUrl", "setBigWinEmojiUrl", "leftStarAnim", "getLeftStarAnim", "setLeftStarAnim", "middleUrl", "getMiddleUrl", "setMiddleUrl", "rightStarAnim", "getRightStarAnim", "setRightStarAnim", "smallLoseEmojiUrl", "getSmallLoseEmojiUrl", "setSmallLoseEmojiUrl", "smallWinEmojiUrl", "getSmallWinEmojiUrl", "setSmallWinEmojiUrl", "strongToRightUrl", "getStrongToRightUrl", "setStrongToRightUrl", "weakToRightUrl", "getWeakToRightUrl", "setWeakToRightUrl", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.model.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PKAtmosphereAnimationUrl {

    @SerializedName("middle_url")
    private String a = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_middle.webp";

    @SerializedName("weak_to_right_url")
    private String b = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_weak_to_right.webp";

    @SerializedName("strong_to_right_url")
    private String c = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_strong_to_right.webp";

    @SerializedName("big_win_emoji_url")
    private String d = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_big_win_emoji.webp";

    @SerializedName("small_win_emoji_url")
    private String e = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_small_win_emoji.webp";

    @SerializedName("big_lose_emoji_url")
    private String f = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_big_lose_emoji.webp";

    @SerializedName("small_lose_emoji_url")
    private String g = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_small_lose_emoji.webp";

    @SerializedName("left_star_anim")
    private String h = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_left_anim_douyin.webp";

    @SerializedName("right_star_anim")
    private String i = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_right_anim.webp";

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final String getG() {
        return this.g;
    }

    /* renamed from: h, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final String getI() {
        return this.i;
    }
}
