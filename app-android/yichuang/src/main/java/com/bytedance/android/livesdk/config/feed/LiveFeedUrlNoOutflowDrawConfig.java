package com.bytedance.android.livesdk.config.feed;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/config/feed/LiveFeedUrlNoOutflowDrawConfig;", "", "liveMerge", "", "liveMergeTask", "liveFeedUrlAd", "liveFeedUrlOthersHomepage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLiveFeedUrlAd", "()Ljava/lang/String;", "setLiveFeedUrlAd", "(Ljava/lang/String;)V", "getLiveFeedUrlOthersHomepage", "setLiveFeedUrlOthersHomepage", "getLiveMerge", "setLiveMerge", "getLiveMergeTask", "setLiveMergeTask", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveFeedUrlNoOutflowDrawConfig {

    @SerializedName("live_feed_url_ad")
    private String liveFeedUrlAd;

    @SerializedName("live_feed_url_others_homepage")
    private String liveFeedUrlOthersHomepage;

    @SerializedName("live_merge")
    private String liveMerge;

    @SerializedName("live_merge_task")
    private String liveMergeTask;

    public LiveFeedUrlNoOutflowDrawConfig() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ LiveFeedUrlNoOutflowDrawConfig copy$default(LiveFeedUrlNoOutflowDrawConfig liveFeedUrlNoOutflowDrawConfig, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = liveFeedUrlNoOutflowDrawConfig.liveMerge;
        }
        if ((i & 2) != 0) {
            str2 = liveFeedUrlNoOutflowDrawConfig.liveMergeTask;
        }
        if ((i & 4) != 0) {
            str3 = liveFeedUrlNoOutflowDrawConfig.liveFeedUrlAd;
        }
        if ((i & 8) != 0) {
            str4 = liveFeedUrlNoOutflowDrawConfig.liveFeedUrlOthersHomepage;
        }
        return liveFeedUrlNoOutflowDrawConfig.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLiveMerge() {
        return this.liveMerge;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLiveMergeTask() {
        return this.liveMergeTask;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLiveFeedUrlAd() {
        return this.liveFeedUrlAd;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLiveFeedUrlOthersHomepage() {
        return this.liveFeedUrlOthersHomepage;
    }

    public final LiveFeedUrlNoOutflowDrawConfig copy(String liveMerge, String liveMergeTask, String liveFeedUrlAd, String liveFeedUrlOthersHomepage) {
        return new LiveFeedUrlNoOutflowDrawConfig(liveMerge, liveMergeTask, liveFeedUrlAd, liveFeedUrlOthersHomepage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveFeedUrlNoOutflowDrawConfig.class)) {
            return false;
        }
        LiveFeedUrlNoOutflowDrawConfig liveFeedUrlNoOutflowDrawConfig = (LiveFeedUrlNoOutflowDrawConfig) ZeusTransformUtils.preCheckCast(other, LiveFeedUrlNoOutflowDrawConfig.class, "com.byted.broadcast.lite");
        return l.a(this.liveMerge, liveFeedUrlNoOutflowDrawConfig.liveMerge) && l.a(this.liveMergeTask, liveFeedUrlNoOutflowDrawConfig.liveMergeTask) && l.a(this.liveFeedUrlAd, liveFeedUrlNoOutflowDrawConfig.liveFeedUrlAd) && l.a(this.liveFeedUrlOthersHomepage, liveFeedUrlNoOutflowDrawConfig.liveFeedUrlOthersHomepage);
    }

    public int hashCode() {
        String str = this.liveMerge;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.liveMergeTask;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.liveFeedUrlAd;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.liveFeedUrlOthersHomepage;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "LiveFeedUrlNoOutflowDrawConfig(liveMerge=" + this.liveMerge + ", liveMergeTask=" + this.liveMergeTask + ", liveFeedUrlAd=" + this.liveFeedUrlAd + ", liveFeedUrlOthersHomepage=" + this.liveFeedUrlOthersHomepage + ")";
    }

    public LiveFeedUrlNoOutflowDrawConfig(String str, String str2, String str3, String str4) {
        this.liveMerge = str;
        this.liveMergeTask = str2;
        this.liveFeedUrlAd = str3;
        this.liveFeedUrlOthersHomepage = str4;
    }

    public /* synthetic */ LiveFeedUrlNoOutflowDrawConfig(String str, String str2, String str3, String str4, int i, g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2, (i & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3, (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str4);
    }

    public final String getLiveMerge() {
        return this.liveMerge;
    }

    public final void setLiveMerge(String str) {
        this.liveMerge = str;
    }

    public final String getLiveMergeTask() {
        return this.liveMergeTask;
    }

    public final void setLiveMergeTask(String str) {
        this.liveMergeTask = str;
    }

    public final String getLiveFeedUrlAd() {
        return this.liveFeedUrlAd;
    }

    public final void setLiveFeedUrlAd(String str) {
        this.liveFeedUrlAd = str;
    }

    public final String getLiveFeedUrlOthersHomepage() {
        return this.liveFeedUrlOthersHomepage;
    }

    public final void setLiveFeedUrlOthersHomepage(String str) {
        this.liveFeedUrlOthersHomepage = str;
    }
}
