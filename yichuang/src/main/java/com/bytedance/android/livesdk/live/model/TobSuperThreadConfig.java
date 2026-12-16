package com.bytedance.android.livesdk.live.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TobSuperThreadConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/live/model/TobSuperThreadConfig;", "", "enable", "", "corePoolSize", "", "maxPoolSize", "interval", "delayTime", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCorePoolSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDelayTime", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInterval", "getMaxPoolSize", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/bytedance/android/livesdk/live/model/TobSuperThreadConfig;", "equals", "other", "hashCode", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.live.model.g, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class TobSuperThreadConfig {

    /* renamed from: a, reason: from toString */
    @SerializedName("enable")
    private final Boolean enable;

    /* renamed from: b, reason: from toString */
    @SerializedName("corePoolSize")
    private final Integer corePoolSize;

    /* renamed from: c, reason: from toString */
    @SerializedName("maxPoolSize")
    private final Integer maxPoolSize;

    /* renamed from: d, reason: from toString */
    @SerializedName("interval")
    private final Integer interval;

    /* renamed from: e, reason: from toString */
    @SerializedName("delayTime")
    private final Integer delayTime;

    public TobSuperThreadConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, TobSuperThreadConfig.class)) {
            return false;
        }
        TobSuperThreadConfig tobSuperThreadConfig = (TobSuperThreadConfig) ZeusTransformUtils.preCheckCast(other, TobSuperThreadConfig.class, "com.byted.broadcast.lite");
        return l.a(this.enable, tobSuperThreadConfig.enable) && l.a(this.corePoolSize, tobSuperThreadConfig.corePoolSize) && l.a(this.maxPoolSize, tobSuperThreadConfig.maxPoolSize) && l.a(this.interval, tobSuperThreadConfig.interval) && l.a(this.delayTime, tobSuperThreadConfig.delayTime);
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int hashCode = (bool != null ? bool.hashCode() : 0) * 31;
        Integer num = this.corePoolSize;
        int hashCode2 = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.maxPoolSize;
        int hashCode3 = (hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.interval;
        int hashCode4 = (hashCode3 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.delayTime;
        return hashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "TobSuperThreadConfig(enable=" + this.enable + ", corePoolSize=" + this.corePoolSize + ", maxPoolSize=" + this.maxPoolSize + ", interval=" + this.interval + ", delayTime=" + this.delayTime + ")";
    }

    public TobSuperThreadConfig(Boolean bool, Integer num, Integer num2, Integer num3, Integer num4) {
        this.enable = bool;
        this.corePoolSize = num;
        this.maxPoolSize = num2;
        this.interval = num3;
        this.delayTime = num4;
    }

    public /* synthetic */ TobSuperThreadConfig(Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? true : bool, (i & 2) != 0 ? 30 : num, (i & 4) != 0 ? 50 : num2, (i & 8) != 0 ? 100 : num3, (i & 16) != 0 ? 0 : num4);
    }
}
