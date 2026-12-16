package com.bytedance.android.live.liveinteract.multianchor.data;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CorePlayerLayoutData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "", "width", "", "height", "topMargin", "leftMargin", "(IIII)V", "getHeight", "()I", "getLeftMargin", "getTopMargin", "getWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getPlayerLayoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/data/PlayerLayoutData;", "sei", "", "hashCode", "toString", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.b.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class CorePlayerLayoutData {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final int width;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int height;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final int topMargin;

    /* renamed from: d, reason: from toString */
    private final int leftMargin;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, CorePlayerLayoutData.class)) {
            return false;
        }
        CorePlayerLayoutData corePlayerLayoutData = (CorePlayerLayoutData) ZeusTransformUtils.preCheckCast(other, CorePlayerLayoutData.class, "com.byted.broadcast.lite");
        return this.width == corePlayerLayoutData.width && this.height == corePlayerLayoutData.height && this.topMargin == corePlayerLayoutData.topMargin && this.leftMargin == corePlayerLayoutData.leftMargin;
    }

    public int hashCode() {
        return (((((this.width * 31) + this.height) * 31) + this.topMargin) * 31) + this.leftMargin;
    }

    public String toString() {
        return "CorePlayerLayoutData(width=" + this.width + ", height=" + this.height + ", topMargin=" + this.topMargin + ", leftMargin=" + this.leftMargin + ")";
    }

    public CorePlayerLayoutData(int i, int i2, int i3, int i4) {
        this.width = i;
        this.height = i2;
        this.topMargin = i3;
        this.leftMargin = i4;
    }

    /* renamed from: a, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: b, reason: from getter */
    public final int getTopMargin() {
        return this.topMargin;
    }

    public final PlayerLayoutData a(String str) {
        l.d(str, "sei");
        PlayerLayoutDescriptor a2 = PlayerLayoutDescriptor.f5527a.a(this.width, this.height, str);
        if (a2 != null) {
            return new PlayerLayoutData(a2.getPlayerWidth(), a2.getPlayerHeight(), this.topMargin - a2.getCoreTopMargin(), this.leftMargin - a2.getCoreLeftMargin(), 51);
        }
        return null;
    }
}
