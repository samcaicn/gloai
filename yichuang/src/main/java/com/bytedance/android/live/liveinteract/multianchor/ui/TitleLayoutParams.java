package com.bytedance.android.live.liveinteract.multianchor.ui;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorWindowManger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/TitleLayoutParams;", "", "isFloat", "", "floatDistanceFromBase", "", "backgroundResId", "(ZILjava/lang/Integer;)V", "getBackgroundResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFloatDistanceFromBase", "()I", "()Z", "component1", "component2", "component3", "copy", "(ZILjava/lang/Integer;)Lcom/bytedance/android/live/liveinteract/multianchor/ui/TitleLayoutParams;", "equals", "other", "hashCode", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.i, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class TitleLayoutParams {

    /* renamed from: a, reason: from toString */
    private final boolean isFloat;

    /* renamed from: b, reason: from toString */
    private final int floatDistanceFromBase;

    /* renamed from: c, reason: from toString */
    private final Integer backgroundResId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, TitleLayoutParams.class)) {
            return false;
        }
        TitleLayoutParams titleLayoutParams = (TitleLayoutParams) ZeusTransformUtils.preCheckCast(other, TitleLayoutParams.class, "com.byted.broadcast.lite");
        return this.isFloat == titleLayoutParams.isFloat && this.floatDistanceFromBase == titleLayoutParams.floatDistanceFromBase && l.a(this.backgroundResId, titleLayoutParams.backgroundResId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.isFloat;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = ((r0 * 31) + this.floatDistanceFromBase) * 31;
        Integer num = this.backgroundResId;
        return i + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "TitleLayoutParams(isFloat=" + this.isFloat + ", floatDistanceFromBase=" + this.floatDistanceFromBase + ", backgroundResId=" + this.backgroundResId + ")";
    }

    public TitleLayoutParams(boolean z, int i, Integer num) {
        this.isFloat = z;
        this.floatDistanceFromBase = i;
        this.backgroundResId = num;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getIsFloat() {
        return this.isFloat;
    }

    /* renamed from: b, reason: from getter */
    public final int getFloatDistanceFromBase() {
        return this.floatDistanceFromBase;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getBackgroundResId() {
        return this.backgroundResId;
    }
}
