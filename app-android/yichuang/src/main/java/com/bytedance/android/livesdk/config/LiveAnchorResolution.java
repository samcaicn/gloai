package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveAnchorResolution.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveAnchorResolution;", "", "live_anchor_clarity_open", "", "live_anchor_clarity_frozen_duration", "", "live_anchor_clarity_alert_duration", "(ZII)V", "getLive_anchor_clarity_alert_duration", "()I", "getLive_anchor_clarity_frozen_duration", "getLive_anchor_clarity_open", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveAnchorResolution {
    private final int live_anchor_clarity_alert_duration;
    private final int live_anchor_clarity_frozen_duration;
    private final boolean live_anchor_clarity_open;

    public LiveAnchorResolution() {
        this(false, 0, 0, 7, null);
    }

    public static /* synthetic */ LiveAnchorResolution copy$default(LiveAnchorResolution liveAnchorResolution, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = liveAnchorResolution.live_anchor_clarity_open;
        }
        if ((i3 & 2) != 0) {
            i = liveAnchorResolution.live_anchor_clarity_frozen_duration;
        }
        if ((i3 & 4) != 0) {
            i2 = liveAnchorResolution.live_anchor_clarity_alert_duration;
        }
        return liveAnchorResolution.copy(z, i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getLive_anchor_clarity_open() {
        return this.live_anchor_clarity_open;
    }

    /* renamed from: component2, reason: from getter */
    public final int getLive_anchor_clarity_frozen_duration() {
        return this.live_anchor_clarity_frozen_duration;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLive_anchor_clarity_alert_duration() {
        return this.live_anchor_clarity_alert_duration;
    }

    public final LiveAnchorResolution copy(boolean live_anchor_clarity_open, int live_anchor_clarity_frozen_duration, int live_anchor_clarity_alert_duration) {
        return new LiveAnchorResolution(live_anchor_clarity_open, live_anchor_clarity_frozen_duration, live_anchor_clarity_alert_duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveAnchorResolution.class)) {
            return false;
        }
        LiveAnchorResolution liveAnchorResolution = (LiveAnchorResolution) ZeusTransformUtils.preCheckCast(other, LiveAnchorResolution.class, "com.byted.broadcast.lite");
        return this.live_anchor_clarity_open == liveAnchorResolution.live_anchor_clarity_open && this.live_anchor_clarity_frozen_duration == liveAnchorResolution.live_anchor_clarity_frozen_duration && this.live_anchor_clarity_alert_duration == liveAnchorResolution.live_anchor_clarity_alert_duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.live_anchor_clarity_open;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((r0 * 31) + this.live_anchor_clarity_frozen_duration) * 31) + this.live_anchor_clarity_alert_duration;
    }

    public String toString() {
        return "LiveAnchorResolution(live_anchor_clarity_open=" + this.live_anchor_clarity_open + ", live_anchor_clarity_frozen_duration=" + this.live_anchor_clarity_frozen_duration + ", live_anchor_clarity_alert_duration=" + this.live_anchor_clarity_alert_duration + ")";
    }

    public LiveAnchorResolution(boolean z, int i, int i2) {
        this.live_anchor_clarity_open = z;
        this.live_anchor_clarity_frozen_duration = i;
        this.live_anchor_clarity_alert_duration = i2;
    }

    public final boolean getLive_anchor_clarity_open() {
        return this.live_anchor_clarity_open;
    }

    public final int getLive_anchor_clarity_frozen_duration() {
        return this.live_anchor_clarity_frozen_duration;
    }

    public /* synthetic */ LiveAnchorResolution(boolean z, int i, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 15 : i, (i3 & 4) != 0 ? 5 : i2);
    }

    public final int getLive_anchor_clarity_alert_duration() {
        return this.live_anchor_clarity_alert_duration;
    }
}
