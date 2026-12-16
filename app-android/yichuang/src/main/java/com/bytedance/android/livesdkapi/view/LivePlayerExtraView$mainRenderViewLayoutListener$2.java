package com.bytedance.android.livesdkapi.view;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LivePlayerExtraView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/view/IRenderView$LayoutListener;", "invoke"}, k = 3, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerExtraView$mainRenderViewLayoutListener$2 extends m implements Function0<IRenderView.LayoutListener> {
    final /* synthetic */ LivePlayerExtraView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerExtraView$mainRenderViewLayoutListener$2(LivePlayerExtraView livePlayerExtraView) {
        super(0);
        this.this$0 = livePlayerExtraView;
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final IRenderView.LayoutListener m45invoke() {
        return (IRenderView.LayoutListener) ZeusTransformUtils.preCheckCast(new IRenderView.LayoutListener() { // from class: com.bytedance.android.livesdkapi.view.LivePlayerExtraView$mainRenderViewLayoutListener$2.1
            @Override // com.bytedance.android.livesdkapi.view.IRenderView.LayoutListener
            public final void onLayoutReady(int i, int i2, int i3, int i4) {
                View view;
                int relativeTopMargin = i4 + LivePlayerExtraView$mainRenderViewLayoutListener$2.this.this$0.getConfig().getRelativeTopMargin();
                view = LivePlayerExtraView$mainRenderViewLayoutListener$2.this.this$0.renderView;
                ViewGroup.MarginLayoutParams marginLayoutParams = null;
                ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
                if (!ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                    layoutParams = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = relativeTopMargin;
                    marginLayoutParams = marginLayoutParams2;
                }
                LivePlayerExtraView$mainRenderViewLayoutListener$2.this.this$0.setLayoutParams(marginLayoutParams != null ? (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : new ViewGroup.LayoutParams(LivePlayerExtraView$mainRenderViewLayoutListener$2.this.this$0.getConfig().getViewWidth(), LivePlayerExtraView$mainRenderViewLayoutListener$2.this.this$0.getConfig().getViewHeight()));
            }
        }, IRenderView.LayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
