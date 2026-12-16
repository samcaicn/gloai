package com.bytedance.android.live.recharge.period.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PeriodCardResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "", "cards", "", "Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "extra", "Lcom/bytedance/android/live/recharge/period/model/Extra;", "(Ljava/util/List;Lcom/bytedance/android/live/recharge/period/model/Extra;)V", "getCards", "()Ljava/util/List;", "setCards", "(Ljava/util/List;)V", "getExtra", "()Lcom/bytedance/android/live/recharge/period/model/Extra;", "setExtra", "(Lcom/bytedance/android/live/recharge/period/model/Extra;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.b.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PeriodCardResult {

    /* renamed from: a, reason: from toString */
    @SerializedName("cards")
    private List<SingleCardInfo> cards;

    /* renamed from: b, reason: from toString */
    @SerializedName("extra")
    private Extra extra;

    /* JADX WARN: Multi-variable type inference failed */
    public PeriodCardResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PeriodCardResult.class)) {
            return false;
        }
        PeriodCardResult periodCardResult = (PeriodCardResult) ZeusTransformUtils.preCheckCast(other, PeriodCardResult.class, "com.byted.broadcast.lite");
        return l.a(this.cards, periodCardResult.cards) && l.a(this.extra, periodCardResult.extra);
    }

    public int hashCode() {
        List<SingleCardInfo> list = this.cards;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        Extra extra = this.extra;
        return hashCode + (extra != null ? extra.hashCode() : 0);
    }

    public String toString() {
        return "PeriodCardResult(cards=" + this.cards + ", extra=" + this.extra + ")";
    }

    public PeriodCardResult(List<SingleCardInfo> list, Extra extra) {
        this.cards = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.extra = extra;
    }

    public /* synthetic */ PeriodCardResult(List list, Extra extra, int i, g gVar) {
        this((i & 1) != 0 ? (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (Extra) ZeusTransformUtils.preCheckCast((Object) null, Extra.class, "com.byted.broadcast.lite") : extra);
    }

    public final List<SingleCardInfo> a() {
        return this.cards;
    }

    /* renamed from: b, reason: from getter */
    public final Extra getExtra() {
        return this.extra;
    }
}
