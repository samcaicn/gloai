package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LiveGiftRelayConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveGiftRelayConfig;", "", "()V", "giftRelayDoublePrizeRes", "", "getGiftRelayDoublePrizeRes", "()Ljava/lang/String;", "setGiftRelayDoublePrizeRes", "(Ljava/lang/String;)V", "giftRelayFreezeRes", "getGiftRelayFreezeRes", "setGiftRelayFreezeRes", "giftRelayLoadingRes", "getGiftRelayLoadingRes", "setGiftRelayLoadingRes", "giftRelayStarRes", "getGiftRelayStarRes", "setGiftRelayStarRes", "giftRelaySweepRes", "getGiftRelaySweepRes", "setGiftRelaySweepRes", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.ac, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftRelayConfig {

    @SerializedName("gift_relay_loading_res")
    private String a = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/giftrelay_loading.webp";

    @SerializedName("gift_relay_sweep_res")
    private String b = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/giftrelay_sweep.webp";

    @SerializedName("gift_relay_double_prize_res")
    private String c = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/giftrelay_double_prize.webp";

    @SerializedName("gift_relay_freeze_res")
    private String d = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/giftrelay_freeze.webp";

    @SerializedName("gift_relay_star_res")
    private String e = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/giftrelay_star.webp";
}
