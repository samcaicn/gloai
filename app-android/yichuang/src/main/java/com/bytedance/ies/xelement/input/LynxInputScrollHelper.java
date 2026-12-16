package com.bytedance.ies.xelement.input;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.exception.BytePatchException;
import com.lynx.tasm.behavior.h;
import com.lynx.tasm.behavior.i;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LynxInputScrollHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 82\u00020\u0001:\u00018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010!\u001a\u00020\u000fJ\u0010\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0002J\u0006\u0010$\u001a\u00020\u0013J\b\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020\rJ\u0006\u0010(\u001a\u00020)J\b\u0010*\u001a\u00020\u000fH\u0002J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0013H\u0002J\b\u0010-\u001a\u00020)H\u0002J\u0006\u0010.\u001a\u00020)J\u000e\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020\u000bJ\u000e\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\u000fJ\u000e\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020\u000bJ\u000e\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020\u000fJ\b\u00107\u001a\u00020)H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxInputScrollHelper;", "", "inputView", "Lcom/bytedance/ies/xelement/input/LynxBaseInputView;", "(Lcom/bytedance/ies/xelement/input/LynxBaseInputView;)V", "getInputView", "()Lcom/bytedance/ies/xelement/input/LynxBaseInputView;", "setInputView", "lynxContext", "Lcom/lynx/tasm/behavior/LynxContext;", "mAdjustMode", "", "mAdjustedScrollViewSize", "", "mAutoFit", "", "mBottomInset", "mDeferToNextLayout", "mDisplayFrame", "Landroid/graphics/Rect;", "mIsKeyboardHeightChanged", "mIsSmartScroll", "mIsUIAboveKeyboard", "mKeyboardHeight", "mKeyboardMonitor", "Lcom/lynx/tasm/behavior/KeyboardMonitor;", "mListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mNeedAutoFit", "mRelatedEditText", "Lcom/bytedance/ies/xelement/input/LynxEditText;", "mViewHeight", "mWaittingForScrollSize", "enable", "getAdjustedScrollViewSize", "displayHeight", "getDiaplayFrame", "getScrollDistanceAlgorithm", "Lcom/bytedance/ies/xelement/input/LynxInputScrollHelper$Companion$SCROLL_ALGORITHM;", "getViewHeight", "hide", "", "isImmserive", "isUIAboveKeyboard", "uiBounds", "restoreBottomPadding", "scrollIntoInputView", "setAdjustMode", "mode", "setAutoFit", "autoFit", "setBottomInset", "bottomInset", "setSmartScroll", "isSmartScroll", "syncDisplayFrame", "Companion", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.input.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxInputScrollHelper {
    public static final a a = new a(null);
    private final j b;
    private ViewTreeObserver.OnGlobalLayoutListener c;
    private LynxEditText d;
    private i e;
    private Rect f;
    private int g;
    private String h;
    private boolean i;
    private int j;
    private boolean k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private LynxBaseInputView s;

    public LynxInputScrollHelper(LynxBaseInputView lynxBaseInputView) {
        l.d(lynxBaseInputView, "inputView");
        this.s = lynxBaseInputView;
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxBaseInputView.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "inputView.lynxContext");
        this.b = jVar;
        this.f = new Rect();
        this.h = "end";
        this.i = true;
        this.k = true;
        this.m = -1;
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class)) {
            h a2 = h.a();
            com.lynx.tasm.behavior.g c = a2.c(jVar);
            if (c == null) {
                a2.a(jVar);
                c = a2.c(jVar);
            }
            l.b(c, "keyboardEvent");
            this.e = c.c();
            this.d = this.s.t();
            if (h() != a.EnumC0075a.NONE) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.ies.xelement.input.f.1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        LynxInputScrollHelper.this.j();
                        if (LynxInputScrollHelper.this.b()) {
                            int i = LynxInputScrollHelper.this.f.bottom - LynxInputScrollHelper.this.f.top;
                            int i2 = LynxInputScrollHelper.this.g;
                            double d = i / i2;
                            boolean z = d < 0.8d;
                            if (d < 0.4d) {
                                i iVar = LynxInputScrollHelper.this.e;
                                if (iVar == null) {
                                    l.a();
                                }
                                iVar.a().requestLayout();
                                return;
                            }
                            int i3 = i2 - i;
                            if (LynxInputScrollHelper.this.l != i3) {
                                LynxInputScrollHelper.this.r = true;
                                LynxInputScrollHelper.this.l = i3;
                            } else {
                                LynxInputScrollHelper.this.r = false;
                            }
                            if (LynxInputScrollHelper.this.r || LynxInputScrollHelper.this.n || LynxInputScrollHelper.this.o) {
                                if (z) {
                                    LynxEditText lynxEditText = LynxInputScrollHelper.this.d;
                                    if (lynxEditText != null && lynxEditText.isFocused()) {
                                        LynxInputScrollHelper lynxInputScrollHelper = LynxInputScrollHelper.this;
                                        lynxInputScrollHelper.m = lynxInputScrollHelper.a(i);
                                        LynxInputScrollHelper.this.c();
                                    }
                                } else if (LynxInputScrollHelper.this.i) {
                                    LynxInputScrollHelper.this.i();
                                }
                            }
                        }
                        LynxInputScrollHelper.this.getS().v();
                    }
                }, ViewTreeObserver.OnGlobalLayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = onGlobalLayoutListener;
                c.a(this.d, onGlobalLayoutListener);
                if (c.b()) {
                    return;
                }
                c.a();
            }
        }
    }

    /* renamed from: f, reason: from getter */
    public final LynxBaseInputView getS() {
        return this.s;
    }

    /* compiled from: LynxInputScrollHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxInputScrollHelper$Companion;", "", "()V", "KEYBOARD_HIGHER_THRESHOLD", "", "KEYBOARD_LOWER_THRESHOLD", "TAG", "", "SCROLL_ALGORITHM", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.input.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: LynxInputScrollHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxInputScrollHelper$Companion$SCROLL_ALGORITHM;", "", "(Ljava/lang/String;I)V", "NONE", "IMMERSIVE", "NORMAL", "NOTHING", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xelement.input.f$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public enum EnumC0075a {
            NONE,
            IMMERSIVE,
            NORMAL,
            NOTHING;

            public static EnumC0075a valueOf(String str) {
                return (EnumC0075a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0075a.class, str), EnumC0075a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a() {
        com.lynx.tasm.behavior.g c = h.a().c(this.b);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.c;
        if (onGlobalLayoutListener == null || c == null) {
            return;
        }
        c.b(this.d, onGlobalLayoutListener);
    }

    public final void a(String str) {
        l.d(str, "mode");
        this.h = str;
    }

    public final void a(boolean z) {
        this.i = z;
    }

    public final void b(String str) {
        l.d(str, "bottomInset");
        this.j = (int) com.lynx.tasm.utils.l.a(str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void b(boolean z) {
        com.lynx.tasm.behavior.g c = h.a().c(this.b);
        if (z && this.c != null) {
            if (c.a(this.d) == null) {
                c.a(this.d, this.c);
                l.b(c, "keyboardEvent");
                if (!c.b()) {
                    c.a();
                }
            }
        } else {
            c.b(this.d, this.c);
        }
        this.k = z;
    }

    public final boolean b() {
        return (!this.k || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.h, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("none", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || !ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class) || h() == a.EnumC0075a.NONE || this.e == null) ? false : true;
    }

    private final boolean g() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(window, "(context as Activity).window");
        View decorView = window.getDecorView();
        l.b(decorView, "(context as Activity).window.decorView");
        return (decorView.getSystemUiVisibility() & BytePatchException.ErrorCode.modifySameFile) != 0;
    }

    private final a.EnumC0075a h() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(context, Activity.class)) {
            Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(window, "context.window");
            int i = window.getAttributes().softInputMode & 240 & 240;
            if (i == 16) {
                if (g()) {
                    return a.EnumC0075a.IMMERSIVE;
                }
                return a.EnumC0075a.NORMAL;
            }
            if (i == 32) {
                return a.EnumC0075a.NONE;
            }
            if (i == 48) {
                return a.EnumC0075a.NOTHING;
            }
            return a.EnumC0075a.NONE;
        }
        return a.EnumC0075a.NONE;
    }

    private final boolean a(Rect rect) {
        int i;
        int[] iArr = {-1, -1};
        LynxEditText lynxEditText = this.d;
        if (lynxEditText != null) {
            lynxEditText.getLocationOnScreen(iArr);
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[0];
        LynxEditText lynxEditText2 = this.d;
        if (lynxEditText2 == null) {
            l.a();
        }
        int width = i4 + lynxEditText2.getWidth();
        int i5 = iArr[1];
        LynxEditText lynxEditText3 = this.d;
        if (lynxEditText3 == null) {
            l.a();
        }
        Rect rect2 = new Rect(i2, i3, width, i5 + lynxEditText3.getHeight());
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.h, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("center", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            if (this.m == -1) {
                this.o = true;
                i iVar = this.e;
                if (iVar == null) {
                    l.a();
                }
                iVar.a().requestLayout();
                return true;
            }
            this.o = false;
            i = (this.f.bottom - rect2.bottom) - ((this.m - rect.height()) / 2);
        } else {
            i = (this.f.bottom - rect2.bottom) - this.j;
        }
        return i >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxInputScrollHelper.c():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        for (LynxBaseUI parentBaseUI = this.s.getParentBaseUI(); parentBaseUI != null; parentBaseUI = parentBaseUI.getParentBaseUI()) {
            if (ZeusTransformUtils.instanceOf(parentBaseUI, AbsLynxUIScroll.class)) {
                View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(((AbsLynxUIScroll) ZeusTransformUtils.preCheckCast(parentBaseUI, AbsLynxUIScroll.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildAt(0);
                l.b(childAt, "parentUI.view.getChildAt(0)");
                if (childAt.getPaddingBottom() != 0) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(((AbsLynxUIScroll) ZeusTransformUtils.preCheckCast(parentBaseUI, AbsLynxUIScroll.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildAt(0).setPadding(0, 0, 0, 0);
                    this.p = false;
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(int i) {
        for (LynxBaseUI parentBaseUI = this.s.getParentBaseUI(); parentBaseUI != null; parentBaseUI = parentBaseUI.getParentBaseUI()) {
            if (ZeusTransformUtils.instanceOf(parentBaseUI, AbsLynxUIScroll.class)) {
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(((AbsLynxUIScroll) ZeusTransformUtils.preCheckCast(parentBaseUI, AbsLynxUIScroll.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(viewGroup, "parentUI.view");
                return i - viewGroup.getTop();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        h a2 = h.a();
        com.lynx.tasm.behavior.g c = a2.c(this.b);
        if (c == null) {
            a2.a(this.b);
            c = a2.c(this.b);
        }
        l.b(c, "keyboardEvent");
        this.e = c.c();
        this.g = c.g();
        Rect f = c.f();
        l.b(f, "keyboardEvent.displayFrame");
        this.f = f;
        if (f.bottom == 0) {
            i iVar = this.e;
            if (iVar == null) {
                l.a();
            }
            iVar.a().getWindowVisibleDisplayFrame(this.f);
            this.g = this.f.bottom - this.f.top;
        }
    }

    /* renamed from: d, reason: from getter */
    public final Rect getF() {
        return this.f;
    }

    /* renamed from: e, reason: from getter */
    public final int getG() {
        return this.g;
    }
}
