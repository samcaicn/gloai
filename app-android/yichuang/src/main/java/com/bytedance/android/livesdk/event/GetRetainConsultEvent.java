package com.bytedance.android.livesdk.event;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GetRetainConsultEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/event/GetRetainConsultEvent;", "", "width", "", "height", "(II)V", "getHeight", "()I", "getWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.q.e, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class GetRetainConsultEvent {

    /* renamed from: a, reason: from toString */
    private final int width;

    /* renamed from: b, reason: from toString */
    private final int height;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GetRetainConsultEvent.class)) {
            return false;
        }
        GetRetainConsultEvent getRetainConsultEvent = (GetRetainConsultEvent) ZeusTransformUtils.preCheckCast(other, GetRetainConsultEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.width == getRetainConsultEvent.width && this.height == getRetainConsultEvent.height;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public String toString() {
        return "GetRetainConsultEvent(width=" + this.width + ", height=" + this.height + ")";
    }

    public GetRetainConsultEvent(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getHeight() {
        return this.height;
    }
}
