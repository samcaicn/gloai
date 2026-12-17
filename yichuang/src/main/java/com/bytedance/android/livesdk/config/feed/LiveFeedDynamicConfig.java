package com.bytedance.android.livesdk.config.feed;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003JI\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/config/feed/LiveFeedDynamicConfig;", "", "enable", "", "dynamicOutFlow", "", "Lcom/bytedance/android/livesdk/config/feed/LiveFeedDynamic;", "dynamicInnerFlow", "dynamicDrawer", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDynamicDrawer", "()Ljava/util/List;", "getDynamicInnerFlow", "getDynamicOutFlow", "getEnable", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveFeedDynamicConfig {

    @SerializedName("live_feed_dynamic_drawer")
    private final List<LiveFeedDynamic> dynamicDrawer;

    @SerializedName("live_feed_dynamic_innerflow")
    private final List<LiveFeedDynamic> dynamicInnerFlow;

    @SerializedName("live_feed_dynamic_outflow")
    private final List<LiveFeedDynamic> dynamicOutFlow;

    @SerializedName("enable")
    private final boolean enable;

    public LiveFeedDynamicConfig() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ LiveFeedDynamicConfig copy$default(LiveFeedDynamicConfig liveFeedDynamicConfig, boolean z, List list, List list2, List list3, int i, Object obj) {
        List<LiveFeedDynamic> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<LiveFeedDynamic> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<LiveFeedDynamic> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            z = liveFeedDynamicConfig.enable;
        }
        if ((i & 2) != 0) {
            list4 = liveFeedDynamicConfig.dynamicOutFlow;
        }
        if ((i & 4) != 0) {
            list5 = liveFeedDynamicConfig.dynamicInnerFlow;
        }
        if ((i & 8) != 0) {
            list6 = liveFeedDynamicConfig.dynamicDrawer;
        }
        return liveFeedDynamicConfig.copy(z, list4, list5, list6);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final List<LiveFeedDynamic> component2() {
        return this.dynamicOutFlow;
    }

    public final List<LiveFeedDynamic> component3() {
        return this.dynamicInnerFlow;
    }

    public final List<LiveFeedDynamic> component4() {
        return this.dynamicDrawer;
    }

    public final LiveFeedDynamicConfig copy(boolean enable, List<LiveFeedDynamic> dynamicOutFlow, List<LiveFeedDynamic> dynamicInnerFlow, List<LiveFeedDynamic> dynamicDrawer) {
        return new LiveFeedDynamicConfig(enable, (List) ZeusTransformUtils.wrapperContextForParams(dynamicOutFlow, List.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.wrapperContextForParams(dynamicInnerFlow, List.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.wrapperContextForParams(dynamicDrawer, List.class, "com.byted.broadcast.lite"));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveFeedDynamicConfig.class)) {
            return false;
        }
        LiveFeedDynamicConfig liveFeedDynamicConfig = (LiveFeedDynamicConfig) ZeusTransformUtils.preCheckCast(other, LiveFeedDynamicConfig.class, "com.byted.broadcast.lite");
        return this.enable == liveFeedDynamicConfig.enable && l.a(this.dynamicOutFlow, liveFeedDynamicConfig.dynamicOutFlow) && l.a(this.dynamicInnerFlow, liveFeedDynamicConfig.dynamicInnerFlow) && l.a(this.dynamicDrawer, liveFeedDynamicConfig.dynamicDrawer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.enable;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        List<LiveFeedDynamic> list = this.dynamicOutFlow;
        int hashCode = (i + (list != null ? list.hashCode() : 0)) * 31;
        List<LiveFeedDynamic> list2 = this.dynamicInnerFlow;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<LiveFeedDynamic> list3 = this.dynamicDrawer;
        return hashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "LiveFeedDynamicConfig(enable=" + this.enable + ", dynamicOutFlow=" + this.dynamicOutFlow + ", dynamicInnerFlow=" + this.dynamicInnerFlow + ", dynamicDrawer=" + this.dynamicDrawer + ")";
    }

    public LiveFeedDynamicConfig(boolean z, List<LiveFeedDynamic> list, List<LiveFeedDynamic> list2, List<LiveFeedDynamic> list3) {
        List<LiveFeedDynamic> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<LiveFeedDynamic> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<LiveFeedDynamic> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        this.enable = z;
        this.dynamicOutFlow = list4;
        this.dynamicInnerFlow = list5;
        this.dynamicDrawer = list6;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public /* synthetic */ LiveFeedDynamicConfig(boolean z, List list, List list2, List list3, int i, g gVar) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 4) != 0 ? (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), (i & 8) != 0 ? (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite"));
    }

    public final List<LiveFeedDynamic> getDynamicOutFlow() {
        return this.dynamicOutFlow;
    }

    public final List<LiveFeedDynamic> getDynamicInnerFlow() {
        return this.dynamicInnerFlow;
    }

    public final List<LiveFeedDynamic> getDynamicDrawer() {
        return this.dynamicDrawer;
    }
}
