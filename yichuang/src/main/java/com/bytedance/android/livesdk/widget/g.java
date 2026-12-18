package com.bytedance.android.livesdk.widget;

import android.animation.Animator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveBottomSheetDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends AppCompatDialog {
    private LiveBottomSheetBehavior<FrameLayout> behavior;
    private FrameLayout bottomSheetView;
    boolean cancelable;
    private View container;
    private CoordinatorLayout coordinator;
    private int currentBottomSheetBehaviorState;
    private LiveBottomSheetBehavior.a mBottomSheetCallback;
    private b mBottomSheetPullUpProcessor;
    private c mBottomSheetSlideProcessor;
    private boolean mCanceledOnTouchOutside;
    private boolean mCanceledOnTouchOutsideSet;
    private boolean mEnablePullUp;
    private Animator mExitAnimator;
    private a mLiveBottomSheetOutsideListener;
    private LiveBottomSheetBehavior.a mStateCallback;
    private View mTargetExitAnimationView;
    private boolean popupEnable;
    private int webViewCollapsedHeight;

    /* compiled from: LiveBottomSheetDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void onOutsideClick(boolean z);
    }

    /* compiled from: LiveBottomSheetDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {

        /* compiled from: LiveBottomSheetDialog.java */
        /* renamed from: com.bytedance.android.livesdk.widget.g$b$-CC, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public final /* synthetic */ class CC {
            public static boolean $default$a(b bVar) {
                return true;
            }

            public static boolean $default$b(b bVar) {
                return true;
            }

            public static boolean $default$c(b bVar) {
                return true;
            }
        }

        boolean a();

        boolean b();

        boolean c();

        boolean enablePullUp();
    }

    /* compiled from: LiveBottomSheetDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {

        /* compiled from: LiveBottomSheetDialog.java */
        /* renamed from: com.bytedance.android.livesdk.widget.g$c$-CC, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public final /* synthetic */ class CC {
            public static boolean $default$a(c cVar, int i) {
                return true;
            }
        }

        boolean a(int i);

        boolean disableDragDown();
    }

    public /* synthetic */ boolean lambda$new$0$g() {
        return !this.popupEnable;
    }

    public /* synthetic */ boolean lambda$new$1$g() {
        return !this.popupEnable;
    }

    public g(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    public g(Context context, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        this.cancelable = true;
        this.popupEnable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetSlideProcessor = new c() { // from class: com.bytedance.android.livesdk.widget.-$$Lambda$g$PI3bDfvwghZ7EOP6GcXMrPko8Vs
            @Override // com.bytedance.android.livesdk.widget.g.c
            public /* synthetic */ boolean a(int i2) {
                return g.c.CC.$default$a(this, i2);
            }

            @Override // com.bytedance.android.livesdk.widget.g.c
            public final boolean disableDragDown() {
                return g.this.lambda$new$0$g();
            }
        };
        this.mBottomSheetPullUpProcessor = new b() { // from class: com.bytedance.android.livesdk.widget.-$$Lambda$g$Z0uzeIMFu29jgepaKAdFdxtaRUU
            @Override // com.bytedance.android.livesdk.widget.g.b
            public /* synthetic */ boolean a() {
                return g.b.CC.$default$a(this);
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public /* synthetic */ boolean b() {
                return g.b.CC.$default$b(this);
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public /* synthetic */ boolean c() {
                return g.b.CC.$default$c(this);
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public final boolean enablePullUp() {
                return g.this.lambda$new$1$g();
            }
        };
        this.currentBottomSheetBehaviorState = 4;
        this.mExitAnimator = null;
        this.mTargetExitAnimationView = null;
        this.mEnablePullUp = false;
        this.webViewCollapsedHeight = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 484.0f);
        this.bottomSheetView = null;
        this.mBottomSheetCallback = new LiveBottomSheetBehavior.a() { // from class: com.bytedance.android.livesdk.widget.g.4
            @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.a
            public void a(View view, int i2) {
                if (i2 == 5) {
                    g.this.cancel();
                }
                if (g.this.mStateCallback != null) {
                    g.this.mStateCallback.a(view, i2);
                }
            }

            @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.a
            public void a(View view, float f) {
                if (g.this.mStateCallback != null) {
                    g.this.mStateCallback.a(view, f);
                }
            }
        };
        supportRequestWindowFeature(1);
    }

    public g(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.cancelable = true;
        this.popupEnable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetSlideProcessor = new c() { // from class: com.bytedance.android.livesdk.widget.-$$Lambda$g$PI3bDfvwghZ7EOP6GcXMrPko8Vs
            @Override // com.bytedance.android.livesdk.widget.g.c
            public /* synthetic */ boolean a(int i2) {
                return g.c.CC.$default$a(this, i2);
            }

            @Override // com.bytedance.android.livesdk.widget.g.c
            public final boolean disableDragDown() {
                return g.this.lambda$new$0$g();
            }
        };
        this.mBottomSheetPullUpProcessor = new b() { // from class: com.bytedance.android.livesdk.widget.-$$Lambda$g$Z0uzeIMFu29jgepaKAdFdxtaRUU
            @Override // com.bytedance.android.livesdk.widget.g.b
            public /* synthetic */ boolean a() {
                return g.b.CC.$default$a(this);
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public /* synthetic */ boolean b() {
                return g.b.CC.$default$b(this);
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public /* synthetic */ boolean c() {
                return g.b.CC.$default$c(this);
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public final boolean enablePullUp() {
                return g.this.lambda$new$1$g();
            }
        };
        this.currentBottomSheetBehaviorState = 4;
        this.mExitAnimator = null;
        this.mTargetExitAnimationView = null;
        this.mEnablePullUp = false;
        this.webViewCollapsedHeight = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 484.0f);
        this.bottomSheetView = null;
        this.mBottomSheetCallback = new LiveBottomSheetBehavior.a() { // from class: com.bytedance.android.livesdk.widget.g.4
            @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.a
            public void a(View view, int i2) {
                if (i2 == 5) {
                    g.this.cancel();
                }
                if (g.this.mStateCallback != null) {
                    g.this.mStateCallback.a(view, i2);
                }
            }

            @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.a
            public void a(View view, float f) {
                if (g.this.mStateCallback != null) {
                    g.this.mStateCallback.a(view, f);
                }
            }
        };
        supportRequestWindowFeature(1);
        this.cancelable = z;
    }

    public void setPeekHeight(int i) {
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.a(i);
        }
    }

    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initDisableDragDownFromSettings();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 2;
            getWindow().setAttributes(attributes);
        }
    }

    private void initDisableDragDownFromSettings() {
        try {
            this.popupEnable = ((Boolean) ZeusTransformUtils.preCheckCast(JavaCalls.callMethod(ZeusTransformUtils.forName("com.bytedance.android.livesdk.config.LiveConfigSettingKeys", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getField("LIVE_POPUP_SERVICE_ENABLE").get(null), "getValue", new Object[0]), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        } catch (Throwable unused) {
        }
    }

    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
            if (liveBottomSheetBehavior != null) {
                liveBottomSheetBehavior.b(z);
            }
        }
    }

    public void onStart() {
        super.onStart();
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.b(3);
            if (this.mEnablePullUp) {
                this.behavior.b(4);
            }
        }
    }

    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.mCanceledOnTouchOutside = z;
        this.mCanceledOnTouchOutsideSet = true;
    }

    private View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.layout.ttlive_design_bottom_sheet_dialog, "layout", "ttlive_design_bottom_sheet_dialog"), (ViewGroup) ZeusTransformUtils.preCheckCast((Object) null, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.container = frameLayout;
        this.coordinator = (CoordinatorLayout) ZeusTransformUtils.preCheckCast(frameLayout.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_coordinator, "id", "ttlive_coordinator")), CoordinatorLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != 0 && view == null) {
            view = ZeusTransformUtils.inflate(getLayoutInflater(), i, this.coordinator, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.coordinator.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_design_bottom_sheet, "id", "ttlive_design_bottom_sheet")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.bottomSheetView = frameLayout2;
        LiveBottomSheetBehavior<FrameLayout> b2 = LiveBottomSheetBehavior.b(frameLayout2);
        this.behavior = b2;
        b2.a(this.mBottomSheetCallback);
        this.behavior.b(this.cancelable);
        if (this.mEnablePullUp) {
            this.behavior.a(this.webViewCollapsedHeight);
            this.behavior.c(false);
        } else {
            this.behavior.c(true);
        }
        c cVar = this.mBottomSheetSlideProcessor;
        if (cVar != null) {
            this.behavior.l = cVar;
        }
        b bVar = this.mBottomSheetPullUpProcessor;
        if (bVar != null) {
            this.behavior.m = bVar;
        }
        if (layoutParams == null) {
            if (view.getLayoutParams() != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(view.getLayoutParams());
                layoutParams2.gravity = 8388693;
                this.bottomSheetView.addView(view, layoutParams2);
            } else if (getWindow() != null) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                this.bottomSheetView.addView(view, new FrameLayout.LayoutParams(attributes.width, attributes.height, attributes.gravity));
            } else {
                this.bottomSheetView.addView(view);
            }
        } else {
            this.bottomSheetView.addView(view, layoutParams);
        }
        this.coordinator.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_touch_outside, "id", "ttlive_touch_outside")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.widget.g.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                g.this.cancel();
            }
        });
        ViewCompat.setAccessibilityDelegate(this.bottomSheetView, new AccessibilityDelegateCompat() { // from class: com.bytedance.android.livesdk.widget.g.2
            public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (g.this.cancelable) {
                    accessibilityNodeInfoCompat.addAction(1048576);
                    accessibilityNodeInfoCompat.setDismissable(true);
                } else {
                    accessibilityNodeInfoCompat.setDismissable(false);
                }
            }

            public boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                if (i2 == 1048576 && g.this.cancelable) {
                    g.this.cancel();
                    return true;
                }
                return super.performAccessibilityAction(view2, i2, bundle);
            }
        });
        this.bottomSheetView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.widget.g.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        return this.container;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mLiveBottomSheetOutsideListener != null && 1 == motionEvent.getAction() && isOutOfBounds((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), motionEvent)) {
            this.mLiveBottomSheetOutsideListener.onOutsideClick(shouldWindowCloseOnTouchOutside());
        }
        return super.onTouchEvent(motionEvent);
    }

    private boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context2).getScaledWindowTouchSlop();
        if (getWindow() == null) {
            return true;
        }
        View decorView = getWindow().getDecorView();
        int i = -scaledWindowTouchSlop;
        return x < i || y < i || x > decorView.getWidth() + scaledWindowTouchSlop || y > decorView.getHeight() + scaledWindowTouchSlop;
    }

    boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutsideSet) {
            if (Build.VERSION.SDK_INT < 11) {
                this.mCanceledOnTouchOutside = true;
            } else {
                TypedArray obtainStyledAttributes = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
                this.mCanceledOnTouchOutside = obtainStyledAttributes.getBoolean(0, true);
                obtainStyledAttributes.recycle();
            }
            this.mCanceledOnTouchOutsideSet = true;
        }
        return this.mCanceledOnTouchOutside;
    }

    public View getBottomSheetView() {
        return this.bottomSheetView;
    }

    public void setStateCallback(LiveBottomSheetBehavior.a aVar) {
        this.mStateCallback = aVar;
    }

    public void setBottomSheetSlideProcessor(c cVar) {
        c cVar2 = new c(this, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.livesdk.widget.g.5
            final /* synthetic */ c a;
            final /* synthetic */ g b;

            {
                c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(r4, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = cVar3;
            }

            @Override // com.bytedance.android.livesdk.widget.g.c
            public boolean disableDragDown() {
                return this.a.disableDragDown() || !this.b.popupEnable;
            }

            @Override // com.bytedance.android.livesdk.widget.g.c
            public boolean a(int i) {
                return this.a.a(i);
            }
        };
        this.mBottomSheetSlideProcessor = cVar2;
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.l = cVar2;
        }
    }

    public void setBottomSheetPullUpProcessor(b bVar) {
        b bVar2 = new b(this, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.livesdk.widget.g.6
            final /* synthetic */ b a;
            final /* synthetic */ g b;

            {
                b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(r4, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = bVar3;
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public boolean enablePullUp() {
                return this.a.enablePullUp() && this.b.popupEnable;
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public boolean a() {
                return this.a.enablePullUp() && this.a.a();
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public boolean b() {
                return this.a.enablePullUp() && this.a.b();
            }

            @Override // com.bytedance.android.livesdk.widget.g.b
            public boolean c() {
                return this.a.c();
            }
        };
        this.mBottomSheetPullUpProcessor = bVar2;
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.m = bVar2;
        }
    }

    public void setLiveBottomSheetOutsideListener(a aVar) {
        this.mLiveBottomSheetOutsideListener = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setEnablePullUp(boolean z, int i, int i2) {
        this.mEnablePullUp = z;
        if (i2 > 0) {
            this.webViewCollapsedHeight = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i - i2);
        }
    }

    public void show() {
        super.show();
        com.bytedance.android.livesdk.b_.a().b();
        com.bytedance.android.livesdk.c_.a().b();
    }

    public void dismiss() {
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            if (animator.isRunning()) {
                return;
            }
            this.mExitAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.widget.g.7
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    if (g.this.mTargetExitAnimationView != null) {
                        g.this.mTargetExitAnimationView.setVisibility(8);
                    }
                    g.super.dismiss();
                    com.bytedance.android.livesdk.b_.a().c();
                    com.bytedance.android.livesdk.c_.a().c();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator2) {
                    if (g.this.mTargetExitAnimationView != null) {
                        g.this.mTargetExitAnimationView.setVisibility(8);
                    }
                    g.super.dismiss();
                    com.bytedance.android.livesdk.b_.a().c();
                    com.bytedance.android.livesdk.c_.a().c();
                }
            });
            this.mExitAnimator.start();
            return;
        }
        super.dismiss();
        com.bytedance.android.livesdk.b_.a().c();
        com.bytedance.android.livesdk.c_.a().c();
    }

    public void injectExitAnimator(Animator animator, View view) {
        this.mExitAnimator = animator;
        this.mTargetExitAnimationView = view;
    }

    public void setFitsSystemWindows(boolean z) {
        View view = this.container;
        if (view == null || this.coordinator == null) {
            return;
        }
        view.setFitsSystemWindows(z);
        this.coordinator.setFitsSystemWindows(z);
    }

    public void cancel() {
        if (this.cancelable && isShowing() && shouldWindowCloseOnTouchOutside()) {
            Animator animator = this.mExitAnimator;
            if (animator != null) {
                if (animator.isRunning()) {
                    return;
                }
                this.mExitAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.widget.g.8
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        if (g.this.mTargetExitAnimationView != null) {
                            g.this.mTargetExitAnimationView.setVisibility(8);
                        }
                        g.super.cancel();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator2) {
                        if (g.this.mTargetExitAnimationView != null) {
                            g.this.mTargetExitAnimationView.setVisibility(8);
                        }
                        g.super.cancel();
                    }
                });
                this.mExitAnimator.start();
                return;
            }
            super.cancel();
            return;
        }
        a aVar = this.mLiveBottomSheetOutsideListener;
        if (aVar != null) {
            aVar.onOutsideClick(false);
        }
    }

    public void onBackPressed() {
        cancel();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            animator.removeAllListeners();
            this.mExitAnimator.cancel();
            this.mExitAnimator = null;
        }
    }
}
