package com.bytedance.ies.xelement.viewpager;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.z;
import kotlin.u;

/* compiled from: LynxFoldView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u001eH\u0014J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0012\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010'\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u001eH\u0002J\u0018\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010\u0016J\b\u0010-\u001a\u00020 H\u0016J\b\u0010.\u001a\u00020 H\u0016J\b\u0010/\u001a\u00020\u000fH\u0016J\b\u00100\u001a\u00020 H\u0016J\u0010\u00101\u001a\u00020 2\u0006\u0010)\u001a\u00020\u0016H\u0016J\u0010\u00102\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010\u0016J\u0012\u00103\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020\u000fH\u0007J\u001e\u00106\u001a\u00020 2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:\u0018\u000108H\u0016J\u001c\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?H\u0017J\u0010\u0010@\u001a\u00020 2\u0006\u0010A\u001a\u00020\rH\u0007J\u0010\u0010B\u001a\u00020 2\u0006\u00105\u001a\u00020\u000fH\u0007J\b\u0010C\u001a\u00020 H\u0002R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0016`\u0017X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001b\u0010\t¨\u0006E"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/LynxFoldView;", "Lcom/lynx/tasm/behavior/ui/view/UISimpleView;", "Lcom/bytedance/ies/xelement/viewpager/FoldToolbarLayout;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "animateOffsetToMethod", "Ljava/lang/reflect/Method;", "getAnimateOffsetToMethod", "()Ljava/lang/reflect/Method;", "animateOffsetToMethod$delegate", "Lkotlin/Lazy;", "lastSendOffset", "", "mEnableBindOffsetEvent", "", "mFoldToolbarLayout", "mGranularity", "mHandler", "Landroid/os/Handler;", "mMockChildren", "Ljava/util/ArrayList;", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "Lkotlin/collections/ArrayList;", "getMMockChildren", "()Ljava/util/ArrayList;", "offsetWithoutAnimToMethod", "getOffsetWithoutAnimToMethod", "offsetWithoutAnimToMethod$delegate", "createView", "Landroid/content/Context;", "doAnimateOffsetToMethod", "", "offsetPercent", "", "doOffsetToMethodWithoutAnim", "generateLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "childParams", "initDefaultValue", "insertChild", "child", "index", "", "insertMockChild", "layoutChildren", "measureChildren", "needCustomLayout", "removeAll", "removeChild", "removeMockChild", "removeView", "setCompatContainerPopup", "enable", "setEvents", EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, "", "", "Lcom/lynx/tasm/event/EventsListener;", "setFoldExpanded", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "callback", "Lcom/lynx/react/bridge/Callback;", "setGranularity", "granularity", "setScrollEnable", "updateTabViewOnLynxUITree", "Companion", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxFoldView extends UISimpleView<FoldToolbarLayout> {
    public static final a a = new a(null);
    private FoldToolbarLayout b;
    private boolean c;
    private float d;
    private float e;
    private Handler f;
    private final ArrayList<LynxBaseUI> g;
    private final g h;
    private final g i;

    private final Method b() {
        return (Method) ZeusTransformUtils.preCheckCast(this.h.a(), Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Method c() {
        return (Method) ZeusTransformUtils.preCheckCast(this.i.a(), Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return true;
    }

    public LynxFoldView(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.e = 0.01f;
        this.g = new ArrayList<>();
        this.h = h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.i = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ FoldToolbarLayout b(LynxFoldView lynxFoldView) {
        FoldToolbarLayout foldToolbarLayout = lynxFoldView.b;
        if (foldToolbarLayout == null) {
            l.c("mFoldToolbarLayout");
        }
        return foldToolbarLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxFoldView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/LynxFoldView$Companion;", "", "()V", "BIND_OFFSET", "", "LYNXFOLDVIEW_LABEL", "TAG", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public FoldToolbarLayout a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        this.b = new FoldToolbarLayout(context2);
        b(context2);
        FoldToolbarLayout foldToolbarLayout = this.b;
        if (foldToolbarLayout == null) {
            l.c("mFoldToolbarLayout");
        }
        return foldToolbarLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void measureChildren() {
        super.measureChildren();
        Iterator<LynxBaseUI> it = this.g.iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI != null) {
                lynxBaseUI.measure();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void layoutChildren() {
        super.layoutChildren();
        Iterator<LynxBaseUI> it = this.g.iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (needCustomLayout() && ZeusTransformUtils.instanceOf(lynxBaseUI, UIGroup.class)) {
                ((UIGroup) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layoutChildren();
            }
        }
    }

    public final void a(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null) {
            this.g.add(lynxBaseUI);
        }
    }

    public final void b(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null) {
            this.g.remove(lynxBaseUI);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI child) {
        if (ZeusTransformUtils.instanceOf(child, LynxViewPager.class)) {
            Iterator<LynxBaseUI> it = ((LynxViewPager) ZeusTransformUtils.preCheckCast(child, LynxViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildren().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxTabBarView.class)) {
                    b(lynxBaseUI);
                    break;
                }
            }
        }
        super.removeView(child);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeAll() {
        this.g.clear();
        super.removeAll();
    }

    private final void b(Context context) {
        FoldToolbarLayout foldToolbarLayout = this.b;
        if (foldToolbarLayout == null) {
            l.c("mFoldToolbarLayout");
        }
        foldToolbarLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        FoldToolbarLayout foldToolbarLayout2 = this.b;
        if (foldToolbarLayout2 == null) {
            l.c("mFoldToolbarLayout");
        }
        ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(foldToolbarLayout2.a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((AppBarLayout.b) ZeusTransformUtils.preCheckCast(new c(), AppBarLayout.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LynxFoldView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxFoldView$initDefaultValue$1", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "onOffsetChanged", "", "p0", "Lcom/google/android/material/appbar/AppBarLayout;", "mOffset", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements AppBarLayout.b {
        c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.a
        public void a(AppBarLayout appBarLayout, int i) {
            LynxFoldView.this.recognizeGesturere();
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxFoldView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar, "lynxContext");
            jVar.l().a();
            if (LynxFoldView.this.c) {
                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ZeusTransformUtils.preCheckCast(LynxFoldView.b(LynxFoldView.this).a(ZeusTransformUtils.mapRes(R.id.collapsing_toolbar_layout, "id", "collapsing_toolbar_layout")), CollapsingToolbarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(collapsingToolbarLayout, "mFoldToolbarLayout.collapsing_toolbar_layout");
                int height = collapsingToolbarLayout.getHeight();
                Toolbar toolbar = (Toolbar) ZeusTransformUtils.preCheckCast(LynxFoldView.b(LynxFoldView.this).a(ZeusTransformUtils.mapRes(R.id.x_fold_toolbar, "id", "x_fold_toolbar")), Toolbar.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(toolbar, "mFoldToolbarLayout.x_fold_toolbar");
                int height2 = height - toolbar.getHeight();
                if (height2 == 0) {
                    return;
                }
                LLog.b("LynxFoldView", "onOffsetChanged: " + i + ", height = " + height2 + ' ');
                float abs = Math.abs((float) i) / ((float) height2);
                if (Math.abs(LynxFoldView.this.d - abs) < LynxFoldView.this.e) {
                    return;
                }
                j jVar2 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxFoldView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar2, "lynxContext");
                com.lynx.tasm.c j = jVar2.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxFoldView.this.getSign(), "offset");
                z zVar = z.a;
                Locale locale = Locale.ENGLISH;
                l.b(locale, "Locale.ENGLISH");
                String format = String.format(locale, "%.5f", Arrays.copyOf(new Object[]{Float.valueOf(abs)}, 1));
                l.b(format, "java.lang.String.format(locale, format, *args)");
                cVar.a("offset", format);
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                StringBuilder sb = new StringBuilder();
                sb.append("send ");
                z zVar2 = z.a;
                Locale locale2 = Locale.ENGLISH;
                l.b(locale2, "Locale.ENGLISH");
                String format2 = String.format(locale2, "%.5f", Arrays.copyOf(new Object[]{Float.valueOf(abs)}, 1));
                l.b(format2, "java.lang.String.format(locale, format, *args)");
                sb.append(format2);
                LLog.b("LynxFoldView", sb.toString());
                LynxFoldView.this.d = abs;
            }
        }
    }

    private final void a() {
        if (this.f == null) {
            this.f = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.f;
        if (handler != null) {
            handler.post((Runnable) ZeusTransformUtils.preCheckCast(new e(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxFoldView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<LynxBaseUI> it = LynxFoldView.this.getChildren().iterator();
            while (it.hasNext()) {
                LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxViewPager.class)) {
                    Iterator<LynxBaseUI> it2 = ((LynxViewPager) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildren().iterator();
                    while (it2.hasNext()) {
                        LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it2.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (ZeusTransformUtils.instanceOf(lynxBaseUI2, LynxTabBarView.class)) {
                            LynxFoldView.this.a(lynxBaseUI2);
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> events) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        LLog.b("LynxFoldView", "events: " + map);
        if (map != null) {
            this.c = map.containsKey("offset");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int index) {
        l.d(child, "child");
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.add(index, child);
            ((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.preCheckCast(this, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (ZeusTransformUtils.instanceOf(child, LynxFoldToolbar.class)) {
                FoldToolbarLayout foldToolbarLayout = this.b;
                if (foldToolbarLayout == null) {
                    l.c("mFoldToolbarLayout");
                }
                com.lynx.tasm.behavior.ui.view.a aVar = (com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(((LynxFoldToolbar) ZeusTransformUtils.preCheckCast(child, LynxFoldToolbar.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(aVar, "child.view");
                foldToolbarLayout.c((View) ZeusTransformUtils.preCheckCast(aVar, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (ZeusTransformUtils.instanceOf(child, LynxFoldHeader.class)) {
                FoldToolbarLayout foldToolbarLayout2 = this.b;
                if (foldToolbarLayout2 == null) {
                    l.c("mFoldToolbarLayout");
                }
                com.lynx.tasm.behavior.ui.view.a aVar2 = (com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(((LynxFoldHeader) ZeusTransformUtils.preCheckCast(child, LynxFoldHeader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(aVar2, "child.view");
                foldToolbarLayout2.b((View) ZeusTransformUtils.preCheckCast(aVar2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            FoldToolbarLayout foldToolbarLayout3 = this.b;
            if (foldToolbarLayout3 == null) {
                l.c("mFoldToolbarLayout");
            }
            View view = ((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
            l.b(view, "child.view");
            foldToolbarLayout3.a(view);
            a();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        l.d(child, "child");
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.remove(child);
            ((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.preCheckCast((Object) null, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            FoldToolbarLayout foldToolbarLayout = this.b;
            if (foldToolbarLayout == null) {
                l.c("mFoldToolbarLayout");
            }
            foldToolbarLayout.removeView(((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView());
            FoldToolbarLayout foldToolbarLayout2 = this.b;
            if (foldToolbarLayout2 == null) {
                l.c("mFoldToolbarLayout");
            }
            CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) ZeusTransformUtils.preCheckCast(foldToolbarLayout2.a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            FoldToolbarLayout foldToolbarLayout3 = this.b;
            if (foldToolbarLayout3 == null) {
                l.c("mFoldToolbarLayout");
            }
            l.b((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(foldToolbarLayout3.a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "mFoldToolbarLayout.app_bar_layout");
            View childAt = customAppBarLayout.getChildAt(r0.getChildCount() - 1);
            if (ZeusTransformUtils.instanceOf(childAt, TabLayout.class)) {
                FoldToolbarLayout foldToolbarLayout4 = this.b;
                if (foldToolbarLayout4 == null) {
                    l.c("mFoldToolbarLayout");
                }
                ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(foldToolbarLayout4.a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(childAt);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams childParams) {
        if (childParams != null) {
            if (childParams.width == -1 && childParams.height == -2) {
                return childParams;
            }
            childParams.width = -1;
            childParams.height = -2;
            if (ZeusTransformUtils.instanceOf(childParams, CollapsingToolbarLayout.a.class)) {
                if (Build.VERSION.SDK_INT >= 19) {
                    return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new CollapsingToolbarLayout.a((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(childParams, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new CollapsingToolbarLayout.a(new ViewGroup.LayoutParams(childParams)), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (ZeusTransformUtils.instanceOf(childParams, CoordinatorLayout.LayoutParams.class)) {
                CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(childParams, CoordinatorLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                layoutParams.setBehavior((CoordinatorLayout.Behavior) ZeusTransformUtils.preCheckCast(new AppBarLayout.ScrollingViewBehavior(), CoordinatorLayout.Behavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (ZeusTransformUtils.instanceOf(childParams, Toolbar.LayoutParams.class)) {
                return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new Toolbar.LayoutParams((Toolbar.LayoutParams) ZeusTransformUtils.preCheckCast(childParams, Toolbar.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        CoordinatorLayout.LayoutParams layoutParams2 = new CoordinatorLayout.LayoutParams(-1, -2);
        layoutParams2.setBehavior((CoordinatorLayout.Behavior) ZeusTransformUtils.preCheckCast(new AppBarLayout.ScrollingViewBehavior(), CoordinatorLayout.Behavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @LynxUIMethod
    public void setFoldExpanded(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("success", false);
        if (readableMap.hasKey("expanded")) {
            double d2 = readableMap.getDouble("expanded", -9999);
            if (d2 < 0 || d2 > 1) {
                ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("msg", "expanded value must be 0~1");
            } else {
                if (readableMap.hasKey("enableAnimation") ? readableMap.getBoolean("enableAnimation") : true) {
                    a(d2);
                } else {
                    b(d2);
                }
                ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("success", true);
            }
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("msg", "no index key");
        }
        if (callback2 != null) {
            callback2.invoke(0, javaOnlyMap);
        }
    }

    /* compiled from: LynxFoldView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/reflect/Method;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends m implements Function0<Method> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Method invoke() {
            Class superclass = AppBarLayout.Behavior.class.getSuperclass();
            Method method = null;
            Method method2 = (Method) ZeusTransformUtils.preCheckCast((Object) null, Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (superclass != null) {
                try {
                    method = superclass.getDeclaredMethod("setHeaderTopBottomOffset", CoordinatorLayout.class, AppBarLayout.class, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                } catch (Exception e) {
                    LLog.e("LynxFoldView", "init animateOffsetToMethod error " + e.getMessage());
                }
            }
            method2 = method;
            if (method2 != null) {
                method2.setAccessible(true);
            }
            return method2;
        }
    }

    /* compiled from: LynxFoldView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/reflect/Method;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<Method> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Method invoke() {
            Class superclass = AppBarLayout.Behavior.class.getSuperclass();
            Method method = null;
            Method method2 = (Method) ZeusTransformUtils.preCheckCast((Object) null, Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (superclass != null) {
                try {
                    method = superclass.getDeclaredMethod("animateOffsetTo", CoordinatorLayout.class, AppBarLayout.class, Integer.TYPE, Float.TYPE);
                } catch (Exception e) {
                    LLog.e("LynxFoldView", "init animateOffsetToMethod error " + e.getMessage());
                }
            }
            method2 = method;
            if (method2 != null) {
                method2.setAccessible(true);
            }
            return method2;
        }
    }

    private final void a(double d2) {
        FoldToolbarLayout foldToolbarLayout = this.b;
        if (foldToolbarLayout == null) {
            l.c("mFoldToolbarLayout");
        }
        CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) ZeusTransformUtils.preCheckCast(foldToolbarLayout.a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(customAppBarLayout, "appBarLayout");
        ViewGroup.LayoutParams layoutParams = customAppBarLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.support.design.widget.CoordinatorLayout.LayoutParams");
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBehavior();
        if (ZeusTransformUtils.instanceOf(behavior, AppBarLayout.Behavior.class)) {
            try {
                Method c2 = c();
                if (c2 != null) {
                    Object[] objArr = new Object[4];
                    FoldToolbarLayout foldToolbarLayout2 = this.b;
                    if (foldToolbarLayout2 == null) {
                        l.c("mFoldToolbarLayout");
                    }
                    objArr[0] = foldToolbarLayout2;
                    objArr[1] = customAppBarLayout;
                    objArr[2] = Integer.valueOf(0 - ((int) (customAppBarLayout.getTotalScrollRange() * (1 - d2))));
                    objArr[3] = 0;
                    c2.invoke(behavior, objArr);
                }
            } catch (Exception e2) {
                LLog.e("LynxFoldView", "invoke animateOffsetToMethod error " + e2.getMessage());
            }
        }
    }

    private final void b(double d2) {
        FoldToolbarLayout foldToolbarLayout = this.b;
        if (foldToolbarLayout == null) {
            l.c("mFoldToolbarLayout");
        }
        CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) ZeusTransformUtils.preCheckCast(foldToolbarLayout.a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(customAppBarLayout, "appBarLayout");
        ViewGroup.LayoutParams layoutParams = customAppBarLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.support.design.widget.CoordinatorLayout.LayoutParams");
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBehavior();
        if (ZeusTransformUtils.instanceOf(behavior, AppBarLayout.Behavior.class)) {
            try {
                Method b2 = b();
                if (b2 != null) {
                    Object[] objArr = new Object[5];
                    FoldToolbarLayout foldToolbarLayout2 = this.b;
                    if (foldToolbarLayout2 == null) {
                        l.c("mFoldToolbarLayout");
                    }
                    objArr[0] = foldToolbarLayout2;
                    objArr[1] = customAppBarLayout;
                    objArr[2] = Integer.valueOf(0 - ((int) (customAppBarLayout.getTotalScrollRange() * (1 - d2))));
                    objArr[3] = Integer.MIN_VALUE;
                    objArr[4] = Integer.valueOf(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
                    b2.invoke(behavior, objArr);
                }
            } catch (Exception e2) {
                LLog.e("LynxFoldView", "invoke doOffsetToMethodWithoutAnim error " + e2.getMessage());
            }
        }
    }

    @LynxProp(defaultBoolean = true, name = "scroll-enable")
    public final void setScrollEnable(boolean enable) {
        FoldToolbarLayout foldToolbarLayout = this.b;
        if (foldToolbarLayout == null) {
            l.c("mFoldToolbarLayout");
        }
        foldToolbarLayout.setScrollEnable(enable);
        FoldToolbarLayout foldToolbarLayout2 = this.b;
        if (foldToolbarLayout2 == null) {
            l.c("mFoldToolbarLayout");
        }
        ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(foldToolbarLayout2.findViewById(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setScrollEnable(enable);
    }

    @LynxProp(defaultFloat = 0.01f, name = "granularity")
    public final void setGranularity(float granularity) {
        this.e = granularity;
    }

    @LynxProp(defaultBoolean = false, name = "compat-container-popup")
    public final void setCompatContainerPopup(boolean enable) {
        FoldToolbarLayout foldToolbarLayout = this.b;
        if (foldToolbarLayout == null) {
            l.c("mFoldToolbarLayout");
        }
        foldToolbarLayout.setCompatContainerPopup(enable);
    }
}
