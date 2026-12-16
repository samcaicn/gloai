package com.bytedance.ies.xelement.overlay;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: LynxOverlayDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u000eH\u0016J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006 "}, d2 = {"Lcom/bytedance/ies/xelement/overlay/LynxOverlayDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "overlay", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayView;", "(Landroid/content/Context;Lcom/bytedance/ies/xelement/overlay/LynxOverlayView;)V", "statusBarHeight", "", "getStatusBarHeight", "()I", "statusBarHeight$delegate", "Lkotlin/Lazy;", "dismiss", "", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "dispatchTouchEventToBelowContainer", Api.KEY_V1, "getBelowContainerHeightOffset", "handleTouchEvent", "x", "", "y", "isInvalidContext", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "show", "superDispatchTouchEvent", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.overlay.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxOverlayDialog extends Dialog {
    private final g a;
    private final LynxOverlayView b;

    private final int a() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.a.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    /* compiled from: LynxOverlayDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.overlay.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<Integer> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            LynxOverlayDialog lynxOverlayDialog = LynxOverlayDialog.this;
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxOverlayDialog.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar, "overlay.lynxContext");
            return LynxOverlayDialog.a(lynxOverlayDialog, (Context) ZeusTransformUtils.preCheckCast(jVar, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public static final /* synthetic */ int a(LynxOverlayDialog lynxOverlayDialog, Context context) {
        return lynxOverlayDialog.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxOverlayDialog(android.content.Context r5, com.bytedance.ies.xelement.overlay.LynxOverlayView r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "overlay"
            kotlin.jvm.internal.l.d(r6, r0)
            int r0 = com.byted.broadcast.lite.R.style.OverlayTheme
            java.lang.String r2 = "style"
            java.lang.String r3 = "OverlayTheme"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            r4.b = r6
            com.bytedance.ies.xelement.overlay.a$a r5 = new com.bytedance.ies.xelement.overlay.a$a
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.overlay.LynxOverlayDialog.<init>(android.content.Context, com.bytedance.ies.xelement.overlay.LynxOverlayView):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        l.d(ev, "ev");
        if (a(ev.getX(), ev.getY())) {
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar, "overlay.lynxContext");
            jVar.h().a(ev, (UIGroup) ZeusTransformUtils.preCheckCast(this.b, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return LynxOverlayManager.a.a(ev);
    }

    public final boolean a(MotionEvent motionEvent) {
        l.d(motionEvent, "ev");
        float b = this.b.b();
        float c = this.b.c();
        motionEvent.offsetLocation(-b, -c);
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        motionEvent.offsetLocation(b, c);
        return dispatchTouchEvent;
    }

    public final boolean b(MotionEvent motionEvent) {
        l.d(motionEvent, Api.KEY_V1);
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "overlay.lynxContext");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return false;
        }
        if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
            context = null;
        }
        if (context == null) {
            return false;
        }
        if (context != null) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (activity == null) {
                return false;
            }
            float b = b();
            motionEvent.offsetLocation(-0.0f, -b);
            boolean dispatchTouchEvent = activity.dispatchTouchEvent(motionEvent);
            motionEvent.offsetLocation(0.0f, b);
            return dispatchTouchEvent;
        }
        throw new u("null cannot be cast to non-null type android.app.Activity");
    }

    private final int b() {
        if (this.b.a()) {
            return 0;
        }
        return -a();
    }

    public final boolean a(float f, float f2) {
        return this.b.a(f, f2);
    }

    @Override // android.app.Dialog
    public void show() {
        Window window;
        View decorView;
        View decorView2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        if (b(context)) {
            return;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.clearFlags(131072);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setFlags(8, 8);
        }
        super.show();
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getOwnerActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity != null && (window = ZeusTransformUtils.getWindow(activity, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (decorView = window.getDecorView()) != null) {
            int systemUiVisibility = decorView.getSystemUiVisibility();
            Window window4 = getWindow();
            if (window4 != null && (decorView2 = window4.getDecorView()) != null) {
                decorView2.setSystemUiVisibility(systemUiVisibility);
            }
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.clearFlags(8);
        }
    }

    private final int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int identifier = ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), AppConstants.BUNDLE_STATUS_BAR_HEIGHT, "dimen", "android", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (identifier > 0) {
            return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        if (b(context)) {
            return;
        }
        super.dismiss();
    }

    private final boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            if (((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isFinishing()) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 17 && ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isDestroyed()) {
                return true;
            }
        }
        return false;
    }
}
