package com.bytedance.android.livesdkapi.room.handler.viewinterface.sti;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: IExternalIconModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalEntryView;", "", "view", "Landroid/view/View;", "displayDuration", "", "(Landroid/view/View;J)V", "getDisplayDuration", "()J", "getView", "()Landroid/view/View;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class IExternalEntryView {
    private final long displayDuration;
    private final View view;

    public static /* synthetic */ IExternalEntryView copy$default(IExternalEntryView iExternalEntryView, View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            view = iExternalEntryView.view;
        }
        if ((i & 2) != 0) {
            j = iExternalEntryView.displayDuration;
        }
        return iExternalEntryView.copy(view, j);
    }

    /* renamed from: component1, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* renamed from: component2, reason: from getter */
    public final long getDisplayDuration() {
        return this.displayDuration;
    }

    public final IExternalEntryView copy(View view, long displayDuration) {
        l.d(view, "view");
        return new IExternalEntryView(view, displayDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, IExternalEntryView.class)) {
            return false;
        }
        IExternalEntryView iExternalEntryView = (IExternalEntryView) ZeusTransformUtils.preCheckCast(other, IExternalEntryView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.view, iExternalEntryView.view) && this.displayDuration == iExternalEntryView.displayDuration;
    }

    public int hashCode() {
        View view = this.view;
        int hashCode = view != null ? view.hashCode() : 0;
        long j = this.displayDuration;
        return (hashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "IExternalEntryView(view=" + this.view + ", displayDuration=" + this.displayDuration + ")";
    }

    public IExternalEntryView(View view, long j) {
        l.d(view, "view");
        this.view = view;
        this.displayDuration = j;
    }

    public final View getView() {
        return this.view;
    }

    public /* synthetic */ IExternalEntryView(View view, long j, int i, g gVar) {
        this(view, (i & 2) != 0 ? 1000L : j);
    }

    public final long getDisplayDuration() {
        return this.displayDuration;
    }
}
