package com.bytedance.ies.xelement.viewpager;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.ies.xelement.viewpager.util.Utils;
import com.google.android.material.tabs.TabLayout;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import kotlin.u;

/* compiled from: Pager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 \u009f\u00012\u00020\u0001:\u000e\u009e\u0001\u009f\u0001 \u0001¡\u0001¢\u0001£\u0001¤\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\nJ\u000e\u0010S\u001a\u00020Q2\u0006\u0010T\u001a\u00020\u0013J\b\u0010U\u001a\u00020QH\u0002J\b\u0010V\u001a\u00020QH\u0002J\u0010\u0010W\u001a\u00020\f2\u0006\u0010X\u001a\u00020\u001cH\u0002J&\u0010Y\u001a\u00020Q2\u0006\u0010Z\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\"J\u0014\u0010^\u001a\u00020Q2\n\b\u0002\u0010_\u001a\u0004\u0018\u000102H\u0002J\u0006\u0010`\u001a\u00020\fJ\b\u0010a\u001a\u00020QH\u0002J\u0006\u0010b\u001a\u00020QJ\b\u0010c\u001a\u00020QH\u0002J\u0010\u0010d\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010e\u001a\u00020Q2\u0006\u0010R\u001a\u00020\nJ\u000e\u0010f\u001a\u00020Q2\u0006\u0010T\u001a\u00020\u0013J\u000e\u0010g\u001a\u00020Q2\u0006\u0010h\u001a\u00020\fJ\u000e\u0010i\u001a\u00020Q2\u0006\u0010j\u001a\u000200J\u000e\u0010k\u001a\u00020Q2\u0006\u0010l\u001a\u00020\u0013J\u000e\u0010m\u001a\u00020Q2\u0006\u0010n\u001a\u000200J\u000e\u0010o\u001a\u00020Q2\u0006\u0010p\u001a\u00020\u0006J\u000e\u0010q\u001a\u00020Q2\u0006\u0010r\u001a\u00020\u0006J\u000e\u0010s\u001a\u00020Q2\u0006\u0010p\u001a\u00020\u0006J\u000e\u0010t\u001a\u00020Q2\u0006\u0010l\u001a\u00020\u0013J\u000e\u0010u\u001a\u00020Q2\u0006\u0010l\u001a\u00020\u0013J\u000e\u0010v\u001a\u00020Q2\u0006\u0010w\u001a\u000200J\u000e\u0010x\u001a\u00020Q2\u0006\u0010y\u001a\u00020zJ\u000e\u0010{\u001a\u00020Q2\u0006\u0010h\u001a\u00020\fJ\u000e\u0010|\u001a\u00020Q2\u0006\u0010}\u001a\u00020.J\u0017\u0010~\u001a\u00020Q2\u0006\u0010\u007f\u001a\u0002002\u0007\u0010\u0080\u0001\u001a\u00020\fJ\u000f\u0010\u0081\u0001\u001a\u00020Q2\u0006\u0010\u007f\u001a\u000200J\u000f\u0010\u0082\u0001\u001a\u00020Q2\u0006\u0010\u007f\u001a\u000200J\u000f\u0010\u0083\u0001\u001a\u00020Q2\u0006\u0010\u007f\u001a\u000200J\u000f\u0010\u0084\u0001\u001a\u00020Q2\u0006\u0010\u007f\u001a\u000200J\u0010\u0010\u0085\u0001\u001a\u00020Q2\u0007\u0010\u0086\u0001\u001a\u00020,J\u0017\u0010\u0087\u0001\u001a\u00020Q2\u0006\u0010#\u001a\u00020$H\u0000¢\u0006\u0003\b\u0088\u0001J\u0010\u0010\u0089\u0001\u001a\u00020Q2\u0007\u0010\u008a\u0001\u001a\u00020\u0006J\u0010\u0010\u008b\u0001\u001a\u00020Q2\u0007\u0010\u008c\u0001\u001a\u00020\u0006J\u0010\u0010\u008d\u0001\u001a\u00020Q2\u0007\u0010\u008e\u0001\u001a\u00020\u0006J\u0010\u0010\u008f\u0001\u001a\u00020Q2\u0007\u0010\u0090\u0001\u001a\u00020\u0006J\u0017\u0010\u0091\u0001\u001a\u00020Q2\u0006\u0010%\u001a\u00020&H\u0000¢\u0006\u0003\b\u0092\u0001J\u000f\u0010\u0093\u0001\u001a\u00020Q2\u0006\u0010l\u001a\u00020\u0013J\u0010\u0010\u0094\u0001\u001a\u00020Q2\u0007\u0010\u0095\u0001\u001a\u00020\u0013J\u0010\u0010\u0096\u0001\u001a\u00020Q2\u0007\u0010\u0097\u0001\u001a\u00020\u0013J\u000f\u0010\u0098\u0001\u001a\u00020Q2\u0006\u0010l\u001a\u00020\u0013J\u000f\u0010\u0099\u0001\u001a\u00020Q2\u0006\u0010w\u001a\u000200J\u000f\u0010\u009a\u0001\u001a\u00020Q2\u0006\u0010y\u001a\u00020zJ\u0018\u0010\u009b\u0001\u001a\u00020Q2\u0007\u0010\u009c\u0001\u001a\u00020\u00132\u0006\u0010p\u001a\u00020\u0006J\t\u0010\u009d\u0001\u001a\u00020QH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00060\u0011R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00107\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00130\t¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u000e\u0010;\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010A\u001a\u00060BR\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u000e\u0010G\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¥\u0001"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "borderHeight", "", "borderWidth", "children", "", "Lcom/bytedance/ies/xelement/viewpager/childitem/LynxViewpagerItem;", "isRTLMode", "", "()Z", "setRTLMode", "(Z)V", "mAdapter", "Lcom/bytedance/ies/xelement/viewpager/Pager$Adapter;", "mAppearEventType", "", "mChanged", "getMChanged", "setMChanged", "mDisappearEventType", "mEnableDrag", "mEnableExposureEvent", "mExposureHandlerMap", "Ljava/util/HashMap;", "Landroid/view/View;", "Lcom/bytedance/ies/xelement/viewpager/Pager$Companion$ExposureHandler;", "mLastVisibleCells", "Ljava/util/HashSet;", "Lcom/bytedance/ies/xelement/viewpager/Pager$Companion$CellInfo;", "mListener", "Lcom/bytedance/ies/xelement/viewpager/Pager$Companion$ExposureListener;", "mOnTabLayoutUpdateListener", "Lcom/bytedance/ies/xelement/viewpager/Pager$IOnTabLayoutUpdateListener;", "mOnTabSelectedListener", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "mPendingChildren", "mScreenRect", "Landroid/graphics/Rect;", "mSign", "mTabBarView", "Lcom/bytedance/ies/xelement/viewpager/LynxTabBarView;", "mTabClickListenerListener", "Lcom/bytedance/ies/xelement/viewpager/Pager$IOnTabClickListener;", "mTabInterspaceDp", "", "mTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "getMTabLayout", "()Landroid/support/design/widget/TabLayout;", "setMTabLayout", "(Landroid/support/design/widget/TabLayout;)V", "mTabLayoutCodeMode", "mTabLayoutTitles", "getMTabLayoutTitles", "()Ljava/util/List;", "mTabPaddingBottom", "mTabPaddingEnd", "mTabPaddingStart", "mTabPaddingTop", "mViewLocationOnScreen", "", "mViewPager", "Lcom/bytedance/ies/xelement/viewpager/Pager$CustomViewPager;", "getMViewPager", "()Lcom/bytedance/ies/xelement/viewpager/Pager$CustomViewPager;", "setMViewPager", "(Lcom/bytedance/ies/xelement/viewpager/Pager$CustomViewPager;)V", "mViewRect", "selectIndex", "selectedTextBold", "selectedTextColor", "selectedTextSize", "tabHeight", "unSelectedTextBold", "unSelectedTextColor", "unSelectedTextSize", "addChildItem", "", "child", "addTabTag", "tag", "checkBackgroundResource", "checkTabLayoutInit", "checkViewAppearedOnScreen", "view", "initObserverTree", "sign", "appearEventType", "disappearEventType", "listener", "initOrSetTabBar", "tabbar", "isRTL", "onExposure", "patchFinished", "redressBorderHeight", "removeChild", "removeChildItem", "removeTabTag", "setAllowHorizontalGesture", "enable", "setBorderHeight", "height", "setBorderLineColor", "color", "setBorderWidth", "width", "setCurrentSelectIndex", "index", "setLynxDirection", "layoutDirection", "setSelectedIndex", "setSelectedTabIndicatorColor", "setSelectedTextColor", "setSelectedTextSize", "textSize", "setSelectedTextStyle", "textView", "Landroid/widget/TextView;", "setTabBarDragEnable", "setTabClickListenerListener", "tabClickListener", "setTabHeight", "value", "isrpx", "setTabIndicatorHeight", "setTabIndicatorRadius", "setTabIndicatorWidth", "setTabInterspace", "setTabLayout", "lynxTabBarView", "setTabLayoutUpdateListener", "setTabLayoutUpdateListener$x_element_fold_view_newelement", "setTabPaddingBottom", "bottom", "setTabPaddingEnd", "end", "setTabPaddingStart", "start", "setTabPaddingTop", "top", "setTabSelectedListener", "setTabSelectedListener$x_element_fold_view_newelement", "setTabbarBackground", "setTablayoutGravity", "gravity", "setTextBold", "boldMode", "setUnSelectedTextColor", "setUnSelectedTextSize", "setUnSelectedTextStyle", "updateTagItem", "newTag", "updatedTabbarCustomView", "Adapter", "Companion", "CustomViewPager", "IOnTabClickListener", "IOnTabLayoutUpdateListener", "InterceptTouchEventListener", "ReversingOnPageChangeListener", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.viewpager.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Pager extends LinearLayout {
    public static final b a = new b(null);
    private int A;
    private int B;
    private boolean C;
    private int D;
    private final HashMap<View, b.C0078b> E;
    private final HashSet<b.a> F;
    private final int[] G;
    private final Rect H;
    private final Rect I;
    private boolean J;
    private int K;
    private b.c L;
    private String M;
    private String N;
    private LynxTabBarView b;
    private int c;
    private int d;
    private int e;
    private float f;
    private final a g;
    private boolean h;
    private boolean i;
    private c j;
    private final List<LynxViewpagerItem> k;
    private final List<LynxViewpagerItem> l;
    private final List<String> m;
    private TabLayout n;
    private int o;
    private float p;
    private int q;
    private float r;
    private int s;
    private boolean t;
    private boolean u;
    private d v;
    private TabLayout.OnTabSelectedListener w;
    private e x;
    private int y;
    private int z;

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$IOnTabClickListener;", "", "onTabClicked", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface d {
        void a(TabLayout.Tab tab);
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$IOnTabLayoutUpdateListener;", "", "onTabLayoutUpdate", "", "mTab", "Lcom/google/android/material/tabs/TabLayout;", "enableDrag", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface e {
        void a(TabLayout tabLayout, boolean z);
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$InterceptTouchEventListener;", "", "interceptTouchEvent", "", "intercept", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface f {
        void a(boolean z);
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$Companion;", "", "()V", "PADDING_INVALID", "", "TABLAYOUT_MODE_USE_CUSTOM", "TABLAYOUT_MODE_USE_WORD", "TAG", "", "CellInfo", "ExposureHandler", "ExposureListener", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {

        /* compiled from: Pager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$Companion$ExposureListener;", "", "onExposureStateChange", "", "position", "", "type", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xelement.viewpager.c$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface c {
            void a(int i, String str);
        }

        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$Companion$ExposureHandler;", "", "mPosition", "", "mAttachedToWindow", "", "(IZ)V", "getMAttachedToWindow", "()Z", "setMAttachedToWindow", "(Z)V", "getMPosition", "()I", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xelement.viewpager.c$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class C0078b {
            private final int a;
            private boolean b;

            /* JADX WARN: Multi-variable type inference failed */
            public C0078b() {
                this(0, 0 == true ? 1 : 0, 3, null);
            }

            public C0078b(int i, boolean z) {
                this.a = i;
                this.b = z;
            }

            /* renamed from: a, reason: from getter */
            public final int getA() {
                return this.a;
            }

            public /* synthetic */ C0078b(int i, boolean z, int i2, kotlin.jvm.internal.g gVar) {
                this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? false : z);
            }

            public final void a(boolean z) {
                this.b = z;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getB() {
                return this.b;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$Companion$CellInfo;", "", "mSign", "", "mPosition", "(II)V", "getMPosition", "()I", "setMPosition", "(I)V", "getMSign", "equals", "", "obj", "hashCode", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xelement.viewpager.c$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a {
            private final int a;
            private int b;

            public a(int i, int i2) {
                this.a = i;
                this.b = i2;
            }

            /* renamed from: a, reason: from getter */
            public final int getA() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final int getB() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (obj == null) {
                    return false;
                }
                if (((a) ZeusTransformUtils.preCheckCast(this, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == obj) {
                    return true;
                }
                return ZeusTransformUtils.instanceOf(obj, a.class) && ((a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a == this.a && ((a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b == this.b;
            }

            public int hashCode() {
                return this.a << (this.b + 16);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Pager(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r6, r0)
            r5.<init>(r6)
            r0 = 1091567616(0x41100000, float:9.0)
            r5.f = r0
            com.bytedance.ies.xelement.viewpager.c$a r0 = new com.bytedance.ies.xelement.viewpager.c$a
            r0.<init>()
            r5.g = r0
            r2 = 1
            r5.i = r2
            com.bytedance.ies.xelement.viewpager.c$c r3 = new com.bytedance.ies.xelement.viewpager.c$c
            r3.<init>(r5, r6)
            r5.j = r3
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Class<java.util.List> r3 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r3, r1)
            java.util.List r6 = (java.util.List) r6
            r5.k = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Class<java.util.List> r3 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r3, r1)
            java.util.List r6 = (java.util.List) r6
            r5.l = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Class<java.util.List> r3 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r3, r1)
            java.util.List r6 = (java.util.List) r6
            r5.m = r6
            r6 = 1098907648(0x41800000, float:16.0)
            r5.p = r6
            r5.r = r6
            r6 = -1109(0xfffffffffffffbab, float:NaN)
            r5.y = r6
            r5.z = r6
            r5.A = r6
            r5.B = r6
            r5.C = r2
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r5.E = r6
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            r5.F = r6
            r6 = 2
            int[] r6 = new int[r6]
            r5.G = r6
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            r5.H = r6
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            r5.I = r6
            r5.setOrientation(r2)
            com.bytedance.ies.xelement.viewpager.c$c r6 = r5.j
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -1
            r2.<init>(r3, r3)
            java.lang.Class<android.view.ViewGroup$LayoutParams> r4 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r6.setLayoutParams(r2)
            com.bytedance.ies.xelement.viewpager.c$c r6 = r5.j
            java.lang.Class<androidx.viewpager.widget.PagerAdapter> r2 = androidx.viewpager.widget.PagerAdapter.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            androidx.viewpager.widget.PagerAdapter r0 = (androidx.viewpager.widget.PagerAdapter) r0
            r6.setAdapter(r0)
            android.view.ViewGroup$LayoutParams r6 = new android.view.ViewGroup$LayoutParams
            r6.<init>(r3, r3)
            r5.setLayoutParams(r6)
            com.bytedance.ies.xelement.viewpager.c$c r6 = r5.j
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            android.view.View r6 = (android.view.View) r6
            r0 = 0
            r5.addView(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.viewpager.Pager.<init>(android.content.Context):void");
    }

    public final void setRTLMode(boolean z) {
        this.h = z;
    }

    /* renamed from: getMChanged, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    public final void setMChanged(boolean z) {
        this.i = z;
    }

    /* renamed from: getMViewPager, reason: from getter */
    public final c getJ() {
        return this.j;
    }

    public final void setMViewPager(c cVar) {
        l.d(cVar, "<set-?>");
        this.j = cVar;
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\"H\u0016J0\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0006H\u0014J\u0010\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\u0006H\u0016J\n\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00103\u001a\u00020\u0006H\u0016J\n\u00104\u001a\u0004\u0018\u000105H\u0002J\b\u00106\u001a\u00020&H\u0014J\u0012\u00107\u001a\u00020\f2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010:\u001a\u00020&2\u0006\u0010'\u001a\u00020\"H\u0016J\u0012\u0010;\u001a\u00020&2\b\u0010<\u001a\u0004\u0018\u000102H\u0016J\u0010\u0010=\u001a\u00020&2\u0006\u0010>\u001a\u00020\u0006H\u0016J\u0018\u0010=\u001a\u00020&2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\fH\u0016J\u000e\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\"\u0012\b\u0012\u00060#R\u00020$0!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$CustomViewPager;", "Landroidx/viewpager/widget/ViewPager;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/xelement/viewpager/Pager;Landroid/content/Context;)V", "mActivePointerId", "", "getMActivePointerId", "()I", "setMActivePointerId", "(I)V", "mAllowHorizontalGesture", "", "getMAllowHorizontalGesture", "()Z", "setMAllowHorizontalGesture", "(Z)V", "mInterceptTouchEventListener", "Lcom/bytedance/ies/xelement/viewpager/Pager$InterceptTouchEventListener;", "getMInterceptTouchEventListener", "()Lcom/bytedance/ies/xelement/viewpager/Pager$InterceptTouchEventListener;", "setMInterceptTouchEventListener", "(Lcom/bytedance/ies/xelement/viewpager/Pager$InterceptTouchEventListener;)V", "mLastMotionX", "", "getMLastMotionX", "()F", "setMLastMotionX", "(F)V", "mLastMotionY", "getMLastMotionY", "setMLastMotionY", "mPageChangeListeners", "Ljava/util/HashMap;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "Lcom/bytedance/ies/xelement/viewpager/Pager$ReversingOnPageChangeListener;", "Lcom/bytedance/ies/xelement/viewpager/Pager;", "addOnPageChangeListener", "", "listener", "canScroll", "childView", "Landroid/view/View;", "checkSelf", "dx", "x", "y", "canScrollHorizontally", "direction", "getAdapter", "Landroidx/viewpager/widget/PagerAdapter;", "getCurrentItem", "getIsUnableToDrag", "Ljava/lang/reflect/Field;", "onAttachedToWindow", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "removeOnPageChangeListener", "setAdapter", "adapter", "setCurrentItem", "item", "smoothScroll", "updateRTLStatus", "boolean", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class c extends ViewPager {
        final /* synthetic */ Pager a;
        private boolean b;
        private f c;
        private float d;
        private float e;
        private int f;
        private final HashMap<ViewPager.OnPageChangeListener, g> g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c(com.bytedance.ies.xelement.viewpager.Pager r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r4, r0)
                r2.a = r3
                r2.<init>(r4)
                r3 = 1
                r2.b = r3
                r3 = -1
                r2.f = r3
                java.util.HashMap r3 = new java.util.HashMap
                r3.<init>()
                r2.g = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.viewpager.Pager.c.<init>(com.bytedance.ies.xelement.viewpager.c, android.content.Context):void");
        }

        /* renamed from: getMAllowHorizontalGesture, reason: from getter */
        public final boolean getB() {
            return this.b;
        }

        public final void setMAllowHorizontalGesture(boolean z) {
            this.b = z;
        }

        /* renamed from: getMInterceptTouchEventListener, reason: from getter */
        public final f getC() {
            return this.c;
        }

        public final void setMInterceptTouchEventListener(f fVar) {
            this.c = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* renamed from: getMLastMotionX, reason: from getter */
        public final float getD() {
            return this.d;
        }

        public final void setMLastMotionX(float f) {
            this.d = f;
        }

        /* renamed from: getMLastMotionY, reason: from getter */
        public final float getE() {
            return this.e;
        }

        public final void setMLastMotionY(float f) {
            this.e = f;
        }

        /* renamed from: getMActivePointerId, reason: from getter */
        public final int getF() {
            return this.f;
        }

        public final void setMActivePointerId(int i) {
            this.f = i;
        }

        public boolean onInterceptTouchEvent(MotionEvent ev) {
            int i;
            boolean z = false;
            if (!this.b) {
                Integer valueOf = ev != null ? Integer.valueOf(ev.getActionMasked()) : null;
                if (valueOf != null && valueOf.intValue() == 0) {
                    this.d = ev.getX();
                    this.e = ev.getY();
                    this.f = ev.getPointerId(0);
                } else if (valueOf != null && valueOf.intValue() == 2 && (i = this.f) != -1) {
                    int findPointerIndex = ev.findPointerIndex(i);
                    float x = ev.getX(findPointerIndex);
                    float y = ev.getY(findPointerIndex);
                    if (Math.abs(x - this.d) * 0.5f > Math.abs(y - this.e)) {
                        this.d = x;
                        this.e = y;
                        Field isUnableToDrag = getIsUnableToDrag();
                        if (isUnableToDrag != null) {
                            isUnableToDrag.setAccessible(true);
                            isUnableToDrag.set(this, false);
                        }
                    }
                }
            } else {
                z = super.onInterceptTouchEvent(ev);
            }
            f fVar = this.c;
            if (fVar != null) {
                fVar.a(z);
            }
            return z;
        }

        private final Field getIsUnableToDrag() throws NoSuchFieldException {
            Class<? super Object> superclass = getClass().getSuperclass();
            if (superclass == null) {
                return null;
            }
            try {
                return superclass.getDeclaredField("mIsUnableToDrag");
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
                return null;
            }
        }

        public boolean canScroll(View childView, boolean checkSelf, int dx, int x, int y) {
            l.d(childView, "childView");
            if (ZeusTransformUtils.instanceOf(childView, c.class)) {
                return super.canScroll(childView, checkSelf, dx, x, y) && ((c) ZeusTransformUtils.preCheckCast(childView, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b;
            }
            return super.canScroll(childView, checkSelf, dx, x, y);
        }

        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            try {
                Class<? super Object> superclass = getClass().getSuperclass();
                Method declaredMethod = superclass != null ? superclass.getDeclaredMethod("populate", new Class[0]) : null;
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                }
                if (declaredMethod != null) {
                    declaredMethod.invoke(this, new Object[0]);
                }
            } catch (NoSuchMethodException unused) {
                LLog.e("x-viewpager-pro", "populate failed");
            }
        }

        public boolean canScrollHorizontally(int direction) {
            if (this.b) {
                return super.canScrollHorizontally(direction);
            }
            return false;
        }

        public void addOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
            ViewPager.OnPageChangeListener onPageChangeListener = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(listener, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(onPageChangeListener, "listener");
            g gVar = new g(this.a, onPageChangeListener, (ViewPager) ZeusTransformUtils.preCheckCast(this, ViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), super.getAdapter());
            ((Map) ZeusTransformUtils.preCheckCast(this.g, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(onPageChangeListener, gVar);
            super.addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(gVar, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void removeOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
            ViewPager.OnPageChangeListener onPageChangeListener = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(listener, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(onPageChangeListener, "listener");
            g gVar = (g) ZeusTransformUtils.preCheckCast(this.g.remove(onPageChangeListener), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (gVar != null) {
                super.removeOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(gVar, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        public void setCurrentItem(int item) {
            PagerAdapter adapter = super.getAdapter();
            if (adapter != null && this.a.getH()) {
                item = (adapter.getCount() - item) - 1;
            }
            super.setCurrentItem(item);
        }

        public void setCurrentItem(int item, boolean smoothScroll) {
            PagerAdapter adapter = super.getAdapter();
            if (adapter != null && this.a.getH()) {
                item = (adapter.getCount() - item) - 1;
            }
            super.setCurrentItem(item, smoothScroll);
        }

        public int getCurrentItem() {
            int currentItem = super.getCurrentItem();
            return (super.getAdapter() == null || !this.a.getH()) ? currentItem : (r1.getCount() - currentItem) - 1;
        }

        public void setAdapter(PagerAdapter adapter) {
            if (adapter != null) {
                if (adapter == null) {
                    l.a();
                }
                adapter = (PagerAdapter) ZeusTransformUtils.preCheckCast(new ReversingAdapter(adapter), PagerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            super.setAdapter(adapter);
        }

        public PagerAdapter getAdapter() {
            ReversingAdapter reversingAdapter = (ReversingAdapter) ZeusTransformUtils.preCheckCast(super.getAdapter(), ReversingAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (reversingAdapter != null) {
                return reversingAdapter.getB();
            }
            return null;
        }

        public final void a(boolean z) {
            ReversingAdapter reversingAdapter = (ReversingAdapter) ZeusTransformUtils.preCheckCast(super.getAdapter(), ReversingAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int currentItem = getCurrentItem();
            this.a.setRTLMode(z);
            if (reversingAdapter != null) {
                reversingAdapter.a(z);
            }
            if (this.a.o == 1) {
                LynxTabBarView lynxTabBarView = this.a.b;
                if (lynxTabBarView != null) {
                    lynxTabBarView.a(0, currentItem);
                }
            } else {
                this.a.d();
            }
            setCurrentItem(currentItem);
        }
    }

    public final List<String> getMTabLayoutTitles() {
        return this.m;
    }

    /* renamed from: getMTabLayout, reason: from getter */
    public final TabLayout getN() {
        return this.n;
    }

    public final void setMTabLayout(TabLayout tabLayout) {
        this.n = tabLayout;
    }

    public final void a(String str) {
        l.d(str, "tag");
        this.m.add(str);
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
            a(this, (TabLayout) null, 1, (Object) null);
        }
    }

    public final void b(String str) {
        l.d(str, "tag");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            return;
        }
        if (this.m.contains(str)) {
            this.m.remove(str);
        }
        if (this.m.size() > 0) {
            a(this, (TabLayout) null, 1, (Object) null);
        }
    }

    public final void a(String str, int i2) {
        l.d(str, "newTag");
        List<String> list = this.m;
        if (this.b != null) {
            i2--;
        }
        list.set(i2, str);
        this.g.notifyDataSetChanged();
        d();
    }

    public final void a(LynxViewpagerItem lynxViewpagerItem) {
        l.d(lynxViewpagerItem, "child");
        this.i = true;
        this.l.add(lynxViewpagerItem);
    }

    public final void b(LynxViewpagerItem lynxViewpagerItem) {
        l.d(lynxViewpagerItem, "child");
        this.i = true;
        this.l.remove(lynxViewpagerItem);
    }

    public final void a(View view) {
        if (view != null) {
            removeView(view);
        }
    }

    public final void setTabLayout(LynxTabBarView lynxTabBarView) {
        l.d(lynxTabBarView, "lynxTabBarView");
        this.b = lynxTabBarView;
        a(lynxTabBarView.a());
    }

    public final void setTabSelectedListener$x_element_fold_view_newelement(TabLayout.OnTabSelectedListener mOnTabSelectedListener) {
        TabLayout.OnTabSelectedListener onTabSelectedListener = (TabLayout.OnTabSelectedListener) ZeusTransformUtils.wrapperContextForParams(mOnTabSelectedListener, TabLayout.OnTabSelectedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(onTabSelectedListener, "mOnTabSelectedListener");
        this.w = onTabSelectedListener;
    }

    public final void setTabLayoutUpdateListener$x_element_fold_view_newelement(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(eVar2, "mOnTabLayoutUpdateListener");
        this.x = eVar2;
    }

    static /* synthetic */ void a(Pager pager, TabLayout tabLayout, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            tabLayout = (TabLayout) ZeusTransformUtils.preCheckCast((Object) null, TabLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        pager.a(tabLayout);
    }

    private final void a(TabLayout tabLayout) {
        if (tabLayout == null) {
            if (this.n != null) {
                return;
            }
            LynxTabBarView.a aVar = LynxTabBarView.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "context");
            TabLayout a2 = aVar.a(context);
            this.n = a2;
            TabLayout.OnTabSelectedListener onTabSelectedListener = this.w;
            if (onTabSelectedListener != null && a2 != null) {
                a2.addOnTabSelectedListener((TabLayout.BaseOnTabSelectedListener) ZeusTransformUtils.preCheckCast(onTabSelectedListener, TabLayout.BaseOnTabSelectedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } else {
            removeView((View) ZeusTransformUtils.preCheckCast(this.n, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            TabLayout tabLayout2 = this.n;
            if (tabLayout2 != null) {
                tabLayout2.setupWithViewPager(null);
            }
            this.n = tabLayout;
            this.m.clear();
            this.o = 1;
        }
        TabLayout tabLayout3 = this.n;
        if (tabLayout3 != null) {
            tabLayout3.setupWithViewPager((ViewPager) ZeusTransformUtils.preCheckCast(this.j, ViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.j.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(this.g, PagerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.j.a(this.h);
        addView((View) ZeusTransformUtils.preCheckCast(this.n, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        e eVar = this.x;
        if (eVar != null) {
            TabLayout tabLayout4 = this.n;
            if (tabLayout4 == null) {
                l.a();
            }
            eVar.a(tabLayout4, this.C);
        }
    }

    public final void setSelectedTextSize(float textSize) {
        View customView;
        TextView textView;
        this.p = textSize;
        TabLayout tabLayout = this.n;
        TabLayout.Tab tab = null;
        Integer valueOf = tabLayout != null ? Integer.valueOf(tabLayout.getSelectedTabPosition()) : null;
        if (valueOf != null) {
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            TabLayout tabLayout2 = this.n;
            if (tabLayout2 != null) {
                tab = tabLayout2.getTabAt(intValue);
            }
        }
        if (tab == null || (customView = tab.getCustomView()) == null || (textView = (TextView) ZeusTransformUtils.preCheckCast(customView.findViewById(R.id.text1), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        setSelectedTextStyle(textView);
    }

    public final void setSelectedTextColor(String color) {
        View customView;
        TextView textView;
        l.d(color, "color");
        this.q = Utils.a.a(color);
        TabLayout tabLayout = this.n;
        TabLayout.Tab tab = null;
        Integer valueOf = tabLayout != null ? Integer.valueOf(tabLayout.getSelectedTabPosition()) : null;
        if (valueOf != null) {
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            TabLayout tabLayout2 = this.n;
            if (tabLayout2 != null) {
                tab = tabLayout2.getTabAt(intValue);
            }
        }
        if (tab == null || (customView = tab.getCustomView()) == null || (textView = (TextView) ZeusTransformUtils.preCheckCast(customView.findViewById(R.id.text1), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        setSelectedTextStyle(textView);
    }

    public final void setUnSelectedTextSize(float textSize) {
        TabLayout tabLayout;
        TabLayout.Tab tabAt;
        TextView textView;
        this.r = textSize;
        TabLayout tabLayout2 = this.n;
        Integer valueOf = tabLayout2 != null ? Integer.valueOf(tabLayout2.getSelectedTabPosition()) : null;
        TabLayout tabLayout3 = this.n;
        int tabCount = tabLayout3 != null ? tabLayout3.getTabCount() : 0;
        for (int i2 = 0; i2 < tabCount; i2++) {
            if ((valueOf == null || valueOf.intValue() != i2) && (tabLayout = this.n) != null && (tabAt = tabLayout.getTabAt(i2)) != null) {
                l.b(tabAt, "mTabLayout?.getTabAt(i) ?: continue");
                View customView = tabAt.getCustomView();
                if (customView != null && (textView = (TextView) ZeusTransformUtils.preCheckCast(customView.findViewById(R.id.text1), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    setUnSelectedTextStyle(textView);
                }
            }
        }
    }

    public final void setUnSelectedTextColor(String color) {
        TabLayout tabLayout;
        TabLayout.Tab tabAt;
        TextView textView;
        l.d(color, "color");
        TabLayout tabLayout2 = this.n;
        Integer valueOf = tabLayout2 != null ? Integer.valueOf(tabLayout2.getSelectedTabPosition()) : null;
        this.s = Utils.a.a(color);
        TabLayout tabLayout3 = this.n;
        int tabCount = tabLayout3 != null ? tabLayout3.getTabCount() : 0;
        for (int i2 = 0; i2 < tabCount; i2++) {
            if ((valueOf == null || valueOf.intValue() != i2) && (tabLayout = this.n) != null && (tabAt = tabLayout.getTabAt(i2)) != null) {
                l.b(tabAt, "mTabLayout?.getTabAt(i) ?: continue");
                View customView = tabAt.getCustomView();
                if (customView != null && (textView = (TextView) ZeusTransformUtils.preCheckCast(customView.findViewById(R.id.text1), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    setUnSelectedTextStyle(textView);
                }
            }
        }
    }

    public final void setSelectedTextStyle(TextView textView) {
        l.d(textView, "textView");
        if (this.o != 0) {
            return;
        }
        textView.setTextSize(1, this.p);
        textView.setTypeface(this.t ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        textView.setTextColor(this.q);
    }

    public final void setUnSelectedTextStyle(TextView textView) {
        l.d(textView, "textView");
        if (this.o != 0) {
            return;
        }
        textView.setTextSize(1, this.r);
        textView.setTypeface(this.u ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        textView.setTextColor(this.s);
    }

    public final void setSelectedIndex(int index) {
        this.D = index;
    }

    public final void a(int i2, String str, String str2, b.c cVar) {
        b.c cVar2 = (b.c) ZeusTransformUtils.wrapperContextForParams(cVar, b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "appearEventType");
        l.d(str2, "disappearEventType");
        l.d(cVar2, "listener");
        if (this.J) {
            return;
        }
        DisplayMetrics a2 = DisplayMetricsHolder.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.H.set(0, 0, a2.widthPixels, a2.heightPixels);
        this.K = i2;
        this.L = cVar2;
        this.M = str;
        this.N = str2;
        getViewTreeObserver().addOnDrawListener((ViewTreeObserver.OnDrawListener) ZeusTransformUtils.preCheckCast(new h(), ViewTreeObserver.OnDrawListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        getViewTreeObserver().addOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener) ZeusTransformUtils.preCheckCast(new i(), ViewTreeObserver.OnScrollChangedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.J = true;
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onDraw"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h implements ViewTreeObserver.OnDrawListener {
        h() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            Pager.this.c();
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onScrollChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i implements ViewTreeObserver.OnScrollChangedListener {
        i() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            Pager.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<View> it = this.E.keySet().iterator();
        while (it.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            b.C0078b c0078b = (b.C0078b) ZeusTransformUtils.preCheckCast(this.E.get(view), b.C0078b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (c0078b != null) {
                l.b(view, "view");
                if (view.isShown() && c0078b.getB() && b(view)) {
                    b.a aVar = new b.a(this.K, c0078b.getA());
                    hashSet.add(aVar);
                    if (!this.F.contains(aVar)) {
                        arrayList.add(aVar);
                    }
                }
            }
        }
        this.F.removeAll((Collection) ZeusTransformUtils.preCheckCast(hashSet, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Iterator<b.a> it2 = this.F.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            b.a aVar2 = (b.a) ZeusTransformUtils.preCheckCast(it2.next(), b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LLog.c("LynxViewPager#Pager", "disappear: [sign, position] = [" + aVar2.getA() + ", " + aVar2.getB());
            b.c cVar = this.L;
            if (cVar != null) {
                int b2 = aVar2.getB();
                String str = this.N;
                cVar.a(b2, str != null ? str : "");
            }
        }
        this.F.clear();
        this.F.addAll((Collection) ZeusTransformUtils.preCheckCast(hashSet, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            b.a aVar3 = (b.a) ZeusTransformUtils.preCheckCast(it3.next(), b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LLog.c("LynxViewPager#Pager", "appear: [sign, position] = [" + aVar3.getA() + ", " + aVar3.getB());
            b.c cVar2 = this.L;
            if (cVar2 != null) {
                int b3 = aVar3.getB();
                String str2 = this.M;
                if (str2 == null) {
                    str2 = "";
                }
                cVar2.a(b3, str2);
            }
        }
    }

    private final boolean b(View view) {
        this.I.set(0, 0, view.getWidth(), view.getHeight());
        view.getLocationOnScreen(this.G);
        Rect rect = this.I;
        int[] iArr = this.G;
        rect.offset(iArr[0], iArr[1]);
        return this.I.intersect(this.H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        TabLayout.Tab tabAt;
        if (this.o == 1) {
            LynxTabBarView lynxTabBarView = this.b;
            if (lynxTabBarView != null) {
                lynxTabBarView.b();
                return;
            }
            return;
        }
        this.E.clear();
        TabLayout tabLayout = this.n;
        boolean z = false;
        int tabCount = tabLayout != null ? tabLayout.getTabCount() : 0;
        int i2 = 0;
        while (i2 < tabCount) {
            TabLayout tabLayout2 = this.n;
            if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(i2)) != null) {
                l.b(tabAt, "mTabLayout?.getTabAt(i) ?: continue");
                if (i2 == this.D) {
                    tabAt.select();
                }
                if (tabAt.getCustomView() != null) {
                    continue;
                } else {
                    View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.layout.layout_custom_tab, "layout", "layout_custom_tab"), (ViewGroup) ZeusTransformUtils.preCheckCast(tabAt.view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(R.id.text1), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(textView, "textView");
                    textView.setText(tabAt.getText());
                    TabLayout tabLayout3 = this.n;
                    if (tabLayout3 != null && i2 == tabLayout3.getSelectedTabPosition()) {
                        textView.setTextSize(1, this.p);
                        textView.setTypeface(this.t ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                        int i3 = this.q;
                        if (i3 != 0) {
                            textView.setTextColor(i3);
                        }
                    } else {
                        textView.setTextSize(1, this.r);
                        textView.setTypeface(this.u ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                        int i4 = this.s;
                        if (i4 != 0) {
                            textView.setTextColor(i4);
                        }
                    }
                    if (this.J) {
                        inflate.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(new j(tabAt, i2), View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        Map map = (Map) ZeusTransformUtils.preCheckCast(this.E, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(inflate, "this");
                        map.put(inflate, new b.C0078b(tabAt.getPosition(), z, 2, null));
                    }
                    tabAt.setCustomView(inflate);
                    TabLayout.TabView tabView = tabAt.view;
                    l.b(tabView, "tabView.view");
                    ((LinearLayout) ZeusTransformUtils.preCheckCast(tabView, LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBackgroundColor(0);
                    Utils utils = Utils.a;
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(context, "context");
                    int a2 = utils.a(context, this.f);
                    if (this.y == -1109) {
                        this.y = a2;
                    }
                    if (this.z == -1109) {
                        this.z = a2;
                    }
                    int i5 = i2 == 0 ? this.y : a2;
                    if (i2 == this.m.size() - 1) {
                        a2 = this.z;
                    }
                    View customView = tabAt.getCustomView();
                    if (customView == null) {
                        l.a();
                    }
                    View customView2 = tabAt.getCustomView();
                    if (customView2 == null) {
                        l.a();
                    }
                    l.b(customView2, "tabView.customView!!");
                    int paddingTop = customView2.getPaddingTop();
                    View customView3 = tabAt.getCustomView();
                    if (customView3 == null) {
                        l.a();
                    }
                    l.b(customView3, "tabView.customView!!");
                    ViewCompat.setPaddingRelative(customView, i5, paddingTop, a2, customView3.getPaddingBottom());
                    TabLayout.TabView tabView2 = tabAt.view;
                    if (tabView2 == null) {
                        throw new u("null cannot be cast to non-null type android.view.View");
                    }
                    ((View) ZeusTransformUtils.preCheckCast(tabView2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new k(tabAt), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            i2++;
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/viewpager/Pager$updatedTabbarCustomView$1$1", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements View.OnAttachStateChangeListener {
        final /* synthetic */ TabLayout.Tab b;
        final /* synthetic */ int c;

        j(TabLayout.Tab tab, int i) {
            this.b = tab;
            this.c = i;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            b.C0078b c0078b;
            if (v == null || (c0078b = (b.C0078b) ZeusTransformUtils.preCheckCast(Pager.this.E.get(v), b.C0078b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            c0078b.a(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            b.C0078b c0078b;
            if (v == null || (c0078b = (b.C0078b) ZeusTransformUtils.preCheckCast(Pager.this.E.get(v), b.C0078b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            c0078b.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k implements View.OnClickListener {
        final /* synthetic */ TabLayout.Tab b;

        k(TabLayout.Tab tab) {
            this.b = tab;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = Pager.this.v;
            if (dVar != null) {
                dVar.a(this.b);
            }
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0016¨\u0006\u0015"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$Adapter;", "Landroidx/viewpager/widget/PagerAdapter;", "(Lcom/bytedance/ies/xelement/viewpager/Pager;)V", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "getCount", "getItemPosition", "getPageTitle", "", "instantiateItem", "isViewFromObject", "", "view", "Landroid/view/View;", "obj", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a extends PagerAdapter {
        public a() {
        }

        public int getItemPosition(Object object) {
            l.d(object, "object");
            int a = s.a(Pager.this.k, object);
            if (a == -1) {
                return -2;
            }
            return a;
        }

        public int getCount() {
            return Pager.this.k.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
        public Object instantiateItem(ViewGroup container, int position) {
            l.d(container, "container");
            LynxViewpagerItem lynxViewpagerItem = (LynxViewpagerItem) ZeusTransformUtils.preCheckCast(Pager.this.k.get(position), LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.lynx.tasm.behavior.ui.view.a aVar = (com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(lynxViewpagerItem.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(aVar, "viewPagerItem.view");
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(aVar.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (viewGroup != 0) {
                viewGroup.removeView(lynxViewpagerItem.getView());
            }
            container.addView(lynxViewpagerItem.getView());
            lynxViewpagerItem.a(true, position);
            return lynxViewpagerItem;
        }

        public boolean isViewFromObject(View view, Object obj) {
            l.d(view, "view");
            l.d(obj, "obj");
            return ZeusTransformUtils.instanceOf(obj, LynxViewpagerItem.class) && view == ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(obj, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void destroyItem(ViewGroup container, int position, Object object) {
            l.d(container, "container");
            l.d(object, "object");
            if (ZeusTransformUtils.instanceOf(object, LynxViewpagerItem.class)) {
                container.removeView(((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(object, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView());
                ((LynxViewpagerItem) ZeusTransformUtils.preCheckCast(object, LynxViewpagerItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(false, position);
            }
        }

        public CharSequence getPageTitle(int position) {
            if (position + 1 > Pager.this.getMTabLayoutTitles().size() || Pager.this.o == 1) {
                return null;
            }
            return (CharSequence) ZeusTransformUtils.preCheckCast(Pager.this.getMTabLayoutTitles().get(position), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public final void setTabInterspace(float value) {
        this.f = value / 2;
    }

    public final void a(float f2, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        if (z) {
            TabLayout tabLayout = this.n;
            if (tabLayout != null && (layoutParams3 = tabLayout.getLayoutParams()) != null) {
                Utils utils = Utils.a;
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(context, "context");
                layoutParams3.height = utils.b(context, f2);
            }
        } else {
            TabLayout tabLayout2 = this.n;
            if (tabLayout2 != null && (layoutParams = tabLayout2.getLayoutParams()) != null) {
                Utils utils2 = Utils.a;
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(context2, "context");
                layoutParams.height = utils2.a(context2, f2);
            }
        }
        TabLayout tabLayout3 = this.n;
        this.e = (tabLayout3 == null || (layoutParams2 = tabLayout3.getLayoutParams()) == null) ? 0 : layoutParams2.height;
        g();
        TabLayout tabLayout4 = this.n;
        if (tabLayout4 != null) {
            tabLayout4.requestLayout();
        }
    }

    public final void setTabPaddingStart(int start) {
        Utils utils = Utils.a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        this.y = utils.a(context, start);
        d();
    }

    public final void setTabPaddingEnd(int end) {
        Utils utils = Utils.a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        this.z = utils.a(context, end);
        d();
    }

    public final void setTabPaddingTop(int top) {
        Utils utils = Utils.a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        this.A = utils.a(context, top);
        d();
    }

    public final void setTabPaddingBottom(int bottom) {
        Utils utils = Utils.a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        this.B = utils.a(context, bottom);
        d();
    }

    private final void e() {
        if (this.n == null) {
            a(this, (TabLayout) null, 1, (Object) null);
        }
    }

    public final void setSelectedTabIndicatorColor(String color) {
        l.d(color, "color");
        e();
        TabLayout tabLayout = this.n;
        if (tabLayout != null) {
            tabLayout.setSelectedTabIndicatorColor(Utils.a.a(color));
        }
    }

    public final void setTabIndicatorWidth(float value) {
        e();
        TabLayout tabLayout = this.n;
        Drawable tabSelectedIndicator = tabLayout != null ? tabLayout.getTabSelectedIndicator() : null;
        if (!ZeusTransformUtils.instanceOf(tabSelectedIndicator, LayerDrawable.class)) {
            tabSelectedIndicator = null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) ZeusTransformUtils.preCheckCast(tabSelectedIndicator, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Drawable drawable = layerDrawable != null ? layerDrawable.getDrawable(0) : null;
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(drawable, GradientDrawable.class) ? drawable : null, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (gradientDrawable != null) {
            Utils utils = Utils.a;
            l.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
            gradientDrawable.setSize((int) (utils.a(r2) * (value / 375)), gradientDrawable.getIntrinsicHeight());
        }
        TabLayout tabLayout2 = this.n;
        if (tabLayout2 != null) {
            tabLayout2.requestLayout();
        }
    }

    public final void setTabIndicatorHeight(float value) {
        e();
        TabLayout tabLayout = this.n;
        Drawable tabSelectedIndicator = tabLayout != null ? tabLayout.getTabSelectedIndicator() : null;
        if (!ZeusTransformUtils.instanceOf(tabSelectedIndicator, LayerDrawable.class)) {
            tabSelectedIndicator = null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) ZeusTransformUtils.preCheckCast(tabSelectedIndicator, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Drawable drawable = layerDrawable != null ? layerDrawable.getDrawable(0) : null;
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(drawable, GradientDrawable.class) ? drawable : null, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (gradientDrawable != null) {
            int intrinsicWidth = gradientDrawable.getIntrinsicWidth();
            Utils utils = Utils.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "context");
            gradientDrawable.setSize(intrinsicWidth, utils.a(context, value));
        }
        TabLayout tabLayout2 = this.n;
        if (tabLayout2 != null) {
            tabLayout2.requestLayout();
        }
    }

    public final void setTabIndicatorRadius(float value) {
        e();
        TabLayout tabLayout = this.n;
        Drawable tabSelectedIndicator = tabLayout != null ? tabLayout.getTabSelectedIndicator() : null;
        if (!ZeusTransformUtils.instanceOf(tabSelectedIndicator, LayerDrawable.class)) {
            tabSelectedIndicator = null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) ZeusTransformUtils.preCheckCast(tabSelectedIndicator, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Drawable drawable = layerDrawable != null ? layerDrawable.getDrawable(0) : null;
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(drawable, GradientDrawable.class) ? drawable : null, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (gradientDrawable != null) {
            Utils utils = Utils.a;
            l.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
            gradientDrawable.setCornerRadius(utils.a(r2, value));
        }
        TabLayout tabLayout2 = this.n;
        if (tabLayout2 != null) {
            tabLayout2.requestLayout();
        }
    }

    public final void setTablayoutGravity(String gravity) {
        Object obj;
        Class<?> cls;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        l.d(gravity, "gravity");
        e();
        Locale locale = Locale.ROOT;
        l.b(locale, "Locale.ROOT");
        String lowerCase = gravity.toLowerCase(locale);
        l.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        int hashCode = lowerCase.hashCode();
        if (hashCode == -1364013995) {
            if (lowerCase.equals("center")) {
                TabLayout tabLayout = this.n;
                if (tabLayout != null) {
                    tabLayout.setTabGravity(1);
                }
                TabLayout tabLayout2 = this.n;
                if (tabLayout2 != null && (layoutParams = tabLayout2.getLayoutParams()) != null) {
                    layoutParams.width = -1;
                }
                try {
                    o.a aVar = o.a;
                    TabLayout tabLayout3 = this.n;
                    Field declaredField = (tabLayout3 == null || (cls = tabLayout3.getClass()) == null) ? null : cls.getDeclaredField("slidingTabIndicator");
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                    obj = declaredField != null ? declaredField.get(this.n) : null;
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
                TabLayout tabLayout4 = this.n;
                if (tabLayout4 != null) {
                    tabLayout4.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        if (hashCode != 3143043) {
            if (hashCode == 3317767 && lowerCase.equals("left")) {
                TabLayout tabLayout5 = this.n;
                if (tabLayout5 != null && (layoutParams3 = tabLayout5.getLayoutParams()) != null) {
                    layoutParams3.width = -1;
                }
                TabLayout tabLayout6 = this.n;
                if (tabLayout6 != null) {
                    tabLayout6.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        if (lowerCase.equals(LynxVideoManagerLite.FILL)) {
            TabLayout tabLayout7 = this.n;
            if (tabLayout7 != null) {
                tabLayout7.setTabMode(1);
            }
            TabLayout tabLayout8 = this.n;
            if (tabLayout8 != null && (layoutParams2 = tabLayout8.getLayoutParams()) != null) {
                layoutParams2.width = -1;
            }
            TabLayout tabLayout9 = this.n;
            if (tabLayout9 != null) {
                tabLayout9.setTabGravity(0);
            }
            TabLayout tabLayout10 = this.n;
            if (tabLayout10 != null) {
                tabLayout10.requestLayout();
            }
        }
    }

    public final void setTextBold(String boldMode) {
        l.d(boldMode, "boldMode");
        int hashCode = boldMode.hashCode();
        if (hashCode != -1577166796) {
            if (hashCode == 1191572123 && boldMode.equals("selected")) {
                this.t = true;
                this.u = false;
                return;
            }
            return;
        }
        if (boldMode.equals("unselected")) {
            this.u = true;
            this.t = false;
        }
    }

    public final void setBorderHeight(float height) {
        f();
        TabLayout tabLayout = this.n;
        Drawable background = tabLayout != null ? tabLayout.getBackground() : null;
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
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        gradientDrawable.setSize(intrinsicWidth, utils.a(context, height));
        Utils utils2 = Utils.a;
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context2, "context");
        this.c = utils2.a(context2, height);
        g();
    }

    public final void setBorderWidth(float width) {
        f();
        Utils utils = Utils.a;
        l.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
        int a2 = (int) (utils.a(r1) * (width / 375));
        TabLayout tabLayout = this.n;
        Drawable background = tabLayout != null ? tabLayout.getBackground() : null;
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(1);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        gradientDrawable.setSize(a2, gradientDrawable.getIntrinsicHeight());
        Utils utils2 = Utils.a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        this.d = utils2.a(context, width);
        g();
    }

    public final void setBorderLineColor(String color) {
        l.d(color, "color");
        f();
        TabLayout tabLayout = this.n;
        Drawable background = tabLayout != null ? tabLayout.getBackground() : null;
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(1);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        ((GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColor(Utils.a.a(color));
    }

    public final void setTabbarBackground(String color) {
        l.d(color, "color");
        f();
        TabLayout tabLayout = this.n;
        Drawable background = tabLayout != null ? tabLayout.getBackground() : null;
        if (background == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        }
        Drawable drawable = ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0);
        if (drawable == null) {
            throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        ((GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColor(Utils.a.a(color));
    }

    public final void setCurrentSelectIndex(int index) {
        this.j.setCurrentItem(index);
    }

    public final void setTabClickListenerListener(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(dVar2, "tabClickListener");
        this.v = dVar2;
    }

    public final void setTabBarDragEnable(boolean enable) {
        this.C = enable;
    }

    public final void setAllowHorizontalGesture(boolean enable) {
        this.j.setMAllowHorizontalGesture(enable);
    }

    private final void f() {
        Drawable background;
        if (this.n == null) {
            a(this, (TabLayout) null, 1, (Object) null);
        }
        TabLayout tabLayout = this.n;
        if ((tabLayout != null ? tabLayout.getBackground() : null) == null) {
            TabLayout tabLayout2 = this.n;
            if (tabLayout2 != null) {
                tabLayout2.setBackgroundResource(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.drawable.lynx_tab_line_bg, "drawable", "lynx_tab_line_bg"));
            }
            TabLayout tabLayout3 = this.n;
            if (tabLayout3 == null || (background = tabLayout3.getBackground()) == null) {
                return;
            }
            background.mutate();
        }
    }

    private final void g() {
        if (Build.VERSION.SDK_INT < 23 && this.e > 0 && this.c > 0 && this.d > 0) {
            Utils utils = Utils.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "context");
            int a2 = (utils.a(context) - this.d) / 2;
            int i2 = this.e - this.c;
            TabLayout tabLayout = this.n;
            Drawable background = tabLayout != null ? tabLayout.getBackground() : null;
            if (background == null) {
                throw new u("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            }
            ((LayerDrawable) ZeusTransformUtils.preCheckCast(background, LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayerInset(1, a2, i2, a2, 0);
        }
    }

    public final void setLynxDirection(int layoutDirection) {
        boolean z = layoutDirection == 2 || layoutDirection == 2;
        if (z != this.h) {
            this.j.a(z);
        }
    }

    /* renamed from: a, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    /* compiled from: Pager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/Pager$ReversingOnPageChangeListener;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "mListener", "mViewPager", "Landroidx/viewpager/widget/ViewPager;", "mSuperAdapter", "Landroidx/viewpager/widget/PagerAdapter;", "(Lcom/bytedance/ies/xelement/viewpager/Pager;Landroid/support/v4/view/ViewPager$OnPageChangeListener;Landroid/support/v4/view/ViewPager;Landroid/support/v4/view/PagerAdapter;)V", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class g implements ViewPager.OnPageChangeListener {
        final /* synthetic */ Pager a;
        private final ViewPager.OnPageChangeListener b;
        private final ViewPager c;
        private final PagerAdapter d;

        public g(Pager pager, ViewPager.OnPageChangeListener onPageChangeListener, ViewPager viewPager, PagerAdapter pagerAdapter) {
            ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(onPageChangeListener2, "mListener");
            l.d(viewPager, "mViewPager");
            this.a = pager;
            this.b = onPageChangeListener2;
            this.c = viewPager;
            this.d = pagerAdapter;
        }

        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            int width = this.c.getWidth();
            PagerAdapter pagerAdapter = this.d;
            if (this.a.getH() && pagerAdapter != null) {
                int count = pagerAdapter.getCount();
                float f = width;
                int pageWidth = ((int) ((1 - pagerAdapter.getPageWidth(position)) * f)) + positionOffsetPixels;
                while (position < count && pageWidth > 0) {
                    position++;
                    pageWidth -= (int) (pagerAdapter.getPageWidth(position) * f);
                }
                position = (count - position) - 1;
                positionOffsetPixels = -pageWidth;
                positionOffset = positionOffsetPixels / (f * pagerAdapter.getPageWidth(position));
            }
            this.b.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }

        public void onPageSelected(int position) {
            PagerAdapter pagerAdapter = this.d;
            if (this.a.getH() && pagerAdapter != null) {
                position = (pagerAdapter.getCount() - position) - 1;
            }
            this.b.onPageSelected(position);
        }

        public void onPageScrollStateChanged(int state) {
            this.b.onPageScrollStateChanged(state);
        }
    }

    public final void b() {
        if (this.i) {
            this.i = false;
            this.k.clear();
            this.k.addAll((Collection) ZeusTransformUtils.preCheckCast(this.l, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.g.notifyDataSetChanged();
            d();
        }
    }
}
