package com.bytedance.android.live.profit.api;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractionLayerInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/profit/api/InteractionLayerInfo;", "", "fragment", "Landroidx/fragment/app/Fragment;", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "(Landroid/support/v4/app/Fragment;Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;)V", "getFragment", "()Landroid/support/v4/app/Fragment;", "getWidgetManager", "()Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.api.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class InteractionLayerInfo {

    /* renamed from: a, reason: from toString */
    private final Fragment fragment;

    /* renamed from: b, reason: from toString */
    private final g widgetManager;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, InteractionLayerInfo.class)) {
            return false;
        }
        InteractionLayerInfo interactionLayerInfo = (InteractionLayerInfo) ZeusTransformUtils.preCheckCast(other, InteractionLayerInfo.class, "com.byted.broadcast.lite");
        return l.a(this.fragment, interactionLayerInfo.fragment) && l.a(this.widgetManager, interactionLayerInfo.widgetManager);
    }

    public int hashCode() {
        Fragment fragment = this.fragment;
        int hashCode = (fragment != null ? fragment.hashCode() : 0) * 31;
        g gVar = this.widgetManager;
        return hashCode + (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "InteractionLayerInfo(fragment=" + this.fragment + ", widgetManager=" + this.widgetManager + ")";
    }

    public InteractionLayerInfo(Fragment fragment, g gVar) {
        l.d(fragment, "fragment");
        l.d(gVar, "widgetManager");
        this.fragment = fragment;
        this.widgetManager = gVar;
    }
}
