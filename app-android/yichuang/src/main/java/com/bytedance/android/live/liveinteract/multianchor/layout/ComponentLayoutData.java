package com.bytedance.android.live.liveinteract.multianchor.layout;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IWindowLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/ComponentLayoutData;", "", "width", "", "height", "topMargin", "leftMargin", "rightMargin", "gravity", "(IIIIII)V", "getGravity", "()I", "getHeight", "getLeftMargin", "getRightMargin", "getTopMargin", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class ComponentLayoutData {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final int width;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int height;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final int topMargin;

    /* renamed from: d, reason: from toString */
    private final int leftMargin;

    /* renamed from: e, reason: from toString */
    private final int rightMargin;

    /* renamed from: f, reason: from toString */
    private final int gravity;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ComponentLayoutData.class)) {
            return false;
        }
        ComponentLayoutData componentLayoutData = (ComponentLayoutData) ZeusTransformUtils.preCheckCast(other, ComponentLayoutData.class, "com.byted.broadcast.lite");
        return this.width == componentLayoutData.width && this.height == componentLayoutData.height && this.topMargin == componentLayoutData.topMargin && this.leftMargin == componentLayoutData.leftMargin && this.rightMargin == componentLayoutData.rightMargin && this.gravity == componentLayoutData.gravity;
    }

    public int hashCode() {
        return (((((((((this.width * 31) + this.height) * 31) + this.topMargin) * 31) + this.leftMargin) * 31) + this.rightMargin) * 31) + this.gravity;
    }

    public String toString() {
        return "ComponentLayoutData(width=" + this.width + ", height=" + this.height + ", topMargin=" + this.topMargin + ", leftMargin=" + this.leftMargin + ", rightMargin=" + this.rightMargin + ", gravity=" + this.gravity + ")";
    }

    public ComponentLayoutData(int i, int i2, int i3, int i4, int i5, int i6) {
        this.width = i;
        this.height = i2;
        this.topMargin = i3;
        this.leftMargin = i4;
        this.rightMargin = i5;
        this.gravity = i6;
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
    public final int getTopMargin() {
        return this.topMargin;
    }

    /* renamed from: d, reason: from getter */
    public final int getLeftMargin() {
        return this.leftMargin;
    }

    /* renamed from: e, reason: from getter */
    public final int getRightMargin() {
        return this.rightMargin;
    }

    /* renamed from: f, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }
}
