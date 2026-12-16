package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveInteractGameConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveInteractGameConfig;", "", "gameDialogCommonBackground", "", "gameDialogLotteryBackground", "wgameInviteLoadAnimWebP", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGameDialogCommonBackground", "()Ljava/lang/String;", "getGameDialogLotteryBackground", "getWgameInviteLoadAnimWebP", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.ae, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveInteractGameConfig {

    /* renamed from: a, reason: from toString */
    @SerializedName("game_dialog_common_bg")
    private final String gameDialogCommonBackground;

    /* renamed from: b, reason: from toString */
    @SerializedName("game_dialog_lottery_bg")
    private final String gameDialogLotteryBackground;

    /* renamed from: c, reason: from toString */
    @SerializedName("wgame_invite_load_anim")
    private final String wgameInviteLoadAnimWebP;

    public LiveInteractGameConfig() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveInteractGameConfig.class)) {
            return false;
        }
        LiveInteractGameConfig liveInteractGameConfig = (LiveInteractGameConfig) ZeusTransformUtils.preCheckCast(other, LiveInteractGameConfig.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.gameDialogCommonBackground, liveInteractGameConfig.gameDialogCommonBackground) && kotlin.jvm.internal.l.a(this.gameDialogLotteryBackground, liveInteractGameConfig.gameDialogLotteryBackground) && kotlin.jvm.internal.l.a(this.wgameInviteLoadAnimWebP, liveInteractGameConfig.wgameInviteLoadAnimWebP);
    }

    public int hashCode() {
        String str = this.gameDialogCommonBackground;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.gameDialogLotteryBackground;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.wgameInviteLoadAnimWebP;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "LiveInteractGameConfig(gameDialogCommonBackground=" + this.gameDialogCommonBackground + ", gameDialogLotteryBackground=" + this.gameDialogLotteryBackground + ", wgameInviteLoadAnimWebP=" + this.wgameInviteLoadAnimWebP + ")";
    }

    public LiveInteractGameConfig(String str, String str2, String str3) {
        this.gameDialogCommonBackground = str;
        this.gameDialogLotteryBackground = str2;
        this.wgameInviteLoadAnimWebP = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getGameDialogCommonBackground() {
        return this.gameDialogCommonBackground;
    }

    /* renamed from: b, reason: from getter */
    public final String getGameDialogLotteryBackground() {
        return this.gameDialogLotteryBackground;
    }

    public /* synthetic */ LiveInteractGameConfig(String str, String str2, String str3, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_bg_game_dialog.png" : str, (i & 2) != 0 ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_wgameinvite_dialog_top_bg_lottery.png" : str2, (i & 4) != 0 ? "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/wgame_invite_loading.webp" : str3);
    }

    /* renamed from: c, reason: from getter */
    public final String getWgameInviteLoadAnimWebP() {
        return this.wgameInviteLoadAnimWebP;
    }
}
