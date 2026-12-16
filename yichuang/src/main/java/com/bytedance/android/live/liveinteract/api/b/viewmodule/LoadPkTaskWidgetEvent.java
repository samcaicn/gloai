package com.bytedance.android.live.liveinteract.api.b.viewmodule;

import com.bytedance.android.live.liveinteract.api.BasePkTaskWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LoadPkTaskWidgetEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/liveinteract/api/chatroom/viewmodule/LoadPkTaskWidgetEvent;", "", "widget", "Lcom/bytedance/android/live/liveinteract/api/BasePkTaskWidget;", "(Lcom/bytedance/android/live/liveinteract/api/BasePkTaskWidget;)V", "getWidget", "()Lcom/bytedance/android/live/liveinteract/api/BasePkTaskWidget;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.api.b.d.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class LoadPkTaskWidgetEvent {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final BasePkTaskWidget widget;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, LoadPkTaskWidgetEvent.class)) {
            return l.a(this.widget, ((LoadPkTaskWidgetEvent) ZeusTransformUtils.preCheckCast(other, LoadPkTaskWidgetEvent.class, "com.byted.broadcast.lite")).widget);
        }
        return false;
    }

    public int hashCode() {
        BasePkTaskWidget basePkTaskWidget = this.widget;
        if (basePkTaskWidget != null) {
            return basePkTaskWidget.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "LoadPkTaskWidgetEvent(widget=" + this.widget + ")";
    }

    public LoadPkTaskWidgetEvent(BasePkTaskWidget basePkTaskWidget) {
        this.widget = basePkTaskWidget;
    }

    /* renamed from: a, reason: from getter */
    public final BasePkTaskWidget getWidget() {
        return this.widget;
    }
}
