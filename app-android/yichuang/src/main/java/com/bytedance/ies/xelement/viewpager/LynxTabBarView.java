package com.bytedance.ies.xelement.viewpager;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.viewpager.childitem.LynxTabbarItem;
import com.bytedance.ies.xelement.viewpager.util.Utils;
import com.google.android.material.tabs.TabLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.aa;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.o;
import kotlin.p;
import kotlin.u;

/* compiled from: LynxTabBarView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0018*\u0001\u0015\b\u0016\u0018\u0000 \\2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\\]B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u001fH\u0014J\u0010\u0010 \u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\fJ\u0014\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\u0006\u0010%\u001a\u00020\u0002J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u001fH\u0002J\u001a\u0010'\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u0019H\u0016J\b\u0010+\u001a\u00020\u001cH\u0016J\b\u0010,\u001a\u00020\nH\u0016J\u0006\u0010-\u001a\u00020\u001cJ\u0012\u0010.\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001c\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u0002012\n\b\u0002\u00102\u001a\u0004\u0018\u000103H\u0007J\u0010\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0011H\u0007J\u0010\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001aH\u0007J\u0010\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u0019H\u0016J\u0010\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u0011H\u0007J\u0010\u0010<\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001aH\u0007J\u0010\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u0011H\u0007J\u0010\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u0011H\u0007J\u0010\u0010A\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u0019H\u0002J\u0010\u0010B\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\nH\u0007J\u001e\u0010D\u001a\u00020\u001c2\u0014\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020F\u0018\u00010\u0018H\u0016J\u0010\u0010G\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u0019H\u0016J\u0010\u0010I\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\nH\u0007J\u0010\u0010J\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020\u000fH\u0002J\u0010\u0010L\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0011H\u0007J\u0010\u0010M\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0011H\u0007J\u0010\u0010N\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001aH\u0007J\u0010\u0010O\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0011H\u0007J\u0010\u0010P\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0011H\u0007J\u0010\u0010Q\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0011H\u0007J\u0010\u0010R\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0011H\u0007J\u0010\u0010S\u001a\u00020\u001c2\u0006\u0010T\u001a\u00020\u0019H\u0007J\u0010\u0010U\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020\u0019H\u0007J\u0010\u0010W\u001a\u00020\u001c2\u0006\u0010X\u001a\u00020\u001aH\u0007J\u0018\u0010Y\u001a\u00020\u001c2\u0006\u0010Z\u001a\u00020\u00192\b\b\u0002\u0010[\u001a\u00020\u0019R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/LynxTabBarView;", "Lcom/lynx/tasm/behavior/ui/view/UISimpleView;", "Lcom/google/android/material/tabs/TabLayout;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "customViewList", "Ljava/util/ArrayList;", "Lcom/bytedance/ies/xelement/viewpager/BarItemLinearLayout;", "disableAttachEvent", "", "mClickedTab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "mEnableTabChangedEvent", "mTabClickListenerListener", "Lcom/bytedance/ies/xelement/viewpager/LynxTabBarView$IOnTabClickListener;", "mTabHeightRpx", "", "mTabInterspaceDp", "mTabLayout", "mTabSelectedListener", "com/bytedance/ies/xelement/viewpager/LynxTabBarView$mTabSelectedListener$1", "Lcom/bytedance/ies/xelement/viewpager/LynxTabBarView$mTabSelectedListener$1;", "mTag", "", "", "", "bindTabOnSelectedListener", "", "checkBackgroundResource", "createView", "Landroid/content/Context;", "findTabIndex", "tab", "generateLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "childParams", "getTabLayout", "initDefaultValue", "insertChild", "child", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "measure", "needCustomLayout", "refreshCustomView", "removeChild", "selectTab", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "callback", "Lcom/lynx/react/bridge/Callback;", "set", "value", "setBackground", "color", "setBackgroundColor", "backgroundColor", "setBorderHeight", "height", "setBorderLineColor", "setBorderTop", "top", "setBorderWidth", "width", "setCurrentSelectIndex", "setDisableAttachEvent", "disable", "setEvents", EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, "Lcom/lynx/tasm/event/EventsListener;", "setLynxDirection", "direction", "setOriginChangeEvent", "setTabClickListenerListener", "tabClickListener", "setTabHeight", "setTabHeightRpx", "setTabIndicatorColor", "setTabIndicatorHeight", "setTabIndicatorRadius", "setTabIndicatorWidth", "setTabInterspace", "setTabPaddingLeft", "left", "setTabPaddingRight", "right", "setTablayoutGravity", "gravity", "updatedTabbarCustomView", "start", "select", "Companion", "IOnTabClickListener", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTabBarView extends UISimpleView<TabLayout> {
    public static final a a = new a(null);
    private boolean b;
    private TabLayout c;
    private float d;
    private b e;
    private TabLayout.Tab f;
    private boolean g;
    private Map<Integer, String> h;
    private final ArrayList<com.bytedance.ies.xelement.viewpager.a> i;
    private float j;
    private final e k;

    /* compiled from: LynxTabBarView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/LynxTabBarView$IOnTabClickListener;", "", "onTabClicked", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(TabLayout.Tab tab);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return true;
    }

    public LynxTabBarView(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.d = 9.0f;
        this.g = true;
        this.h = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = new ArrayList<>();
        this.j = -1.0f;
        this.k = new e();
    }

    public static final /* synthetic */ TabLayout b(LynxTabBarView lynxTabBarView) {
        TabLayout tabLayout = lynxTabBarView.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        return tabLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxTabBarView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/LynxTabBarView$Companion;", "", "()V", "BEHAVIOR_LABEL", "", "BIND_ON_TAB_CHANGED", "TAG", "createDefaultTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "context", "Landroid/content/Context;", "resetTabPadding", "", "tabLayout", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final TabLayout a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(context2, "context");
            TabLayout tabLayout = new TabLayout(context2);
            tabLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            tabLayout.setTabMode(0);
            tabLayout.setSelectedTabIndicator(ZeusTransformUtils.mapRes(R.drawable.lynx_tab_indicator, "drawable", "lynx_tab_indicator"));
            tabLayout.setSelectedTabIndicatorHeight(-1);
            tabLayout.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.lynx_tab_line_bg, "drawable", "lynx_tab_line_bg"));
            tabLayout.getBackground().mutate();
            Drawable tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
            if (tabSelectedIndicator != null) {
                tabSelectedIndicator.mutate();
            }
            LynxTabBarView.a.a(tabLayout);
            return tabLayout;
        }

        private final void a(TabLayout tabLayout) {
            Object f;
            try {
                o.a aVar = o.a;
                Field declaredField = TabLayout.class.getDeclaredField("tabPaddingStart");
                l.b(declaredField, "tabPaddingStart");
                declaredField.setAccessible(true);
                declaredField.set(tabLayout, 0);
                Field declaredField2 = TabLayout.class.getDeclaredField("tabPaddingEnd");
                l.b(declaredField2, "tabPaddingEnd");
                declaredField2.setAccessible(true);
                declaredField2.set(tabLayout, 0);
                Field declaredField3 = TabLayout.class.getDeclaredField("tabPaddingTop");
                l.b(declaredField3, "tabPaddingTop");
                declaredField3.setAccessible(true);
                declaredField3.set(tabLayout, 0);
                Field declaredField4 = TabLayout.class.getDeclaredField("tabPaddingBottom");
                l.b(declaredField4, "tabPaddingBottom");
                declaredField4.setAccessible(true);
                declaredField4.set(tabLayout, 0);
                Field declaredField5 = TabLayout.class.getDeclaredField("requestedTabMinWidth");
                l.b(declaredField5, "tabMinWidth");
                declaredField5.setAccessible(true);
                declaredField5.set(tabLayout, 0);
                f = o.f(ab.a);
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            if (o.c(f) != null) {
                Log.e("LynxTabBarView", "resetTabPadding error");
            }
        }
    }

    public TabLayout a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        b(context2);
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        return tabLayout;
    }

    /* compiled from: LynxTabBarView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxTabBarView$mTabSelectedListener$1", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "onTabReselected", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements TabLayout.OnTabSelectedListener {
        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }

        e() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            if (LynxTabBarView.this.b) {
                int a = LynxTabBarView.this.a(tab);
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxTabBarView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxTabBarView.this.getSign(), "change");
                String str = (String) ZeusTransformUtils.preCheckCast(LynxTabBarView.this.h.get(Integer.valueOf(a)), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str == null) {
                    str = "";
                }
                cVar.a("tag", str);
                cVar.a("index", Integer.valueOf(a));
                cVar.a("scene", LynxTabBarView.this.f == tab ? "click" : "slide");
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LynxTabBarView.this.f = (TabLayout.Tab) ZeusTransformUtils.preCheckCast((Object) null, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
    }

    private final void b(Context context) {
        this.c = a.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a((b) ZeusTransformUtils.preCheckCast(new c(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        tabLayout.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(new d(), View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LynxTabBarView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxTabBarView$initDefaultValue$1", "Lcom/bytedance/ies/xelement/viewpager/LynxTabBarView$IOnTabClickListener;", "onTabClicked", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements b {
        c() {
        }

        @Override // com.bytedance.ies.xelement.viewpager.LynxTabBarView.b
        public void a(TabLayout.Tab tab) {
            l.d(tab, "tab");
            LynxTabBarView.this.f = tab;
        }
    }

    /* compiled from: LynxTabBarView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxTabBarView$initDefaultValue$2", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
        }

        d() {
        }

        /* compiled from: LynxTabBarView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                LynxTabBarView.this.d();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            LynxTabBarView.b(LynxTabBarView.this).post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int direction) {
        super.setLynxDirection(direction);
        if (direction == 2 || direction == 2) {
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            ViewCompat.setLayoutDirection((View) ZeusTransformUtils.preCheckCast(tabLayout, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
            return;
        }
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        ViewCompat.setLayoutDirection((View) ZeusTransformUtils.preCheckCast(tabLayout2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int index) {
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class) && ZeusTransformUtils.instanceOf(child, LynxTabbarItem.class)) {
            ((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.preCheckCast(this, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.mChildren.add(index, child);
            com.bytedance.ies.xelement.viewpager.a aVar = new com.bytedance.ies.xelement.viewpager.a((Context) ZeusTransformUtils.preCheckCast(this.mContext, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.setOverflow(((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getOverflow());
            aVar.addView(((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView());
            ((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((View) ZeusTransformUtils.preCheckCast(aVar, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.i.add(index, aVar);
            if (((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getProps().containsKey("tag")) {
                this.h.put(Integer.valueOf(index), String.valueOf(((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getProps().get("tag")));
            }
            a(index, ((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getE() ? index : 0);
            LynxTabbarItem lynxTabbarItem = (LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            lynxTabbarItem.a(index, tabLayout);
            return;
        }
        Log.e("LynxTabBarView", "child didn't match LynxTabbarItem");
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class) && ZeusTransformUtils.instanceOf(child, LynxTabbarItem.class)) {
            this.mChildren.remove(child);
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.i, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View d2 = ((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getD();
            if (collection == null) {
                throw new u("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
            aa.a(collection).remove(d2);
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            tabLayout.removeTab(((LynxTabbarItem) ZeusTransformUtils.preCheckCast(child, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC());
        }
    }

    public final TabLayout a() {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        return tabLayout;
    }

    public final void b() {
        Object obj;
        Integer b2;
        List<LynxBaseUI> list = this.mChildren;
        l.b(list, "mChildren");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(obj, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxTabbarItem.class) && ((LynxTabbarItem) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getE()) {
                break;
            }
        }
        LynxTabbarItem lynxTabbarItem = (LynxTabbarItem) ZeusTransformUtils.preCheckCast(obj, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(0, (lynxTabbarItem == null || (b2 = lynxTabbarItem.getB()) == null) ? 0 : b2.intValue());
    }

    public final void a(int i, int i2) {
        TabLayout.Tab tab;
        int size = this.mChildren.size();
        while (i < size) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            w.d dVar = new w.d();
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            dVar.a = tabLayout.getTabAt(i);
            if (((TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                TabLayout tabLayout2 = this.c;
                if (tabLayout2 == null) {
                    l.c("mTabLayout");
                }
                TabLayout.Tab newTab = tabLayout2.newTab();
                TabLayout tabLayout3 = this.c;
                if (tabLayout3 == null) {
                    l.c("mTabLayout");
                }
                tabLayout3.addTab(newTab);
                dVar.a = newTab;
            }
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxTabbarItem.class)) {
                ((LynxTabbarItem) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxTabbarItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (i2 == i && (tab = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                tab.select();
            }
            TabLayout.Tab tab2 = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (tab2 != null) {
                tab2.setCustomView((View) ZeusTransformUtils.preCheckCast(this.i.get(i), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            TabLayout.Tab tab3 = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(tab3 != null ? tab3.view : null, LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(0);
            }
            Utils utils = Utils.a;
            j jVar = this.mContext;
            l.b(jVar, "this@LynxTabBarView.mContext");
            int a2 = utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.d);
            TabLayout.Tab tab4 = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View customView = tab4 != null ? tab4.getCustomView() : null;
            if (customView == null) {
                l.a();
            }
            TabLayout.Tab tab5 = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View customView2 = tab5 != null ? tab5.getCustomView() : null;
            if (customView2 == null) {
                l.a();
            }
            l.b(customView2, "tabAti?.customView!!");
            int paddingTop = customView2.getPaddingTop();
            TabLayout.Tab tab6 = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View customView3 = tab6 != null ? tab6.getCustomView() : null;
            if (customView3 == null) {
                l.a();
            }
            l.b(customView3, "tabAti?.customView!!");
            ViewCompat.setPaddingRelative(customView, a2, paddingTop, a2, customView3.getPaddingBottom());
            TabLayout.Tab tab7 = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(dVar.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TabLayout.TabView tabView = tab7 != null ? tab7.view : null;
            if (tabView == null) {
                throw new u("null cannot be cast to non-null type android.view.View");
            }
            ((View) ZeusTransformUtils.preCheckCast(tabView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(dVar), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxTabBarView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements View.OnClickListener {
        final /* synthetic */ w.d b;

        f(w.d dVar) {
            this.b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = LynxTabBarView.this.e;
            if (bVar != null) {
                TabLayout.Tab tab = (TabLayout.Tab) ZeusTransformUtils.preCheckCast(this.b.a, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (tab == null) {
                    l.a();
                }
                bVar.a(tab);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> events) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        Log.d("LynxTabBarView", "events: " + map);
        if (map != null) {
            this.b = map.containsKey("change");
        }
    }

    public final int a(TabLayout.Tab tab) {
        if (tab == null) {
            return 0;
        }
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        if (tabLayout == null) {
            l.a();
        }
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout tabLayout2 = this.c;
            if (tabLayout2 == null) {
                l.c("mTabLayout");
            }
            if (tabLayout2.getTabAt(i) == tab) {
                return i;
            }
        }
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams childParams) {
        return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LinearLayout.LayoutParams(-2, -2), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void a(int i) {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        TabLayout.Tab tabAt = tabLayout.getTabAt(i);
        if (tabAt != null) {
            tabAt.select();
        }
    }

    private final void a(b bVar) {
        this.e = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void c() {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        if (tabLayout.getBackground() == null) {
            TabLayout tabLayout2 = this.c;
            if (tabLayout2 == null) {
                l.c("mTabLayout");
            }
            tabLayout2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.lynx_tab_line_bg, "drawable", "lynx_tab_line_bg"));
            TabLayout tabLayout3 = this.c;
            if (tabLayout3 == null) {
                l.c("mTabLayout");
            }
            tabLayout3.getBackground().mutate();
        }
    }

    @LynxProp(name = "background")
    public final void setBackground(String color) {
        l.d(color, "color");
        c();
        if (Build.VERSION.SDK_INT < 23) {
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            tabLayout.setBackgroundColor(Utils.a.a(color));
            return;
        }
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        Drawable background = tabLayout2.getBackground();
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        ((GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColor(Utils.a.a(color));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBackgroundColor(int backgroundColor) {
        c();
        if (Build.VERSION.SDK_INT < 23) {
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            tabLayout.setBackgroundColor(backgroundColor);
            return;
        }
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        Drawable background = tabLayout2.getBackground();
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        ((GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColor(backgroundColor);
    }

    @LynxProp(name = "tab-indicator-color")
    public final void setTabIndicatorColor(String color) {
        l.d(color, "color");
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        tabLayout.setSelectedTabIndicatorColor(Utils.a.a(color));
    }

    @LynxProp(name = "tab-inter-space")
    public final void setTabInterspace(float value) {
        this.d = value / 2;
    }

    @LynxProp(name = "tab-height")
    public final void setTabHeight(float value) {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        ViewGroup.LayoutParams layoutParams = tabLayout.getLayoutParams();
        if (layoutParams != null) {
            Utils utils = Utils.a;
            j jVar = this.mContext;
            l.b(jVar, "this.mContext");
            layoutParams.height = utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), value);
        }
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        tabLayout2.requestLayout();
    }

    @LynxProp(name = "tab-height-rpx")
    public final void setTabHeightRpx(float value) {
        this.j = value;
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        ViewGroup.LayoutParams layoutParams = tabLayout.getLayoutParams();
        if (layoutParams != null) {
            Utils utils = Utils.a;
            j jVar = this.mContext;
            l.b(jVar, "this.mContext");
            layoutParams.height = utils.b((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.j);
        }
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        tabLayout2.requestLayout();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        if (this.j > 0) {
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            ViewGroup.LayoutParams layoutParams = tabLayout.getLayoutParams();
            if (layoutParams != null) {
                Utils utils = Utils.a;
                j jVar = this.mContext;
                l.b(jVar, "this.mContext");
                layoutParams.height = utils.b((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.j);
            }
        }
        super.measure();
    }

    @LynxProp(name = "tab-padding-left")
    public final void setTabPaddingLeft(int left) {
        try {
            o.a aVar = o.a;
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            Field declaredField = tabLayout.getClass().getDeclaredField("contentInsetStart");
            l.b(declaredField, "contentInsetStart");
            declaredField.setAccessible(true);
            TabLayout tabLayout2 = this.c;
            if (tabLayout2 == null) {
                l.c("mTabLayout");
            }
            Utils utils = Utils.a;
            j jVar = this.mContext;
            l.b(jVar, "mContext");
            declaredField.set(tabLayout2, Integer.valueOf(utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), left)));
            TabLayout tabLayout3 = this.c;
            if (tabLayout3 == null) {
                l.c("mTabLayout");
            }
            Method declaredMethod = tabLayout3.getClass().getDeclaredMethod("applyModeAndGravity", new Class[0]);
            l.b(declaredMethod, "applyModeAndGravity");
            declaredMethod.setAccessible(true);
            TabLayout tabLayout4 = this.c;
            if (tabLayout4 == null) {
                l.c("mTabLayout");
            }
            o.f(declaredMethod.invoke(tabLayout4, new Object[0]));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    @LynxProp(name = "tab-padding-right")
    public final void setTabPaddingRight(int right) {
        try {
            o.a aVar = o.a;
            TabLayout tabLayout = this.c;
            if (tabLayout == null) {
                l.c("mTabLayout");
            }
            Field declaredField = tabLayout.getClass().getDeclaredField("slidingTabIndicator");
            l.b(declaredField, "slidingTabIndicatorField");
            declaredField.setAccessible(true);
            TabLayout tabLayout2 = this.c;
            if (tabLayout2 == null) {
                l.c("mTabLayout");
            }
            Object obj = declaredField.get(tabLayout2);
            if (obj == null) {
                throw new u("null cannot be cast to non-null type android.widget.LinearLayout");
            }
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(obj, LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View view = (View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int paddingStart = linearLayout.getPaddingStart();
            int top = linearLayout.getTop();
            Utils utils = Utils.a;
            j jVar = this.mContext;
            l.b(jVar, "mContext");
            ViewCompat.setPaddingRelative(view, paddingStart, top, utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), right), linearLayout.getBottom());
            TabLayout tabLayout3 = this.c;
            if (tabLayout3 == null) {
                l.c("mTabLayout");
            }
            tabLayout3.requestLayout();
            o.f(ab.a);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    @LynxProp(name = "tab-indicator-width")
    public final void setTabIndicatorWidth(float value) {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
        if (tabSelectedIndicator == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(tabSelectedIndicator, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils utils = Utils.a;
        l.b(this.mContext, "this.mContext");
        gradientDrawable.setSize((int) (utils.a((Context) ZeusTransformUtils.preCheckCast(r4, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) * (value / 375)), gradientDrawable.getIntrinsicHeight());
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        tabLayout2.requestLayout();
    }

    @LynxProp(name = "tab-indicator-height")
    public final void setTabIndicatorHeight(float value) {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
        if (tabSelectedIndicator == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(tabSelectedIndicator, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int intrinsicWidth = gradientDrawable.getIntrinsicWidth();
        Utils utils = Utils.a;
        j jVar = this.mContext;
        l.b(jVar, "this.mContext");
        gradientDrawable.setSize(intrinsicWidth, utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), value));
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        tabLayout2.requestLayout();
    }

    @LynxProp(name = "tab-indicator-radius")
    public final void setTabIndicatorRadius(float value) {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
        if (tabSelectedIndicator == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(tabSelectedIndicator, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils utils = Utils.a;
        l.b(this.mContext, "this.mContext");
        gradientDrawable.setCornerRadius(utils.a((Context) ZeusTransformUtils.preCheckCast(r4, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), value));
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        tabLayout2.requestLayout();
    }

    @LynxProp(name = "tab-indicator-top")
    public final void set(float value) {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
        if (tabSelectedIndicator == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        LayerDrawable layerDrawable = (LayerDrawable) ZeusTransformUtils.preCheckCast(tabSelectedIndicator, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils utils = Utils.a;
        j jVar = this.mContext;
        l.b(jVar, "this.mContext");
        layerDrawable.setLayerInset(0, 0, 0, 0, utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), value));
    }

    @LynxProp(name = "tab-layout-gravity")
    public final void setTablayoutGravity(String gravity) {
        Object obj;
        l.d(gravity, "gravity");
        Locale locale = Locale.ROOT;
        l.b(locale, "Locale.ROOT");
        String lowerCase = gravity.toLowerCase(locale);
        l.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        int hashCode = lowerCase.hashCode();
        if (hashCode != -1364013995) {
            if (hashCode != 3143043) {
                if (hashCode == 3317767 && lowerCase.equals("left")) {
                    TabLayout tabLayout = this.c;
                    if (tabLayout == null) {
                        l.c("mTabLayout");
                    }
                    ViewGroup.LayoutParams layoutParams = tabLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                    }
                    TabLayout tabLayout2 = this.c;
                    if (tabLayout2 == null) {
                        l.c("mTabLayout");
                    }
                    tabLayout2.requestLayout();
                    return;
                }
                return;
            }
            if (lowerCase.equals(LynxVideoManagerLite.FILL)) {
                TabLayout tabLayout3 = this.c;
                if (tabLayout3 == null) {
                    l.c("mTabLayout");
                }
                tabLayout3.setTabMode(1);
                TabLayout tabLayout4 = this.c;
                if (tabLayout4 == null) {
                    l.c("mTabLayout");
                }
                ViewGroup.LayoutParams layoutParams2 = tabLayout4.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = -1;
                }
                TabLayout tabLayout5 = this.c;
                if (tabLayout5 == null) {
                    l.c("mTabLayout");
                }
                tabLayout5.setTabGravity(0);
                TabLayout tabLayout6 = this.c;
                if (tabLayout6 == null) {
                    l.c("mTabLayout");
                }
                tabLayout6.requestLayout();
                return;
            }
            return;
        }
        if (lowerCase.equals("center")) {
            TabLayout tabLayout7 = this.c;
            if (tabLayout7 == null) {
                l.c("mTabLayout");
            }
            tabLayout7.setTabGravity(1);
            TabLayout tabLayout8 = this.c;
            if (tabLayout8 == null) {
                l.c("mTabLayout");
            }
            ViewGroup.LayoutParams layoutParams3 = tabLayout8.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = -1;
            }
            try {
                o.a aVar = o.a;
                TabLayout tabLayout9 = this.c;
                if (tabLayout9 == null) {
                    l.c("mTabLayout");
                }
                Class<?> cls = tabLayout9.getClass();
                obj = null;
                Field declaredField = cls != null ? cls.getDeclaredField("slidingTabIndicator") : null;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                if (declaredField != null) {
                    TabLayout tabLayout10 = this.c;
                    if (tabLayout10 == null) {
                        l.c("mTabLayout");
                    }
                    obj = declaredField.get(tabLayout10);
                }
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.f(p.a(th));
            }
            if (obj == null) {
                throw new u("null cannot be cast to non-null type android.widget.LinearLayout");
            }
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(obj, LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            linearLayout.setGravity(17);
            linearLayout.getLayoutParams().width = -2;
            o.f(ab.a);
            TabLayout tabLayout11 = this.c;
            if (tabLayout11 == null) {
                l.c("mTabLayout");
            }
            tabLayout11.requestLayout();
        }
    }

    @LynxProp(name = "border-height")
    public final void setBorderHeight(float height) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        c();
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable background = tabLayout.getBackground();
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(1);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int intrinsicWidth = gradientDrawable.getIntrinsicWidth();
        Utils utils = Utils.a;
        j jVar = this.mContext;
        l.b(jVar, "this.mContext");
        gradientDrawable.setSize(intrinsicWidth, utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), height));
    }

    @LynxProp(name = "border-top")
    public final void setBorderTop(float top) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        c();
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable background = tabLayout.getBackground();
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        LayerDrawable layerDrawable = (LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils utils = Utils.a;
        j jVar = this.mContext;
        l.b(jVar, "this.mContext");
        layerDrawable.setLayerInset(0, 0, 0, 0, utils.a((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), top));
    }

    @LynxProp(name = "border-width")
    public final void setBorderWidth(float width) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        c();
        Utils utils = Utils.a;
        l.b(this.mContext, "this.mContext");
        int a2 = (int) (utils.a((Context) ZeusTransformUtils.preCheckCast(r1, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) * (width / 375));
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable background = tabLayout.getBackground();
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(1);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        gradientDrawable.setSize(a2, gradientDrawable.getIntrinsicHeight());
    }

    @LynxProp(name = "border-color")
    public final void setBorderLineColor(String color) {
        l.d(color, "color");
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        c();
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        Drawable background = tabLayout.getBackground();
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(1);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        ((GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColor(Utils.a.a(color));
    }

    @LynxProp(defaultBoolean = true, name = "disable-attach-event")
    public final void setDisableAttachEvent(boolean disable) {
        this.g = disable;
    }

    @LynxProp(defaultBoolean = false, name = "android-force-bind-change-event")
    public final void setOriginChangeEvent(boolean disable) {
        if (((LynxTabBarView) ZeusTransformUtils.preCheckCast(this, LynxTabBarView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c != null) {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            l.c("mTabLayout");
        }
        tabLayout.addOnTabSelectedListener((TabLayout.BaseOnTabSelectedListener) ZeusTransformUtils.preCheckCast(this.k, TabLayout.BaseOnTabSelectedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (this.g) {
            return;
        }
        e eVar = this.k;
        TabLayout tabLayout2 = this.c;
        if (tabLayout2 == null) {
            l.c("mTabLayout");
        }
        TabLayout tabLayout3 = this.c;
        if (tabLayout3 == null) {
            l.c("mTabLayout");
        }
        eVar.onTabSelected(tabLayout2.getTabAt(tabLayout3.getSelectedTabPosition()));
    }

    @LynxUIMethod
    public final void selectTab(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("success", false);
        if (readableMap.hasKey("index")) {
            int i = readableMap.getInt("index");
            if (i >= 0) {
                TabLayout tabLayout = this.c;
                if (tabLayout == null) {
                    l.c("mTabLayout");
                }
                if (i < tabLayout.getTabCount()) {
                    a(i);
                    ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("success", true);
                    if (callback2 != null) {
                        callback2.invoke(0, javaOnlyMap);
                        return;
                    }
                    return;
                }
            }
            ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("msg", "index out of bounds");
            if (callback2 != null) {
                callback2.invoke(0, javaOnlyMap);
                return;
            }
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("msg", "no index key");
        if (callback2 != null) {
            callback2.invoke(0, javaOnlyMap);
        }
    }
}
