package com.bytedance.android.live.layer.view;

import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.layer.a.factory.ILayerFactory;
import com.bytedance.android.live.layer.a.layout.LayoutManager;
import com.bytedance.android.live.layer.a.resolve.WidgetConstraintManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;

/* compiled from: LayerMasterView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020 J$\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0014\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020-0,0+J\u000e\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020-J\u0016\u0010.\u001a\u00020&2\u000e\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020-0,J\b\u00101\u001a\u00020&H\u0007J\u000e\u00102\u001a\u00020&2\u0006\u0010/\u001a\u00020-J\u0016\u00102\u001a\u00020&2\u000e\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020-0,R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/layer/view/LayerMasterView;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "constraintManager", "Lcom/bytedance/android/live/layer/core/resolve/WidgetConstraintManager;", "getConstraintManager", "()Lcom/bytedance/android/live/layer/core/resolve/WidgetConstraintManager;", "constraintManager$delegate", "Lkotlin/Lazy;", "layerContext", "Lcom/bytedance/android/live/layer/LayerContext;", "layerFactory", "Lcom/bytedance/android/live/layer/core/factory/ILayerFactory;", "getLayerFactory", "()Lcom/bytedance/android/live/layer/core/factory/ILayerFactory;", "layerFactory$delegate", "layers", "", "Lcom/bytedance/android/live/layer/core/Layer;", "layoutManager", "Lcom/bytedance/android/live/layer/core/layout/LayoutManager;", "getLayoutManager", "()Lcom/bytedance/android/live/layer/core/layout/LayoutManager;", "layoutManager$delegate", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "serviceLayerEngine", "Lcom/bytedance/android/live/layer/core/engine/ServiceLayerEngine;", "viewLayerEngine", "Lcom/bytedance/android/live/layer/core/engine/ViewLayerEngine;", "attachToLifeOwner", "", "loadLayers", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "widgetDescriptorClassList", "", "Ljava/lang/Class;", "Lcom/bytedance/android/live/layer/initialization/WidgetDescriptor;", "loadWidget", "widgetDescriptor", "descriptorClass", "onStateChanged", "unloadWidget", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LayerMasterView extends FrameLayout implements LifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    private final g f4363a;

    /* renamed from: b, reason: collision with root package name */
    private final g f4364b;

    /* renamed from: c, reason: collision with root package name */
    private final g f4365c;
    private LifecycleOwner d;

    private final WidgetConstraintManager getConstraintManager() {
        return (WidgetConstraintManager) ZeusTransformUtils.preCheckCast(this.f4365c.a(), WidgetConstraintManager.class, "com.byted.broadcast.lite");
    }

    private final ILayerFactory getLayerFactory() {
        return (ILayerFactory) ZeusTransformUtils.preCheckCast(this.f4363a.a(), ILayerFactory.class, "com.byted.broadcast.lite");
    }

    private final LayoutManager getLayoutManager() {
        return (LayoutManager) ZeusTransformUtils.preCheckCast(this.f4364b.a(), LayoutManager.class, "com.byted.broadcast.lite");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onStateChanged() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, "com.byted.broadcast.lite"));
        }
        getConstraintManager().a();
    }
}
