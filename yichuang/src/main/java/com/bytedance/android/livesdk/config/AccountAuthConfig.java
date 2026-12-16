package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AccountAuthConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/config/AccountAuthConfig;", "", "()V", "centerAuthHint", "", "getCenterAuthHint", "()Ljava/lang/String;", "setCenterAuthHint", "(Ljava/lang/String;)V", "centerAuthHintWithCoin", "getCenterAuthHintWithCoin", "setCenterAuthHintWithCoin", "enterRoomForceAuthHint", "getEnterRoomForceAuthHint", "setEnterRoomForceAuthHint", "enterRoomLinkPrivacyPolicy", "getEnterRoomLinkPrivacyPolicy", "setEnterRoomLinkPrivacyPolicy", "enterRoomLinkUserAgreement", "getEnterRoomLinkUserAgreement", "setEnterRoomLinkUserAgreement", "showTime", "", "getShowTime", "()I", "setShowTime", "(I)V", "topAuthHint", "getTopAuthHint", "setTopAuthHint", "topAuthHintWithCoin", "getTopAuthHintWithCoin", "setTopAuthHintWithCoin", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AccountAuthConfig {

    @SerializedName("ttlite_top_auth_hint")
    private String a = "快授权与主播互动吧！主播在期待你的互动呢！";

    @SerializedName("ttlite_top_auth_hint_with_coin")
    private String b = "在直播间进行互动，获得1500金币福利哦！";

    @SerializedName("ttlite_center_auth_hint")
    private String c = "授权才能让你观看直播哦！主播正期待你的加入呢！";

    @SerializedName("ttlite_center_auth_hint_with_coin")
    private String d = "授权直播间能够获金币福利，也能观看直播啦！";

    @SerializedName("ttlite_top_auth_show_time")
    private int e = 1;

    @SerializedName("ttlite_center_auth_hint_enter_room_force")
    private String f = "本平台内接入的抖音直播服务由抖音提供，进入本服务代表您同意抖音隐私政策和用户服务协议。在使用服务过程中，抖音将获取、展示您的身份信息，并将同步您在抖音消费及互动信息至%s，以便查询";

    @SerializedName("ttlite_center_auth_link_user_agreement")
    private String g = "https://aweme.snssdk.com/draft/douyin_agreement/agreements.html?rifle_mega_object_id=23410089-15e3-4f53-8977-bb1bae4105e5&font_scale=1.0&no_title=1";

    @SerializedName("ttlite_center_auth_link_privacy_policy")
    private String h = "https://aweme.snssdk.com/draft/douyin_agreement/privacy.html?no_title=1";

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
    public final String getG() {
        return this.g;
    }

    /* renamed from: f, reason: from getter */
    public final String getH() {
        return this.h;
    }
}
