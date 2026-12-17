package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveAnchorOneOffKeys.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveAnchorOneOffKeys;", "", "dot_preview_used", "", "dot_in_room_used", "popup_in_room_used", "(ZZZ)V", "getDot_in_room_used", "()Z", "getDot_preview_used", "getPopup_in_room_used", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveAnchorOneOffKeys {
    private final boolean dot_in_room_used;
    private final boolean dot_preview_used;
    private final boolean popup_in_room_used;

    public LiveAnchorOneOffKeys() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ LiveAnchorOneOffKeys copy$default(LiveAnchorOneOffKeys liveAnchorOneOffKeys, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = liveAnchorOneOffKeys.dot_preview_used;
        }
        if ((i & 2) != 0) {
            z2 = liveAnchorOneOffKeys.dot_in_room_used;
        }
        if ((i & 4) != 0) {
            z3 = liveAnchorOneOffKeys.popup_in_room_used;
        }
        return liveAnchorOneOffKeys.copy(z, z2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getDot_preview_used() {
        return this.dot_preview_used;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDot_in_room_used() {
        return this.dot_in_room_used;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getPopup_in_room_used() {
        return this.popup_in_room_used;
    }

    public final LiveAnchorOneOffKeys copy(boolean dot_preview_used, boolean dot_in_room_used, boolean popup_in_room_used) {
        return new LiveAnchorOneOffKeys(dot_preview_used, dot_in_room_used, popup_in_room_used);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveAnchorOneOffKeys.class)) {
            return false;
        }
        LiveAnchorOneOffKeys liveAnchorOneOffKeys = (LiveAnchorOneOffKeys) ZeusTransformUtils.preCheckCast(other, LiveAnchorOneOffKeys.class, "com.byted.broadcast.lite");
        return this.dot_preview_used == liveAnchorOneOffKeys.dot_preview_used && this.dot_in_room_used == liveAnchorOneOffKeys.dot_in_room_used && this.popup_in_room_used == liveAnchorOneOffKeys.popup_in_room_used;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public int hashCode() {
        boolean z = this.dot_preview_used;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        var r2 = this.dot_in_room_used;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        boolean z2 = this.popup_in_room_used;
        return i3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        return "LiveAnchorOneOffKeys(dot_preview_used=" + this.dot_preview_used + ", dot_in_room_used=" + this.dot_in_room_used + ", popup_in_room_used=" + this.popup_in_room_used + ")";
    }

    public LiveAnchorOneOffKeys(boolean z, boolean z2, boolean z3) {
        this.dot_preview_used = z;
        this.dot_in_room_used = z2;
        this.popup_in_room_used = z3;
    }

    public final boolean getDot_preview_used() {
        return this.dot_preview_used;
    }

    public final boolean getDot_in_room_used() {
        return this.dot_in_room_used;
    }

    public /* synthetic */ LiveAnchorOneOffKeys(boolean z, boolean z2, boolean z3, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }

    public final boolean getPopup_in_room_used() {
        return this.popup_in_room_used;
    }
}
