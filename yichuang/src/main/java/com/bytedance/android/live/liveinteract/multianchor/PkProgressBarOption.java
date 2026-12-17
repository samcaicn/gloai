package com.bytedance.android.live.liveinteract.multianchor;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IMultiPlayerProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/PkProgressBarOption;", "", "transForPkBar", "", "pkBarHeight", "", "(ZLjava/lang/Integer;)V", "getPkBarHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTransForPkBar", "()Z", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/bytedance/android/live/liveinteract/multianchor/PkProgressBarOption;", "equals", "other", "hashCode", "toString", "", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class PkProgressBarOption {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final boolean transForPkBar;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final Integer pkBarHeight;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PkProgressBarOption.class)) {
            return false;
        }
        PkProgressBarOption pkProgressBarOption = (PkProgressBarOption) ZeusTransformUtils.preCheckCast(other, PkProgressBarOption.class, "com.byted.broadcast.lite");
        return this.transForPkBar == pkProgressBarOption.transForPkBar && l.a(this.pkBarHeight, pkProgressBarOption.pkBarHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.transForPkBar;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Integer num = this.pkBarHeight;
        return i + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PkProgressBarOption(transForPkBar=" + this.transForPkBar + ", pkBarHeight=" + this.pkBarHeight + ")";
    }

    public PkProgressBarOption(boolean z, Integer num) {
        this.transForPkBar = z;
        this.pkBarHeight = num;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getTransForPkBar() {
        return this.transForPkBar;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getPkBarHeight() {
        return this.pkBarHeight;
    }
}
