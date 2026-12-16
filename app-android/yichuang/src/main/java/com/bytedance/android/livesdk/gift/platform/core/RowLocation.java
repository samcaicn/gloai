package com.bytedance.android.livesdk.gift.platform.core;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GiftContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/RowLocation;", "", "startRowLocation", "", "endRowLocation", "(II)V", "getEndRowLocation", "()I", "getStartRowLocation", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.j, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class RowLocation {

    /* renamed from: a, reason: from toString */
    private final int startRowLocation;

    /* renamed from: b, reason: from toString */
    private final int endRowLocation;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RowLocation.class)) {
            return false;
        }
        RowLocation rowLocation = (RowLocation) ZeusTransformUtils.preCheckCast(other, RowLocation.class, "com.byted.broadcast.lite");
        return this.startRowLocation == rowLocation.startRowLocation && this.endRowLocation == rowLocation.endRowLocation;
    }

    public int hashCode() {
        return (this.startRowLocation * 31) + this.endRowLocation;
    }

    public String toString() {
        return "RowLocation(startRowLocation=" + this.startRowLocation + ", endRowLocation=" + this.endRowLocation + ")";
    }

    public RowLocation(int i, int i2) {
        this.startRowLocation = i;
        this.endRowLocation = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getStartRowLocation() {
        return this.startRowLocation;
    }

    /* renamed from: b, reason: from getter */
    public final int getEndRowLocation() {
        return this.endRowLocation;
    }
}
