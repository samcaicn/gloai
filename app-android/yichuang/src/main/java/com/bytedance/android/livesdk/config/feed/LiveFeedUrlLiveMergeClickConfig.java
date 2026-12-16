package com.bytedance.android.livesdk.config.feed;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/config/feed/LiveFeedUrlLiveMergeClickConfig;", "", "iconUrl", "", "liveFeedUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getIconUrl", "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "getLiveFeedUrl", "setLiveFeedUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveFeedUrlLiveMergeClickConfig {

    @SerializedName("icon_url")
    private String iconUrl;

    @SerializedName("live_feed_url")
    private String liveFeedUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveFeedUrlLiveMergeClickConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.config.feed.LiveFeedUrlLiveMergeClickConfig.<init>():void");
    }

    public static /* synthetic */ LiveFeedUrlLiveMergeClickConfig copy$default(LiveFeedUrlLiveMergeClickConfig liveFeedUrlLiveMergeClickConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = liveFeedUrlLiveMergeClickConfig.iconUrl;
        }
        if ((i & 2) != 0) {
            str2 = liveFeedUrlLiveMergeClickConfig.liveFeedUrl;
        }
        return liveFeedUrlLiveMergeClickConfig.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLiveFeedUrl() {
        return this.liveFeedUrl;
    }

    public final LiveFeedUrlLiveMergeClickConfig copy(String iconUrl, String liveFeedUrl) {
        return new LiveFeedUrlLiveMergeClickConfig(iconUrl, liveFeedUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveFeedUrlLiveMergeClickConfig.class)) {
            return false;
        }
        LiveFeedUrlLiveMergeClickConfig liveFeedUrlLiveMergeClickConfig = (LiveFeedUrlLiveMergeClickConfig) ZeusTransformUtils.preCheckCast(other, LiveFeedUrlLiveMergeClickConfig.class, "com.byted.broadcast.lite");
        return l.a(this.iconUrl, liveFeedUrlLiveMergeClickConfig.iconUrl) && l.a(this.liveFeedUrl, liveFeedUrlLiveMergeClickConfig.liveFeedUrl);
    }

    public int hashCode() {
        String str = this.iconUrl;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.liveFeedUrl;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LiveFeedUrlLiveMergeClickConfig(iconUrl=" + this.iconUrl + ", liveFeedUrl=" + this.liveFeedUrl + ")";
    }

    public LiveFeedUrlLiveMergeClickConfig(String str, String str2) {
        this.iconUrl = str;
        this.liveFeedUrl = str2;
    }

    public /* synthetic */ LiveFeedUrlLiveMergeClickConfig(String str, String str2, int i, g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2);
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final String getLiveFeedUrl() {
        return this.liveFeedUrl;
    }

    public final void setLiveFeedUrl(String str) {
        this.liveFeedUrl = str;
    }
}
