package com.bytedance.ies.xelement.overlay;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.livesdk.log.filter.l;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.u;

/* compiled from: LynxOverlayView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r*\u0001\u0012\u0018\u0000 N2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001NB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\u001a\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0010H\u0016J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J\b\u0010$\u001a\u00020\u001dH\u0002J\u0006\u0010%\u001a\u00020\tJ\b\u0010&\u001a\u00020\tH\u0016J\b\u0010'\u001a\u00020\u001dH\u0016J\u0016\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*J\b\u0010,\u001a\u00020\u001dH\u0016J\u001a\u0010-\u001a\u00020\u001d2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\"H\u0016J\b\u00101\u001a\u00020\u001dH\u0002J\b\u00102\u001a\u00020\u001dH\u0016J\u0010\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u000eH\u0002J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\tH\u0007J\u0010\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\tH\u0007J\u0010\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020;H\u0007J\u0010\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\tH\u0007J\u0010\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u000eH\u0007J\u0012\u0010@\u001a\u00020\u001d2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\u0017\u0010C\u001a\u00020\u001d2\b\u0010D\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010EJ\u0010\u0010F\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020;H\u0007J\u0012\u0010H\u001a\u00020\u001d2\b\u0010D\u001a\u0004\u0018\u00010\u000eH\u0007J\u0010\u0010I\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020;H\u0007J\b\u0010K\u001a\u00020\u001dH\u0002J\b\u0010L\u001a\u00020\u001dH\u0003J\b\u0010M\u001a\u00020\u001dH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006O"}, d2 = {"Lcom/bytedance/ies/xelement/overlay/LynxOverlayView;", "Lcom/lynx/tasm/behavior/ui/UIGroup;", "Lcom/lynx/tasm/behavior/ui/view/AndroidView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "proxy", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayViewProxy;", "(Lcom/lynx/tasm/behavior/LynxContext;Lcom/bytedance/ies/xelement/overlay/LynxOverlayViewProxy;)V", "mAlwaysShow", "", "mDialog", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayDialog;", "mEventsPassThrough", "mId", "", "mOffsetDescendantRectToLynxView", "", "mOverlayContainer", "com/bytedance/ies/xelement/overlay/LynxOverlayView$mOverlayContainer$1", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayView$mOverlayContainer$1;", "mShouldOffsetBoundingRect", "mStatusBarTranslucent", "mStatusBarTranslucentStyle", "mVisible", "getProxy", "()Lcom/bytedance/ies/xelement/overlay/LynxOverlayViewProxy;", "createView", "Landroid/content/Context;", "destroy", "", "getBoundingClientRect", "Landroid/graphics/Rect;", "getOffsetDescendantRectToLynxView", "getTransLeft", "", "getTransTop", "hide", "isStatusBarTranslucent", "isUserInteractionEnabled", "layout", "needHandleEvent", "x", "", "y", "onDetach", "onInsertChild", "child", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "requestDialogClose", "requestLayout", "sendEvent", "eventName", "setAlwaysShow", "boolean", "setCutOutMode", "isCutOut", "setEventsPassThrough", "eventsPassThrough", "Lcom/lynx/react/bridge/Dynamic;", "setFullScreen", "fullScreen", "setOverlayId", "id", "setParent", "parent", "Lcom/lynx/tasm/behavior/ui/UIParent;", "setShouldOffsetBoundingRect", "value", "(Ljava/lang/Boolean;)V", "setStatusBarTranslucent", "statusBarTranslucent", "setStatusBarTranslucentStyle", "setVisible", "visible", "show", "translucentStatusBar", "updateOffsetDescendantRectToLynxView", "Companion", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxOverlayView extends UIGroup<com.lynx.tasm.behavior.ui.view.a> {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;
    private boolean d;
    private String e;
    private String f;
    private boolean g;
    private boolean h;
    private final LynxOverlayDialog i;
    private b j;
    private final int[] k;
    private final LynxOverlayViewProxy l;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isUserInteractionEnabled() {
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxOverlayView(com.lynx.tasm.behavior.j r5, com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy r6) {
        /*
            r4 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.lynx.tasm.behavior.j r5 = (com.lynx.tasm.behavior.j) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "proxy"
            kotlin.jvm.internal.l.d(r6, r0)
            r4.<init>(r5)
            r4.l = r6
            r6 = 1
            r4.d = r6
            java.lang.String r0 = "dark"
            r4.e = r0
            com.bytedance.ies.xelement.overlay.a r0 = new com.bytedance.ies.xelement.overlay.a
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.content.Context r2 = (android.content.Context) r2
            r0.<init>(r2, r4)
            r4.i = r0
            com.bytedance.ies.xelement.overlay.LynxOverlayView$b r2 = new com.bytedance.ies.xelement.overlay.LynxOverlayView$b
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r4, r5, r3)
            r4.j = r2
            r5 = 2
            int[] r2 = new int[r5]
            r2 = {x0090: FILL_ARRAY_DATA , data: [-2147483648, -2147483648} // fill-array
            r4.k = r2
            if (r0 == 0) goto L51
            android.view.Window r2 = r0.getWindow()
            if (r2 == 0) goto L51
            r2.clearFlags(r5)
        L51:
            com.bytedance.ies.xelement.overlay.LynxOverlayView$b r5 = r4.j
            T extends android.view.View r2 = r4.mView
            r3 = -1
            r5.addView(r2, r3, r3)
            if (r0 == 0) goto L6d
            com.bytedance.ies.xelement.overlay.LynxOverlayView$b r5 = r4.j
            java.lang.Class<android.view.View> r2 = android.view.View.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.view.View r5 = (android.view.View) r5
            android.view.ViewGroup$LayoutParams r2 = new android.view.ViewGroup$LayoutParams
            r2.<init>(r3, r3)
            r0.setContentView(r5, r2)
        L6d:
            if (r0 == 0) goto L7f
            com.bytedance.ies.xelement.overlay.LynxOverlayView$1 r5 = new com.bytedance.ies.xelement.overlay.LynxOverlayView$1
            r5.<init>()
            java.lang.Class<android.content.DialogInterface$OnKeyListener> r2 = android.content.DialogInterface.OnKeyListener.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.content.DialogInterface$OnKeyListener r5 = (android.content.DialogInterface.OnKeyListener) r5
            r0.setOnKeyListener(r5)
        L7f:
            com.bytedance.ies.xelement.overlay.LynxOverlayView$b r5 = r4.j
            r5.setClickable(r6)
            com.bytedance.ies.xelement.overlay.LynxOverlayView$b r5 = r4.j
            r5.setFocusable(r6)
            com.bytedance.ies.xelement.overlay.LynxOverlayView$b r5 = r4.j
            r5.setFocusableInTouchMode(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.overlay.LynxOverlayView.<init>(com.lynx.tasm.behavior.j, com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy):void");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxOverlayView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/ies/xelement/overlay/LynxOverlayView$Companion;", "", "()V", "EVENT_ON_DISMISS", "", "EVENT_ON_REQUEST_CLOSE", "EVENT_ON_SHOW", "PARAM_CURRENT_OVERLAY", "PARAM_OVERLAYS", "TAG", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: LynxOverlayView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0014J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0014¨\u0006\u000e"}, d2 = {"com/bytedance/ies/xelement/overlay/LynxOverlayView$mOverlayContainer$1", "Lcom/lynx/tasm/behavior/ui/view/AndroidView;", "onLayout", "", "changed", "", l.a, "", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends com.lynx.tasm.behavior.ui.view.a {
        final /* synthetic */ LynxOverlayView a;
        final /* synthetic */ j b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        b(com.bytedance.ies.xelement.overlay.LynxOverlayView r3, com.lynx.tasm.behavior.j r4, android.content.Context r5) {
            /*
                r2 = this;
                java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.content.Context r5 = (android.content.Context) r5
                r2.a = r3
                r2.b = r4
                r2.<init>(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.overlay.LynxOverlayView.b.<init>(com.bytedance.ies.xelement.overlay.LynxOverlayView, com.lynx.tasm.behavior.j, android.content.Context):void");
        }

        @Override // com.lynx.tasm.behavior.ui.view.a, android.view.ViewGroup, android.view.View
        public void onLayout(boolean changed, int l, int t, int r, int b) {
            this.a.layout();
        }

        @Override // com.lynx.tasm.behavior.ui.view.a, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
            this.a.measureChildren();
        }
    }

    public com.lynx.tasm.behavior.ui.view.a a(Context context) {
        return new com.lynx.tasm.behavior.ui.view.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @LynxProp(name = "visible")
    public final void setVisible(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(aVar2, "visible");
        ReadableType type = aVar2.getType();
        if (type != null) {
            int i = c.a[type.ordinal()];
            if (i == 1) {
                String f = aVar2.f();
                if (f == null) {
                    kotlin.jvm.internal.l.a();
                }
                this.b = Boolean.parseBoolean(f);
            } else if (i == 2) {
                this.b = aVar2.b();
            }
        }
        if (this.b) {
            f();
        } else {
            g();
        }
    }

    @LynxProp(name = "status-bar-translucent")
    public final void setStatusBarTranslucent(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(aVar2, "statusBarTranslucent");
        ReadableType type = aVar2.getType();
        if (type != null) {
            int i = c.b[type.ordinal()];
            if (i == 1) {
                String f = aVar2.f();
                if (f == null) {
                    kotlin.jvm.internal.l.a();
                }
                this.c = Boolean.parseBoolean(f);
            } else if (i == 2) {
                this.c = aVar2.b();
            }
        }
        if (a()) {
            d();
        }
    }

    @LynxProp(name = "full-screen")
    public final void setFullScreen(boolean fullScreen) {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        if (fullScreen) {
            LynxOverlayDialog lynxOverlayDialog = this.i;
            Integer valueOf = (lynxOverlayDialog == null || (window2 = lynxOverlayDialog.getWindow()) == null || (decorView2 = window2.getDecorView()) == null) ? null : Integer.valueOf(decorView2.getSystemUiVisibility());
            if (valueOf == null) {
                kotlin.jvm.internal.l.a();
            }
            int intValue = 5894 | valueOf.intValue();
            LynxOverlayDialog lynxOverlayDialog2 = this.i;
            if (lynxOverlayDialog2 == null || (window = lynxOverlayDialog2.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            decorView.setSystemUiVisibility(intValue);
        }
    }

    @LynxProp(name = "cut-out-mode")
    public final void setCutOutMode(boolean isCutOut) {
        LynxOverlayDialog lynxOverlayDialog;
        Window window;
        WindowManager.LayoutParams attributes;
        if (!isCutOut || (lynxOverlayDialog = this.i) == null || (window = lynxOverlayDialog.getWindow()) == null || (attributes = window.getAttributes()) == null || Build.VERSION.SDK_INT < 28) {
            return;
        }
        attributes.layoutInDisplayCutoutMode = 1;
    }

    public final boolean a() {
        return this.c && Build.VERSION.SDK_INT >= 19;
    }

    @LynxProp(name = "overlay-id")
    public final void setOverlayId(String id) {
        kotlin.jvm.internal.l.d(id, "id");
        this.f = id;
    }

    @LynxProp(name = "events-pass-through")
    public final void setEventsPassThrough(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(aVar2, "eventsPassThrough");
        ReadableType type = aVar2.getType();
        if (type == null) {
            return;
        }
        int i = c.c[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            this.d = aVar2.b();
        } else {
            String f = aVar2.f();
            if (f == null) {
                kotlin.jvm.internal.l.a();
            }
            this.d = Boolean.parseBoolean(f);
        }
    }

    @LynxProp(name = "status-bar-translucent-style")
    public final void setStatusBarTranslucentStyle(String value) {
        if (value == null) {
            value = "dark";
        }
        this.e = value;
        if (a()) {
            d();
        }
    }

    @LynxProp(name = "always-show")
    public final void setAlwaysShow(boolean r1) {
        this.g = r1;
    }

    @LynxProp(name = "compat-bounding-rect")
    public final void setShouldOffsetBoundingRect(Boolean value) {
        boolean booleanValue = value != null ? value.booleanValue() : false;
        this.h = booleanValue;
        if (booleanValue) {
            h();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.g
    public void requestLayout() {
        super.requestLayout();
        if (this.l.getTransitionAnimator() != null || this.l.enableLayoutAnimation()) {
            this.j.invalidate();
        }
    }

    private final void d() {
        Window window;
        int i;
        int intValue;
        Window window2;
        View decorView;
        Window window3;
        Window window4;
        Window window5;
        View decorView2;
        Window window6;
        View decorView3;
        Window window7;
        if (Build.VERSION.SDK_INT >= 21) {
            LynxOverlayDialog lynxOverlayDialog = this.i;
            if (lynxOverlayDialog != null && (window7 = lynxOverlayDialog.getWindow()) != null) {
                window7.addFlags(65792);
            }
            Integer num = null;
            if (Build.VERSION.SDK_INT >= 23 && kotlin.jvm.internal.l.a(this.e, Jato.JATO_VERSION_LITE)) {
                i = 9472;
                LynxOverlayDialog lynxOverlayDialog2 = this.i;
                if (lynxOverlayDialog2 != null && (window6 = lynxOverlayDialog2.getWindow()) != null && (decorView3 = window6.getDecorView()) != null) {
                    num = Integer.valueOf(decorView3.getSystemUiVisibility());
                }
                if (num == null) {
                    kotlin.jvm.internal.l.a();
                }
                intValue = num.intValue();
            } else {
                i = 1280;
                LynxOverlayDialog lynxOverlayDialog3 = this.i;
                if (lynxOverlayDialog3 != null && (window2 = lynxOverlayDialog3.getWindow()) != null && (decorView = window2.getDecorView()) != null) {
                    num = Integer.valueOf(decorView.getSystemUiVisibility());
                }
                if (num == null) {
                    kotlin.jvm.internal.l.a();
                }
                intValue = num.intValue();
            }
            int i2 = i | intValue;
            LynxOverlayDialog lynxOverlayDialog4 = this.i;
            if (lynxOverlayDialog4 != null && (window5 = lynxOverlayDialog4.getWindow()) != null && (decorView2 = window5.getDecorView()) != null) {
                decorView2.setSystemUiVisibility(i2);
            }
            LynxOverlayDialog lynxOverlayDialog5 = this.i;
            if (lynxOverlayDialog5 != null && (window4 = lynxOverlayDialog5.getWindow()) != null) {
                window4.addFlags(Integer.MIN_VALUE);
            }
            LynxOverlayDialog lynxOverlayDialog6 = this.i;
            if (lynxOverlayDialog6 == null || (window3 = lynxOverlayDialog6.getWindow()) == null) {
                return;
            }
            window3.setStatusBarColor(0);
            return;
        }
        LynxOverlayDialog lynxOverlayDialog7 = this.i;
        if (lynxOverlayDialog7 == null || (window = lynxOverlayDialog7.getWindow()) == null) {
            return;
        }
        window.addFlags(67108864);
    }

    private final void a(String str) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("currentOverlayId", this.f);
        javaOnlyMap.put("overlays", LynxOverlayManager.a.a());
        javaOnlyArray.pushMap((WritableMap) ZeusTransformUtils.preCheckCast(javaOnlyMap, WritableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mContext.a(str, javaOnlyArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        a("onRequestClose");
    }

    private final void f() {
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(jVar, "lynxContext");
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class)) {
            j jVar2 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(jVar2, "lynxContext");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar2.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            if (((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isFinishing()) {
                return;
            }
            try {
                this.f = LynxOverlayManager.a.a(this.f, this.i);
                this.i.show();
                a("onShowOverlay");
            } catch (WindowManager.BadTokenException e) {
                LLog.d("x-overlay", e.toString());
            } catch (RuntimeException e2) {
                LLog.d("x-overlay", e2.toString());
            }
        }
    }

    private final void g() {
        if (this.i.isShowing()) {
            try {
                this.i.dismiss();
                a("onDismissOverlay");
                LynxOverlayManager.a.a(this.f);
            } catch (WindowManager.BadTokenException e) {
                LLog.d("x-overlay", e.toString());
            } catch (RuntimeException e2) {
                LLog.d("x-overlay", e2.toString());
            }
        }
    }

    public final boolean a(float f, float f2) {
        if (!this.b) {
            return false;
        }
        if (!this.d) {
            return true;
        }
        List<LynxBaseUI> list = this.mChildren;
        kotlin.jvm.internal.l.b(list, "mChildren");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int b2 = b();
            kotlin.jvm.internal.l.b(lynxBaseUI, "ui");
            if (b2 + lynxBaseUI.getLeft() + lynxBaseUI.getTranslationX() < f && b() + lynxBaseUI.getLeft() + lynxBaseUI.getTranslationX() + lynxBaseUI.getWidth() > f && c() + lynxBaseUI.getTop() + lynxBaseUI.getTranslationY() < f2 && c() + lynxBaseUI.getTop() + lynxBaseUI.getTranslationY() + lynxBaseUI.getHeight() > f2) {
                return true;
            }
        }
        return false;
    }

    public final int b() {
        return getLeft();
    }

    public final int c() {
        return getTop();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setParent(com.lynx.tasm.behavior.ui.g gVar) {
        com.lynx.tasm.behavior.ui.g gVar2 = (com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setParent(gVar2);
        if (gVar2 == null) {
            g();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        if (this.g) {
            return;
        }
        g();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        if (this.i.isShowing()) {
            try {
                this.i.dismiss();
            } catch (WindowManager.BadTokenException e) {
                LLog.d("x-overlay", e.toString());
            } catch (RuntimeException e2) {
                LLog.d("x-overlay", e2.toString());
            }
        }
        super.destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundingClientRect() {
        if (this.h && this.k[0] == Integer.MIN_VALUE) {
            h();
        }
        Rect boundingClientRect = super.getBoundingClientRect();
        kotlin.jvm.internal.l.b(boundingClientRect, "super.getBoundingClientRect()");
        return boundingClientRect;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void onInsertChild(LynxBaseUI child, int index) {
        if (this.h && this.k[0] == Integer.MIN_VALUE) {
            h();
        }
        super.onInsertChild(child, index);
    }

    private final void h() {
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(jVar, "lynxContext");
        UIBody p = jVar.p();
        kotlin.jvm.internal.l.b(p, "lynxContext.uiBody");
        int[] iArr = {0, 0};
        int[] iArr2 = {0, 0};
        p.a().getLocationOnScreen(iArr);
        ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.mView, com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLocationOnScreen(iArr2);
        int[] iArr3 = this.k;
        iArr3[0] = iArr2[0] - iArr[0];
        iArr3[1] = iArr2[1] - iArr[1];
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        if (this.h) {
            h();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    /* renamed from: getOffsetDescendantRectToLynxView, reason: from getter */
    public int[] getK() {
        return this.k;
    }
}
