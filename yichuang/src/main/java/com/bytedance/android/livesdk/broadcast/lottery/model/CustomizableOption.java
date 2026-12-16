package com.bytedance.android.livesdk.broadcast.lottery.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LotteryConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/CustomizableOption;", "", "fixedOptions", "", "", "upperLimit", "lowerLimit", "supportCustomInput", "", "(Ljava/util/List;JJZ)V", "getFixedOptions", "()Ljava/util/List;", "getLowerLimit", "()J", "getSupportCustomInput", "()Z", "getUpperLimit", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.b.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class CustomizableOption {

    /* renamed from: a, reason: from toString */
    @SerializedName("fixed_option")
    private final List<Long> fixedOptions;

    /* renamed from: b, reason: from toString */
    @SerializedName("upper_limit")
    private final long upperLimit;

    /* renamed from: c, reason: from toString */
    @SerializedName("lower_limit")
    private final long lowerLimit;

    /* renamed from: d, reason: from toString */
    @SerializedName("support_custom_input")
    private final boolean supportCustomInput;

    public CustomizableOption() {
        this(null, 0L, 0L, false, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, CustomizableOption.class)) {
            return false;
        }
        CustomizableOption customizableOption = (CustomizableOption) ZeusTransformUtils.preCheckCast(other, CustomizableOption.class, "com.byted.broadcast.lite");
        return l.a(this.fixedOptions, customizableOption.fixedOptions) && this.upperLimit == customizableOption.upperLimit && this.lowerLimit == customizableOption.lowerLimit && this.supportCustomInput == customizableOption.supportCustomInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        List<Long> list = this.fixedOptions;
        int hashCode = (((((list != null ? list.hashCode() : 0) * 31) + hashCode.hashCode(this.upperLimit)) * 31) + hashCode.hashCode(this.lowerLimit)) * 31;
        boolean z = this.supportCustomInput;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        return "CustomizableOption(fixedOptions=" + this.fixedOptions + ", upperLimit=" + this.upperLimit + ", lowerLimit=" + this.lowerLimit + ", supportCustomInput=" + this.supportCustomInput + ")";
    }

    public CustomizableOption(List<Long> list, long j, long j2, boolean z) {
        List<Long> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "fixedOptions");
        this.fixedOptions = list2;
        this.upperLimit = j;
        this.lowerLimit = j2;
        this.supportCustomInput = z;
    }

    public /* synthetic */ CustomizableOption(List list, long j, long j2, boolean z, int i, g gVar) {
        this((i & 1) != 0 ? s.a() : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? 0L : j, (i & 4) == 0 ? j2 : 0L, (i & 8) != 0 ? false : z);
    }

    public final List<Long> a() {
        return this.fixedOptions;
    }

    /* renamed from: b, reason: from getter */
    public final long getUpperLimit() {
        return this.upperLimit;
    }

    /* renamed from: c, reason: from getter */
    public final long getLowerLimit() {
        return this.lowerLimit;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSupportCustomInput() {
        return this.supportCustomInput;
    }
}
