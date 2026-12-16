package com.bytedance.android.livesdk.config.feed;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/config/feed/LiveFeedDynamic;", "", "enterSource", "", "liveFeedUrl", "canDraw", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getCanDraw", "()Z", "getEnterSource", "()Ljava/lang/String;", "getLiveFeedUrl", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveFeedDynamic {

    @SerializedName("can_draw")
    private final boolean canDraw;

    @SerializedName("enter_source")
    private final String enterSource;

    @SerializedName("live_feed_url")
    private final String liveFeedUrl;

    public LiveFeedDynamic() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ LiveFeedDynamic copy$default(LiveFeedDynamic liveFeedDynamic, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = liveFeedDynamic.enterSource;
        }
        if ((i & 2) != 0) {
            str2 = liveFeedDynamic.liveFeedUrl;
        }
        if ((i & 4) != 0) {
            z = liveFeedDynamic.canDraw;
        }
        return liveFeedDynamic.copy(str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEnterSource() {
        return this.enterSource;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLiveFeedUrl() {
        return this.liveFeedUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCanDraw() {
        return this.canDraw;
    }

    public final LiveFeedDynamic copy(String enterSource, String liveFeedUrl, boolean canDraw) {
        return new LiveFeedDynamic(enterSource, liveFeedUrl, canDraw);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveFeedDynamic.class)) {
            return false;
        }
        LiveFeedDynamic liveFeedDynamic = (LiveFeedDynamic) ZeusTransformUtils.preCheckCast(other, LiveFeedDynamic.class, "com.byted.broadcast.lite");
        return l.a(this.enterSource, liveFeedDynamic.enterSource) && l.a(this.liveFeedUrl, liveFeedDynamic.liveFeedUrl) && this.canDraw == liveFeedDynamic.canDraw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.enterSource;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.liveFeedUrl;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.canDraw;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "LiveFeedDynamic(enterSource=" + this.enterSource + ", liveFeedUrl=" + this.liveFeedUrl + ", canDraw=" + this.canDraw + ")";
    }

    public LiveFeedDynamic(String str, String str2, boolean z) {
        this.enterSource = str;
        this.liveFeedUrl = str2;
        this.canDraw = z;
    }

    public final String getEnterSource() {
        return this.enterSource;
    }

    public final String getLiveFeedUrl() {
        return this.liveFeedUrl;
    }

    public /* synthetic */ LiveFeedDynamic(String str, String str2, boolean z, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? true : z);
    }

    public final boolean getCanDraw() {
        return this.canDraw;
    }
}
