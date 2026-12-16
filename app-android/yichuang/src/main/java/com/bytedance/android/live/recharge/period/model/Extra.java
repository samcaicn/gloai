package com.bytedance.android.live.recharge.period.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PeriodCardResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/recharge/period/model/Extra;", "", "totalRestCount", "", "remainTimeMillisecond", "beforeBuyBanner", "Lcom/bytedance/android/live/recharge/period/model/BeforeBuyBanner;", "(IILcom/bytedance/android/live/recharge/period/model/BeforeBuyBanner;)V", "getBeforeBuyBanner", "()Lcom/bytedance/android/live/recharge/period/model/BeforeBuyBanner;", "setBeforeBuyBanner", "(Lcom/bytedance/android/live/recharge/period/model/BeforeBuyBanner;)V", "getRemainTimeMillisecond", "()I", "setRemainTimeMillisecond", "(I)V", "getTotalRestCount", "setTotalRestCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.b.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class Extra {

    /* renamed from: a, reason: from toString */
    @SerializedName("total_remain_count")
    private int totalRestCount;

    /* renamed from: b, reason: from toString */
    @SerializedName("remain_time_millisecond")
    private int remainTimeMillisecond;

    /* renamed from: c, reason: from toString */
    @SerializedName("before_buy_banner")
    private BeforeBuyBanner beforeBuyBanner;

    public Extra() {
        this(0, 0, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, Extra.class)) {
            return false;
        }
        Extra extra = (Extra) ZeusTransformUtils.preCheckCast(other, Extra.class, "com.byted.broadcast.lite");
        return this.totalRestCount == extra.totalRestCount && this.remainTimeMillisecond == extra.remainTimeMillisecond && l.a(this.beforeBuyBanner, extra.beforeBuyBanner);
    }

    public int hashCode() {
        int i = ((this.totalRestCount * 31) + this.remainTimeMillisecond) * 31;
        BeforeBuyBanner beforeBuyBanner = this.beforeBuyBanner;
        return i + (beforeBuyBanner != null ? beforeBuyBanner.hashCode() : 0);
    }

    public String toString() {
        return "Extra(totalRestCount=" + this.totalRestCount + ", remainTimeMillisecond=" + this.remainTimeMillisecond + ", beforeBuyBanner=" + this.beforeBuyBanner + ")";
    }

    public Extra(int i, int i2, BeforeBuyBanner beforeBuyBanner) {
        this.totalRestCount = i;
        this.remainTimeMillisecond = i2;
        this.beforeBuyBanner = beforeBuyBanner;
    }

    /* renamed from: a, reason: from getter */
    public final int getTotalRestCount() {
        return this.totalRestCount;
    }

    /* renamed from: b, reason: from getter */
    public final int getRemainTimeMillisecond() {
        return this.remainTimeMillisecond;
    }

    public /* synthetic */ Extra(int i, int i2, BeforeBuyBanner beforeBuyBanner, int i3, g gVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? (BeforeBuyBanner) ZeusTransformUtils.preCheckCast((Object) null, BeforeBuyBanner.class, "com.byted.broadcast.lite") : beforeBuyBanner);
    }

    /* renamed from: c, reason: from getter */
    public final BeforeBuyBanner getBeforeBuyBanner() {
        return this.beforeBuyBanner;
    }
}
