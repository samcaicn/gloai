package com.bytedance.ies.xelement;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RefreshFooterView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J \u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0016J \u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0016J0\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0016J \u0010%\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0016J \u0010&\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0016J \u0010'\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0012H\u0016J\u0014\u0010-\u001a\u00020\u000b2\n\u0010.\u001a\u00020/\"\u00020\bH\u0016¨\u00060"}, d2 = {"Lcom/bytedance/ies/xelement/RefreshFooterView;", "Landroid/widget/RelativeLayout;", "Lcom/lynx/smartrefresh/layout/api/RefreshFooter;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "addRefreshFooter", "", "refreshFooterView", "Landroid/view/View;", "getSpinnerStyle", "Lcom/lynx/smartrefresh/layout/constant/SpinnerStyle;", "getView", "isSupportHorizontalDrag", "", "onFinish", "refreshLayout", "Lcom/lynx/smartrefresh/layout/api/RefreshLayout;", "success", "onHorizontalDrag", "percentX", "", "offsetX", "offsetMax", "onInitialized", "kernel", "Lcom/lynx/smartrefresh/layout/api/RefreshKernel;", "height", "maxDragHeight", "onMoving", "isDragging", "percent", "offset", "onReleased", "onStartAnimator", "onStateChanged", "oldState", "Lcom/lynx/smartrefresh/layout/constant/RefreshState;", "newState", "setNoMoreData", "noMoreData", "setPrimaryColors", "colors", "", "x-element-pull-refresh_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RefreshFooterView extends RelativeLayout implements com.lynx.e.a.a.e {
    @Override // com.lynx.e.a.a.g
    public void a(float f, int i, int i2) {
    }

    @Override // com.lynx.e.a.g.f
    public void a(com.lynx.e.a.a.i iVar, com.lynx.e.a.b.b bVar, com.lynx.e.a.b.b bVar2) {
        l.d((com.lynx.e.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.lynx.e.a.a.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "refreshLayout");
        l.d(bVar, "oldState");
        l.d(bVar2, "newState");
    }

    @Override // com.lynx.e.a.a.g
    public boolean a() {
        return false;
    }

    @Override // com.lynx.e.a.a.e
    public boolean a(boolean z) {
        return true;
    }

    @Override // com.lynx.e.a.a.g
    public void setPrimaryColors(int... colors) {
        l.d(colors, "colors");
    }

    public /* synthetic */ RefreshFooterView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RefreshFooterView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.RefreshFooterView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a(View view) {
        l.d(view, "refreshFooterView");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.e.a.a.g
    public com.lynx.e.a.b.c getSpinnerStyle() {
        com.lynx.e.a.b.c cVar = com.lynx.e.a.b.c.a;
        l.b(cVar, "SpinnerStyle.Translate");
        return cVar;
    }

    @Override // com.lynx.e.a.a.g
    public int a(com.lynx.e.a.a.i iVar, boolean z) {
        l.d((com.lynx.e.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.lynx.e.a.a.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "refreshLayout");
        Log.i("lol", "RefreshFooterView -> onFinish");
        return 0;
    }

    @Override // com.lynx.e.a.a.g
    public void a(com.lynx.e.a.a.h hVar, int i, int i2) {
        l.d((com.lynx.e.a.a.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.lynx.e.a.a.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "kernel");
        Log.i("lol", "RefreshFooterView -> onInitialized");
    }

    @Override // com.lynx.e.a.a.g
    public void a(com.lynx.e.a.a.i iVar, int i, int i2) {
        l.d((com.lynx.e.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.lynx.e.a.a.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "refreshLayout");
        Log.i("lol", "RefreshFooterView -> onReleased");
    }

    @Override // com.lynx.e.a.a.g
    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.lynx.e.a.a.g
    public void b(com.lynx.e.a.a.i iVar, int i, int i2) {
        l.d((com.lynx.e.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.lynx.e.a.a.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "refreshLayout");
        Log.i("lol", "RefreshFooterView -> onStartAnimator");
    }

    @Override // com.lynx.e.a.a.g
    public void a(boolean z, float f, int i, int i2, int i3) {
        Log.i("lol", "RefreshFooterView -> onMoving");
    }
}
