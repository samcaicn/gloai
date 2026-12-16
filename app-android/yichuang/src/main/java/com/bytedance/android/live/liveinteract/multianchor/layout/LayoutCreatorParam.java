package com.bytedance.android.live.liveinteract.multianchor.layout;

import com.bytedance.android.live.liveinteract.multianchor.utils.DeviceType;
import com.bytedance.android.live.liveinteract.multianchor.utils.LiveType;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractLayoutFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/LayoutCreatorParam;", "", "isAnchor", "", "isPortrait", "liveType", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/LiveType;", "deviceType", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/DeviceType;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(ZZLcom/bytedance/android/live/liveinteract/multianchor/utils/LiveType;Lcom/bytedance/android/live/liveinteract/multianchor/utils/DeviceType;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDeviceType", "()Lcom/bytedance/android/live/liveinteract/multianchor/utils/DeviceType;", "()Z", "getLiveType", "()Lcom/bytedance/android/live/liveinteract/multianchor/utils/LiveType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class LayoutCreatorParam {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final boolean isAnchor;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final boolean isPortrait;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final LiveType liveType;

    /* renamed from: d, reason: from toString */
    private final DeviceType deviceType;

    /* renamed from: e, reason: from toString */
    private final a dataCenter;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LayoutCreatorParam.class)) {
            return false;
        }
        LayoutCreatorParam layoutCreatorParam = (LayoutCreatorParam) ZeusTransformUtils.preCheckCast(other, LayoutCreatorParam.class, "com.byted.broadcast.lite");
        return this.isAnchor == layoutCreatorParam.isAnchor && this.isPortrait == layoutCreatorParam.isPortrait && l.a(this.liveType, layoutCreatorParam.liveType) && l.a(this.deviceType, layoutCreatorParam.deviceType) && l.a(this.dataCenter, layoutCreatorParam.dataCenter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.isAnchor;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isPortrait;
        int i2 = (i + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        LiveType liveType = this.liveType;
        int hashCode = (i2 + (liveType != null ? liveType.hashCode() : 0)) * 31;
        DeviceType deviceType = this.deviceType;
        int hashCode2 = (hashCode + (deviceType != null ? deviceType.hashCode() : 0)) * 31;
        a aVar = this.dataCenter;
        return hashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "LayoutCreatorParam(isAnchor=" + this.isAnchor + ", isPortrait=" + this.isPortrait + ", liveType=" + this.liveType + ", deviceType=" + this.deviceType + ", dataCenter=" + this.dataCenter + ")";
    }

    public LayoutCreatorParam(boolean z, boolean z2, LiveType liveType, DeviceType deviceType, a aVar) {
        l.d(liveType, "liveType");
        l.d(deviceType, "deviceType");
        l.d(aVar, "dataCenter");
        this.isAnchor = z;
        this.isPortrait = z2;
        this.liveType = liveType;
        this.deviceType = deviceType;
        this.dataCenter = aVar;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsPortrait() {
        return this.isPortrait;
    }

    /* renamed from: c, reason: from getter */
    public final LiveType getLiveType() {
        return this.liveType;
    }

    /* renamed from: d, reason: from getter */
    public final DeviceType getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: e, reason: from getter */
    public final a getDataCenter() {
        return this.dataCenter;
    }
}
