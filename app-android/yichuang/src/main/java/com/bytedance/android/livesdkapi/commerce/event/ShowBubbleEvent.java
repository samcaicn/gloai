package com.bytedance.android.livesdkapi.commerce.event;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: ShowBubbleEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/commerce/event/ShowBubbleEvent;", "", "show", "", "(Z)V", "getShow", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class ShowBubbleEvent {
    private final boolean show;

    public ShowBubbleEvent() {
        this(false, 1, null);
    }

    public static /* synthetic */ ShowBubbleEvent copy$default(ShowBubbleEvent showBubbleEvent, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = showBubbleEvent.show;
        }
        return showBubbleEvent.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    public final ShowBubbleEvent copy(boolean show) {
        return new ShowBubbleEvent(show);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, ShowBubbleEvent.class)) {
            return this.show == ((ShowBubbleEvent) ZeusTransformUtils.preCheckCast(other, ShowBubbleEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).show;
        }
        return false;
    }

    public int hashCode() {
        boolean z = this.show;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public String toString() {
        return "ShowBubbleEvent(show=" + this.show + ")";
    }

    public ShowBubbleEvent(boolean z) {
        this.show = z;
    }

    public /* synthetic */ ShowBubbleEvent(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    public final boolean getShow() {
        return this.show;
    }
}
