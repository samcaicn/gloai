package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GuideBarResponseItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0013JL\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/GuideBarThresholdConfig;", "", "dailyShowLimit", "", "minShowInterval", "", "totalShowLimit", "newUserProtectionSecond", "enterRoomWaitSecond", "tobAuthHasPrivacyPolicy", "", "(IJIJJLjava/lang/Boolean;)V", "getDailyShowLimit", "()I", "getEnterRoomWaitSecond", "()J", "getMinShowInterval", "getNewUserProtectionSecond", "getTobAuthHasPrivacyPolicy", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTotalShowLimit", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IJIJJLjava/lang/Boolean;)Lcom/bytedance/android/livesdk/chatroom/model/GuideBarThresholdConfig;", "equals", "other", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.u, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class GuideBarThresholdConfig {

    /* renamed from: a, reason: from toString */
    @SerializedName("daily_show_limit")
    private final int dailyShowLimit;

    /* renamed from: b, reason: from toString */
    @SerializedName("min_show_interval")
    private final long minShowInterval;

    /* renamed from: c, reason: from toString */
    @SerializedName("total_show_limit")
    private final int totalShowLimit;

    /* renamed from: d, reason: from toString */
    @SerializedName("new_user_protection_second")
    private final long newUserProtectionSecond;

    /* renamed from: e, reason: from toString */
    @SerializedName("enter_room_wait_second")
    private final long enterRoomWaitSecond;

    /* renamed from: f, reason: from toString */
    @SerializedName("tob_auth_has_privacy_policy")
    private final Boolean tobAuthHasPrivacyPolicy;

    public GuideBarThresholdConfig() {
        this(0, 0L, 0, 0L, 0L, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GuideBarThresholdConfig.class)) {
            return false;
        }
        GuideBarThresholdConfig guideBarThresholdConfig = (GuideBarThresholdConfig) ZeusTransformUtils.preCheckCast(other, GuideBarThresholdConfig.class, "com.byted.broadcast.lite");
        return this.dailyShowLimit == guideBarThresholdConfig.dailyShowLimit && this.minShowInterval == guideBarThresholdConfig.minShowInterval && this.totalShowLimit == guideBarThresholdConfig.totalShowLimit && this.newUserProtectionSecond == guideBarThresholdConfig.newUserProtectionSecond && this.enterRoomWaitSecond == guideBarThresholdConfig.enterRoomWaitSecond && kotlin.jvm.internal.l.a(this.tobAuthHasPrivacyPolicy, guideBarThresholdConfig.tobAuthHasPrivacyPolicy);
    }

    public int hashCode() {
        int hashCode = ((((((((this.dailyShowLimit * 31) + hashCode.hashCode(this.minShowInterval)) * 31) + this.totalShowLimit) * 31) + hashCode.hashCode(this.newUserProtectionSecond)) * 31) + hashCode.hashCode(this.enterRoomWaitSecond)) * 31;
        Boolean bool = this.tobAuthHasPrivacyPolicy;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "GuideBarThresholdConfig(dailyShowLimit=" + this.dailyShowLimit + ", minShowInterval=" + this.minShowInterval + ", totalShowLimit=" + this.totalShowLimit + ", newUserProtectionSecond=" + this.newUserProtectionSecond + ", enterRoomWaitSecond=" + this.enterRoomWaitSecond + ", tobAuthHasPrivacyPolicy=" + this.tobAuthHasPrivacyPolicy + ")";
    }

    public GuideBarThresholdConfig(int i, long j, int i2, long j2, long j3, Boolean bool) {
        this.dailyShowLimit = i;
        this.minShowInterval = j;
        this.totalShowLimit = i2;
        this.newUserProtectionSecond = j2;
        this.enterRoomWaitSecond = j3;
        this.tobAuthHasPrivacyPolicy = bool;
    }

    /* renamed from: a, reason: from getter */
    public final int getDailyShowLimit() {
        return this.dailyShowLimit;
    }

    /* renamed from: b, reason: from getter */
    public final long getMinShowInterval() {
        return this.minShowInterval;
    }

    /* renamed from: c, reason: from getter */
    public final int getTotalShowLimit() {
        return this.totalShowLimit;
    }

    /* renamed from: d, reason: from getter */
    public final long getNewUserProtectionSecond() {
        return this.newUserProtectionSecond;
    }

    /* renamed from: e, reason: from getter */
    public final long getEnterRoomWaitSecond() {
        return this.enterRoomWaitSecond;
    }

    public /* synthetic */ GuideBarThresholdConfig(int i, long j, int i2, long j2, long j3, Boolean bool, int i3, kotlin.jvm.internal.g gVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0L : j, (i3 & 4) == 0 ? i2 : 0, (i3 & 8) != 0 ? 0L : j2, (i3 & 16) == 0 ? j3 : 0L, (i3 & 32) != 0 ? true : bool);
    }

    /* renamed from: f, reason: from getter */
    public final Boolean getTobAuthHasPrivacyPolicy() {
        return this.tobAuthHasPrivacyPolicy;
    }
}
