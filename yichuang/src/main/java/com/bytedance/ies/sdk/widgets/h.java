package com.bytedance.ies.sdk.widgets;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: WidgetManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends Fragment {
    public static final String a = "com.bytedance.ies.sdk.widgets.h";
    public Fragment c;
    public View d;
    public Context e;
    public AsyncLayoutInflater f;
    public LayoutInflater g;
    public com.bytedance.ies.sdk.widgets.a j;
    public boolean k;
    public Widget.a b = new Widget.a() { // from class: com.bytedance.ies.sdk.widgets.h.1
        @Override // com.bytedance.ies.sdk.widgets.Widget.a
        public void startActivity(Intent intent) {
            ZeusTransformUtils.startActivity(h.this, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.a
        public void startActivity(Intent intent, Bundle bundle) {
            ZeusTransformUtils.startActivity(h.this, intent, bundle, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.a
        public void startActivityForResult(Intent intent, int i) {
            ZeusTransformUtils.startActivityForResult(h.this, intent, i, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.a
        public void startActivityForResult(Intent intent, int i, Bundle bundle) {
            ZeusTransformUtils.startActivityForResult(h.this, intent, i, bundle, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.a
        public <T extends ViewModel> T a(Class<T> cls) {
            if (h.this.c != null) {
                return (T) ViewModelProviders.of(h.this.c).get(cls);
            }
            return (T) ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.this.getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(cls);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.a
        public <T extends ViewModel> T a(Class<T> cls, ViewModelProvider.Factory factory) {
            ViewModelProvider.Factory factory2 = (ViewModelProvider.Factory) ZeusTransformUtils.wrapperContextForParams(factory, ViewModelProvider.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (h.this.c != null) {
                return (T) ViewModelProviders.of(h.this.c, factory2).get(cls);
            }
            return (T) ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.this.getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), factory2).get(cls);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.a
        public h a() {
            return h.this;
        }
    };
    public List<Widget> h = new CopyOnWriteArrayList();
    public Map<Widget, ViewGroup> i = new HashMap();
    public FragmentManager.FragmentLifecycleCallbacks l = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.bytedance.ies.sdk.widgets.h.2
        public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            if (fragment == h.this.c) {
                fragmentManager.unregisterFragmentLifecycleCallbacks(h.this.l);
                fragment.getChildFragmentManager().beginTransaction().remove(h.this).commitNowAllowingStateLoss();
            }
        }
    };
    public a m = null;

    /* compiled from: WidgetManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(Widget widget);

        void b(Widget widget);

        void c(Widget widget);
    }

    public h a() {
        h b = b(this, this.d);
        b.a(this.j);
        b.a(this.m);
        return b;
    }

    public static h b(Fragment fragment, View view) {
        h hVar = new h();
        hVar.a(null, fragment, view, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return hVar;
    }

    public void a(FragmentActivity fragmentActivity, Fragment fragment, View view, Context context) {
        FragmentManager childFragmentManager;
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.k) {
            return;
        }
        if (fragmentActivity2 != null) {
            childFragmentManager = fragmentActivity2.getSupportFragmentManager();
        } else if (fragment == null) {
            return;
        } else {
            childFragmentManager = fragment.getChildFragmentManager();
        }
        this.c = fragment;
        this.d = view;
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = new AsyncLayoutInflater(ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g = LayoutInflater.from(context2);
        if (fragment != null && fragment.getFragmentManager() != null) {
            fragment.getFragmentManager().registerFragmentLifecycleCallbacks(this.l, false);
        }
        childFragmentManager.beginTransaction().add(this, a).commitNowAllowingStateLoss();
        this.k = true;
    }

    public h a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.j = aVar;
        Iterator<Widget> it = this.h.iterator();
        while (it.hasNext()) {
            ((Widget) ZeusTransformUtils.preCheckCast(it.next(), Widget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dataCenter = aVar;
        }
        return this;
    }

    public h a(a aVar) {
        this.m = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public h a(int i, Widget widget) {
        return a(i, widget, true);
    }

    public h a(int i, Widget widget, boolean z) {
        return a((ViewGroup) ZeusTransformUtils.preCheckCast(this.d.findViewById(i), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), widget, z);
    }

    public h a(final ViewGroup viewGroup, final Widget widget, boolean z) {
        if (widget == null) {
            return this;
        }
        widget.setWidgetCallback(this.b);
        widget.context = ZeusTransformUtils.wrapperContext(this.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        widget.dataCenter = this.j;
        widget.containerView = viewGroup;
        this.i.put(widget, viewGroup);
        a aVar = this.m;
        if (aVar != null) {
            aVar.a(widget);
        }
        if (widget.getLayoutId() == 0) {
            a(widget, viewGroup, (View) null);
            return this;
        }
        if (z) {
            this.f.inflate(widget.getLayoutId(), viewGroup, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: com.bytedance.ies.sdk.widgets.-$$Lambda$h$7ijkKOs3n8jSiluOhITG7Upfvq4
                public final void onInflateFinished(View view, int i, ViewGroup viewGroup2) {
                    h.this.a(widget, viewGroup, view, i, viewGroup2);
                }
            });
            return this;
        }
        a(widget, viewGroup, ZeusTransformUtils.inflate(this.g, widget.getLayoutId(), viewGroup, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Widget widget, ViewGroup viewGroup, View view, int i, ViewGroup viewGroup2) {
        if (isRemoving() || isDetached() || getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        a(widget, viewGroup, view);
    }

    public void a(Widget widget, ViewGroup viewGroup, View view) {
        if (widget.containerView == null) {
            return;
        }
        widget.contentView = view;
        if (viewGroup != null && view != null) {
            viewGroup.addView(view);
        }
        this.h.add(widget);
        getLifecycle().addObserver(widget);
    }

    public h a(Widget widget) {
        if (widget == null) {
            return this;
        }
        widget.setWidgetCallback(this.b);
        widget.context = ZeusTransformUtils.wrapperContext(this.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        widget.dataCenter = this.j;
        a aVar = this.m;
        if (aVar != null) {
            aVar.a(widget);
        }
        this.h.add(widget);
        getLifecycle().addObserver(widget);
        return this;
    }

    public h b(Widget widget) {
        if (widget == null) {
            return this;
        }
        getLifecycle().removeObserver(widget);
        if (widget.isViewValid) {
            int i = AnonymousClass3.a[getLifecycle().getCurrentState().ordinal()];
            if (i != 2) {
                if (i == 3) {
                    widget.onDestroy();
                } else if (i == 4) {
                    widget.onStop();
                    widget.onDestroy();
                } else if (i == 5) {
                    widget.onPause();
                    widget.onStop();
                    widget.onDestroy();
                }
            } else if (!widget.isDestroyed) {
                widget.onDestroy();
            }
        }
        widget.containerView = null;
        widget.context = ZeusTransformUtils.wrapperContext((Object) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        widget.widgetCallback = null;
        widget.dataCenter = null;
        a aVar = this.m;
        if (aVar != null) {
            aVar.b(widget);
        }
        this.h.remove(widget);
        if (this.i.containsKey(widget)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.i.get(widget), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllViews();
            this.i.remove(widget);
        }
        return this;
    }

    /* compiled from: WidgetManager.java */
    /* renamed from: com.bytedance.ies.sdk.widgets.h$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.State.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.State.DESTROYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.State.STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Lifecycle.State.RESUMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.c = null;
        if (this.m != null) {
            Iterator<Widget> it = this.h.iterator();
            while (it.hasNext()) {
                this.m.c((Widget) ZeusTransformUtils.preCheckCast(it.next(), Widget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        this.h.clear();
        this.i.clear();
        this.j = null;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<Widget> it = this.h.iterator();
        while (it.hasNext()) {
            ((Widget) ZeusTransformUtils.preCheckCast(it.next(), Widget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityResult(i, i2, intent);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<Widget> it = this.h.iterator();
        while (it.hasNext()) {
            ((Widget) ZeusTransformUtils.preCheckCast(it.next(), Widget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onConfigurationChanged(configuration);
        }
    }
}
