package com.bytedance.android.livesdk.gift.platform.business.dialog.topview;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PanelTopView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;", "", "view", "Landroid/view/View;", "layoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "callback", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewCallback;", "(Landroid/view/View;Landroid/widget/FrameLayout$LayoutParams;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewCallback;)V", "getCallback", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewCallback;", "getLayoutParams", "()Landroid/widget/FrameLayout$LayoutParams;", "getView", "()Landroid/view/View;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.g, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PanelTopView {

    /* renamed from: a, reason: from toString */
    private final View view;

    /* renamed from: b, reason: from toString */
    private final FrameLayout.LayoutParams layoutParams;

    /* renamed from: c, reason: from toString */
    private final IPanelTopViewCallback callback;

    public PanelTopView(View view, FrameLayout.LayoutParams layoutParams) {
        this(view, layoutParams, null, 4, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PanelTopView.class)) {
            return false;
        }
        PanelTopView panelTopView = (PanelTopView) ZeusTransformUtils.preCheckCast(other, PanelTopView.class, "com.byted.broadcast.lite");
        return l.a(this.view, panelTopView.view) && l.a(this.layoutParams, panelTopView.layoutParams) && l.a(this.callback, panelTopView.callback);
    }

    public int hashCode() {
        View view = this.view;
        int hashCode = (view != null ? view.hashCode() : 0) * 31;
        FrameLayout.LayoutParams layoutParams = this.layoutParams;
        int hashCode2 = (hashCode + (layoutParams != null ? layoutParams.hashCode() : 0)) * 31;
        IPanelTopViewCallback iPanelTopViewCallback = this.callback;
        return hashCode2 + (iPanelTopViewCallback != null ? iPanelTopViewCallback.hashCode() : 0);
    }

    public String toString() {
        return "PanelTopView(view=" + this.view + ", layoutParams=" + this.layoutParams + ", callback=" + this.callback + ")";
    }

    public PanelTopView(View view, FrameLayout.LayoutParams layoutParams, IPanelTopViewCallback iPanelTopViewCallback) {
        IPanelTopViewCallback iPanelTopViewCallback2 = (IPanelTopViewCallback) ZeusTransformUtils.wrapperContextForParams(iPanelTopViewCallback, IPanelTopViewCallback.class, "com.byted.broadcast.lite");
        l.d(view, "view");
        l.d(layoutParams, "layoutParams");
        this.view = view;
        this.layoutParams = layoutParams;
        this.callback = iPanelTopViewCallback2;
    }

    /* renamed from: a, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* renamed from: b, reason: from getter */
    public final FrameLayout.LayoutParams getLayoutParams() {
        return this.layoutParams;
    }

    public /* synthetic */ PanelTopView(View view, FrameLayout.LayoutParams layoutParams, IPanelTopViewCallback iPanelTopViewCallback, int i, g gVar) {
        this(view, layoutParams, (i & 4) != 0 ? (IPanelTopViewCallback) ZeusTransformUtils.preCheckCast((Object) null, IPanelTopViewCallback.class, "com.byted.broadcast.lite") : (IPanelTopViewCallback) ZeusTransformUtils.wrapperContextForParams(iPanelTopViewCallback, IPanelTopViewCallback.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: c, reason: from getter */
    public final IPanelTopViewCallback getCallback() {
        return this.callback;
    }
}
