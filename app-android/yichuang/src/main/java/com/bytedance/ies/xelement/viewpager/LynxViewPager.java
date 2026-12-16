package com.bytedance.ies.xelement.viewpager;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.viewpager.Pager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.ies.xelement.viewpager.util.Utils;
import com.google.android.material.tabs.TabLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.n;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;

/* compiled from: LynxViewPager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b#\b\u0016\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001bB\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015H\u0014J\u001a\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0015H\u0002J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0017H\u0016J\b\u0010\"\u001a\u00020\u001dH\u0016J\b\u0010#\u001a\u00020\fH\u0016J\b\u0010$\u001a\u00020\u001dH\u0002J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u001c\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*H\u0007J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\nH\u0002J\u0018\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\nH\u0002J \u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00172\u0006\u00102\u001a\u00020\nH\u0002J\u0010\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\fH\u0007J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\nH\u0007J\u0010\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u000209H\u0007J\u0010\u0010:\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\nH\u0007J\u0010\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u000209H\u0007J\u001e\u0010=\u001a\u00020\u001d2\u0014\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020@\u0018\u00010?H\u0016J\u0010\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\nH\u0007J\u0010\u0010C\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\u0017H\u0016J\u0010\u0010E\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020\u0017H\u0007J\u0010\u0010G\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\nH\u0007J\u0010\u0010H\u001a\u00020\u001d2\u0006\u0010I\u001a\u000209H\u0007J\u0010\u0010J\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\fH\u0007J\u0010\u0010K\u001a\u00020\u001d2\u0006\u0010L\u001a\u000209H\u0007J\u0010\u0010M\u001a\u00020\u001d2\u0006\u0010L\u001a\u000209H\u0007J\u0010\u0010N\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\nH\u0007J\u0010\u0010O\u001a\u00020\u001d2\u0006\u0010L\u001a\u000209H\u0007J\u0010\u0010P\u001a\u00020\u001d2\u0006\u0010L\u001a\u000209H\u0007J\u0010\u0010Q\u001a\u00020\u001d2\u0006\u0010L\u001a\u000209H\u0007J\u0010\u0010R\u001a\u00020\u001d2\u0006\u0010L\u001a\u000209H\u0007J\u0010\u0010S\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u0017H\u0007J\u0010\u0010U\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020\u0017H\u0007J\u0010\u0010W\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020\u0017H\u0007J\u0010\u0010Y\u001a\u00020\u001d2\u0006\u0010Z\u001a\u00020\u0017H\u0007J\u0010\u0010[\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\nH\u0007J\u0010\u0010\\\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020\nH\u0007J\u0010\u0010^\u001a\u00020\u001d2\u0006\u0010_\u001a\u00020\nH\u0007J\u0010\u0010`\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\nH\u0007J\u0010\u0010a\u001a\u00020\u001d2\u0006\u0010I\u001a\u000209H\u0007R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/LynxViewPager;", "Lcom/lynx/tasm/behavior/ui/view/UISimpleView;", "Lcom/bytedance/ies/xelement/viewpager/Pager;", "Lcom/lynx/tasm/behavior/ui/LynxViewCurrentIndexHelper;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mClickedTab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "mCurrentOffset", "", "mEnableChangeEvent", "", "mEnableOffsetChangeEvent", "mEnableTabBarCellAppear", "mEnableTabBarCellDisappear", "mFirstSelected", "mOnTabSelectedListener", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "mPager", "createView", "Landroid/content/Context;", "findTabIndex", "", "tabbar", "Lcom/google/android/material/tabs/TabLayout;", "tab", "getCurrentIndex", "initDefaultValue", "", "insertChild", "child", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "layoutChildren", "needCustomLayout", "notifyDefaultTabSelected", "removeChild", "selectTab", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "callback", "Lcom/lynx/react/bridge/Callback;", "sendOffsetChangeEvent", "offset", "sendTabBarExposureEvent", "position", "type", "sendTabChangeEvent", "tag", "scene", "setAllowHorizontalGesture", "enable", "setBackground", "color", "setBorderHeight", "height", "", "setBorderLineColor", "setBorderWidth", "width", "setEvents", EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, "", "Lcom/lynx/tasm/event/EventsListener;", "setIndicatorVisibility", "bool", "setLynxDirection", "direction", "setSelect", "selectIndex", "setSelectedTextColor", "setSelectedTextSize", "textSize", "setTabBarDragEnable", "setTabHeight", "value", "setTabHeightRpx", "setTabIndicatorColor", "setTabIndicatorHeight", "setTabIndicatorRadius", "setTabIndicatorWidth", "setTabInterspace", "setTabPaddingBottom", "bottom", "setTabPaddingLeft", "left", "setTabPaddingRight", "right", "setTabPaddingTop", "top", "setTabbarBackground", "setTablayoutGravity", "gravity", "setTextBoldMode", "boldMode", "setUnSelectedTextColor", "setUnSelectedTextSize", "Companion", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxViewPager extends UISimpleView<Pager> implements com.lynx.tasm.behavior.ui.c {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private Pager f;
    private TabLayout.Tab g;
    private boolean h;
    private String i;
    private TabLayout.OnTabSelectedListener j;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return true;
    }

    public LynxViewPager(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.h = true;
        this.i = "";
    }

    public static final /* synthetic */ Pager a(LynxViewPager lynxViewPager) {
        Pager pager = lynxViewPager.f;
        if (pager == null) {
            l.c("mPager");
        }
        return pager;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/LynxViewPager$Companion;", "", "()V", "BIND_OFFSET_CHANGE", "", "BIND_ON_CHANGED", "BIND_TAB_BAR_CELL_APPEAR", "BIND_TAB_BAR_CELL_DISAPPEAR", "SEEKBAR_BEHAVIOR_LABEL", "TAG", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public Pager a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        this.f = new Pager(context2);
        ((j) ZeusTransformUtils.preCheckCast(context2, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((n) ZeusTransformUtils.preCheckCast(new b(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.getJ().setMInterceptTouchEventListener((Pager.f) ZeusTransformUtils.preCheckCast(new c(), Pager.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        b(context2);
        Pager pager2 = this.f;
        if (pager2 == null) {
            l.c("mPager");
        }
        return pager2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onFinish"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements n {
        b() {
        }

        @Override // com.lynx.tasm.behavior.n
        public final void a() {
            LynxViewPager.a(LynxViewPager.this).b();
        }
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxViewPager$createView$2", "Lcom/bytedance/ies/xelement/viewpager/Pager$InterceptTouchEventListener;", "interceptTouchEvent", "", "intercept", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Pager.f {
        c() {
        }

        @Override // com.bytedance.ies.xelement.viewpager.Pager.f
        public void a(boolean z) {
            j jVar;
            if (!z || (jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxViewPager.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            jVar.i();
        }
    }

    private final void b(Context context) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.j = (TabLayout.OnTabSelectedListener) ZeusTransformUtils.preCheckCast(new d(), TabLayout.OnTabSelectedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Pager pager2 = this.f;
        if (pager2 == null) {
            l.c("mPager");
        }
        TabLayout.OnTabSelectedListener onTabSelectedListener = this.j;
        if (onTabSelectedListener == null) {
            l.a();
        }
        pager2.setTabSelectedListener$x_element_fold_view_newelement(onTabSelectedListener);
        Pager pager3 = this.f;
        if (pager3 == null) {
            l.c("mPager");
        }
        pager3.setTabClickListenerListener((Pager.d) ZeusTransformUtils.preCheckCast(new e(), Pager.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Pager pager4 = this.f;
        if (pager4 == null) {
            l.c("mPager");
        }
        pager4.getJ().addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new f(), ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Pager pager5 = this.f;
        if (pager5 == null) {
            l.c("mPager");
        }
        pager5.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(new g(), View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxViewPager$initDefaultValue$1", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "onTabReselected", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements TabLayout.OnTabSelectedListener {
        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        d() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
            View customView;
            TextView textView;
            if (tab == null || (customView = tab.getCustomView()) == null || (textView = (TextView) ZeusTransformUtils.preCheckCast(customView.findViewById(R.id.text1), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            LynxViewPager.a(LynxViewPager.this).setUnSelectedTextStyle(textView);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            View customView;
            TextView textView;
            String str;
            if (tab != null && (customView = tab.getCustomView()) != null && (textView = (TextView) ZeusTransformUtils.preCheckCast(customView.findViewById(R.id.text1), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                LynxViewPager.a(LynxViewPager.this).setSelectedTextStyle(textView);
                if (LynxViewPager.this.b) {
                    LynxViewPager lynxViewPager = LynxViewPager.this;
                    String obj = textView.getText().toString();
                    LynxViewPager lynxViewPager2 = LynxViewPager.this;
                    int a = lynxViewPager2.a(LynxViewPager.a(lynxViewPager2).getN(), tab);
                    if (LynxViewPager.this.h) {
                        str = "";
                    } else {
                        str = LynxViewPager.this.g == tab ? "click" : "slide";
                    }
                    lynxViewPager.a(obj, a, str);
                    LynxViewPager.this.h = false;
                }
            }
            LynxViewPager.this.g = (TabLayout.Tab) ZeusTransformUtils.preCheckCast((Object) null, TabLayout.Tab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxViewPager$initDefaultValue$2", "Lcom/bytedance/ies/xelement/viewpager/Pager$IOnTabClickListener;", "onTabClicked", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements Pager.d {
        e() {
        }

        @Override // com.bytedance.ies.xelement.viewpager.Pager.d
        public void a(TabLayout.Tab tab) {
            l.d(tab, "tab");
            LynxViewPager.this.g = tab;
        }
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxViewPager$initDefaultValue$3", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "index", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements ViewPager.OnPageChangeListener {
        public void onPageScrollStateChanged(int p0) {
        }

        f() {
        }

        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            if (LynxViewPager.this.c) {
                z zVar = z.a;
                String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(position + positionOffset)}, 1));
                l.b(format, "java.lang.String.format(format, *args)");
                if (l.a(format, LynxViewPager.this.i)) {
                    return;
                }
                LynxViewPager.this.i = format;
                LynxViewPager.this.a(format);
            }
        }

        public void onPageSelected(int index) {
            if (LynxViewPager.this.b && LynxViewPager.a(LynxViewPager.this).getN() == null) {
                LynxViewPager.this.a("", index, "slide");
            }
        }
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxViewPager$initDefaultValue$4", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
        }

        g() {
        }

        /* compiled from: LynxViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                LynxViewPager.this.b();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            LynxViewPager.a(LynxViewPager.this).post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        TabLayout n = pager.getN();
        TabLayout.Tab tab = null;
        Integer valueOf = n != null ? Integer.valueOf(n.getSelectedTabPosition()) : null;
        Pager pager2 = this.f;
        if (pager2 == null) {
            l.c("mPager");
        }
        TabLayout n2 = pager2.getN();
        if (n2 != null) {
            tab = n2.getTabAt(valueOf != null ? valueOf.intValue() : 0);
        }
        TabLayout.OnTabSelectedListener onTabSelectedListener = this.j;
        if (onTabSelectedListener != null) {
            onTabSelectedListener.onTabSelected(tab);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i2, String str2) {
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "lynxContext");
        com.lynx.tasm.c j = jVar.j();
        com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(getSign(), "change");
        cVar.a("tag", str);
        cVar.a("index", Integer.valueOf(i2));
        cVar.a("scene", str2);
        j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "lynxContext");
        com.lynx.tasm.c j = jVar.j();
        com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(getSign(), "offsetchange");
        cVar.a("offset", str);
        j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1562311453) {
            if (hashCode != 115212373 || !str.equals("tabbarcellappear")) {
                return;
            }
        } else if (!str.equals("tabbarcelldisappear")) {
            return;
        }
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "lynxContext");
        com.lynx.tasm.c j = jVar.j();
        com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(getSign(), str);
        cVar.a("position", Integer.valueOf(i2));
        j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(TabLayout tabLayout, TabLayout.Tab tab) {
        TabLayout.Tab tabAt;
        int tabCount = tabLayout != null ? tabLayout.getTabCount() : 0;
        for (int i2 = 0; i2 < tabCount; i2++) {
            if (tabLayout != null && (tabAt = tabLayout.getTabAt(i2)) != null) {
                l.b(tabAt, "tabbar?.getTabAt(i) ?: continue");
                if (tabAt == tab) {
                    return i2;
                }
            }
        }
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int index) {
        l.d(child, "child");
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.add(index, child);
            ((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.preCheckCast(this, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (ZeusTransformUtils.instanceOf(child, LynxViewpagerItem.class)) {
                if (((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getProps().hasKey("tag")) {
                    LLog.c("LynxViewPager", "insertChild: at " + index + " with tag = " + ((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
                    Pager pager = this.f;
                    if (pager == null) {
                        l.c("mPager");
                    }
                    pager.a(((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
                    ((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((LynxViewpagerItem.b) ZeusTransformUtils.preCheckCast(new h(index), LynxViewpagerItem.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                Pager pager2 = this.f;
                if (pager2 == null) {
                    l.c("mPager");
                }
                pager2.a((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (ZeusTransformUtils.instanceOf(child, LynxTabBarView.class)) {
                Pager pager3 = this.f;
                if (pager3 == null) {
                    l.c("mPager");
                }
                pager3.setTabLayout((LynxTabBarView) ZeusTransformUtils.preCheckCast(child, LynxTabBarView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            LLog.e("LynxViewPager", "x-viewpager's child illegal, please check behaviors or child tag");
        }
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxViewPager$insertChild$1", "Lcom/bytedance/ies/xelement/viewpager/childitem/LynxViewpagerItem$IPropChaneListener;", "onTagChange", "", "tag", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements LynxViewpagerItem.b {
        final /* synthetic */ int b;

        h(int i) {
            this.b = i;
        }

        @Override // com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem.b
        public void a(String str) {
            l.d(str, "tag");
            LynxViewPager.a(LynxViewPager.this).a(str, this.b);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        l.d(child, "child");
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.remove(child);
            ((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.preCheckCast((Object) null, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (ZeusTransformUtils.instanceOf(child, LynxViewpagerItem.class)) {
                if (((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getProps().hasKey("tag")) {
                    Pager pager = this.f;
                    if (pager == null) {
                        l.c("mPager");
                    }
                    pager.b(((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
                }
                Pager pager2 = this.f;
                if (pager2 == null) {
                    l.c("mPager");
                }
                pager2.b((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(child, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (ZeusTransformUtils.instanceOf(child, LynxTabBarView.class)) {
                Pager pager3 = this.f;
                if (pager3 == null) {
                    l.c("mPager");
                }
                pager3.a((View) ZeusTransformUtils.preCheckCast(((LynxTabBarView) ZeusTransformUtils.preCheckCast(child, LynxTabBarView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            LLog.e("LynxViewPager", "x-viewpager's child illegal, please check behaviors or child tag");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void layoutChildren() {
        List<LynxBaseUI> list = this.mChildren;
        l.b(list, "mChildren");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
        for (int i2 = 0; i2 < size; i2++) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i2), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class) || ViewCompat.isAttachedToWindow(((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView())) {
                if (!needCustomLayout()) {
                    if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
                        lynxBaseUI.layout();
                    }
                } else if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIGroup.class)) {
                    ((UIGroup) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layoutChildren();
                }
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> events) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        if (map != null) {
            this.b = map.containsKey("change");
            this.c = map.containsKey("offsetchange");
            this.d = map.containsKey("tabbarcellappear");
            boolean containsKey = map.containsKey("tabbarcelldisappear");
            this.e = containsKey;
            if (this.d || containsKey) {
                Pager pager = this.f;
                if (pager == null) {
                    l.c("mPager");
                }
                pager.a(getSign(), "tabbarcellappear", "tabbarcelldisappear", (Pager.b.c) ZeusTransformUtils.preCheckCast(new i(), Pager.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* compiled from: LynxViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/ies/xelement/viewpager/LynxViewPager$setEvents$1", "Lcom/bytedance/ies/xelement/viewpager/Pager$Companion$ExposureListener;", "onExposureStateChange", "", "position", "", "type", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements Pager.b.c {
        i() {
        }

        @Override // com.bytedance.ies.xelement.viewpager.Pager.b.c
        public void a(int i, String str) {
            l.d(str, "type");
            LynxViewPager.this.a(i, str);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.c
    public int a() {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        return pager.getJ().getCurrentItem();
    }

    @LynxProp(name = "background")
    public final void setBackground(String color) {
        l.d(color, "color");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setBackgroundColor(Utils.a.a(color));
    }

    @LynxProp(name = "tabbar-background")
    public final void setTabbarBackground(String color) {
        l.d(color, "color");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabbarBackground(color);
    }

    @LynxProp(name = "tab-padding-left")
    public final void setTabPaddingLeft(int left) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabPaddingStart(left);
    }

    @LynxProp(name = "tab-padding-right")
    public final void setTabPaddingRight(int right) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabPaddingEnd(right);
    }

    @LynxProp(name = "tab-padding-top")
    public final void setTabPaddingTop(int top) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabPaddingTop(top);
    }

    @LynxProp(name = "tab-padding-bottom")
    public final void setTabPaddingBottom(int bottom) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabPaddingBottom(bottom);
    }

    @LynxProp(name = "selected-text-size")
    public final void setSelectedTextSize(float textSize) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setSelectedTextSize(textSize);
    }

    @LynxProp(name = "selected-text-color")
    public final void setSelectedTextColor(String color) {
        l.d(color, "color");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setSelectedTextColor(color);
    }

    @LynxProp(name = "unselected-text-size")
    public final void setUnSelectedTextSize(float textSize) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setUnSelectedTextSize(textSize);
    }

    @LynxProp(name = "unselected-text-color")
    public final void setUnSelectedTextColor(String color) {
        l.d(color, "color");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setUnSelectedTextColor(color);
    }

    @LynxProp(name = "tab-indicator-color")
    public final void setTabIndicatorColor(String color) {
        l.d(color, "color");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setSelectedTabIndicatorColor(color);
    }

    @LynxProp(name = "hide-indicator")
    public final void setIndicatorVisibility(String bool) {
        l.d(bool, "bool");
        if (l.a(bool, "true")) {
            Pager pager = this.f;
            if (pager == null) {
                l.c("mPager");
            }
            TabLayout n = pager.getN();
            if (n != null) {
                n.setSelectedTabIndicator((Drawable) null);
            }
        }
    }

    @LynxProp(name = "tab-inter-space")
    public final void setTabInterspace(float value) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabInterspace(value);
    }

    @LynxProp(name = "tab-layout-gravity")
    public final void setTablayoutGravity(String gravity) {
        l.d(gravity, "gravity");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTablayoutGravity(gravity);
    }

    @LynxProp(name = "text-bold-mode")
    public final void setTextBoldMode(String boldMode) {
        l.d(boldMode, "boldMode");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTextBold(boldMode);
    }

    @LynxProp(name = "tab-height")
    public final void setTabHeight(float value) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.a(value, false);
    }

    @LynxProp(name = "tab-height-rpx")
    public final void setTabHeightRpx(float value) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.a(value, true);
    }

    @LynxProp(name = "tab-indicator-width")
    public final void setTabIndicatorWidth(float value) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabIndicatorWidth(value);
    }

    @LynxProp(name = "tab-indicator-height")
    public final void setTabIndicatorHeight(float value) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabIndicatorHeight(value);
    }

    @LynxProp(name = "tab-indicator-radius")
    public final void setTabIndicatorRadius(float value) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabIndicatorRadius(value);
    }

    @LynxProp(name = "border-height")
    public final void setBorderHeight(float height) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setBorderHeight(height);
    }

    @LynxProp(name = "border-width")
    public final void setBorderWidth(float width) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setBorderWidth(width);
    }

    @LynxProp(name = "border-color")
    public final void setBorderLineColor(String color) {
        l.d(color, "color");
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setBorderLineColor(color);
    }

    @LynxProp(name = "tabbar-drag")
    public final void setTabBarDragEnable(boolean enable) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setTabBarDragEnable(enable);
    }

    @LynxProp(name = "allow-horizontal-gesture")
    public final void setAllowHorizontalGesture(boolean enable) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setAllowHorizontalGesture(enable);
    }

    @LynxProp(name = "select-index")
    public final void setSelect(int selectIndex) {
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        TabLayout n = pager.getN();
        if (n == null || n.getSelectedTabPosition() != selectIndex) {
            if (selectIndex >= 0) {
                Pager pager2 = this.f;
                if (pager2 == null) {
                    l.c("mPager");
                }
                PagerAdapter adapter = pager2.getJ().getAdapter();
                if (selectIndex < (adapter != null ? adapter.getCount() : 0)) {
                    Pager pager3 = this.f;
                    if (pager3 == null) {
                        l.c("mPager");
                    }
                    pager3.setCurrentSelectIndex(selectIndex);
                }
            }
            Pager pager4 = this.f;
            if (pager4 == null) {
                l.c("mPager");
            }
            pager4.setSelectedIndex(selectIndex);
        }
    }

    @LynxUIMethod
    public final void selectTab(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("success", false);
        if (readableMap.hasKey("index")) {
            int i2 = readableMap.getInt("index");
            if (i2 >= 0) {
                Pager pager = this.f;
                if (pager == null) {
                    l.c("mPager");
                }
                PagerAdapter adapter = pager.getJ().getAdapter();
                if (i2 < (adapter != null ? adapter.getCount() : 0)) {
                    Pager pager2 = this.f;
                    if (pager2 == null) {
                        l.c("mPager");
                    }
                    pager2.setCurrentSelectIndex(i2);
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

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int direction) {
        super.setLynxDirection(direction);
        Pager pager = this.f;
        if (pager == null) {
            l.c("mPager");
        }
        pager.setLynxDirection(direction);
    }
}
