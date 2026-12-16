package com.bytedance.android.live.liveinteract.multianchor.layout.impl;

import com.bytedance.android.live.liveinteract.multianchor.layout.IWindowFrame;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LayoutSpecification4Guest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/impl/SpecificationParams;", "", "windowFrame", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowFrame;", "playerTopMargin", "", "playerLeftMargin", "playerWidth", "playerHeight", "(Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowFrame;IIII)V", "getPlayerHeight", "()I", "getPlayerLeftMargin", "getPlayerTopMargin", "getPlayerWidth", "getWindowFrame", "()Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowFrame;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.a.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class SpecificationParams {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final IWindowFrame windowFrame;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int playerTopMargin;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final int playerLeftMargin;

    /* renamed from: d, reason: from toString */
    private final int playerWidth;

    /* renamed from: e, reason: from toString */
    private final int playerHeight;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, SpecificationParams.class)) {
            return false;
        }
        SpecificationParams specificationParams = (SpecificationParams) ZeusTransformUtils.preCheckCast(other, SpecificationParams.class, "com.byted.broadcast.lite");
        return l.a(this.windowFrame, specificationParams.windowFrame) && this.playerTopMargin == specificationParams.playerTopMargin && this.playerLeftMargin == specificationParams.playerLeftMargin && this.playerWidth == specificationParams.playerWidth && this.playerHeight == specificationParams.playerHeight;
    }

    public int hashCode() {
        IWindowFrame iWindowFrame = this.windowFrame;
        return ((((((((iWindowFrame != null ? iWindowFrame.hashCode() : 0) * 31) + this.playerTopMargin) * 31) + this.playerLeftMargin) * 31) + this.playerWidth) * 31) + this.playerHeight;
    }

    public String toString() {
        return "SpecificationParams(windowFrame=" + this.windowFrame + ", playerTopMargin=" + this.playerTopMargin + ", playerLeftMargin=" + this.playerLeftMargin + ", playerWidth=" + this.playerWidth + ", playerHeight=" + this.playerHeight + ")";
    }

    public SpecificationParams(IWindowFrame iWindowFrame, int i, int i2, int i3, int i4) {
        IWindowFrame iWindowFrame2 = (IWindowFrame) ZeusTransformUtils.wrapperContextForParams(iWindowFrame, IWindowFrame.class, "com.byted.broadcast.lite");
        l.d(iWindowFrame2, "windowFrame");
        this.windowFrame = iWindowFrame2;
        this.playerTopMargin = i;
        this.playerLeftMargin = i2;
        this.playerWidth = i3;
        this.playerHeight = i4;
    }

    /* renamed from: a, reason: from getter */
    public final IWindowFrame getWindowFrame() {
        return this.windowFrame;
    }

    /* renamed from: b, reason: from getter */
    public final int getPlayerTopMargin() {
        return this.playerTopMargin;
    }

    /* renamed from: c, reason: from getter */
    public final int getPlayerLeftMargin() {
        return this.playerLeftMargin;
    }

    /* renamed from: d, reason: from getter */
    public final int getPlayerWidth() {
        return this.playerWidth;
    }

    /* renamed from: e, reason: from getter */
    public final int getPlayerHeight() {
        return this.playerHeight;
    }
}
