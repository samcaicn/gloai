package com.bytedance.android.live.liveinteract.multianchor;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IMultiPlayerProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/StatusBarOption;", "", "needMovePlayer4StatusBar", "", "distance", "", "(ZI)V", "getDistance", "()I", "getNeedMovePlayer4StatusBar", "()Z", "component1", "component2", "computeMoveDistance", "isFullScreen", "copy", "equals", "other", "hashCode", "toString", "", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.g, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class StatusBarOption {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final boolean needMovePlayer4StatusBar;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int distance;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, StatusBarOption.class)) {
            return false;
        }
        StatusBarOption statusBarOption = (StatusBarOption) ZeusTransformUtils.preCheckCast(other, StatusBarOption.class, "com.byted.broadcast.lite");
        return this.needMovePlayer4StatusBar == statusBarOption.needMovePlayer4StatusBar && this.distance == statusBarOption.distance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.needMovePlayer4StatusBar;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.distance;
    }

    public String toString() {
        return "StatusBarOption(needMovePlayer4StatusBar=" + this.needMovePlayer4StatusBar + ", distance=" + this.distance + ")";
    }

    public StatusBarOption(boolean z, int i) {
        this.needMovePlayer4StatusBar = z;
        this.distance = i;
    }

    public final int a(boolean z) {
        if (z && this.needMovePlayer4StatusBar) {
            return this.distance;
        }
        return 0;
    }
}
