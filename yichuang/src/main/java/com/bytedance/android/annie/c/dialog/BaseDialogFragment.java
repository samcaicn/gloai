package com.bytedance.android.annie.c.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.annie.scheme.helper.HybridParamHelper;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.LynxHybridParamVo;
import com.bytedance.android.annie.scheme.vo.PopupHybridParamVo;
import com.bytedance.android.annie.util.OrientationUtils;
import com.bytedance.android.annie.util.ResUtil;
import com.bytedance.android.livesdk.pannel.SheetBaseBehavior;
import com.bytedance.android.livesdk.pannel.g;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import kotlin.ranges.RangesKt;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020/H\u0002J\b\u00101\u001a\u00020/H\u0002J\b\u00102\u001a\u00020/H\u0002J\b\u00103\u001a\u00020/H\u0002J\b\u00104\u001a\u00020/H\u0002J\b\u00105\u001a\u00020/H&J\b\u00106\u001a\u00020/H\u0002J\b\u00107\u001a\u00020/H\u0002J\b\u00108\u001a\u00020/H\u0002J\b\u00109\u001a\u00020/H\u0002J\u0010\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020%H&J\n\u0010<\u001a\u0004\u0018\u00010=H\u0002J\n\u0010>\u001a\u0004\u0018\u00010?H\u0016J\b\u0010@\u001a\u00020\u0004H\u0004J\u0010\u0010A\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0016H\u0002J\u0012\u0010C\u001a\u00020/2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0012\u0010F\u001a\u00020/2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0012\u0010G\u001a\u00020H2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J&\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\b\u0010O\u001a\u00020/H\u0016J\u0012\u0010P\u001a\u00020/2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\b\u0010S\u001a\u00020/H\u0016J\b\u0010T\u001a\u00020/H\u0016J\u001a\u0010U\u001a\u00020/2\u0006\u0010V\u001a\u00020J2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\b\u0010W\u001a\u00020/H\u0002J\u0010\u0010X\u001a\u00020/2\u0006\u0010Y\u001a\u00020EH&J\u0010\u0010Z\u001a\u00020/2\u0006\u0010Y\u001a\u00020EH\u0002J\u0010\u0010[\u001a\u00020/2\u0006\u0010\\\u001a\u00020\bH\u0016J\u0010\u0010]\u001a\u00020/2\u0006\u0010^\u001a\u00020_H\u0002J\u0010\u0010`\u001a\u00020/2\u0006\u0010a\u001a\u00020\u0016H\u0002J\u0012\u0010b\u001a\u00020/2\b\u0010Q\u001a\u0004\u0018\u00010HH\u0002J\u0018\u0010c\u001a\u00020/2\u0006\u0010Q\u001a\u00020H2\u0006\u0010d\u001a\u00020\u0004H\u0002J\u000e\u0010c\u001a\u00020/2\u0006\u0010d\u001a\u00020\u0004J\u0010\u0010e\u001a\u00020/2\u0006\u0010f\u001a\u00020\u0004H\u0016J\u0010\u0010g\u001a\u00020/2\u0006\u0010h\u001a\u00020\u0004H\u0016J8\u0010i\u001a\u00020/2\b\u0010j\u001a\u0004\u0018\u00010=2\u0006\u0010k\u001a\u00020\u00162\u0006\u0010l\u001a\u00020\u00162\u0006\u0010m\u001a\u00020\u00162\u0006\u0010n\u001a\u00020\u00162\u0006\u0010^\u001a\u00020oJ\u000e\u0010p\u001a\u00020/2\u0006\u0010q\u001a\u00020\u0004J\u000e\u0010r\u001a\u00020/2\u0006\u0010s\u001a\u00020\u0016J\u0010\u0010t\u001a\u00020/2\u0006\u0010u\u001a\u00020\u0004H\u0016J\b\u0010v\u001a\u00020\u0004H\u0002J\u0006\u0010w\u001a\u00020\u0004J\b\u0010x\u001a\u00020\u0004H\u0002J\b\u0010y\u001a\u00020/H\u0002J\b\u0010z\u001a\u00020/H&J \u0010{\u001a\u00020/2\u0006\u0010|\u001a\u00020\u00162\u0006\u0010}\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016H\u0002J \u0010~\u001a\u00020/2\u0006\u0010Q\u001a\u00020H2\u0006\u0010|\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016H\u0002J\u0011\u0010\u007f\u001a\u00020/2\u0007\u0010\u0080\u0001\u001a\u00020\u0016H\u0002J,\u0010\u007f\u001a\u00020/2\u0007\u0010\u0081\u0001\u001a\u00020\u00162\u0007\u0010\u0082\u0001\u001a\u00020\u00162\u0007\u0010\u0083\u0001\u001a\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u0016H\u0002J'\u0010\u0085\u0001\u001a\u00020/2\u0006\u0010Q\u001a\u00020H2\u0006\u0010|\u001a\u00020\u00162\u0006\u0010}\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010\u001a¨\u0006\u0086\u0001"}, d2 = {"Lcom/bytedance/android/annie/container/dialog/BaseDialogFragment;", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "()V", "entranceFlag", "", "Ljava/lang/Boolean;", "mActionListeners", "", "Lcom/bytedance/android/annie/api/container/HybridDialog$IDialogActionListener;", "mAnnieFragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "getMAnnieFragment", "()Lcom/bytedance/android/annie/api/container/HybridFragment;", "setMAnnieFragment", "(Lcom/bytedance/android/annie/api/container/HybridFragment;)V", "mBaseHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "getMBaseHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "setMBaseHybridParamVo", "(Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;)V", "mDefaultStatusBarColor", "", "getMDefaultStatusBarColor", "()I", "setMDefaultStatusBarColor", "(I)V", "mEnableToFull", "mEnableToHalf", "mIsCardScrollReachTop", "mLynxHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "getMLynxHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "setMLynxHybridParamVo", "(Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;)V", "<set-?>", "Lcom/bytedance/android/annie/scheme/vo/PopupHybridParamVo;", "mPopHybridParamVo", "getMPopHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/PopupHybridParamVo;", "setMPopHybridParamVo", "(Lcom/bytedance/android/annie/scheme/vo/PopupHybridParamVo;)V", "mUpFullStatusBarBgColor", "getMUpFullStatusBarBgColor", "setMUpFullStatusBarBgColor", "addAnnieFragment", "", "bindCloseEvent", "bindContainerClickEvent", "bindEvent", "bindPullUpProcessor", "bindSlideProcessor", "checkIsValidDialog", "configDialogWindowParams", "configPullUp", "configViewAndWindow", "configViewByPopHybridParams", "getAnnieFragment", "popupHybridParamVo", "getCurUrl", "", "getHybridComponent", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "isFullScreen", "isVerticalBottom", "gravity", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onResume", "onStart", "onViewCreated", "view", "parseArguments", "parseBusinessArguments", "bundle", "parseSpecificArguments", "registerActionListener", "listener", "sendCloseEvent", "type", "Lcom/bytedance/android/livesdk/pannel/CloseType;", "sendHalfFullStatusJSB", "pullUpStatusFull", "setCloseAlpha", "setCusCancelable", "cancelable", "setEnableToFull", "enableToFull", "setEnableToHalf", "enableToHalf", "setProp", "url", "width", "height", "radius", "closeByMask", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo$HybridType;", "setPullDownClose", "pullDownClose", "setPullDownHeight", "heightDp", "setShowTopClose", "showTopClose", "shouldHideDim", "shouldLoadBackground", "transStatusBar", "tryResetTransitionAnim", "updateVoParamsByCustom", "updateWebContainerSize", "widthInDp", "heightInDp", "updateWindowAttr", "updateWindowRadius", "radiusInDp", "topLeft", "topRight", "bottomRight", "bottomLeft", "updateWindowSize", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseDialogFragment extends HybridDialog {

    /* renamed from: a, reason: collision with root package name */
    private PopupHybridParamVo f1258a;

    /* renamed from: b, reason: collision with root package name */
    private BaseHybridParamVo f1259b;

    /* renamed from: c, reason: collision with root package name */
    private LynxHybridParamVo f1260c;
    private HybridFragment d;
    private int f;
    private Boolean k;
    private HashMap l;
    private int e = ViewCompat.MEASURED_STATE_MASK;
    private boolean g = true;
    private boolean h = true;
    private boolean i = true;
    private List<HybridDialog.a> j = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    public View a(int i) {
        if (this.l == null) {
            this.l = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.l.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public abstract HybridFragment a(PopupHybridParamVo popupHybridParamVo);

    public abstract void a(Bundle bundle);

    public abstract void h();

    public abstract void i();

    public void j() {
        HashMap hashMap = this.l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        j();
    }

    /* renamed from: k, reason: from getter */
    public final PopupHybridParamVo getF1258a() {
        return this.f1258a;
    }

    /* renamed from: l, reason: from getter */
    public final BaseHybridParamVo getF1259b() {
        return this.f1259b;
    }

    /* renamed from: m, reason: from getter */
    public final LynxHybridParamVo getF1260c() {
        return this.f1260c;
    }

    /* renamed from: n, reason: from getter */
    public final HybridFragment getD() {
        return this.d;
    }

    public final void b(int i) {
        this.e = i;
    }

    /* renamed from: o, reason: from getter */
    public final int getE() {
        return this.e;
    }

    public final void c(int i) {
        this.f = i;
    }

    /* renamed from: p, reason: from getter */
    public final int getF() {
        return this.f;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String str;
        super.onCreate(savedInstanceState);
        if (!AnnieEnv.f1249c.j()) {
            dismissAllowingStateLoss();
            return;
        }
        A();
        BaseHybridParamVo baseHybridParamVo = this.f1259b;
        if (baseHybridParamVo != null) {
            str = baseHybridParamVo.getOriginSchema();
            if (str == null) {
                str = baseHybridParamVo.getUrl();
            }
        } else {
            str = null;
        }
        if (str != null) {
            DialogManager.a(str, (HybridDialog) ZeusTransformUtils.preCheckCast(this, HybridDialog.class, "com.byted.broadcast.lite"));
        } else {
            dismissAllowingStateLoss();
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        if (!OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast(r0, Activity.class, "com.byted.broadcast.lite"))) {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.annie_ShowWebDialog, "style", "annie_ShowWebDialog"));
        } else {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.annie_ShowNotFloatingWebDialog, "style", "annie_ShowNotFloatingWebDialog"));
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.j, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((HybridDialog.a) ZeusTransformUtils.preCheckCast(it.next(), HybridDialog.a.class, "com.byted.broadcast.lite")).a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        if (!AnnieEnv.f1249c.j()) {
            return null;
        }
        i();
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.annie_dialog, "layout", "annie_dialog"), container, false, "com.byted.broadcast.lite");
    }

    public final void d(boolean z) {
        setCancelable(z);
        getDialog().setCanceledOnTouchOutside(z);
    }

    private final void a(Dialog dialog, boolean z) {
        setCancelable(z);
        dialog.setCanceledOnTouchOutside(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        if (AnnieEnv.f1249c.j()) {
            h();
            B();
            s();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (AnnieEnv.f1249c.j()) {
            if (Build.VERSION.SDK_INT >= 21) {
                Dialog dialog = getDialog();
                l.b(dialog, "dialog");
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(Integer.MIN_VALUE);
                }
                Dialog dialog2 = getDialog();
                l.b(dialog2, "dialog");
                Window window2 = dialog2.getWindow();
                if (window2 != null) {
                    window2.clearFlags(67108864);
                }
                Dialog dialog3 = getDialog();
                l.b(dialog3, "dialog");
                Window window3 = dialog3.getWindow();
                if (window3 != null) {
                    window3.setStatusBarColor(0);
                }
                com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.ag;
                l.b(dVar, "AnnieConfigSettingKeys.E…_NAVIGATION_BAR_COLOR_SET");
                Boolean a2 = dVar.a();
                l.b(a2, "AnnieConfigSettingKeys.E…ATION_BAR_COLOR_SET.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    Dialog dialog4 = getDialog();
                    l.b(dialog4, "dialog");
                    Window window4 = dialog4.getWindow();
                    if (window4 != null) {
                        window4.clearFlags(134217728);
                    }
                    Dialog dialog5 = getDialog();
                    l.b(dialog5, "dialog");
                    Window window5 = dialog5.getWindow();
                    if (window5 != null) {
                        window5.setNavigationBarColor(0);
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 19) {
                Dialog dialog6 = getDialog();
                l.b(dialog6, "dialog");
                Window window6 = dialog6.getWindow();
                if (window6 != null) {
                    window6.addFlags(67108864);
                }
            }
            w();
        }
    }

    public final void a(Dialog dialog, int i, int i2, int i3) {
        LynxHybridParamVo lynxHybridParamVo;
        l.d(dialog, "dialog");
        a(dialog, i, i3);
        a(i, i2, i3);
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo == null || (lynxHybridParamVo = popupHybridParamVo.getLynxHybridParamVo()) == null) {
            return;
        }
        lynxHybridParamVo.a(ResUtil.f1589a.a(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(int i) {
        HybridFragment hybridFragment = this.d;
        if (hybridFragment != null) {
            hybridFragment.setRadius(ResUtil.f1589a.a(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2, int i3, int i4) {
        HybridFragment hybridFragment = this.d;
        if (hybridFragment != null) {
            hybridFragment.a(ResUtil.f1589a.a(i), ResUtil.f1589a.a(i2), ResUtil.f1589a.a(i3), ResUtil.f1589a.a(i4));
        }
    }

    private final void a(Dialog dialog, int i, int i2) {
        Window window = dialog.getWindow();
        if (window != null) {
            if ((!AnnieEnv.f1249c.e().getF980b() || AnnieEnv.f1249c.e().getF979a()) && this.f1258a != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = i2;
                if (i > 0 && !g(i2)) {
                    attributes.width = ResUtil.f1589a.a(i);
                }
                PopupHybridParamVo popupHybridParamVo = this.f1258a;
                if (popupHybridParamVo != null) {
                    if (popupHybridParamVo.getV() > 0) {
                        attributes.x = popupHybridParamVo.getV();
                    }
                    if (popupHybridParamVo.getW() > 0) {
                        attributes.y = popupHybridParamVo.getW();
                    }
                }
                PopupHybridParamVo popupHybridParamVo2 = this.f1258a;
                if (popupHybridParamVo2 == null) {
                    l.a();
                }
                if (popupHybridParamVo2.getWidthPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && ZeusTransformUtils.getResources(ResUtil.f1589a, "com.byted.broadcast.lite").getConfiguration().orientation != 2) {
                    if (this.f1258a == null) {
                        l.a();
                    }
                    attributes.width = (int) (UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * (r5.getWidthPercent() / 100.0f));
                }
                window.setAttributes(attributes);
            }
        }
    }

    public final boolean q() {
        if (AnnieEnv.f1249c.j() && AnnieEnv.f1249c.e().getF980b()) {
            return false;
        }
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo != null && popupHybridParamVo.getEnablePullUp()) {
            PopupHybridParamVo popupHybridParamVo2 = this.f1258a;
            if (popupHybridParamVo2 == null || !popupHybridParamVo2.getU()) {
                return false;
            }
        } else {
            if (RangesKt.coerceAtMost((this.f1258a != null ? r0.getHeightPercent() : 0) / 100.0f, 1.0f) < 1.0f) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005c, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(int r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.c.dialog.BaseDialogFragment.a(int, int, int):void");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite"));
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.j, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((HybridDialog.a) ZeusTransformUtils.preCheckCast(it.next(), HybridDialog.a.class, "com.byted.broadcast.lite")).b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        DialogManager.a((HybridDialog) ZeusTransformUtils.preCheckCast(this, HybridDialog.class, "com.byted.broadcast.lite"));
    }

    private final void s() {
        v();
        t();
        u();
    }

    private final void t() {
        if (this.f1258a != null) {
            Dialog dialog = getDialog();
            if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.pannel.d.class)) {
                dialog = null;
            }
            com.bytedance.android.livesdk.pannel.d dVar = (com.bytedance.android.livesdk.pannel.d) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.pannel.d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                PopupHybridParamVo popupHybridParamVo = this.f1258a;
                if (popupHybridParamVo == null) {
                    l.a();
                }
                boolean enablePullUp = popupHybridParamVo.getEnablePullUp();
                PopupHybridParamVo popupHybridParamVo2 = this.f1258a;
                if (popupHybridParamVo2 == null) {
                    l.a();
                }
                int height = popupHybridParamVo2.getHeight();
                PopupHybridParamVo popupHybridParamVo3 = this.f1258a;
                if (popupHybridParamVo3 == null) {
                    l.a();
                }
                dVar.a(enablePullUp, height, popupHybridParamVo3.getUpOffsetHeight());
            }
        }
    }

    private final void u() {
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo == null) {
            l.a();
        }
        HybridFragment a2 = a(popupHybridParamVo);
        this.d = a2;
        a2.setOnScrollChangeListener((IHybridComponent.d) ZeusTransformUtils.preCheckCast(new a(), IHybridComponent.d.class, "com.byted.broadcast.lite"));
        getChildFragmentManager().beginTransaction().replace(ZeusTransformUtils.mapRes(R.id.realHybridContainer, "id", "realHybridContainer"), (Fragment) ZeusTransformUtils.preCheckCast(a2, Fragment.class, "com.byted.broadcast.lite")).commitAllowingStateLoss();
    }

    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/container/dialog/BaseDialogFragment$addAnnieFragment$1$1", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IOnScrollChangeListener;", "onScrollChange", "", "component", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "scrollX", "", "scrollY", "oldScrollX", "oldScrollY", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements IHybridComponent.d {
        a() {
        }

        @Override // com.bytedance.android.annie.api.card.IHybridComponent.d
        public void a(IHybridComponent iHybridComponent, int i, int i2, int i3, int i4) {
            BaseDialogFragment.this.i = i3 <= i2 && i2 <= 0;
        }
    }

    public final boolean r() {
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo == null) {
            return true;
        }
        if (popupHybridParamVo == null) {
            l.a();
        }
        if (popupHybridParamVo.getWidth() == 0) {
            PopupHybridParamVo popupHybridParamVo2 = this.f1258a;
            if (popupHybridParamVo2 == null) {
                l.a();
            }
            if (popupHybridParamVo2.getHeight() == 0) {
                return true;
            }
        }
        return false;
    }

    private final void v() {
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo == null || !popupHybridParamVo.getUseBottomClose()) {
            return;
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ivBottomClose, "id", "ivBottomClose")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ivBottomClose, "id", "ivBottomClose")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView2 != null) {
            imageView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/annie/container/dialog/BaseDialogFragment$configViewByPopHybridParams$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Dialog dialog = BaseDialogFragment.this.getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    private final void w() {
        int width;
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo != null) {
            Dialog dialog2 = getDialog();
            l.b(dialog2, "dialog");
            a(dialog2, popupHybridParamVo.getWidth(), popupHybridParamVo.getHeight(), popupHybridParamVo.getGravity());
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.realHybridContainer, "id", "realHybridContainer")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.post((Runnable) ZeusTransformUtils.preCheckCast(new f(popupHybridParamVo, this, window), Runnable.class, "com.byted.broadcast.lite"));
            }
            if (window != null) {
                PopupHybridParamVo popupHybridParamVo2 = this.f1258a;
                if (popupHybridParamVo2 != null) {
                    if (!popupHybridParamVo2.getWindowFloating()) {
                        window.setSoftInputMode(48);
                    }
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if (popupHybridParamVo2.getNeedAnimation()) {
                        if (ZeusTransformUtils.getResources(ResUtil.f1589a, "com.byted.broadcast.lite").getConfiguration().orientation == 2) {
                            attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.annie_dialog_bottom_popup_anim_horizontal, "style", "annie_dialog_bottom_popup_anim_horizontal");
                        } else {
                            PopupHybridParamVo popupHybridParamVo3 = this.f1258a;
                            if (popupHybridParamVo3 == null) {
                                l.a();
                            }
                            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(popupHybridParamVo3.getI(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("right", CharSequence.class, "com.byted.broadcast.lite"))) {
                                attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.annie_dialog_bottom_popup_anim_horizontal, "style", "annie_dialog_bottom_popup_anim_horizontal");
                            } else {
                                attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.annie_dialog_bottom_popup_anim_vertical, "style", "annie_dialog_bottom_popup_anim_vertical");
                            }
                        }
                    } else {
                        attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.annie_dialog_no_anim, "style", "annie_dialog_no_anim");
                    }
                    window.setAttributes(attributes);
                    if (popupHybridParamVo2.getMaskAlpha() > 0) {
                        window.addFlags(2);
                        window.setDimAmount(popupHybridParamVo2.getMaskAlpha());
                    } else if (z()) {
                        window.clearFlags(6);
                        window.setDimAmount(0.0f);
                    }
                    if (!AnnieEnv.f1249c.e().getF980b() || AnnieEnv.f1249c.e().getF979a()) {
                        if (popupHybridParamVo2.getWidth() > 0) {
                            width = ResUtil.f1589a.a(popupHybridParamVo2.getWidth()) + ResUtil.f1589a.a(popupHybridParamVo2.getI());
                        } else {
                            width = popupHybridParamVo2.getWidth();
                        }
                        window.setLayout(width, -1);
                        if (!q()) {
                            window.setFlags(1024, 1024);
                        }
                    }
                    if (r()) {
                        window.addFlags(32);
                        window.getAttributes().dimAmount = 0.0f;
                    }
                }
                if (popupHybridParamVo.getEnablePullUp()) {
                    a(getDialog());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/annie/container/dialog/BaseDialogFragment$configDialogWindowParams$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupHybridParamVo f1267a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseDialogFragment f1268b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Window f1269c;

        f(PopupHybridParamVo popupHybridParamVo, BaseDialogFragment baseDialogFragment, Window window) {
            this.f1267a = popupHybridParamVo;
            this.f1268b = baseDialogFragment;
            this.f1269c = window;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f1267a.getRadius() > 0) {
                this.f1268b.e(this.f1267a.getRadius());
            } else {
                this.f1268b.a(this.f1267a.getRadiusTopLeft(), this.f1267a.getRadiusTopRight(), this.f1267a.getRadiusBottomRight(), this.f1267a.getRadiusBottomLeft());
            }
        }
    }

    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/container/dialog/BaseDialogFragment$bindSlideProcessor$1$1", "Lcom/bytedance/android/livesdk/pannel/SheetSlideProcessor;", "disableDragDown", "", "shouldInterceptSlide", "touchY", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements com.bytedance.android.livesdk.pannel.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.livesdk.pannel.d f1265a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseDialogFragment f1266b;

        e(com.bytedance.android.livesdk.pannel.d dVar, BaseDialogFragment baseDialogFragment) {
            this.f1265a = dVar;
            this.f1266b = baseDialogFragment;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
        
            if ((r0 != null ? r0.getPullDownHeight() : 0) > 0) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a() {
            /*
                r4 = this;
                com.bytedance.android.annie.c.a.b r0 = r4.f1266b
                com.bytedance.android.annie.i.c.a r0 = r0.getF1259b()
                r1 = 0
                if (r0 == 0) goto L1f
                boolean r0 = r0.getPullDownClose()
                if (r0 != 0) goto L1f
                com.bytedance.android.annie.c.a.b r0 = r4.f1266b
                com.bytedance.android.annie.i.c.a r0 = r0.getF1259b()
                if (r0 == 0) goto L1c
                int r0 = r0.getPullDownHeight()
                goto L1d
            L1c:
                r0 = 0
            L1d:
                if (r0 <= 0) goto L62
            L1f:
                com.bytedance.android.annie.c.a.b r0 = r4.f1266b
                androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                java.lang.String r2 = "com.byted.broadcast.lite"
                android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r2)
                java.lang.Class<androidx.fragment.app.FragmentActivity> r3 = androidx.fragment.app.FragmentActivity.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
                androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
                java.lang.Class<android.app.Activity> r3 = android.app.Activity.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
                android.app.Activity r0 = (android.app.Activity) r0
                boolean r0 = com.bytedance.android.annie.util.OrientationUtils.a(r0)
                if (r0 != 0) goto L62
                com.bytedance.android.annie.c.a.b r0 = r4.f1266b
                com.bytedance.android.annie.a.c.b r0 = r0.getD()
                java.lang.Class<com.bytedance.android.annie.c.b.a> r3 = com.bytedance.android.annie.c.fragment.AnnieFragment.class
                boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r3)
                if (r3 != 0) goto L50
                r0 = 0
            L50:
                java.lang.Class<com.bytedance.android.annie.c.b.a> r3 = com.bytedance.android.annie.c.fragment.AnnieFragment.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
                com.bytedance.android.annie.c.b.a r0 = (com.bytedance.android.annie.c.fragment.AnnieFragment) r0
                if (r0 == 0) goto L5f
                boolean r0 = r0.m()
                goto L60
            L5f:
                r0 = 0
            L60:
                if (r0 == 0) goto L63
            L62:
                r1 = 1
            L63:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.c.dialog.BaseDialogFragment.e.a():boolean");
        }

        public boolean a(int i) {
            Object f;
            int dip2Px;
            try {
                o.a aVar = o.a;
                BaseHybridParamVo f1259b = this.f1266b.getF1259b();
                if (f1259b == null) {
                    l.a();
                }
                if (f1259b.getPullDownHeight() == 0) {
                    FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(((Dialog) ZeusTransformUtils.preCheckCast(this.f1265a, Dialog.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.realHybridContainer, "id", "realHybridContainer")), FrameLayout.class, "com.byted.broadcast.lite");
                    l.b(frameLayout, "realHybridContainer");
                    dip2Px = frameLayout.getHeight();
                } else {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f1265a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (this.f1266b.getF1259b() == null) {
                        l.a();
                    }
                    dip2Px = (int) UIUtils.dip2Px(context, r2.getPullDownHeight());
                }
                f = o.f(Boolean.valueOf(i > ResUtil.f1589a.a() - dip2Px));
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            if (o.a(f)) {
                return ((Boolean) ZeusTransformUtils.preCheckCast(f, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
            if (o.c(f) != null) {
                return g.-CC.$default$a(this, i);
            }
            return g.-CC.$default$a(this, i);
        }
    }

    private final void x() {
        Dialog dialog = getDialog();
        if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.pannel.d.class)) {
            dialog = null;
        }
        com.bytedance.android.livesdk.pannel.d dVar = (com.bytedance.android.livesdk.pannel.d) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.pannel.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a((com.bytedance.android.livesdk.pannel.g) ZeusTransformUtils.preCheckCast(new e(dVar, this), com.bytedance.android.livesdk.pannel.g.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/annie/container/dialog/BaseDialogFragment$bindPullUpProcessor$1", "Lcom/bytedance/android/livesdk/pannel/SheetPullUpProcessor;", "disableNestedChildScroll", "", "enablePullUp", "enableToFull", "enableToHalf", "inIgnoreArea", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "isWebViewReachTop", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements com.bytedance.android.livesdk.pannel.f {
        d() {
        }

        public boolean a() {
            PopupHybridParamVo f1258a;
            return (AnnieEnv.f1249c.e().getF980b() || (f1258a = BaseDialogFragment.this.getF1258a()) == null || !f1258a.getEnablePullUp()) ? false : true;
        }

        public boolean b() {
            return BaseDialogFragment.this.g;
        }

        public boolean c() {
            return BaseDialogFragment.this.h;
        }

        public boolean d() {
            return BaseDialogFragment.this.i;
        }

        public boolean a(MotionEvent motionEvent) {
            l.d(motionEvent, NotificationCompat.CATEGORY_EVENT);
            HybridFragment d = BaseDialogFragment.this.getD();
            if (!ZeusTransformUtils.instanceOf(d, AnnieFragment.class)) {
                d = null;
            }
            AnnieFragment annieFragment = (AnnieFragment) ZeusTransformUtils.preCheckCast(d, AnnieFragment.class, "com.byted.broadcast.lite");
            if (annieFragment != null) {
                return annieFragment.a(motionEvent);
            }
            return false;
        }

        public boolean e() {
            PopupHybridParamVo f1258a = BaseDialogFragment.this.getF1258a();
            return f1258a != null && f1258a.getB();
        }
    }

    private final void y() {
        Dialog dialog = getDialog();
        if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.pannel.d.class)) {
            dialog = null;
        }
        com.bytedance.android.livesdk.pannel.d dVar = (com.bytedance.android.livesdk.pannel.d) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.pannel.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a((com.bytedance.android.livesdk.pannel.f) ZeusTransformUtils.preCheckCast(new d(), com.bytedance.android.livesdk.pannel.f.class, "com.byted.broadcast.lite"));
        }
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo == null || !popupHybridParamVo.getEnablePullUp()) {
            return;
        }
        f(1);
    }

    private final boolean z() {
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo == null) {
            return true;
        }
        if (popupHybridParamVo == null) {
            l.a();
        }
        boolean z = (popupHybridParamVo.getGravity() & 80) == 80;
        PopupHybridParamVo popupHybridParamVo2 = this.f1258a;
        if (popupHybridParamVo2 == null) {
            l.a();
        }
        if (!popupHybridParamVo2.getShowDim()) {
            return true;
        }
        if (z) {
            PopupHybridParamVo popupHybridParamVo3 = this.f1258a;
            if (popupHybridParamVo3 == null) {
                l.a();
            }
            if (!popupHybridParamVo3.getShowDimForce()) {
                return true;
            }
        }
        return false;
    }

    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/annie/container/dialog/BaseDialogFragment$setCloseAlpha$sheetCallback$1", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$SheetCallback;", "onSlide", "", "bottomSheet", "Landroid/view/View;", "slideOffset", "", "onStateChanged", "newState", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements SheetBaseBehavior.b {
        h() {
        }

        public void a(View view, int i) {
            l.d(view, "bottomSheet");
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BaseDialogFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BaseDialogFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity == null) {
                l.a();
            }
            l.b(fragmentActivity, "activity!!");
            Window window = fragmentActivity.getWindow();
            if (window == null || Build.VERSION.SDK_INT < 21) {
                return;
            }
            HybridFragment d = BaseDialogFragment.this.getD();
            if (!ZeusTransformUtils.instanceOf(d, AnnieFragment.class)) {
                d = null;
            }
            AnnieFragment annieFragment = (AnnieFragment) ZeusTransformUtils.preCheckCast(d, AnnieFragment.class, "com.byted.broadcast.lite");
            if (annieFragment != null) {
                annieFragment.a(i);
            }
            if (i == 1) {
                if (window.getStatusBarColor() != BaseDialogFragment.this.getE()) {
                    window.setStatusBarColor(BaseDialogFragment.this.getE());
                }
            } else {
                if (i != 3) {
                    if (i == 4) {
                        BaseDialogFragment.this.f(1);
                        return;
                    } else {
                        if (i != 5) {
                            return;
                        }
                        BaseDialogFragment.this.f(3);
                        return;
                    }
                }
                BaseDialogFragment.this.f(2);
                PopupHybridParamVo f1258a = BaseDialogFragment.this.getF1258a();
                if (f1258a == null || f1258a.getU()) {
                    return;
                }
                window.setStatusBarColor(BaseDialogFragment.this.getF());
            }
        }

        public void a(View view, float f) {
            l.d(view, "bottomSheet");
            HybridFragment d = BaseDialogFragment.this.getD();
            if (!ZeusTransformUtils.instanceOf(d, AnnieFragment.class)) {
                d = null;
            }
            AnnieFragment annieFragment = (AnnieFragment) ZeusTransformUtils.preCheckCast(d, AnnieFragment.class, "com.byted.broadcast.lite");
            if (annieFragment != null) {
                annieFragment.a(view, f);
            }
        }
    }

    private final void a(Dialog dialog) {
        SheetBaseBehavior.b bVar = (SheetBaseBehavior.b) ZeusTransformUtils.preCheckCast(new h(), SheetBaseBehavior.b.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.pannel.d.class)) {
            dialog = null;
        }
        com.bytedance.android.livesdk.pannel.d dVar = (com.bytedance.android.livesdk.pannel.d) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.pannel.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, i);
            a("H5_halfFullStatusChange", (String) jSONObject);
        } catch (JSONException unused) {
        }
    }

    private final void A() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Bundle a2 = HybridParamHelper.a(arguments);
            if (a2 == null) {
                l.a();
            }
            b(a2);
            l.b(arguments, "it");
            a(arguments);
        }
    }

    private final void b(Bundle bundle) {
        PopupHybridParamVo popupHybridParamVo = (PopupHybridParamVo) ZeusTransformUtils.preCheckCast(bundle.getParcelable("hybrid_pop_vo"), PopupHybridParamVo.class, "com.byted.broadcast.lite");
        this.f1258a = popupHybridParamVo;
        if (popupHybridParamVo != null) {
            this.f1259b = popupHybridParamVo.getCommonHybridParam();
            this.f1260c = popupHybridParamVo.getLynxHybridParamVo();
        }
    }

    private final void B() {
        C();
        D();
        y();
        x();
    }

    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/annie/container/dialog/BaseDialogFragment$bindCloseEvent$1", "Lcom/bytedance/android/livesdk/pannel/SheetOutsideListener;", "onOutsideClick", "", "canDismiss", "", "onOutsideClickWithCloseType", "cancelable", "closeType", "Lcom/bytedance/android/livesdk/pannel/CloseType;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements com.bytedance.android.livesdk.pannel.e {
        public void a(boolean z) {
        }

        b() {
        }

        public void a(boolean z, com.bytedance.android.livesdk.pannel.b bVar) {
            l.d(bVar, "closeType");
            if (z) {
                return;
            }
            BaseDialogFragment.this.a("H5_tapWebMaskView", (String) new JSONObject());
            BaseDialogFragment.this.a(bVar);
        }
    }

    private final void C() {
        Dialog dialog = getDialog();
        if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.pannel.d.class)) {
            dialog = null;
        }
        com.bytedance.android.livesdk.pannel.d dVar = (com.bytedance.android.livesdk.pannel.d) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.pannel.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a((com.bytedance.android.livesdk.pannel.e) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.android.livesdk.pannel.e.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (BaseDialogFragment.this.isCancelable()) {
                Dialog dialog = BaseDialogFragment.this.getDialog();
                if (dialog != null) {
                    dialog.cancel();
                    return;
                }
                return;
            }
            BaseDialogFragment.this.a("H5_tapWebMaskView", (String) new JSONObject());
            BaseDialogFragment.this.a(com.bytedance.android.livesdk.pannel.b.c);
        }
    }

    private final void D() {
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.hybridContainer, "id", "hybridContainer")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public IHybridComponent g() {
        return (IHybridComponent) ZeusTransformUtils.preCheckCast(this.d, IHybridComponent.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void a(boolean z) {
        this.g = z;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void b(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void c(boolean z) {
        PopupHybridParamVo popupHybridParamVo = this.f1258a;
        if (popupHybridParamVo == null || !popupHybridParamVo.getEnablePullUp()) {
            return;
        }
        HybridFragment hybridFragment = this.d;
        if (!ZeusTransformUtils.instanceOf(hybridFragment, AnnieFragment.class)) {
            hybridFragment = null;
        }
        AnnieFragment annieFragment = (AnnieFragment) ZeusTransformUtils.preCheckCast(hybridFragment, AnnieFragment.class, "com.byted.broadcast.lite");
        if (annieFragment != null) {
            annieFragment.c(z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void a(HybridDialog.a aVar) {
        HybridDialog.a aVar2 = (HybridDialog.a) ZeusTransformUtils.wrapperContextForParams(aVar, HybridDialog.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "listener");
        this.j.add(aVar2);
    }

    public final void a(String str, int i, int i2, int i3, int i4, BaseHybridParamVo.b bVar) {
        PopupHybridParamVo popupHybridParamVo;
        l.d(bVar, "type");
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            l.b(dialog, "dialog");
            if (dialog.getWindow() == null) {
                return;
            }
            getDialog().show();
            Dialog dialog2 = getDialog();
            l.b(dialog2, "dialog");
            Window window = dialog2.getWindow();
            if (window != null) {
                window.clearFlags(32);
                if (z()) {
                    window.clearFlags(6);
                    window.setDimAmount(0.0f);
                } else {
                    window.getAttributes().dimAmount = 0.6f;
                }
            }
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || (popupHybridParamVo = this.f1258a) == null) {
                return;
            }
            boolean z = false;
            if (bVar != BaseHybridParamVo.b.LYNX) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                if ((charSequence == null || n.a(charSequence)) || !l.a(str, E())) {
                    return;
                }
            }
            if (popupHybridParamVo.getUseBottomClose()) {
                i2 += 48;
            }
            e(i3);
            if (!OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"))) {
                a(i, i2, popupHybridParamVo.getGravity());
            }
            if (i4 == 1 || (AnnieEnv.f1249c.e().getF980b() && !AnnieEnv.f1249c.e().getF979a())) {
                z = true;
            }
            d(z);
        }
    }

    private final String E() {
        HybridFragment hybridFragment = this.d;
        View hybridView = hybridFragment != null ? hybridFragment.getHybridView() : null;
        if (!ZeusTransformUtils.instanceOf(hybridView, WebView.class)) {
            hybridView = null;
        }
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(hybridView, WebView.class, "com.byted.broadcast.lite");
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    private final boolean g(int i) {
        return (i & 80) == 80 && !OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
    }

    public final void e(boolean z) {
        BaseHybridParamVo baseHybridParamVo = this.f1259b;
        if (baseHybridParamVo != null) {
            baseHybridParamVo.b(z);
        }
    }

    public final void d(int i) {
        BaseHybridParamVo baseHybridParamVo = this.f1259b;
        if (baseHybridParamVo != null) {
            baseHybridParamVo.a(i);
        }
    }

    private final boolean F() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return false;
        }
        if (context != null) {
            boolean a2 = OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
            if (q() && !a2 && !AnnieEnv.f1249c.e().getF980b()) {
                return true;
            }
            com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.T;
            l.b(dVar, "AnnieConfigSettingKeys.H…D_LANDSCAPE_IS_FULLSCREEN");
            Boolean a3 = dVar.a();
            l.b(a3, "AnnieConfigSettingKeys.H…SCAPE_IS_FULLSCREEN.value");
            return ((Boolean) ZeusTransformUtils.preCheckCast(a3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && a2;
        }
        throw new u("null cannot be cast to non-null type android.app.Activity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.pannel.b bVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", bVar.a());
        a("containerShouldClose", (String) jSONObject);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0098, code lost:
    
        if (r0 != null) goto L23;
     */
    @Override // androidx.fragment.app.DialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.Dialog onCreateDialog(android.os.Bundle r8) {
        /*
            r7 = this;
            com.bytedance.android.annie.c r0 = com.bytedance.android.annie.AnnieEnv.f1249c
            boolean r0 = r0.j()
            if (r0 != 0) goto L13
            android.app.Dialog r8 = super.onCreateDialog(r8)
            java.lang.String r0 = "super.onCreateDialog(savedInstanceState)"
            kotlin.jvm.internal.l.b(r8, r0)
            return r8
        L13:
            android.content.Context r0 = r7.getContext()
            java.lang.String r1 = "com.byted.broadcast.lite"
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r2 = 1
            if (r0 == 0) goto L9b
            com.bytedance.android.annie.i.c.f r3 = r7.f1258a
            if (r3 == 0) goto L6c
            com.bytedance.android.annie.i.c.d r3 = r3.getLynxHybridParamVo()
            if (r3 == 0) goto L6c
            boolean r3 = r3.getAbandonCoordinate()
            if (r3 != r2) goto L6c
            com.bytedance.android.annie.c r3 = com.bytedance.android.annie.AnnieEnv.f1249c
            com.bytedance.android.annie.b.c r3 = r3.e()
            boolean r3 = r3.getF980b()
            if (r3 != 0) goto L6c
            android.app.Dialog r0 = super.onCreateDialog(r8)
            java.lang.String r3 = "this"
            kotlin.jvm.internal.l.b(r0, r3)
            android.view.Window r3 = r0.getWindow()
            if (r3 == 0) goto L98
            android.graphics.drawable.ColorDrawable r4 = new android.graphics.drawable.ColorDrawable
            r5 = 0
            r4.<init>(r5)
            java.lang.Class<android.graphics.drawable.Drawable> r5 = android.graphics.drawable.Drawable.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            r3.setBackgroundDrawable(r1)
            r1 = 65792(0x10100, float:9.2194E-41)
            r3.addFlags(r1)
            goto L98
        L6c:
            com.bytedance.android.annie.d.a r3 = new com.bytedance.android.annie.d.a
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.b(r0, r4)
            java.lang.Class<android.app.Activity> r4 = android.app.Activity.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)
            android.app.Activity r4 = (android.app.Activity) r4
            boolean r4 = com.bytedance.android.annie.util.OrientationUtils.a(r4)
            com.bytedance.android.annie.c r5 = com.bytedance.android.annie.AnnieEnv.f1249c
            com.bytedance.android.annie.b.c r5 = r5.e()
            boolean r5 = r5.getF980b()
            boolean r6 = r7.F()
            r3.<init>(r0, r4, r5, r6)
            java.lang.Class<android.app.Dialog> r0 = android.app.Dialog.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            android.app.Dialog r0 = (android.app.Dialog) r0
        L98:
            if (r0 == 0) goto L9b
            goto L9f
        L9b:
            android.app.Dialog r0 = super.onCreateDialog(r8)
        L9f:
            java.lang.String r8 = "context?.let {\n         …ialog(savedInstanceState)"
            kotlin.jvm.internal.l.b(r0, r8)
            com.bytedance.android.annie.i.c.f r8 = r7.f1258a
            if (r8 == 0) goto Lac
            boolean r2 = r8.getCanceledOnTouchOutside()
        Lac:
            r7.a(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.c.dialog.BaseDialogFragment.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    private final void G() {
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (l.a(this.k, true) && window != null) {
            this.k = false;
            PopupHybridParamVo popupHybridParamVo = this.f1258a;
            if (popupHybridParamVo != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (popupHybridParamVo.getNeedAnimation()) {
                    if (ZeusTransformUtils.getResources(ResUtil.f1589a, "com.byted.broadcast.lite").getConfiguration().orientation == 2) {
                        attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.annie_dialog_no_enter_anim_horizontal, "style", "annie_dialog_no_enter_anim_horizontal");
                    } else {
                        PopupHybridParamVo popupHybridParamVo2 = this.f1258a;
                        if (popupHybridParamVo2 == null) {
                            l.a();
                        }
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(popupHybridParamVo2.getI(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("right", CharSequence.class, "com.byted.broadcast.lite"))) {
                            attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.annie_dialog_no_enter_anim_horizontal, "style", "annie_dialog_no_enter_anim_horizontal");
                        } else {
                            attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.annie_dialog_no_enter_anim_vertical, "style", "annie_dialog_no_enter_anim_vertical");
                        }
                    }
                }
                window.setAttributes(attributes);
            }
        }
        if (this.k == null) {
            this.k = true;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (AnnieEnv.f1249c.j()) {
            com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.J;
            l.b(dVar, "AnnieConfigSettingKeys.ENABLE_FIX_TRANSITION_ANIM");
            Boolean a2 = dVar.a();
            l.b(a2, "AnnieConfigSettingKeys.E…FIX_TRANSITION_ANIM.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                G();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!AnnieEnv.f1249c.j()) {
        }
    }
}
