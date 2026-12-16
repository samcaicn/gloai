package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LandscapeRootViewChangeEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;", "", "startX", "", "endX", "marginStart", "marginEnd", "(IIII)V", "getEndX", "()I", "getMarginEnd", "getMarginStart", "getStartX", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.event.s, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LandscapeRootViewChangeEvent {

    /* renamed from: a, reason: from toString */
    private final int startX;

    /* renamed from: b, reason: from toString */
    private final int endX;

    /* renamed from: c, reason: from toString */
    private final int marginStart;

    /* renamed from: d, reason: from toString */
    private final int marginEnd;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LandscapeRootViewChangeEvent.class)) {
            return false;
        }
        LandscapeRootViewChangeEvent landscapeRootViewChangeEvent = (LandscapeRootViewChangeEvent) ZeusTransformUtils.preCheckCast(other, LandscapeRootViewChangeEvent.class, "com.byted.broadcast.lite");
        return this.startX == landscapeRootViewChangeEvent.startX && this.endX == landscapeRootViewChangeEvent.endX && this.marginStart == landscapeRootViewChangeEvent.marginStart && this.marginEnd == landscapeRootViewChangeEvent.marginEnd;
    }

    public int hashCode() {
        return (((((this.startX * 31) + this.endX) * 31) + this.marginStart) * 31) + this.marginEnd;
    }

    public String toString() {
        return "LandscapeRootViewChangeEvent(startX=" + this.startX + ", endX=" + this.endX + ", marginStart=" + this.marginStart + ", marginEnd=" + this.marginEnd + ")";
    }

    public LandscapeRootViewChangeEvent(int i, int i2, int i3, int i4) {
        this.startX = i;
        this.endX = i2;
        this.marginStart = i3;
        this.marginEnd = i4;
    }

    /* renamed from: a, reason: from getter */
    public final int getMarginStart() {
        return this.marginStart;
    }

    /* renamed from: b, reason: from getter */
    public final int getMarginEnd() {
        return this.marginEnd;
    }
}
