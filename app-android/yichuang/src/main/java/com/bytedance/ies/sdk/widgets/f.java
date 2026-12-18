package com.bytedance.ies.sdk.widgets;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OuterRecyclableWidgetManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends h {
    private static final c o = new c() { // from class: com.bytedance.ies.sdk.widgets.f.1
        @Override // com.bytedance.ies.sdk.widgets.c
        public <T extends b> T a(Class<T> cls) {
            try {
                return (T) ZeusTransformUtils.preCheckCast(cls.newInstance(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException(e2);
            }
        }
    };
    private Lifecycle n = null;
    private c p = o;

    public static f a(Context context, View view) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f fVar = new f();
        fVar.a(view, context2);
        return fVar;
    }

    public <T extends LiveRecyclableWidget> T a(int i, Class<T> cls) {
        return (T) a(i, (Class) cls, true);
    }

    public <T extends LiveRecyclableWidget> T a(int i, Class<T> cls, boolean z) {
        return (T) a(i, cls, z, (Object[]) null);
    }

    public <T extends LiveRecyclableWidget> T a(int i, Class<T> cls, boolean z, Object[] objArr) {
        return (T) a((ViewGroup) ZeusTransformUtils.preCheckCast(this.d.findViewById(i), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), cls, z, objArr);
    }

    public <T extends LiveRecyclableWidget> T a(final ViewGroup viewGroup, Class<T> cls, boolean z, Object[] objArr) {
        final T t = (T) ZeusTransformUtils.preCheckCast(this.p.a(cls), LiveRecyclableWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        t.c(objArr);
        t.setWidgetCallback(this.b);
        t.context = ZeusTransformUtils.wrapperContext(this.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        t.dataCenter = this.j;
        t.containerView = viewGroup;
        if (this.m != null) {
            this.m.a(t);
        }
        this.i.put(t, viewGroup);
        if (t.u()) {
            if (t.v()) {
                a(t, t.contentView);
            } else {
                try {
                    a(t, viewGroup, t.contentView);
                } catch (Exception e) {
                    throw new RuntimeException(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.g.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getClass().getName(), e);
                }
            }
            return t;
        }
        if (t.getLayoutId() == 0) {
            a(t, viewGroup, (View) null);
            return t;
        }
        if (z) {
            this.f.inflate(t.getLayoutId(), viewGroup, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: com.bytedance.ies.sdk.widgets.-$$Lambda$f$rjRP73tP3211N4NPZc7WlFV2mos
                public final void onInflateFinished(View view, int i, ViewGroup viewGroup2) {
                    glide.this.a(t, viewGroup, view, i, viewGroup2);
                }
            });
            return t;
        }
        if (t.v()) {
            a(t, ZeusTransformUtils.inflate(this.g, t.getLayoutId(), viewGroup, true, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return t;
        }
        a(t, viewGroup, ZeusTransformUtils.inflate(this.g, t.getLayoutId(), viewGroup, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LiveRecyclableWidget liveRecyclableWidget, ViewGroup viewGroup, View view, int i, ViewGroup viewGroup2) {
        if (isRemoving() || isDetached() || getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        a(liveRecyclableWidget, viewGroup, view);
    }

    private void a(Widget widget, View view) {
        if (widget.containerView == null) {
            return;
        }
        widget.contentView = view;
        this.h.add(widget);
        getLifecycle().addObserver(widget);
    }

    public Lifecycle getLifecycle() {
        return this.n;
    }

    public void a(Lifecycle lifecycle) {
        this.n = lifecycle;
    }

    @Override // com.bytedance.ies.sdk.widgets.h
    public void a(Widget widget, ViewGroup viewGroup, View view) {
        if (widget.containerView == null) {
            return;
        }
        if (view != null) {
            UIUtils.detachFromParent(view);
        }
        super.a(widget, viewGroup, view);
    }

    public void a(View view, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.k) {
            return;
        }
        this.d = view;
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = new AsyncLayoutInflater(ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g = LayoutInflater.from(context2);
        this.k = true;
    }
}
