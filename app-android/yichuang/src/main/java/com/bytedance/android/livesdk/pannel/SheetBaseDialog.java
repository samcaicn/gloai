package com.bytedance.android.livesdk.pannel;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.pannel.SheetBaseBehavior;
import com.bytedance.android.livesdk.pannel.SheetPullUpProcessor;
import com.bytedance.android.livesdk.pannel.g;
import com.bytedance.android.livesdk.pannel.view.RadiusLayout;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: SheetBaseDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0001[B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020/H\u0016J\u0010\u00101\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u000103J\b\u00104\u001a\u00020/H\u0016J\u0018\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020!2\u0006\u00107\u001a\u00020(H\u0016J\u0018\u00108\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020/H\u0016J\u0012\u0010<\u001a\u00020/2\b\u0010=\u001a\u0004\u0018\u00010>H\u0014J\b\u0010?\u001a\u00020/H\u0016J\b\u0010@\u001a\u00020/H\u0014J\u0010\u0010A\u001a\u00020\u00062\u0006\u00109\u001a\u00020:H\u0016J\u0012\u0010B\u001a\u00020/2\b\u0010C\u001a\u0004\u0018\u00010(H\u0016J\u000e\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020\u001aJ\u0010\u0010F\u001a\u00020/2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0010\u0010G\u001a\u00020/2\u0006\u00100\u001a\u00020\u0006H\u0016J\u0010\u0010H\u001a\u00020/2\u0006\u0010C\u001a\u00020(H\u0016J\u0018\u0010H\u001a\u00020/2\u0006\u0010C\u001a\u00020(2\u0006\u0010I\u001a\u00020JH\u0016J\u0012\u0010H\u001a\u00020/2\b\b\u0001\u0010K\u001a\u00020-H\u0016J\u001e\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020\u00062\u0006\u0010N\u001a\u00020-2\u0006\u0010O\u001a\u00020-J\u0010\u0010P\u001a\u00020/2\b\u0010Q\u001a\u0004\u0018\u00010#J\u000e\u0010R\u001a\u00020/2\u0006\u0010S\u001a\u00020-J\u000e\u0010T\u001a\u00020/2\u0006\u0010U\u001a\u00020\u001cJ\u0010\u0010V\u001a\u00020/2\b\u0010W\u001a\u0004\u0018\u00010%J\b\u0010X\u001a\u00020\u0006H\u0002J\b\u0010Y\u001a\u00020\u0006H\u0002J$\u0010Z\u001a\u00020(2\u0006\u0010K\u001a\u00020-2\b\u0010C\u001a\u0004\u0018\u00010(2\b\u0010I\u001a\u0004\u0018\u00010JH\u0002R\u0014\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b\u0018\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetBaseDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "Lcom/bytedance/android/livesdk/pannel/IInjectExitAnimatorDialog;", "context", "Landroid/content/Context;", "isLandscape", "", "isPad", "transStatusBar", "(Landroid/content/Context;ZZZ)V", "behavior", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior;", "bottomSheetView", "Lcom/bytedance/android/livesdk/pannel/view/RadiusLayout;", "cancelConfirm", "Lcom/bytedance/android/livesdk/pannel/CancelConfirm;", "getCancelConfirm", "()Lcom/bytedance/android/livesdk/pannel/CancelConfirm;", "setCancelConfirm", "(Lcom/bytedance/android/livesdk/pannel/CancelConfirm;)V", "cancelable", "()Z", "setLandscape", "(Z)V", "setPad", "mBottomSheetPullUpProcessor", "Lcom/bytedance/android/livesdk/pannel/SheetPullUpProcessor;", "mBottomSheetSlideProcessor", "Lcom/bytedance/android/livesdk/pannel/SheetSlideProcessor;", "mCanceledOnTouchOutside", "mCanceledOnTouchOutsideSet", "mEnablePullUp", "mExitAnimator", "Landroid/animation/Animator;", "mLiveBottomSheetOutsideListener", "Lcom/bytedance/android/livesdk/pannel/SheetOutsideListener;", "mSheetCallback", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$SheetCallback;", "mStateCallback", "mTargetExitAnimationView", "Landroid/view/View;", "popupEnable", "getPopupEnable", "setPopupEnable", "webViewCollapsedHeight", "", "adjustStatusBar", "", "cancel", "cancelWithCloseType", "closeType", "Lcom/bytedance/android/livesdk/pannel/CloseType;", "dismiss", "injectExitAnimator", "animator", "targetView", "isOutOfBounds", Api.KEY_V1, "Landroid/view/MotionEvent;", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onStart", "onTouchEvent", "onViewCreated", "view", "setBottomSheetPullUpProcessor", "bottomSheetPullUpProcessor", "setCancelable", "setCanceledOnTouchOutside", "setContentView", Api.COL_PARAM, "Landroid/view/ViewGroup$LayoutParams;", "layoutResId", "setEnablePullUp", "enablePullUp", "fullScreenHeight", "upOffsetHeight", "setLiveBottomSheetOutsideListener", "liveBottomSheetOutsideListener", "setPeekHeight", "peekHeight", "setSheetSlideProcessor", "bottomSheetSlideProcessor", "setStateCallback", "stateCallback", "shouldTransStatusBar", "shouldWindowCloseOnTouchOutside", "wrapInBottomSheet", "Companion", "panel_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.pannel.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SheetBaseDialog extends AppCompatDialog {
    public static final a a = new a(null);
    private SheetBaseBehavior<?> b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private SheetBaseBehavior.b g;
    private com.bytedance.android.livesdk.pannel.g h;
    private SheetPullUpProcessor i;
    private SheetOutsideListener j;
    private CancelConfirm k;
    private Animator l;
    private View m;
    private boolean n;
    private int o;
    private RadiusLayout p;
    private final SheetBaseBehavior.b q;
    private boolean r;
    private boolean s;
    private final boolean t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", Api.KEY_V1, "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class l implements View.OnTouchListener {
        public static final l a = new l();

        l() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public void a(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function0<ab> {
        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            SheetBaseDialog.super.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends m implements Function0<ab> {
        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            SheetBaseDialog.super.cancel();
        }
    }

    /* renamed from: b, reason: from getter */
    public final boolean getS() {
        return this.s;
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetBaseDialog$Companion;", "", "()V", "HD_MAX_HEIGHT_DP", "", "HD_RADIUS_DP", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SheetBaseDialog(android.content.Context r3, boolean r4, boolean r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            com.bytedance.android.livesdk.pannel.a.a r0 = com.bytedance.android.livesdk.pannel.utils.StyleUtils.a
            int r0 = r0.a(r4, r5)
            r2.<init>(r3, r0)
            r2.r = r4
            r2.s = r5
            r2.t = r6
            r4 = 1
            r2.c = r4
            r2.d = r4
            r2.e = r4
            com.bytedance.android.livesdk.pannel.d$f r4 = new com.bytedance.android.livesdk.pannel.d$f
            r4.<init>()
            java.lang.Class<com.bytedance.android.livesdk.pannel.g> r5 = com.bytedance.android.livesdk.pannel.g.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.pannel.g r4 = (com.bytedance.android.livesdk.pannel.g) r4
            r2.h = r4
            com.bytedance.android.livesdk.pannel.d$e r4 = new com.bytedance.android.livesdk.pannel.d$e
            r4.<init>()
            java.lang.Class<com.bytedance.android.livesdk.pannel.f> r5 = com.bytedance.android.livesdk.pannel.SheetPullUpProcessor.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.pannel.f r4 = (com.bytedance.android.livesdk.pannel.SheetPullUpProcessor) r4
            r2.i = r4
            r4 = 484(0x1e4, float:6.78E-43)
            float r3 = com.bytedance.android.livesdk.pannel.utils.b.a(r3, r4)
            int r3 = (int) r3
            r2.o = r3
            com.bytedance.android.livesdk.pannel.d$g r3 = new com.bytedance.android.livesdk.pannel.d$g
            r3.<init>()
            java.lang.Class<com.bytedance.android.livesdk.pannel.SheetBaseBehavior$b> r4 = com.bytedance.android.livesdk.pannel.SheetBaseBehavior.b.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdk.pannel.SheetBaseBehavior$b r3 = (com.bytedance.android.livesdk.pannel.SheetBaseBehavior.b) r3
            r2.q = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.SheetBaseDialog.<init>(android.content.Context, boolean, boolean, boolean):void");
    }

    /* renamed from: a, reason: from getter */
    public boolean getD() {
        return this.d;
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseDialog$mBottomSheetSlideProcessor$1", "Lcom/bytedance/android/livesdk/pannel/SheetSlideProcessor;", "disableDragDown", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements com.bytedance.android.livesdk.pannel.g {
        @Override // com.bytedance.android.livesdk.pannel.g
        public /* synthetic */ boolean a(int i) {
            return g.CC.$default$a(this, i);
        }

        f() {
        }

        @Override // com.bytedance.android.livesdk.pannel.g
        public boolean a() {
            return !SheetBaseDialog.this.getD() || SheetBaseDialog.this.getS();
        }
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseDialog$mBottomSheetPullUpProcessor$1", "Lcom/bytedance/android/livesdk/pannel/SheetPullUpProcessor;", "enablePullUp", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements SheetPullUpProcessor {
        e() {
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean a(MotionEvent motionEvent) {
            kotlin.jvm.internal.l.d(motionEvent, Api.KEY_V1);
            return SheetPullUpProcessor.a.a(this, motionEvent);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean b() {
            return SheetPullUpProcessor.a.b(this);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean c() {
            return SheetPullUpProcessor.a.a(this);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean d() {
            return SheetPullUpProcessor.a.c(this);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean e() {
            return SheetPullUpProcessor.a.d(this);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean a() {
            return !SheetBaseDialog.this.getD();
        }
    }

    public void setContentView(int layoutResId) {
        super.setContentView(a(layoutResId, (View) null, (ViewGroup.LayoutParams) null));
    }

    public void setContentView(View view) {
        kotlin.jvm.internal.l.d(view, "view");
        super.setContentView(a(0, view, (ViewGroup.LayoutParams) null));
    }

    public void setContentView(View view, ViewGroup.LayoutParams params) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(params, Api.COL_PARAM);
        super.setContentView(a(0, view, params));
    }

    public void setCancelable(boolean cancelable) {
        super.setCancelable(cancelable);
        if (this.c != cancelable) {
            this.c = cancelable;
            SheetBaseBehavior<?> sheetBaseBehavior = this.b;
            if (sheetBaseBehavior != null) {
                if (sheetBaseBehavior == null) {
                    kotlin.jvm.internal.l.a();
                }
                sheetBaseBehavior.b(cancelable);
            }
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        c();
    }

    private final void c() {
        Window window;
        if (d()) {
            if (Build.VERSION.SDK_INT >= 21) {
                Window window2 = getWindow();
                if (window2 != null) {
                    window2.addFlags(Integer.MIN_VALUE);
                }
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.clearFlags(67108864);
                }
                Window window4 = getWindow();
                if (window4 != null) {
                    window4.setStatusBarColor(0);
                }
            } else if (Build.VERSION.SDK_INT >= 19 && (window = getWindow()) != null) {
                window.addFlags(67108864);
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.clearFlags(BytePatchException.ErrorCode.modifySameFile);
            }
        }
    }

    private final boolean d() {
        return this.s || this.t;
    }

    public void onStart() {
        super.onStart();
        SheetBaseBehavior<?> sheetBaseBehavior = this.b;
        if (sheetBaseBehavior != null) {
            if (sheetBaseBehavior == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetBaseBehavior.b(3);
            if (this.n) {
                SheetBaseBehavior<?> sheetBaseBehavior2 = this.b;
                if (sheetBaseBehavior2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                sheetBaseBehavior2.b(4);
            }
        }
    }

    public void setCanceledOnTouchOutside(boolean cancel) {
        super.setCanceledOnTouchOutside(cancel);
        if (cancel && !this.c) {
            this.c = true;
        }
        this.e = cancel;
        this.f = true;
    }

    private final View a(int i2, View view, ViewGroup.LayoutParams layoutParams) {
        View inflate;
        if (this.s) {
            inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.layout.ttlive_standard_design_right_sheet_dialog_hd, "layout", "ttlive_standard_design_right_sheet_dialog_hd"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else if (this.r) {
            inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.layout.ttlive_standard_design_right_sheet_dialog, "layout", "ttlive_standard_design_right_sheet_dialog"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.layout.ttlive_standard_design_bottom_sheet_dialog, "layout", "ttlive_standard_design_bottom_sheet_dialog"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_coordinator, "id", "ttlive_coordinator")), CoordinatorLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i2 != 0 && view == null) {
            view = ZeusTransformUtils.inflate(getLayoutInflater(), i2, (ViewGroup) ZeusTransformUtils.preCheckCast(coordinatorLayout, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        RadiusLayout radiusLayout = (RadiusLayout) ZeusTransformUtils.preCheckCast(coordinatorLayout.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_design_bottom_sheet, "id", "ttlive_design_bottom_sheet")), RadiusLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.p = radiusLayout;
        if (this.s) {
            if (radiusLayout != null) {
                radiusLayout.setRoundDp(8);
            }
            RadiusLayout radiusLayout2 = this.p;
            if (radiusLayout2 != null) {
                radiusLayout2.setMaxHeight((int) com.bytedance.android.livesdk.pannel.utils.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 700));
            }
        }
        SheetBaseBehavior<?> a2 = SheetBaseBehavior.c.a((View) ZeusTransformUtils.preCheckCast(this.p, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = a2;
        if (a2 == null) {
            kotlin.jvm.internal.l.a();
        }
        a2.a(this.q);
        SheetBaseBehavior<?> sheetBaseBehavior = this.b;
        if (sheetBaseBehavior == null) {
            kotlin.jvm.internal.l.a();
        }
        sheetBaseBehavior.b(this.c);
        if (this.n) {
            SheetBaseBehavior<?> sheetBaseBehavior2 = this.b;
            if (sheetBaseBehavior2 == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetBaseBehavior2.a(this.o);
            SheetBaseBehavior<?> sheetBaseBehavior3 = this.b;
            if (sheetBaseBehavior3 == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetBaseBehavior3.c(false);
        } else {
            SheetBaseBehavior<?> sheetBaseBehavior4 = this.b;
            if (sheetBaseBehavior4 == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetBaseBehavior4.c(true);
        }
        SheetBaseBehavior<?> sheetBaseBehavior5 = this.b;
        if (sheetBaseBehavior5 == null) {
            kotlin.jvm.internal.l.a();
        }
        sheetBaseBehavior5.a = this.h;
        SheetBaseBehavior<?> sheetBaseBehavior6 = this.b;
        if (sheetBaseBehavior6 == null) {
            kotlin.jvm.internal.l.a();
        }
        sheetBaseBehavior6.b = this.i;
        if (layoutParams == null) {
            if (view == null) {
                kotlin.jvm.internal.l.a();
            }
            if (view.getLayoutParams() != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(view.getLayoutParams());
                layoutParams2.gravity = 8388693;
                RadiusLayout radiusLayout3 = this.p;
                if (radiusLayout3 == null) {
                    kotlin.jvm.internal.l.a();
                }
                radiusLayout3.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                Window window = getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    kotlin.jvm.internal.l.b(attributes, "it.attributes");
                    RadiusLayout radiusLayout4 = this.p;
                    if (radiusLayout4 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    radiusLayout4.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(attributes.width, attributes.height, attributes.gravity), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else {
                    RadiusLayout radiusLayout5 = this.p;
                    if (radiusLayout5 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    radiusLayout5.addView(view);
                }
            }
        } else {
            RadiusLayout radiusLayout6 = this.p;
            if (radiusLayout6 == null) {
                kotlin.jvm.internal.l.a();
            }
            radiusLayout6.addView(view, layoutParams);
        }
        a((View) ZeusTransformUtils.preCheckCast(this.p, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        coordinatorLayout.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_touch_outside, "id", "ttlive_touch_outside")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        RadiusLayout radiusLayout7 = this.p;
        if (radiusLayout7 == null) {
            kotlin.jvm.internal.l.a();
        }
        ViewCompat.setAccessibilityDelegate((View) ZeusTransformUtils.preCheckCast(radiusLayout7, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AccessibilityDelegateCompat) ZeusTransformUtils.preCheckCast(new k(), AccessibilityDelegateCompat.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        RadiusLayout radiusLayout8 = this.p;
        if (radiusLayout8 == null) {
            kotlin.jvm.internal.l.a();
        }
        radiusLayout8.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(l.a, View.OnTouchListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (d()) {
            kotlin.jvm.internal.l.b(inflate, "container");
            inflate.setFitsSystemWindows(false);
            kotlin.jvm.internal.l.b(coordinatorLayout, "coordinator");
            coordinatorLayout.setFitsSystemWindows(false);
            RadiusLayout radiusLayout9 = this.p;
            if (radiusLayout9 != null) {
                radiusLayout9.setFitsSystemWindows(false);
            }
        }
        kotlin.jvm.internal.l.b(inflate, "container");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SheetBaseDialog.this.a(CloseType.MaskClick);
        }
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseDialog$wrapInBottomSheet$4", "Landroidx/core/view/AccessibilityDelegateCompat;", "onInitializeAccessibilityNodeInfo", "", "host", "Landroid/view/View;", PlayerMonitorEvent.LEVEL_INFO, "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "performAccessibilityAction", "", "action", "", "args", "Landroid/os/Bundle;", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k extends AccessibilityDelegateCompat {
        k() {
        }

        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            kotlin.jvm.internal.l.d(host, "host");
            kotlin.jvm.internal.l.d(info, PlayerMonitorEvent.LEVEL_INFO);
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (SheetBaseDialog.this.c) {
                info.addAction(1048576);
                info.setDismissable(true);
            } else {
                info.setDismissable(false);
            }
        }

        public boolean performAccessibilityAction(View host, int action, Bundle args) {
            kotlin.jvm.internal.l.d(host, "host");
            kotlin.jvm.internal.l.d(args, "args");
            if (action == 1048576 && SheetBaseDialog.this.c) {
                SheetBaseDialog.this.cancel();
                return true;
            }
            return super.performAccessibilityAction(host, action, args);
        }
    }

    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.l.d(event, Api.KEY_V1);
        if (this.j != null && 1 == event.getAction()) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(context, "getContext()");
            if (a(context, event)) {
                SheetOutsideListener sheetOutsideListener = this.j;
                if (sheetOutsideListener == null) {
                    kotlin.jvm.internal.l.a();
                }
                sheetOutsideListener.a(e());
                SheetOutsideListener sheetOutsideListener2 = this.j;
                if (sheetOutsideListener2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                sheetOutsideListener2.a(e(), CloseType.MaskClick);
            }
        }
        return super.onTouchEvent(event);
    }

    private final boolean a(Context context, MotionEvent motionEvent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        kotlin.jvm.internal.l.b(viewConfiguration, "ViewConfiguration.get(context)");
        int scaledWindowTouchSlop = viewConfiguration.getScaledWindowTouchSlop();
        if (getWindow() == null) {
            return true;
        }
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.l.b(decorView, "getWindow().getDecorView()");
        int i2 = -scaledWindowTouchSlop;
        return x < i2 || y < i2 || x > decorView.getWidth() + scaledWindowTouchSlop || y > decorView.getHeight() + scaledWindowTouchSlop;
    }

    private final boolean e() {
        if (!this.f) {
            if (Build.VERSION.SDK_INT < 11) {
                this.e = true;
            } else {
                TypedArray obtainStyledAttributes = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
                kotlin.jvm.internal.l.b(obtainStyledAttributes, "getContext().obtainStyle…ndowCloseOnTouchOutside))");
                this.e = obtainStyledAttributes.getBoolean(0, true);
                obtainStyledAttributes.recycle();
            }
            this.f = true;
        }
        return this.e;
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseDialog$mSheetCallback$1", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$SheetCallback;", "onSlide", "", "bottomSheet", "Landroid/view/View;", "slideOffset", "", "onStateChanged", "newState", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements SheetBaseBehavior.b {
        g() {
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetBaseBehavior.b
        public void a(View view, int i) {
            kotlin.jvm.internal.l.d(view, "bottomSheet");
            if (i == 5) {
                SheetBaseDialog.this.a(CloseType.PullDown);
            }
            if (SheetBaseDialog.this.g != null) {
                SheetBaseBehavior.b bVar = SheetBaseDialog.this.g;
                if (bVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                bVar.a(view, i);
            }
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetBaseBehavior.b
        public void a(View view, float f) {
            kotlin.jvm.internal.l.d(view, "bottomSheet");
            if (SheetBaseDialog.this.g != null) {
                SheetBaseBehavior.b bVar = SheetBaseDialog.this.g;
                if (bVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                bVar.a(view, f);
            }
        }
    }

    public final void a(SheetBaseBehavior.b bVar) {
        this.g = (SheetBaseBehavior.b) ZeusTransformUtils.wrapperContextForParams(bVar, SheetBaseBehavior.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseDialog$setSheetSlideProcessor$1", "Lcom/bytedance/android/livesdk/pannel/SheetSlideProcessor;", "disableDragDown", "", "shouldInterceptSlide", "touchY", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements com.bytedance.android.livesdk.pannel.g {
        final /* synthetic */ SheetBaseDialog a;
        final /* synthetic */ com.bytedance.android.livesdk.pannel.g b;

        i(SheetBaseDialog sheetBaseDialog, com.bytedance.android.livesdk.pannel.g gVar) {
            com.bytedance.android.livesdk.pannel.g gVar2 = (com.bytedance.android.livesdk.pannel.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.livesdk.pannel.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = sheetBaseDialog;
            this.b = gVar2;
        }

        @Override // com.bytedance.android.livesdk.pannel.g
        public boolean a() {
            return this.b.a() || !this.a.getD() || this.a.getS();
        }

        @Override // com.bytedance.android.livesdk.pannel.g
        public boolean a(int i) {
            return this.b.a(i);
        }
    }

    public final void a(com.bytedance.android.livesdk.pannel.g gVar) {
        com.bytedance.android.livesdk.pannel.g gVar2 = (com.bytedance.android.livesdk.pannel.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.livesdk.pannel.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(gVar2, "bottomSheetSlideProcessor");
        this.h = (com.bytedance.android.livesdk.pannel.g) ZeusTransformUtils.preCheckCast(new i(this, gVar2), com.bytedance.android.livesdk.pannel.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SheetBaseBehavior<?> sheetBaseBehavior = this.b;
        if (sheetBaseBehavior != null) {
            if (sheetBaseBehavior == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetBaseBehavior.a = this.h;
        }
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseDialog$setBottomSheetPullUpProcessor$1", "Lcom/bytedance/android/livesdk/pannel/SheetPullUpProcessor;", "disableNestedChildScroll", "", "enablePullUp", "enableToFull", "enableToHalf", "inIgnoreArea", Api.KEY_V1, "Landroid/view/MotionEvent;", "isWebViewReachTop", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements SheetPullUpProcessor {
        final /* synthetic */ SheetBaseDialog a;
        final /* synthetic */ SheetPullUpProcessor b;

        h(SheetBaseDialog sheetBaseDialog, SheetPullUpProcessor sheetPullUpProcessor) {
            SheetPullUpProcessor sheetPullUpProcessor2 = (SheetPullUpProcessor) ZeusTransformUtils.wrapperContextForParams(sheetPullUpProcessor, SheetPullUpProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = sheetBaseDialog;
            this.b = sheetPullUpProcessor2;
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean a() {
            return this.b.a() && this.a.getD();
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean b() {
            return this.b.a() && this.b.b();
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean c() {
            return this.b.a() && this.b.c();
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean d() {
            return this.b.d();
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean a(MotionEvent motionEvent) {
            kotlin.jvm.internal.l.d(motionEvent, Api.KEY_V1);
            return this.b.a(motionEvent);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean e() {
            return this.b.e();
        }
    }

    public final void a(SheetPullUpProcessor sheetPullUpProcessor) {
        SheetPullUpProcessor sheetPullUpProcessor2 = (SheetPullUpProcessor) ZeusTransformUtils.wrapperContextForParams(sheetPullUpProcessor, SheetPullUpProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(sheetPullUpProcessor2, "bottomSheetPullUpProcessor");
        this.i = (SheetPullUpProcessor) ZeusTransformUtils.preCheckCast(new h(this, sheetPullUpProcessor2), SheetPullUpProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SheetBaseBehavior<?> sheetBaseBehavior = this.b;
        if (sheetBaseBehavior != null) {
            if (sheetBaseBehavior == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetBaseBehavior.b = this.i;
        }
    }

    public final void a(SheetOutsideListener sheetOutsideListener) {
        this.j = (SheetOutsideListener) ZeusTransformUtils.wrapperContextForParams(sheetOutsideListener, SheetOutsideListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(boolean z, int i2, int i3) {
        this.n = z;
        if (i3 > 0) {
            this.o = (int) com.bytedance.android.livesdk.pannel.utils.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i2 - i3);
        }
    }

    public void dismiss() {
        Animator animator = this.l;
        if (animator == null) {
            super.dismiss();
            return;
        }
        if (animator == null) {
            kotlin.jvm.internal.l.a();
        }
        if (animator.isRunning()) {
            return;
        }
        Animator animator2 = this.l;
        if (animator2 == null) {
            kotlin.jvm.internal.l.a();
        }
        animator2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Animator animator3 = this.l;
        if (animator3 == null) {
            kotlin.jvm.internal.l.a();
        }
        animator3.start();
    }

    /* compiled from: SheetBaseDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseDialog$dismiss$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            if (SheetBaseDialog.this.m != null) {
                View view = SheetBaseDialog.this.m;
                if (view == null) {
                    kotlin.jvm.internal.l.a();
                }
                view.setVisibility(8);
            }
            SheetBaseDialog.super.dismiss();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            if (SheetBaseDialog.this.m != null) {
                View view = SheetBaseDialog.this.m;
                if (view == null) {
                    kotlin.jvm.internal.l.a();
                }
                view.setVisibility(8);
            }
            SheetBaseDialog.super.dismiss();
        }
    }

    public void cancel() {
        if (this.c && isShowing() && e()) {
            CancelConfirm cancelConfirm = this.k;
            if (cancelConfirm != null) {
                cancelConfirm.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            } else {
                super.cancel();
                return;
            }
        }
        SheetOutsideListener sheetOutsideListener = this.j;
        if (sheetOutsideListener != null) {
            if (sheetOutsideListener == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetOutsideListener.a(false);
            SheetOutsideListener sheetOutsideListener2 = this.j;
            if (sheetOutsideListener2 == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetOutsideListener2.a(false, CloseType.UnKnown);
        }
    }

    public final void a(CloseType closeType) {
        if (this.c && isShowing() && e()) {
            CancelConfirm cancelConfirm = this.k;
            if (cancelConfirm != null) {
                cancelConfirm.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            } else {
                super.cancel();
                return;
            }
        }
        SheetOutsideListener sheetOutsideListener = this.j;
        if (sheetOutsideListener != null) {
            if (sheetOutsideListener == null) {
                kotlin.jvm.internal.l.a();
            }
            sheetOutsideListener.a(false);
        }
        SheetOutsideListener sheetOutsideListener2 = this.j;
        if (sheetOutsideListener2 == null || closeType == null) {
            return;
        }
        if (sheetOutsideListener2 == null) {
            kotlin.jvm.internal.l.a();
        }
        sheetOutsideListener2.a(e(), closeType);
    }

    public void onBackPressed() {
        a(CloseType.SystemBack);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.l;
        if (animator != null) {
            if (animator == null) {
                kotlin.jvm.internal.l.a();
            }
            animator.removeAllListeners();
            Animator animator2 = this.l;
            if (animator2 == null) {
                kotlin.jvm.internal.l.a();
            }
            animator2.cancel();
            this.l = (Animator) ZeusTransformUtils.preCheckCast((Object) null, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
