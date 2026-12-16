package com.bytedance.ies.xelement;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxPullRefreshView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0007H\u0007J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0007H\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/ies/xelement/LynxPullRefreshView;", "Lcom/lynx/tasm/behavior/ui/UIGroup;", "Lcom/lynx/smartrefresh/layout/SmartRefreshLayout;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mEnableLoadMore", "", "mEnableRefresh", "autoStartRefresh", "", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "canHaveFlattenChild", "createView", "Landroid/content/Context;", "finishLoadMore", "finishRefresh", "generateLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "childParams", "insertChild", "child", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "", "needCustomLayout", "removeChild", "setEnableLoadMore", "enable", "setEnableRefresh", "Companion", "x-element-pull-refresh_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxPullRefreshView extends UIGroup<com.lynx.e.a.a> {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean canHaveFlattenChild() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return true;
    }

    public LynxPullRefreshView(com.lynx.tasm.behavior.j jVar) {
        super((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = true;
        this.c = true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/ies/xelement/LynxPullRefreshView$Companion;", "", "()V", "BIND_FOOTER_OFFSET", "", "BIND_HEADER_OFFSET", "BIND_START_HEADER_RELEASED", "BIND_START_LOAD_MORE", "BIND_START_REFRESH", "TAG", "x-element-pull-refresh_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @LynxUIMethod
    public void finishRefresh(ReadableMap params) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        Log.i("LynxPullRefreshView", "finishRefresh -> params = " + readableMap);
        ((com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
    }

    @LynxUIMethod
    public void finishLoadMore(ReadableMap params) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        Log.i("LynxPullRefreshView", "finishLoadMore -> params = " + readableMap);
        if (readableMap.getBoolean("has_more", true)) {
            ((com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        } else {
            ((com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
        }
    }

    @LynxUIMethod
    public void autoStartRefresh(ReadableMap params) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        Log.i("LynxPullRefreshView", "autoStartRefresh -> params = " + readableMap);
        ((com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(0, 300, 1.0f, false);
    }

    public com.lynx.e.a.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        this.b = true;
        this.c = true;
        e eVar = new e(context2, context2);
        eVar.c(this.b);
        eVar.b(this.c);
        eVar.a((com.lynx.e.a.g.d) ZeusTransformUtils.preCheckCast(new b(), com.lynx.e.a.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eVar.a((com.lynx.e.a.g.b) ZeusTransformUtils.preCheckCast(new c(), com.lynx.e.a.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eVar.a((com.lynx.e.a.g.c) ZeusTransformUtils.preCheckCast(new d(), com.lynx.e.a.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return (com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(eVar, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0014J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0014¨\u0006\u000e"}, d2 = {"com/bytedance/ies/xelement/LynxPullRefreshView$createView$1", "Lcom/lynx/smartrefresh/layout/SmartRefreshLayout;", "onLayout", "", "changed", "", com.bytedance.android.livesdk.log.filter.l.a, "", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "x-element-pull-refresh_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends com.lynx.e.a.a {
        final /* synthetic */ Context a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        e(android.content.Context r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
                r2.a = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxPullRefreshView.e.<init>(android.content.Context, android.content.Context):void");
        }

        @Override // com.lynx.e.a.a, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            TraceEvent.a("x-refresh-view.onMeasure");
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            TraceEvent.b("x-refresh-view.onMeasure");
        }

        @Override // com.lynx.e.a.a, android.view.ViewGroup, android.view.View
        public void onLayout(boolean changed, int l, int t, int r, int b) {
            TraceEvent.a("x-refresh-view.onLayout");
            super.onLayout(changed, l, t, r, b);
            TraceEvent.b("x-refresh-view.onLayout");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/lynx/smartrefresh/layout/api/RefreshLayout;", "onRefresh", "com/bytedance/ies/xelement/LynxPullRefreshView$createView$2$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements com.lynx.e.a.g.d {
        b() {
        }

        @Override // com.lynx.e.a.g.d
        public final void a_(com.lynx.e.a.a.i iVar) {
            com.lynx.tasm.c j;
            l.d((com.lynx.e.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.lynx.e.a.a.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
            Log.i("LynxPullRefreshView", "OnRefreshListener -> start refresh");
            com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPullRefreshView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            j.a(new com.lynx.tasm.b.b(LynxPullRefreshView.this.getSign(), "startrefresh"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/lynx/smartrefresh/layout/api/RefreshLayout;", "onLoadMore", "com/bytedance/ies/xelement/LynxPullRefreshView$createView$2$2"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements com.lynx.e.a.g.b {
        c() {
        }

        @Override // com.lynx.e.a.g.b
        public final void a(com.lynx.e.a.a.i iVar) {
            com.lynx.tasm.c j;
            l.d((com.lynx.e.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.lynx.e.a.a.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
            Log.i("LynxPullRefreshView", "OnLoadMoreListener -> start load more");
            com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPullRefreshView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            j.a(new com.lynx.tasm.b.b(LynxPullRefreshView.this.getSign(), "startloadmore"));
        }
    }

    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000S\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u001a\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J:\u0010\u0012\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\"\u0010\u0014\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\"\u0010\u0015\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¨\u0006\u0016¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/LynxPullRefreshView$createView$2$3", "Lcom/lynx/smartrefresh/layout/listener/SimpleMultiPurposeListener;", "onFooterMoving", "", "footer", "Lcom/lynx/smartrefresh/layout/api/RefreshFooter;", "isDragging", "", "percent", "", "offset", "", "footerHeight", "maxDragHeight", "onHeaderFinish", Api.KEY_HEADER, "Lcom/lynx/smartrefresh/layout/api/RefreshHeader;", "success", "onHeaderMoving", "headerHeight", "onHeaderReleased", "onHeaderStartAnimator", "x-element-pull-refresh_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends com.lynx.e.a.g.g {
        d() {
        }

        @Override // com.lynx.e.a.g.g, com.lynx.e.a.g.c
        public void a(com.lynx.e.a.a.f fVar, boolean z, float f, int i, int i2, int i3) {
            com.lynx.tasm.c j;
            com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPullRefreshView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxPullRefreshView.this.getSign(), "headeroffset");
            cVar.a("isDragging", Boolean.valueOf(z));
            cVar.a("offsetPercent", Float.valueOf(f));
            j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.lynx.e.a.g.g, com.lynx.e.a.g.c
        public void a(com.lynx.e.a.a.f fVar, int i, int i2) {
            com.lynx.tasm.c j;
            Log.d("LynxPullRefreshView", "MultiPurposeListener -> onHeaderReleased");
            com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPullRefreshView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            j.a(new com.lynx.tasm.b.b(LynxPullRefreshView.this.getSign(), "headerreleased"));
        }

        @Override // com.lynx.e.a.g.g, com.lynx.e.a.g.c
        public void b(com.lynx.e.a.a.f fVar, int i, int i2) {
            Log.d("LynxPullRefreshView", "MultiPurposeListener -> onHeaderStartAnimator");
        }

        @Override // com.lynx.e.a.g.g, com.lynx.e.a.g.c
        public void a(com.lynx.e.a.a.f fVar, boolean z) {
            Log.d("LynxPullRefreshView", "MultiPurposeListener -> onHeaderFinish");
        }

        @Override // com.lynx.e.a.g.g, com.lynx.e.a.g.c
        public void a(com.lynx.e.a.a.e eVar, boolean z, float f, int i, int i2, int i3) {
            com.lynx.tasm.c j;
            com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxPullRefreshView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxPullRefreshView.this.getSign(), "footeroffset");
            cVar.a("isDragging", Boolean.valueOf(z));
            cVar.a("offsetPercent", Float.valueOf(f));
            j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int index) {
        l.d(child, "child");
        Log.d("LynxPullRefreshView", "insertChild " + child + ' ' + index);
        onInsertChild(child, index);
        if (ZeusTransformUtils.instanceOf(child, LynxRefreshHeader.class)) {
            com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar, "this.lynxContext");
            RefreshHeaderView refreshHeaderView = new RefreshHeaderView((Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, 0, 6, null);
            refreshHeaderView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new RelativeLayout.LayoutParams(-1, -2), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.lynx.tasm.behavior.ui.view.a aVar = (com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(((LynxRefreshHeader) ZeusTransformUtils.preCheckCast(child, LynxRefreshHeader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(aVar, "child.view");
            refreshHeaderView.a((View) ZeusTransformUtils.preCheckCast(aVar, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            ((com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.lynx.e.a.a.f) ZeusTransformUtils.preCheckCast(refreshHeaderView, com.lynx.e.a.a.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        if (ZeusTransformUtils.instanceOf(child, LynxRefreshFooter.class)) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar2, "this.lynxContext");
            RefreshFooterView refreshFooterView = new RefreshFooterView((Context) ZeusTransformUtils.preCheckCast(jVar2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, 0, 6, null);
            refreshFooterView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new RelativeLayout.LayoutParams(-1, -2), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.lynx.tasm.behavior.ui.view.a aVar2 = (com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(((LynxRefreshFooter) ZeusTransformUtils.preCheckCast(child, LynxRefreshFooter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(aVar2, "child.view");
            refreshFooterView.a((View) ZeusTransformUtils.preCheckCast(aVar2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            ((com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.lynx.e.a.a.e) ZeusTransformUtils.preCheckCast(refreshFooterView, com.lynx.e.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            ((com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams childParams) {
        if (childParams != null) {
            childParams.width = -1;
            childParams.height = -2;
        }
        return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new RelativeLayout.LayoutParams(-1, -2), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        l.d(child, "child");
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.remove(child);
        }
    }

    @LynxProp(defaultBoolean = true, name = "enable-refresh")
    public final void setEnableRefresh(boolean enable) {
        Log.d("LynxPullRefreshView", "enable-refresh:" + enable);
        this.b = enable;
        com.lynx.e.a.a aVar = (com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            aVar.c(enable);
        }
    }

    @LynxProp(defaultBoolean = true, name = "enable-loadmore")
    public final void setEnableLoadMore(boolean enable) {
        Log.d("LynxPullRefreshView", "enable-loadmore:" + enable);
        this.c = enable;
        com.lynx.e.a.a aVar = (com.lynx.e.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.e.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            aVar.b(enable);
        }
    }
}
