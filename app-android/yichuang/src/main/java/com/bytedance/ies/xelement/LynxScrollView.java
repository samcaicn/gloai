package com.bytedance.ies.xelement;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.os.TraceCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.log.filter.l;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.ies.xelement.BounceLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: LynxScrollView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 p2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006pqrstuB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001f\u001a\u00020\u000bH\u0016J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0007H\u0016J\u0010\u0010\"\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020#H\u0015J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0007J\u0010\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020)H\u0016J\b\u0010,\u001a\u00020\u0007H\u0016J\b\u0010-\u001a\u00020\u0007H\u0016J\u0018\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0007H\u0016J\u0010\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u0007H\u0002J\u0010\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u0007H\u0002J\u0018\u00105\u001a\u00020%2\u0006\u0010/\u001a\u0002062\u0006\u00107\u001a\u00020\u0007H\u0002J\b\u00108\u001a\u00020%H\u0016J\b\u00109\u001a\u00020\u000bH\u0016J\b\u0010:\u001a\u00020%H\u0016J\u0010\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020=H\u0007J\u0010\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u000200H\u0016J\u0010\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020)H\u0016J\u0010\u0010B\u001a\u00020%2\u0006\u0010A\u001a\u00020)H\u0016J(\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u0002002\u0006\u0010E\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020=2\u0006\u0010G\u001a\u00020=H\u0016J0\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u0002002\u0006\u0010E\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020=2\u0006\u0010G\u001a\u00020=2\u0006\u0010H\u001a\u00020\u0007H\u0016J\u0010\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020=H\u0007J\u0018\u0010K\u001a\u00020%2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0007J\u0010\u0010K\u001a\u00020%2\u0006\u00101\u001a\u00020\u0007H\u0016J\u0018\u0010P\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u000bH\u0002J\u0010\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u0007H\u0002J0\u0010T\u001a\u00020%2\u0006\u0010U\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020=H\u0016J\u0010\u0010Z\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0007J\u001e\u0010[\u001a\u00020%2\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020^\u0018\u00010]H\u0016J\u0010\u0010_\u001a\u00020%2\u0006\u0010`\u001a\u00020\u0019H\u0002J\u0012\u0010a\u001a\u00020%2\b\b\u0002\u0010!\u001a\u00020=H\u0007J\u0010\u0010b\u001a\u00020%2\u0006\u0010c\u001a\u00020\u0007H\u0016J\u0010\u0010d\u001a\u00020%2\u0006\u0010!\u001a\u00020\u0007H\u0016J\u0010\u0010e\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0007J\u0010\u0010f\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010g\u001a\u00020%2\u0006\u0010h\u001a\u00020\u0007H\u0016J\u0010\u0010i\u001a\u00020%2\u0006\u0010j\u001a\u00020\u000bH\u0016J\u0010\u0010k\u001a\u00020%2\u0006\u0010h\u001a\u00020\u0007H\u0016J\u0010\u0010l\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010m\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010n\u001a\u00020%2\u0006\u0010c\u001a\u00020\u0007H\u0016J\b\u0010o\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006v"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView;", "Lcom/lynx/tasm/behavior/ui/scroll/AbsLynxUIScroll;", "Lcom/bytedance/ies/xelement/BounceLayout;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mBorderStatus", "", "mContentHeight", "mContentWidth", "mEnableDragEndEvent", "", "mEnableLoadMore", "mEnableScrollBouncesEvent", "mEnableScrollEvent", "mEnableScrollTopLowerEvent", "mEnableScrollTopUpperEvent", "mLayoutResuested", "mLowerThreshold", "mLynxBounceView", "Lcom/bytedance/ies/xelement/LynxBounceView;", "mPageEnable", "mPendingScrollOffset", "mPendingScrollPosition", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerViewScrollState", "mScrollOffset", "mUpperThreshold", "statusHelper", "Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper;", "canHaveFlattenChild", "canScroll", "direction", "createView", "Landroid/content/Context;", "enableLoadMore", "", "enable", "flingX", "velocityX", "", "flingY", "velocityY", "getScrollX", "getScrollY", "insertChild", "child", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "isLower", "status", "isUpper", "layoutChildAt", "Landroid/view/View;", "i", "measureChildren", "needCustomLayout", "onLayoutUpdated", "overflowText", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "", "removeChild", "lynxBaseUI", "scrollByX", "delta", "scrollByY", "scrollInto", "target", "isSmooth", "block", "inline", "bottomInset", "scrollToId", "id", "scrollToIndex", "param", "Lcom/lynx/react/bridge/ReadableMap;", "callback", "Lcom/lynx/react/bridge/Callback;", "scrollToIndexInner", "smooth", "scrollToOffsetInner", "offset", "sendCustomEvent", l.a, "t", "oldl", "oldt", "type", "setBounces", "setEvents", EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, "", "Lcom/lynx/tasm/event/EventsListener;", "setItemScrollStatus", "recyclerView", "setLayoutDirection", "setLowerThreshole", "px", "setLynxDirection", "setPageEnable", "setScrollBarEnable", "setScrollLeft", "value", "setScrollTap", "p0", "setScrollTop", "setScrollX", "setScrollY", "setUpperThreshole", "updateBorderStatus", "Companion", "InnerAdapter", "InnerViewHolder", "OnScrollListener", "ScrollTopLinearLayoutManager", "TopLinearSmoothScroller", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxScrollView extends AbsLynxUIScroll<BounceLayout> {
    public static final a a = new a(null);
    private int b;
    private int c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private RecyclerView j;
    private LynxBounceView k;
    private int l;
    private RecyclerItemStatusHelper m;
    private int n;
    private int o;
    private boolean p;
    private int q;
    private int r;
    private boolean s;
    private int t;
    private int u;

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(int i) {
        return (i & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(int i) {
        return (i & 2) != 0;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean canHaveFlattenChild() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return true;
    }

    @LynxProp(name = "overflow-text")
    public final void overflowText(String text) {
        kotlin.jvm.internal.l.d(text, FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTap(boolean p0) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxScrollView(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r3 = 1
            r2.q = r3
            r2.s = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.<init>(com.lynx.tasm.behavior.j):void");
    }

    public static final /* synthetic */ BounceLayout d(LynxScrollView lynxScrollView) {
        return (BounceLayout) ZeusTransformUtils.preCheckCast(lynxScrollView.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final /* synthetic */ RecyclerView n(LynxScrollView lynxScrollView) {
        RecyclerView recyclerView = lynxScrollView.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        return recyclerView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void a(LynxBaseUI lynxBaseUI, boolean z, String str, String str2) {
        kotlin.jvm.internal.l.d(lynxBaseUI, "target");
        kotlin.jvm.internal.l.d(str, "block");
        kotlin.jvm.internal.l.d(str2, "inline");
        a(lynxBaseUI, z, str, str2, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.lynx.tasm.behavior.ui.LynxBaseUI r16, boolean r17, java.lang.String r18, java.lang.String r19, int r20) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.a(com.lynx.tasm.behavior.ui.LynxBaseUI, boolean, java.lang.String, java.lang.String, int):void");
    }

    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView$Companion;", "", "()V", "BIND_DRAG_END", "", "BIND_SCROLL", "BIND_SCROLL_TO_BOUNCES", "BIND_SCROLL_TO_LOWER", "BIND_SCROLL_TO_UPPER", "BORDER_STATUS_LOWER", "", "BORDER_STATUS_UPPER", "LAYOUT_DIRECTION_LTR", "LAYOUT_DIRECTION_RTL", "MILLISECONDS_PER_INCH", "", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public BounceLayout a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context2, "context");
        BounceLayout bounceLayout = new BounceLayout(context2);
        Log.d("Django", "createView");
        bounceLayout.setOnScrollToEndListener((BounceLayout.b) ZeusTransformUtils.preCheckCast(new g(this, context2), BounceLayout.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        bounceLayout.setMScrollDirection(BounceLayout.c.VERTICAL_BOTTOM);
        h hVar = new h(context2, this, context2);
        hVar.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(new b(), RecyclerView.Adapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hVar.setLayoutDirection(0);
        e eVar = new e(this, context2);
        eVar.setOrientation(1);
        hVar.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(eVar, RecyclerView.LayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hVar.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new d(), RecyclerView.OnScrollListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hVar.setClipToPadding(false);
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(hVar, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = recyclerView;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        bounceLayout.setMContentView((View) ZeusTransformUtils.preCheckCast(recyclerView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        recyclerView2.setClipChildren(false);
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        a(recyclerView3);
        bounceLayout.setClipChildren(false);
        return bounceLayout;
    }

    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/LynxScrollView$createView$1$1", "Lcom/bytedance/ies/xelement/BounceLayout$OnScrollToEndListener;", "onScrollToEnd", "", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements BounceLayout.b {
        final /* synthetic */ LynxScrollView a;
        final /* synthetic */ Context b;

        g(LynxScrollView lynxScrollView, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxScrollView;
            this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.xelement.BounceLayout.b
        public void a() {
            com.lynx.tasm.behavior.j jVar;
            com.lynx.tasm.c j;
            Log.d("Django", "onScrollToEnd");
            if (!this.a.d || (jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (j = jVar.j()) == null) {
                return;
            }
            j.a(new com.lynx.tasm.b.b(this.a.getSign(), "scrolltobounce"));
        }
    }

    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0014J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/LynxScrollView$createView$1$2", "Landroidx/recyclerview/widget/RecyclerView;", "onAttachedToWindow", "", "onDetachedFromWindow", "requestLayout", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends RecyclerView {
        final /* synthetic */ LynxScrollView a;
        final /* synthetic */ Context b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        h(android.content.Context r3, com.bytedance.ies.xelement.LynxScrollView r4, android.content.Context r5) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.content.Context r5 = (android.content.Context) r5
                r2.a = r4
                android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
                r2.b = r4
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.h.<init>(android.content.Context, com.bytedance.ies.xelement.LynxScrollView, android.content.Context):void");
        }

        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            RecyclerView.ItemAnimator itemAnimator = getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.runPendingAnimations();
            }
        }

        public void onDetachedFromWindow() {
            RecyclerItemStatusHelper recyclerItemStatusHelper = this.a.m;
            if (recyclerItemStatusHelper != null) {
                recyclerItemStatusHelper.c(LynxScrollView.n(this.a));
            }
            super.onDetachedFromWindow();
            this.a.m = (RecyclerItemStatusHelper) ZeusTransformUtils.preCheckCast((Object) null, RecyclerItemStatusHelper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public void requestLayout() {
            RecyclerView.Adapter adapter;
            if (isLayoutRequested()) {
                return;
            }
            TraceCompat.beginSection("LynxScrollView recyclerview requestLayout");
            if (this.a.p) {
                return;
            }
            boolean z = true;
            this.a.p = true;
            super.requestLayout();
            if (!isLayoutRequested()) {
                final w.d dVar = new w.d();
                dVar.a = (View) ZeusTransformUtils.preCheckCast(this, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.ies.xelement.LynxScrollView.h.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((View) ZeusTransformUtils.preCheckCast(dVar.a, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).requestLayout();
                    }
                }, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (this.a.s) {
                Iterator it = this.a.mChildren.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
                        View view = ((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
                        Boolean valueOf = view != null ? Boolean.valueOf(view.isLayoutRequested()) : null;
                        if (valueOf == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        if (valueOf.booleanValue()) {
                            break;
                        }
                    }
                }
                if (z && !isComputingLayout() && (adapter = getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
            }
            this.a.p = false;
            TraceCompat.endSection();
        }
    }

    @LynxProp(defaultBoolean = true, name = "enable-load-more")
    public final void enableLoadMore(boolean enable) {
        this.s = enable;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int index) {
        kotlin.jvm.internal.l.d(child, "child");
        Log.d("Django", "insertChild " + child + ' ' + index);
        if (ZeusTransformUtils.instanceOf(child, LynxBounceView.class)) {
            String b2 = ((LynxBounceView) ZeusTransformUtils.preCheckCast(child, LynxBounceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB();
            switch (b2.hashCode()) {
                case -1383228885:
                    if (b2.equals("bottom")) {
                        ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.VERTICAL_BOTTOM);
                        break;
                    }
                    break;
                case 115029:
                    if (b2.equals("top")) {
                        ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.VERTICAL_TOP);
                        break;
                    }
                    break;
                case 3317767:
                    if (b2.equals("left")) {
                        ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.HORIZONTAL_LEFT);
                        break;
                    }
                    break;
                case 108511772:
                    if (b2.equals("right")) {
                        ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.HORIZONTAL_RIGHT);
                        break;
                    }
                    break;
            }
            this.k = (LynxBounceView) ZeusTransformUtils.preCheckCast(child, LynxBounceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMBounceView((View) ZeusTransformUtils.preCheckCast((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(((LynxBounceView) ZeusTransformUtils.preCheckCast(child, LynxBounceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.add(index, child);
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyItemInserted(index);
            }
        }
        child.setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.preCheckCast(this, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        kotlin.jvm.internal.l.d(lynxBaseUI, "lynxBaseUI");
        int indexOf = this.mChildren.indexOf(lynxBaseUI);
        if (this.mChildren.remove(lynxBaseUI)) {
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyItemRemoved(indexOf);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void measureChildren() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        super.measureChildren();
        LynxBounceView lynxBounceView = this.k;
        if (lynxBounceView != null) {
            lynxBounceView.measure();
        }
        View j = ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getJ();
        if (j != null && (layoutParams2 = j.getLayoutParams()) != null) {
            LynxBounceView lynxBounceView2 = this.k;
            layoutParams2.width = (lynxBounceView2 != null ? Integer.valueOf(lynxBounceView2.getWidth()) : null).intValue();
        }
        View j2 = ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getJ();
        if (j2 != null && (layoutParams = j2.getLayoutParams()) != null) {
            LynxBounceView lynxBounceView3 = this.k;
            layoutParams.height = (lynxBounceView3 != null ? Integer.valueOf(lynxBounceView3.getHeight()) : null).intValue();
        }
        LynxBounceView lynxBounceView4 = this.k;
        if (lynxBounceView4 != null) {
            lynxBounceView4.layout();
        }
        this.t = getWidth();
        this.u = getHeight();
        if (this.mChildren.isEmpty()) {
            return;
        }
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class) ? layoutManager : null, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.l.a();
        }
        if (linearLayoutManager.canScrollHorizontally()) {
            if (this.mLynxDirection == 2) {
                int width = getWidth();
                LynxBaseUI lynxBaseUI = this.mChildren.get(this.mChildren.size() - 1);
                kotlin.jvm.internal.l.b(lynxBaseUI, "mChildren[mChildren.size - 1]");
                int left = width - ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft();
                LynxBaseUI lynxBaseUI2 = this.mChildren.get(this.mChildren.size() - 1);
                kotlin.jvm.internal.l.b(lynxBaseUI2, "mChildren[mChildren.size - 1]");
                this.t = left + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginLeft() + this.mPaddingLeft;
                return;
            }
            LynxBaseUI lynxBaseUI3 = this.mChildren.get(this.mChildren.size() - 1);
            kotlin.jvm.internal.l.b(lynxBaseUI3, "mChildren[mChildren.size - 1]");
            int left2 = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI3, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft();
            LynxBaseUI lynxBaseUI4 = this.mChildren.get(this.mChildren.size() - 1);
            kotlin.jvm.internal.l.b(lynxBaseUI4, "mChildren[mChildren.size - 1]");
            int width2 = left2 + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI4, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getWidth();
            LynxBaseUI lynxBaseUI5 = this.mChildren.get(this.mChildren.size() - 1);
            kotlin.jvm.internal.l.b(lynxBaseUI5, "mChildren[mChildren.size - 1]");
            this.t = width2 + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI5, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginRight() + this.mPaddingLeft;
            return;
        }
        if (linearLayoutManager.canScrollVertically()) {
            LynxBaseUI lynxBaseUI6 = this.mChildren.get(this.mChildren.size() - 1);
            kotlin.jvm.internal.l.b(lynxBaseUI6, "mChildren[mChildren.size - 1]");
            int top = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI6, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop();
            LynxBaseUI lynxBaseUI7 = this.mChildren.get(this.mChildren.size() - 1);
            kotlin.jvm.internal.l.b(lynxBaseUI7, "mChildren[mChildren.size - 1]");
            int height = top + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI7, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHeight();
            LynxBaseUI lynxBaseUI8 = this.mChildren.get(this.mChildren.size() - 1);
            kotlin.jvm.internal.l.b(lynxBaseUI8, "mChildren[mChildren.size - 1]");
            this.u = height + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI8, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginBottom() + this.mPaddingBottom;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        int i3 = this.mPaddingTop + this.mBorderTopWidth;
        int i4 = this.mPaddingBottom + this.mBorderBottomWidth;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        recyclerView.setPadding(i, i3, i2, i4);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollToIndex(int index) {
        if (!a(index, false)) {
            this.n = index;
        } else {
            this.n = 0;
        }
    }

    @LynxUIMethod
    public final void scrollToIndex(ReadableMap param, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(param, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(readableMap, "param");
        kotlin.jvm.internal.l.d(callback2, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        try {
            if (a(readableMap.getInt("index", 0), readableMap.getBoolean("smooth", false))) {
                callback2.invoke(0, javaOnlyMap);
            } else {
                callback2.invoke(1, javaOnlyMap);
            }
        } catch (Throwable th) {
            javaOnlyMap.put(PlayerMonitorEvent.LEVEL_ERROR, th.getMessage());
            callback2.invoke(4, javaOnlyMap);
        }
    }

    @LynxProp(name = "scroll-to-id")
    public final void scrollToId(String id) {
        Object obj;
        kotlin.jvm.internal.l.d(id, "id");
        List<LynxBaseUI> list = this.mChildren;
        kotlin.jvm.internal.l.b(list, "mChildren");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(obj, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(lynxBaseUI, "it");
            if (kotlin.jvm.internal.l.a(lynxBaseUI.getName(), id)) {
                break;
            }
        }
        LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(obj, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxBaseUI2 != null) {
            int indexOf = this.mChildren.indexOf(lynxBaseUI2);
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            if (recyclerView.getAdapter() == null) {
                return;
            }
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            RecyclerView.Adapter adapter = recyclerView2.getAdapter();
            if (adapter == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(adapter, "mRecyclerView.adapter!!");
            if (adapter.getItemCount() <= indexOf) {
                return;
            }
            RecyclerView recyclerView3 = this.j;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView3.smoothScrollToPosition(indexOf);
        }
    }

    @LynxProp(defaultBoolean = false, name = "bounce")
    public final void setBounces(boolean enable) {
        ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMEnableBounce(enable);
    }

    @LynxProp(defaultBoolean = false, name = "page-enable")
    public final void setPageEnable(boolean enable) {
        this.i = enable;
    }

    @LynxProp(name = "layout-direction")
    public final void setLayoutDirection(String direction) {
        kotlin.jvm.internal.l.d(direction, "direction");
        if (kotlin.jvm.internal.l.a(direction, "ltr")) {
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView.setLayoutDirection(0);
            return;
        }
        if (kotlin.jvm.internal.l.a(direction, "rtl")) {
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView2.setLayoutDirection(1);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int direction) {
        this.mLynxDirection = direction;
        if (direction == 2) {
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView.setLayoutDirection(1);
            return;
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        recyclerView2.setLayoutDirection(0);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void a(boolean z) {
        if (z) {
            ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.HORIZONTAL_RIGHT);
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class) ? layoutManager : null, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (linearLayoutManager != null) {
                linearLayoutManager.setOrientation(0);
                return;
            }
            return;
        }
        ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.VERTICAL_BOTTOM);
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutManager2, LinearLayoutManager.class) ? layoutManager2 : null, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (linearLayoutManager2 != null) {
            linearLayoutManager2.setOrientation(1);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void b(boolean z) {
        if (!z) {
            ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.HORIZONTAL_RIGHT);
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class) ? layoutManager : null, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (linearLayoutManager != null) {
                linearLayoutManager.setOrientation(0);
                return;
            }
            return;
        }
        ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMScrollDirection(BounceLayout.c.VERTICAL_BOTTOM);
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutManager2, LinearLayoutManager.class) ? layoutManager2 : null, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (linearLayoutManager2 != null) {
            linearLayoutManager2.setOrientation(1);
        }
    }

    public void a(int i, int i2, int i3, int i4, String str) {
        com.lynx.tasm.c j;
        kotlin.jvm.internal.l.d(str, "type");
        com.lynx.tasm.b.h a2 = com.lynx.tasm.b.h.a(getSign(), str);
        a2.a(i, i2, this.u, this.t, i - i3, i2 - i4);
        com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null || (j = jVar.j()) == null) {
            return;
        }
        j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(a2, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, ? extends com.lynx.tasm.b.a> events) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        Log.d("Django", "setEvents: " + map);
        if (map != null) {
            this.f = map.containsKey("scrolltolower");
            this.e = map.containsKey("scrolltoupper");
            this.g = map.containsKey("scroll");
            this.d = map.containsKey("scrolltobounce");
            this.h = map.containsKey("dragend");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setLowerThreshole(int px) {
        if (px < 0) {
            px = 0;
        }
        this.b = px;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setUpperThreshole(int px) {
        if (px < 0) {
            px = 0;
        }
        this.c = px;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollBarEnable(boolean enable) {
        if (((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB() == BounceLayout.c.VERTICAL_BOTTOM || ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB() == BounceLayout.c.VERTICAL_TOP) {
            RecyclerView recyclerView = this.j;
            if (recyclerView == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView.setVerticalScrollBarEnabled(enable);
            return;
        }
        if (((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB() == BounceLayout.c.HORIZONTAL_LEFT || ((BounceLayout) ZeusTransformUtils.preCheckCast(this.mView, BounceLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB() == BounceLayout.c.HORIZONTAL_RIGHT) {
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView2.setHorizontalScrollBarEnabled(enable);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        return recyclerView.computeHorizontalScrollOffset();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollY() {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        return recyclerView.computeVerticalScrollOffset();
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollLeft(int value) {
        this.o = 0;
        if (a(value)) {
            return;
        }
        this.o = value;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTop(int value) {
        this.o = 0;
        if (a(value)) {
            return;
        }
        this.o = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a() {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            layoutManager = null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (linearLayoutManager == null || this.mChildren.size() == 0) {
            return 0;
        }
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (findFirstVisibleItemPosition >= 0 && findFirstVisibleItemPosition < this.mChildren.size()) {
            View findViewByPosition = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
            if (linearLayoutManager.canScrollHorizontally()) {
                if (this.mLynxDirection == 2) {
                    int width = getWidth();
                    LynxBaseUI lynxBaseUI = this.mChildren.get(this.mChildren.size() - 1);
                    kotlin.jvm.internal.l.b(lynxBaseUI, "mChildren[mChildren.size - 1]");
                    int left = width - ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft();
                    LynxBaseUI lynxBaseUI2 = this.mChildren.get(this.mChildren.size() - 1);
                    kotlin.jvm.internal.l.b(lynxBaseUI2, "mChildren[mChildren.size - 1]");
                    int marginLeft = left + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginLeft() + this.mPaddingLeft;
                    LynxBaseUI lynxBaseUI3 = this.mChildren.get(0);
                    kotlin.jvm.internal.l.b(lynxBaseUI3, "mChildren[0]");
                    int left2 = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI3, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft();
                    LynxBaseUI lynxBaseUI4 = this.mChildren.get(findFirstVisibleItemPosition);
                    kotlin.jvm.internal.l.b(lynxBaseUI4, "mChildren[firstVisibleChild]");
                    int left3 = left2 - ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI4, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft();
                    LynxBaseUI lynxBaseUI5 = this.mChildren.get(0);
                    kotlin.jvm.internal.l.b(lynxBaseUI5, "mChildren[0]");
                    int width2 = left3 + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI5, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getWidth();
                    LynxBaseUI lynxBaseUI6 = this.mChildren.get(0);
                    kotlin.jvm.internal.l.b(lynxBaseUI6, "mChildren[0]");
                    int marginRight = ((width2 + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI6, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginRight()) + this.mPaddingRight) - (findViewByPosition != null ? getWidth() - findViewByPosition.getLeft() : 0);
                    r1 = (marginLeft - getWidth()) - marginRight <= this.b ? 2 : 0;
                    if (marginRight <= this.c) {
                        r1 |= 1;
                    }
                    this.r = marginRight;
                } else {
                    LynxBaseUI lynxBaseUI7 = this.mChildren.get(this.mChildren.size() - 1);
                    kotlin.jvm.internal.l.b(lynxBaseUI7, "mChildren[mChildren.size - 1]");
                    int left4 = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI7, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft();
                    LynxBaseUI lynxBaseUI8 = this.mChildren.get(this.mChildren.size() - 1);
                    kotlin.jvm.internal.l.b(lynxBaseUI8, "mChildren[mChildren.size - 1]");
                    int width3 = left4 + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI8, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getWidth();
                    LynxBaseUI lynxBaseUI9 = this.mChildren.get(this.mChildren.size() - 1);
                    kotlin.jvm.internal.l.b(lynxBaseUI9, "mChildren[mChildren.size - 1]");
                    int marginRight2 = width3 + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI9, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginRight() + this.mPaddingLeft;
                    LynxBaseUI lynxBaseUI10 = this.mChildren.get(findFirstVisibleItemPosition);
                    kotlin.jvm.internal.l.b(lynxBaseUI10, "mChildren[firstVisibleChild]");
                    int left5 = (((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI10, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft() + 0) - (findViewByPosition != null ? findViewByPosition.getLeft() : 0);
                    int width4 = (marginRight2 - left5) - getWidth();
                    r1 = left5 <= this.c ? 1 : 0;
                    if (width4 <= this.b) {
                        r1 |= 2;
                    }
                    this.r = left5;
                }
            } else if (linearLayoutManager.canScrollVertically()) {
                LynxBaseUI lynxBaseUI11 = this.mChildren.get(this.mChildren.size() - 1);
                kotlin.jvm.internal.l.b(lynxBaseUI11, "mChildren[mChildren.size - 1]");
                int top = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI11, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop();
                LynxBaseUI lynxBaseUI12 = this.mChildren.get(this.mChildren.size() - 1);
                kotlin.jvm.internal.l.b(lynxBaseUI12, "mChildren[mChildren.size - 1]");
                int height = top + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI12, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHeight();
                LynxBaseUI lynxBaseUI13 = this.mChildren.get(this.mChildren.size() - 1);
                kotlin.jvm.internal.l.b(lynxBaseUI13, "mChildren[mChildren.size - 1]");
                int marginBottom = height + ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI13, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginBottom() + this.mPaddingBottom;
                LynxBaseUI lynxBaseUI14 = this.mChildren.get(findFirstVisibleItemPosition);
                kotlin.jvm.internal.l.b(lynxBaseUI14, "mChildren[firstVisibleChild]");
                int top2 = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI14, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop() - (findViewByPosition != null ? findViewByPosition.getTop() : 0);
                int height2 = (marginBottom - getHeight()) - top2;
                r1 = top2 <= this.c ? 1 : 0;
                if (height2 <= this.b) {
                    r1 |= 2;
                }
                this.r = top2;
            }
        }
        return r1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(int i, boolean z) {
        if (i < 0) {
            return false;
        }
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        if (recyclerView.getAdapter() == null) {
            return false;
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        RecyclerView.Adapter adapter = recyclerView2.getAdapter();
        if (adapter == null) {
            kotlin.jvm.internal.l.a();
        }
        kotlin.jvm.internal.l.b(adapter, "mRecyclerView.adapter!!");
        if (adapter.getItemCount() <= i) {
            return false;
        }
        if (z) {
            RecyclerView recyclerView3 = this.j;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView3.smoothScrollToPosition(i);
            return true;
        }
        RecyclerView recyclerView4 = this.j;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        RecyclerView.LayoutManager layoutManager = recyclerView4.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            layoutManager = null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (linearLayoutManager == null) {
            return true;
        }
        linearLayoutManager.scrollToPositionWithOffset(i, 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(int i) {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        int computeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        int computeVerticalScrollRange = recyclerView2.computeVerticalScrollRange();
        if (computeHorizontalScrollRange > 0) {
            RecyclerView recyclerView3 = this.j;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            int computeHorizontalScrollOffset = i - recyclerView3.computeHorizontalScrollOffset();
            RecyclerView recyclerView4 = this.j;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.l.c("mRecyclerView");
            }
            recyclerView4.scrollBy(computeHorizontalScrollOffset, 0);
            return true;
        }
        if (computeVerticalScrollRange <= 0) {
            return false;
        }
        RecyclerView recyclerView5 = this.j;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        int computeVerticalScrollOffset = i - recyclerView5.computeVerticalScrollOffset();
        RecyclerView recyclerView6 = this.j;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        recyclerView6.scrollBy(0, computeVerticalScrollOffset);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView$InnerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            kotlin.jvm.internal.l.d(view, "itemView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0002H\u0016R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView$InnerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/ies/xelement/LynxScrollView$InnerViewHolder;", "(Lcom/bytedance/ies/xelement/LynxScrollView;)V", "mVisibleCells", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "getMVisibleCells", "()Ljava/util/HashSet;", "setMVisibleCells", "(Ljava/util/HashSet;)V", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "", "viewHolder", "i", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "type", "onViewAttachedToWindow", "holder", "onViewDetachedFromWindow", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class b extends RecyclerView.Adapter<c> {
        private HashSet<Integer> b = new HashSet<>();

        public b() {
        }

        public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            b((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public c a(ViewGroup viewGroup, int i) {
            kotlin.jvm.internal.l.d(viewGroup, "viewGroup");
            Iterator it = LynxScrollView.this.mChildren.iterator();
            while (it.hasNext()) {
                LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lynxBaseUI.hashCode() == i) {
                    if (lynxBaseUI != null) {
                        View view = ((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
                        kotlin.jvm.internal.l.b(view, "view");
                        return new c(view);
                    }
                    throw new u("null cannot be cast to non-null type com.lynx.tasm.behavior.ui.LynxUI<*>");
                }
            }
            com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxScrollView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(jVar, "lynxContext");
            return new c((View) ZeusTransformUtils.preCheckCast(new FrameLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(c cVar, int i) {
            kotlin.jvm.internal.l.d(cVar, "viewHolder");
            LynxScrollView lynxScrollView = LynxScrollView.this;
            View view = cVar.itemView;
            kotlin.jvm.internal.l.b(view, "viewHolder.itemView");
            lynxScrollView.a(view, i);
        }

        public int getItemCount() {
            return LynxScrollView.this.mChildren.size();
        }

        public int getItemViewType(int position) {
            return ((LynxBaseUI) ZeusTransformUtils.preCheckCast(LynxScrollView.this.mChildren.get(position), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hashCode();
        }

        public void a(c cVar) {
            kotlin.jvm.internal.l.d(cVar, "holder");
            int adapterPosition = cVar.getAdapterPosition();
            if (adapterPosition >= LynxScrollView.this.mChildren.size() || this.b.contains(Integer.valueOf(adapterPosition))) {
                return;
            }
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(LynxScrollView.this.mChildren.get(adapterPosition), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI != null && ZeusTransformUtils.instanceOf(lynxBaseUI, LynxImpressionView.class)) {
                ((LynxImpressionView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxImpressionView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            this.b.add(Integer.valueOf(adapterPosition));
            Log.d(LynxImpressionView.a.a(), "enter: " + adapterPosition);
        }

        public void b(c cVar) {
            kotlin.jvm.internal.l.d(cVar, "holder");
            int adapterPosition = cVar.getAdapterPosition();
            if (adapterPosition >= LynxScrollView.this.mChildren.size() || !this.b.contains(Integer.valueOf(adapterPosition))) {
                return;
            }
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(LynxScrollView.this.mChildren.get(adapterPosition), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI != null && ZeusTransformUtils.instanceOf(lynxBaseUI, LynxImpressionView.class)) {
                ((LynxImpressionView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxImpressionView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            }
            this.b.remove(Integer.valueOf(adapterPosition));
            Log.d(LynxImpressionView.a.a(), "exit: " + adapterPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, int i) {
        LynxBaseUI lynxBaseUI = this.mChildren.get(i);
        kotlin.jvm.internal.l.b(lynxBaseUI, "mChildren[i]");
        int width = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getWidth();
        LynxBaseUI lynxBaseUI2 = this.mChildren.get(i);
        kotlin.jvm.internal.l.b(lynxBaseUI2, "mChildren[i]");
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(width, ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHeight());
        LynxBaseUI lynxBaseUI3 = this.mChildren.get(i);
        kotlin.jvm.internal.l.b(lynxBaseUI3, "mChildren[i]");
        layoutParams.leftMargin = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI3, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginLeft();
        LynxBaseUI lynxBaseUI4 = this.mChildren.get(i);
        kotlin.jvm.internal.l.b(lynxBaseUI4, "mChildren[i]");
        layoutParams.rightMargin = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI4, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginRight();
        LynxBaseUI lynxBaseUI5 = this.mChildren.get(i);
        kotlin.jvm.internal.l.b(lynxBaseUI5, "mChildren[i]");
        layoutParams.topMargin = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI5, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginTop();
        LynxBaseUI lynxBaseUI6 = this.mChildren.get(i);
        kotlin.jvm.internal.l.b(lynxBaseUI6, "mChildren[i]");
        layoutParams.bottomMargin = ((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI6, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMarginBottom();
        view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void a(RecyclerView recyclerView) {
        RecyclerItemStatusHelper recyclerItemStatusHelper = new RecyclerItemStatusHelper();
        this.m = recyclerItemStatusHelper;
        if (recyclerItemStatusHelper != null) {
            recyclerItemStatusHelper.a(recyclerView);
            recyclerItemStatusHelper.b(recyclerView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView$OnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "(Lcom/bytedance/ies/xelement/LynxScrollView;)V", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "onScrolled", "dx", "dy", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class d extends RecyclerView.OnScrollListener {
        public d() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            LynxScrollView.this.recognizeGesturere();
            if (LynxScrollView.this.h && LynxScrollView.this.l == 1 && (newState == 2 || newState == 0)) {
                if (LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.HORIZONTAL_LEFT || LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.HORIZONTAL_RIGHT) {
                    int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                    LynxScrollView.this.a(computeHorizontalScrollOffset, 0, computeHorizontalScrollOffset, 0, "dragend");
                }
                if (LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.VERTICAL_BOTTOM || LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.VERTICAL_TOP) {
                    int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                    LynxScrollView.this.a(0, computeVerticalScrollOffset, 0, computeVerticalScrollOffset, "dragend");
                }
            }
            LynxScrollView.this.l = newState;
            if (newState == 0 && LynxScrollView.this.i) {
                if (LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.HORIZONTAL_LEFT || LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.HORIZONTAL_RIGHT) {
                    int measuredWidth = recyclerView.getMeasuredWidth();
                    int computeHorizontalScrollOffset2 = recyclerView.computeHorizontalScrollOffset() % measuredWidth;
                    if (computeHorizontalScrollOffset2 * 2 > measuredWidth) {
                        recyclerView.smoothScrollBy(measuredWidth - computeHorizontalScrollOffset2, 0);
                        return;
                    } else {
                        recyclerView.smoothScrollBy(-computeHorizontalScrollOffset2, 0);
                        return;
                    }
                }
                if (LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.VERTICAL_BOTTOM || LynxScrollView.d(LynxScrollView.this).getB() == BounceLayout.c.VERTICAL_TOP) {
                    int measuredHeight = recyclerView.getMeasuredHeight();
                    int computeVerticalScrollOffset2 = recyclerView.computeVerticalScrollOffset() % measuredHeight;
                    if (computeVerticalScrollOffset2 * 2 > measuredHeight) {
                        recyclerView.smoothScrollBy(0, measuredHeight - computeVerticalScrollOffset2);
                    } else {
                        recyclerView.smoothScrollBy(0, -computeVerticalScrollOffset2);
                    }
                }
            }
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            if (LynxScrollView.this.f || LynxScrollView.this.e) {
                int a = LynxScrollView.this.a();
                if (LynxScrollView.this.f) {
                    boolean c = LynxScrollView.this.c(a);
                    LynxScrollView lynxScrollView = LynxScrollView.this;
                    if (c & (!lynxScrollView.c(lynxScrollView.q))) {
                        if (dx != 0) {
                            LynxScrollView lynxScrollView2 = LynxScrollView.this;
                            lynxScrollView2.a(lynxScrollView2.r, 0, LynxScrollView.this.r - dx, 0, "scrolltolower");
                        } else if (dy != 0) {
                            LynxScrollView lynxScrollView3 = LynxScrollView.this;
                            lynxScrollView3.a(0, lynxScrollView3.r, 0, LynxScrollView.this.r - dy, "scrolltolower");
                        }
                        LynxScrollView.this.q = a;
                    }
                }
                if (LynxScrollView.this.e) {
                    boolean b = LynxScrollView.this.b(a);
                    LynxScrollView lynxScrollView4 = LynxScrollView.this;
                    if (b & (!lynxScrollView4.b(lynxScrollView4.q))) {
                        if (dx != 0) {
                            LynxScrollView lynxScrollView5 = LynxScrollView.this;
                            lynxScrollView5.a(lynxScrollView5.r, 0, LynxScrollView.this.r - dx, 0, "scrolltoupper");
                        } else if (dy != 0) {
                            LynxScrollView lynxScrollView6 = LynxScrollView.this;
                            lynxScrollView6.a(0, lynxScrollView6.r, 0, LynxScrollView.this.r - dy, "scrolltoupper");
                        }
                    }
                }
                LynxScrollView.this.q = a;
            }
            if (LynxScrollView.this.g) {
                if (dx != 0) {
                    LynxScrollView lynxScrollView7 = LynxScrollView.this;
                    lynxScrollView7.a(lynxScrollView7.r, 0, LynxScrollView.this.r - dx, 0, "scroll");
                } else if (dy != 0) {
                    LynxScrollView lynxScrollView8 = LynxScrollView.this;
                    lynxScrollView8.a(0, lynxScrollView8.r, 0, LynxScrollView.this.r - dy, "scroll");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J \u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView$ScrollTopLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/xelement/LynxScrollView;Landroid/content/Context;)V", "onLayoutCompleted", "", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "smoothScrollToPosition", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "position", "", "TopSnappedSmoothScroller", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class e extends LinearLayoutManager {
        final /* synthetic */ LynxScrollView a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public e(com.bytedance.ies.xelement.LynxScrollView r3, android.content.Context r4) {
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
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.e.<init>(com.bytedance.ies.xelement.LynxScrollView, android.content.Context):void");
        }

        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            if (this.a.n > 0) {
                LynxScrollView lynxScrollView = this.a;
                if (lynxScrollView.a(lynxScrollView.n, false)) {
                    this.a.n = 0;
                }
            }
            if (this.a.o > 0) {
                w.b bVar = new w.b();
                bVar.a = this.a.o;
                this.a.o = 0;
                LynxScrollView.n(this.a).post((Runnable) ZeusTransformUtils.preCheckCast(new b(bVar), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        /* compiled from: LynxScrollView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class b implements Runnable {
            final /* synthetic */ w.b b;

            b(w.b bVar) {
                this.b = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e.this.a.a(this.b.a);
            }
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            kotlin.jvm.internal.l.d(state, "state");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(context, "recyclerView.context");
            a aVar = new a(this, context);
            aVar.setTargetPosition(position);
            startSmoothScroll((RecyclerView.SmoothScroller) ZeusTransformUtils.preCheckCast(aVar, RecyclerView.SmoothScroller.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* compiled from: LynxScrollView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014¨\u0006\f"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView$ScrollTopLinearLayoutManager$TopSnappedSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/xelement/LynxScrollView$ScrollTopLinearLayoutManager;Landroid/content/Context;)V", "calculateSpeedPerPixel", "", "displayMetrics", "Landroid/util/DisplayMetrics;", "getHorizontalSnapPreference", "", "getVerticalSnapPreference", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        private final class a extends LinearSmoothScroller {
            final /* synthetic */ e a;

            public int getHorizontalSnapPreference() {
                return -1;
            }

            public int getVerticalSnapPreference() {
                return -1;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public a(com.bytedance.ies.xelement.LynxScrollView.e r3, android.content.Context r4) {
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
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.e.a.<init>(com.bytedance.ies.xelement.LynxScrollView$e, android.content.Context):void");
            }

            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                if (displayMetrics == null || Build.VERSION.SDK_INT < 4) {
                    return super.calculateSpeedPerPixel(displayMetrics);
                }
                return 50.0f / displayMetrics.densityDpi;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxScrollView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/ies/xelement/LynxScrollView$TopLinearSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "context", "Landroid/content/Context;", "offset", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "mOffset", "calculateDxToMakeVisible", "view", "Landroid/view/View;", "snapPreference", "calculateDyToMakeVisible", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends LinearSmoothScroller {
        private int a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public f(android.content.Context r3) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r3, r0)
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.f.<init>(android.content.Context):void");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public f(android.content.Context r3, int r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r3, r0)
                r2.<init>(r3)
                r2.a = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.f.<init>(android.content.Context, int):void");
        }

        public int calculateDyToMakeVisible(View view, int snapPreference) {
            kotlin.jvm.internal.l.d(view, "view");
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            if (layoutManager == null || !layoutManager.canScrollVertically()) {
                return 0;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.support.v7.widget.RecyclerView.LayoutParams");
            }
            return (layoutManager.getPaddingTop() - (layoutManager.getDecoratedTop(view) - ((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RecyclerView.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).topMargin)) + this.a;
        }

        public int calculateDxToMakeVisible(View view, int snapPreference) {
            kotlin.jvm.internal.l.d(view, "view");
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
                return 0;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.support.v7.widget.RecyclerView.LayoutParams");
            }
            return (layoutManager.getPaddingLeft() - (layoutManager.getDecoratedLeft(view) - ((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RecyclerView.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).leftMargin)) + this.a;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void a(double d2) {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        if (recyclerView != null) {
            recyclerView.fling((int) d2, 0);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void b(double d2) {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mRecyclerView");
        }
        if (recyclerView != null) {
            recyclerView.fling(0, (int) d2);
        }
    }
}
