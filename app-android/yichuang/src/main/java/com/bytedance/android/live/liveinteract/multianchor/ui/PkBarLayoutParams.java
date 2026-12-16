package com.bytedance.android.live.liveinteract.multianchor.ui;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MultiAnchorWindowManger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/PkBarLayoutParams;", "", "width", "", "height", "isFloat", "", "wholeHeight", "redBlueBarHeight", "floatDistanceFromBase", "(IIZIII)V", "getFloatDistanceFromBase", "()I", "getHeight", "()Z", "getRedBlueBarHeight", "getWholeHeight", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.h, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PkBarLayoutParams {

    /* renamed from: a, reason: from toString */
    private final int width;

    /* renamed from: b, reason: from toString */
    private final int height;

    /* renamed from: c, reason: from toString */
    private final boolean isFloat;

    /* renamed from: d, reason: from toString */
    private final int wholeHeight;

    /* renamed from: e, reason: from toString */
    private final int redBlueBarHeight;

    /* renamed from: f, reason: from toString */
    private final int floatDistanceFromBase;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PkBarLayoutParams.class)) {
            return false;
        }
        PkBarLayoutParams pkBarLayoutParams = (PkBarLayoutParams) ZeusTransformUtils.preCheckCast(other, PkBarLayoutParams.class, "com.byted.broadcast.lite");
        return this.width == pkBarLayoutParams.width && this.height == pkBarLayoutParams.height && this.isFloat == pkBarLayoutParams.isFloat && this.wholeHeight == pkBarLayoutParams.wholeHeight && this.redBlueBarHeight == pkBarLayoutParams.redBlueBarHeight && this.floatDistanceFromBase == pkBarLayoutParams.floatDistanceFromBase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = ((this.width * 31) + this.height) * 31;
        boolean z = this.isFloat;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return ((((((i + i2) * 31) + this.wholeHeight) * 31) + this.redBlueBarHeight) * 31) + this.floatDistanceFromBase;
    }

    public String toString() {
        return "PkBarLayoutParams(width=" + this.width + ", height=" + this.height + ", isFloat=" + this.isFloat + ", wholeHeight=" + this.wholeHeight + ", redBlueBarHeight=" + this.redBlueBarHeight + ", floatDistanceFromBase=" + this.floatDistanceFromBase + ")";
    }

    /* renamed from: a, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* renamed from: b, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsFloat() {
        return this.isFloat;
    }

    /* renamed from: d, reason: from getter */
    public final int getWholeHeight() {
        return this.wholeHeight;
    }

    /* renamed from: e, reason: from getter */
    public final int getRedBlueBarHeight() {
        return this.redBlueBarHeight;
    }

    /* renamed from: f, reason: from getter */
    public final int getFloatDistanceFromBase() {
        return this.floatDistanceFromBase;
    }
}
