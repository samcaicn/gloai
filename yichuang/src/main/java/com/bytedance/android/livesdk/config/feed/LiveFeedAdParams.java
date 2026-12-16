package com.bytedance.android.livesdk.config.feed;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedAdParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/config/feed/LiveFeedAdParams;", "", "adId", "", "creativeId", "logExtra", "liveSDKInfoExtra", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdId", "()Ljava/lang/String;", "getCreativeId", "getLiveSDKInfoExtra", "getLogExtra", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveFeedAdParams {

    @SerializedName("ad_id")
    private final String adId;

    @SerializedName("creative_id")
    private final String creativeId;

    @SerializedName("live_sdk_info_extra")
    private final String liveSDKInfoExtra;

    @SerializedName("log_extra")
    private final String logExtra;

    public LiveFeedAdParams() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ LiveFeedAdParams copy$default(LiveFeedAdParams liveFeedAdParams, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = liveFeedAdParams.adId;
        }
        if ((i & 2) != 0) {
            str2 = liveFeedAdParams.creativeId;
        }
        if ((i & 4) != 0) {
            str3 = liveFeedAdParams.logExtra;
        }
        if ((i & 8) != 0) {
            str4 = liveFeedAdParams.liveSDKInfoExtra;
        }
        return liveFeedAdParams.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLogExtra() {
        return this.logExtra;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLiveSDKInfoExtra() {
        return this.liveSDKInfoExtra;
    }

    public final LiveFeedAdParams copy(String adId, String creativeId, String logExtra, String liveSDKInfoExtra) {
        return new LiveFeedAdParams(adId, creativeId, logExtra, liveSDKInfoExtra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveFeedAdParams.class)) {
            return false;
        }
        LiveFeedAdParams liveFeedAdParams = (LiveFeedAdParams) ZeusTransformUtils.preCheckCast(other, LiveFeedAdParams.class, "com.byted.broadcast.lite");
        return l.a(this.adId, liveFeedAdParams.adId) && l.a(this.creativeId, liveFeedAdParams.creativeId) && l.a(this.logExtra, liveFeedAdParams.logExtra) && l.a(this.liveSDKInfoExtra, liveFeedAdParams.liveSDKInfoExtra);
    }

    public int hashCode() {
        String str = this.adId;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.creativeId;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.logExtra;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.liveSDKInfoExtra;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "LiveFeedAdParams(adId=" + this.adId + ", creativeId=" + this.creativeId + ", logExtra=" + this.logExtra + ", liveSDKInfoExtra=" + this.liveSDKInfoExtra + ")";
    }

    public LiveFeedAdParams(String str, String str2, String str3, String str4) {
        this.adId = str;
        this.creativeId = str2;
        this.logExtra = str3;
        this.liveSDKInfoExtra = str4;
    }

    public final String getAdId() {
        return this.adId;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public /* synthetic */ LiveFeedAdParams(String str, String str2, String str3, String str4, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public final String getLiveSDKInfoExtra() {
        return this.liveSDKInfoExtra;
    }
}
