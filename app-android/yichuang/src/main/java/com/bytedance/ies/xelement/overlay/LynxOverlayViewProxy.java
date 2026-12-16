package com.bytedance.ies.xelement.overlay;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxOverlayViewProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\u0018\u0000 P2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001PB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0016J\f\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016J\u001a\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u001c\u0010\"\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\u00192\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016J\u0016\u0010$\u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fH\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u0013H\u0016J\b\u0010(\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020\u0013H\u0016J\b\u0010*\u001a\u00020\u0013H\u0016J\u0012\u0010+\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010,\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0007H\u0016J\u0012\u0010/\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001a\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u000105H\u0016J\"\u00106\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u00020\u00132\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0092\u0001\u0010>\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u00072\b\u0010M\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010N\u001a\u00020\u00132\b\u0010'\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010O\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006Q"}, d2 = {"Lcom/bytedance/ies/xelement/overlay/LynxOverlayViewProxy;", "Lcom/lynx/tasm/behavior/ui/UIGroup;", "Lcom/lynx/tasm/behavior/ui/view/AndroidView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mLastVisibleState", "", "mOverlayView", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayView;", "screenHeight", "getScreenHeight", "()I", "setScreenHeight", "(I)V", "screenWidth", "getScreenWidth", "setScreenWidth", "afterPropsUpdated", "", "props", "Lcom/lynx/tasm/behavior/StylesDiffMap;", "createView", "Landroid/content/Context;", "getChildAt", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "getChildCount", "getChildren", "", "getTransitionUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "insertChild", "child", "insertDrawList", "mark", "insertView", "isUserInteractionEnabled", "", "layout", "measure", "onAnimationUpdated", "onDetach", "removeChild", "removeView", "setBackgroundColor", "backgroundColor", "setParent", "parent", "Lcom/lynx/tasm/behavior/ui/UIParent;", "setSign", "sign", "tagName", "", "updateDrawingLayoutInfo", "left", "top", "bounds", "Landroid/graphics/Rect;", "updateExtraData", "extraData", "", "updateLayout", "width", "height", "paddingLeft", "paddingTop", "paddingRight", "paddingBottom", "marginLeft", "marginTop", "marginRight", "marginBottom", "borderLeftWidth", "borderTopWidth", "borderRightWidth", "borderBottomWidth", "bound", "updateLayoutInfo", "updatePropertiesInterval", "Companion", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxOverlayViewProxy extends UIGroup<com.lynx.tasm.behavior.ui.view.a> {
    public static final a a = new a(null);
    private final LynxOverlayView b;
    private int c;
    private int d;
    private int e;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isUserInteractionEnabled() {
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxOverlayViewProxy(com.lynx.tasm.behavior.j r4) {
        /*
            r3 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4)
            com.bytedance.ies.xelement.overlay.LynxOverlayView r0 = new com.bytedance.ies.xelement.overlay.LynxOverlayView
            r0.<init>(r4, r3)
            r3.b = r0
            r2 = -1
            r3.c = r2
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxBaseUI> r2 = com.lynx.tasm.behavior.ui.LynxBaseUI.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
            r2 = 0
            super.insertChild(r0, r2)
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            android.content.Context r4 = r4.getBaseContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            android.content.Context r4 = (android.content.Context) r4
            if (r4 == 0) goto L60
            java.lang.Class<android.app.Activity> r2 = android.app.Activity.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            android.app.Activity r4 = (android.app.Activity) r4
            android.view.WindowManager r4 = r4.getWindowManager()
            java.lang.String r1 = "(context.baseContext as Activity).windowManager"
            kotlin.jvm.internal.l.b(r4, r1)
            android.view.Display r4 = r4.getDefaultDisplay()
            r4.getMetrics(r0)
            int r4 = r0.heightPixels
            r3.d = r4
            int r4 = r0.widthPixels
            r3.e = r4
            return
        L60:
            kotlin.u r4 = new kotlin.u
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy.<init>(com.lynx.tasm.behavior.j):void");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxOverlayViewProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ies/xelement/overlay/LynxOverlayViewProxy$Companion;", "", "()V", "CUT_OUT_MODE", "", "PROP_ALWAYS_SHOW", "PROP_COMPAT_BOUNDING_RECT", "PROP_EVENTS_PASS_THROUGH", "PROP_FULL_SCREEN", "PROP_OVERLAY_ID", "PROP_STATUS_BAR_TRANSLUCENT", "PROP_STATUS_BAR_TRANSLUCENT_STYLE", "PROP_STATUS_BAR_TRANSLUCENT_STYLE_DARK", "PROP_STATUS_BAR_TRANSLUCENT_STYLE_LITE", "PROP_VISIBLE", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: b, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* compiled from: LynxOverlayViewProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"com/bytedance/ies/xelement/overlay/LynxOverlayViewProxy$createView$1", "Lcom/lynx/tasm/behavior/ui/view/AndroidView;", "onVisibilityChanged", "", "changedView", "Landroid/view/View;", "visibility", "", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends com.lynx.tasm.behavior.ui.view.a {
        final /* synthetic */ LynxOverlayViewProxy a;
        final /* synthetic */ Context b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        c(com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy r3, android.content.Context r4, android.content.Context r5) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.content.Context r5 = (android.content.Context) r5
                r2.a = r3
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
                r2.b = r3
                r2.<init>(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy.c.<init>(com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy, android.content.Context, android.content.Context):void");
        }

        @Override // android.view.View
        public void onVisibilityChanged(View changedView, int visibility) {
            l.d(changedView, "changedView");
            if (visibility != 8) {
                if (this.a.c == 8) {
                    this.a.onAttach();
                }
            } else {
                this.a.onDetach();
            }
            this.a.c = visibility;
        }
    }

    public com.lynx.tasm.behavior.ui.view.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        c cVar = new c(this, context2, context2);
        cVar.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(new b(cVar, this), ViewTreeObserver.OnGlobalLayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return (com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxOverlayViewProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "onGlobalLayout", "com/bytedance/ies/xelement/overlay/LynxOverlayViewProxy$createView$2$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ c a;
        final /* synthetic */ LynxOverlayViewProxy b;

        b(c cVar, LynxOverlayViewProxy lynxOverlayViewProxy) {
            this.a = cVar;
            this.b = lynxOverlayViewProxy;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            int[] iArr = new int[2];
            this.a.getLocationOnScreen(iArr);
            if (this.a.getWidth() == 0 || this.a.getHeight() == 0) {
                return;
            }
            if (iArr[0] >= this.b.getE() || iArr[0] <= 0 - this.a.getWidth() || iArr[1] >= this.b.getD() || iArr[1] <= 0 - this.a.getHeight()) {
                this.b.onDetach();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int left, int top, int width, int height, int paddingLeft, int paddingTop, int paddingRight, int paddingBottom, int marginLeft, int marginTop, int marginRight, int marginBottom, int borderLeftWidth, int borderTopWidth, int borderRightWidth, int borderBottomWidth, Rect bound) {
        super.updateLayout(left, top, width, height, paddingLeft, paddingTop, paddingRight, paddingBottom, marginLeft, marginTop, marginRight, marginBottom, borderLeftWidth, borderTopWidth, borderRightWidth, borderBottomWidth, bound);
        this.b.updateLayout(left, top, width, height, paddingLeft, paddingTop, paddingRight, paddingBottom, marginLeft, marginTop, marginRight, marginBottom, borderLeftWidth, borderTopWidth, borderRightWidth, borderBottomWidth, bound);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayoutInfo(LynxBaseUI layout) {
        super.updateLayoutInfo(layout);
        this.b.updateLayoutInfo(layout);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateDrawingLayoutInfo(int left, int top, Rect bounds) {
        super.updateDrawingLayoutInfo(left, top, bounds);
        this.b.updateDrawingLayoutInfo(left, top, bounds);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        this.b.layout();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        super.measure();
        this.b.measure();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int index) {
        this.b.insertChild(child, index);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void insertView(LynxUI<?> child) {
        this.b.insertView(child);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void insertDrawList(LynxBaseUI mark, LynxBaseUI child) {
        this.b.insertDrawList(mark, child);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        this.b.removeChild(child);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI child) {
        this.b.removeView(child);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object extraData) {
        this.b.updateExtraData(extraData);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setParent(com.lynx.tasm.behavior.ui.g gVar) {
        com.lynx.tasm.behavior.ui.g gVar2 = (com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setParent(gVar2);
        this.b.setParent(gVar2);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        this.b.onDetach();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updatePropertiesInterval(q qVar) {
        this.b.updatePropertiesInterval(qVar);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(q qVar) {
        this.b.afterPropsUpdated(qVar);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBackgroundColor(int backgroundColor) {
        this.b.setBackgroundColor(backgroundColor);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public LynxUI<?> getTransitionUI() {
        return (LynxUI) ZeusTransformUtils.preCheckCast(this.b, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAnimationUpdated() {
        this.b.onAnimationUpdated();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public int getChildCount() {
        return this.b.getChildCount();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public LynxBaseUI getChildAt(int index) {
        LynxBaseUI childAt = this.b.getChildAt(index);
        l.b(childAt, "mOverlayView.getChildAt(index)");
        return childAt;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public List<LynxBaseUI> getChildren() {
        List<LynxBaseUI> children = this.b.getChildren();
        l.b(children, "mOverlayView.getChildren()");
        return children;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setSign(int sign, String tagName) {
        super.setSign(sign, tagName);
        this.b.setSign(sign, tagName);
    }
}
