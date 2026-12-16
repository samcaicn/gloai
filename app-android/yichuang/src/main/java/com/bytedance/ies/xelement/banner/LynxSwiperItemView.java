package com.bytedance.ies.xelement.banner;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LynxSwiperItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/ies/xelement/banner/LynxSwiperItemView;", "Lcom/lynx/tasm/behavior/ui/view/UIView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "handleOverfow", "", "setOverflow", "overflow", "", "InnerOnAttachStateChangeListener", "x-element-swiper_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxSwiperItemView extends UIView {

    /* compiled from: LynxSwiperItemView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/ies/xelement/banner/LynxSwiperItemView$InnerOnAttachStateChangeListener;", "Landroid/view/View$OnAttachStateChangeListener;", "ui", "Lcom/bytedance/ies/xelement/banner/LynxSwiperItemView;", "(Lcom/bytedance/ies/xelement/banner/LynxSwiperItemView;)V", "mWeakUI", "Ljava/lang/ref/WeakReference;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "x-element-swiper_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class a implements View.OnAttachStateChangeListener {
        private WeakReference<LynxSwiperItemView> a;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            l.d(v, "v");
        }

        public a(LynxSwiperItemView lynxSwiperItemView) {
            l.d(lynxSwiperItemView, "ui");
            this.a = new WeakReference<>(lynxSwiperItemView);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            l.d(v, "v");
            WeakReference<LynxSwiperItemView> weakReference = this.a;
            if (weakReference == null) {
                l.a();
            }
            LynxSwiperItemView lynxSwiperItemView = (LynxSwiperItemView) ZeusTransformUtils.preCheckCast(weakReference.get(), LynxSwiperItemView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxSwiperItemView != null) {
                lynxSwiperItemView.a();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(int overflow) {
        super.setOverflow(overflow);
        ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(new a(this), View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a();
    }

    public final void a() {
        T t = this.mView;
        l.b(t, "mView");
        if (ZeusTransformUtils.instanceOf(((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(t, com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent(), ViewGroup.class)) {
            T t2 = this.mView;
            l.b(t2, "mView");
            ViewParent parent = ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(t2, com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent();
            if (parent == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (getOverflow() != 0) {
                viewGroup.setClipChildren(false);
            }
            ViewCompat.setClipBounds(this.mView, getBoundRectForOverflow());
        }
    }
}
