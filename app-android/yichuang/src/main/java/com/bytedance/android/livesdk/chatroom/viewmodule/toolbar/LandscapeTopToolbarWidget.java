package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.event.LandscapeRootViewChangeEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.view.LivePlaceHolderView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LandscapeTopToolbarWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010 \u001a\u00020\u001bH\u0016J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H\u0002J\u001f\u0010$\u001a\u00020\u001b2\u0010\u0010%\u001a\f\u0012\u0006\b\u0001\u0012\u00020'\u0018\u00010&H\u0016¢\u0006\u0002\u0010(J\u001f\u0010)\u001a\u00020\u001b2\u0010\u0010%\u001a\f\u0012\u0006\b\u0001\u0012\u00020'\u0018\u00010&H\u0016¢\u0006\u0002\u0010(J\b\u0010*\u001a\u00020\u001bH\u0016J\u001c\u0010+\u001a\u00020\u001b\"\u0004\b\u0000\u0010,2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H,0.H\u0002J\b\u0010/\u001a\u00020\u001bH\u0002R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LandscapeTopToolbarWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "cachedViewMap", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "Landroid/view/View;", "iconList", "", "shouldShowKeyboard", "", "toolbarContainer", "Landroid/view/ViewGroup;", "toolbarManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarManager;", "viewMap", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", "widgetTasks", "Lio/reactivex/disposables/CompositeDisposable;", "configToView", "layoutInflater", "Landroid/view/LayoutInflater;", "config", "root", "configToolbarViews", "", "getLayoutId", "", "onChanged", "kvData", "onClear", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "removeButtonsFromContainer", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeTopToolbarWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private ViewGroup a;
    private boolean c;
    private ak d;
    private final CompositeDisposable b = new CompositeDisposable();
    private final List<ToolbarButton> e = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private Map<ToolbarButton, View> f = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    private Map<ExtendedToolbarButton, View> g = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_action_container, "id", "landscape_top_action_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "contentView.landscape_top_action_container");
        this.a = (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                kotlin.jvm.internal.l.c("toolbarContainer");
            }
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"), -3, -3, -3, 0);
        }
        n c = al.c();
        if (c == null) {
            throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        }
        ak akVar = (ak) ZeusTransformUtils.preCheckCast(c, ak.class, "com.byted.broadcast.lite");
        this.d = akVar;
        if (akVar == null) {
            kotlin.jvm.internal.l.c("toolbarManager");
        }
        akVar.a(this.dataCenter);
        ak akVar2 = this.d;
        if (akVar2 == null) {
            kotlin.jvm.internal.l.c("toolbarManager");
        }
        Map<ExtendedToolbarButton, View> c2 = akVar2.c();
        kotlin.jvm.internal.l.b(c2, "toolbarManager.viewMap");
        this.g = c2;
        this.dataCenter.a("data_screen_record_is_open", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_media_introduction_showing", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        if (com.bytedance.android.livesdk.utils.b.a.a(com.bytedance.android.live.core.utils.l.a(aVar).b())) {
            a(LandscapeRootViewChangeEvent.class);
        }
        com.bytedance.android.livesdk.al.h.k().e().c(this.dataCenter, this.e);
        b();
    }

    public void a_() {
        this.b.clear();
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        c();
        this.e.clear();
    }

    public void q_() {
        super.q_();
        this.b.clear();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_toolbar_landscape, "layout", "ttlive_view_live_toolbar_landscape");
    }

    private final void b() {
        LayoutInflater a2 = LivePlaceHolderView.a(LayoutInflater.from(this.context));
        if (a2 != null) {
            kotlin.jvm.internal.l.b(a2, "LivePlaceHolderView.with….from(context)) ?: return");
            Iterator<ToolbarButton> it = this.e.iterator();
            while (it.hasNext()) {
                ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
                ExtendedToolbarButton.LocalIcon a3 = ExtendedToolbarButton.a.a(toolbarButton);
                ViewGroup viewGroup = this.a;
                if (viewGroup == null) {
                    kotlin.jvm.internal.l.c("toolbarContainer");
                }
                View a4 = a(a2, toolbarButton, viewGroup);
                this.g.put(a3, a4);
                ViewParent parent = a4.getParent();
                if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(a4);
                }
                ViewGroup viewGroup2 = this.a;
                if (viewGroup2 == null) {
                    kotlin.jvm.internal.l.c("toolbarContainer");
                }
                viewGroup2.addView(a4);
                ak akVar = this.d;
                if (akVar == null) {
                    kotlin.jvm.internal.l.c("toolbarManager");
                }
                akVar.a((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(a3, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), a4);
            }
        }
    }

    private final View a(LayoutInflater layoutInflater, ToolbarButton toolbarButton, ViewGroup viewGroup) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, toolbarButton.getLayoutId(), viewGroup, false, "com.byted.broadcast.lite");
        if (toolbarButton.getLayoutId() == LiveToolbarWidget.a) {
            inflate.setBackgroundResource(toolbarButton.getDrawableUnfolded());
        }
        kotlin.jvm.internal.l.b(inflate, "view");
        inflate.setTag(toolbarButton);
        inflate.setVisibility(8);
        UIUtils.updateLayoutMargin(inflate, ay.b(14.0f), -3, -3, com.bytedance.android.livesdk.utils.b.a.a(w()) ? 0 : -3);
        return inflate;
    }

    private final void c() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
            View view = (View) ZeusTransformUtils.preCheckCast(this.g.get(ExtendedToolbarButton.a.a(toolbarButton)), View.class, "com.byted.broadcast.lite");
            if (view != null) {
                ViewGroup viewGroup = this.a;
                if (viewGroup == null) {
                    kotlin.jvm.internal.l.c("toolbarContainer");
                }
                viewGroup.removeView(view);
                ak akVar = this.d;
                if (akVar == null) {
                    kotlin.jvm.internal.l.c("toolbarManager");
                }
                akVar.b(toolbarButton, view);
            }
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 == null) {
            return;
        }
        int hashCode = a2.hashCode();
        if (hashCode != 309908432) {
            if (hashCode == 1939188655 && a2.equals("data_screen_record_is_open")) {
                Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite");
                if (bool == null) {
                    bool = false;
                }
                kotlin.jvm.internal.l.b(bool, "kvData.getData(false) ?: false");
                if (!bool.booleanValue() && !this.c) {
                    r3 = 0;
                }
                View view = this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                view.setVisibility(r3);
                return;
            }
            return;
        }
        if (a2.equals("data_media_introduction_showing")) {
            Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite");
            if (bool2 == null) {
                bool2 = false;
            }
            kotlin.jvm.internal.l.b(bool2, "kvData.getData(false) ?: false");
            boolean booleanValue = bool2.booleanValue();
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            view2.setVisibility(booleanValue ? 4 : 0);
        }
    }

    private final <T> void a(Class<T> cls) {
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeTopToolbarWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "event", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<T> {
        a() {
        }

        public final void accept(T t) {
            if (ZeusTransformUtils.instanceOf(t, LandscapeRootViewChangeEvent.class)) {
                LandscapeTopToolbarWidget.this.a((LandscapeRootViewChangeEvent) ZeusTransformUtils.preCheckCast(t, LandscapeRootViewChangeEvent.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.c("toolbarContainer");
        }
        UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"), -3, -3, com.bytedance.android.live.core.utils.an.a(0.0f), -3);
    }
}
