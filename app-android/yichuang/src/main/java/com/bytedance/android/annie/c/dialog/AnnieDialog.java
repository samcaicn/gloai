package com.bytedance.android.annie.c.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.AnnieInner;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.bridge.method.InnerMethodCollection;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.annie.config.DynamicConfigProvider;
import com.bytedance.android.annie.monitor.MonitorProxy;
import com.bytedance.android.annie.param.AnnieSchemeHelper;
import com.bytedance.android.annie.scheme.helper.c;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.LynxHybridParamVo;
import com.bytedance.android.annie.scheme.vo.PopupHybridParamVo;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.setting.d;
import com.bytedance.android.annie.util.OrientationUtils;
import com.bytedance.android.annie.util.ResUtil;
import com.bytedance.android.annie.util.ScreenUtils;
import com.bytedance.android.latch.Latch;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: AnnieDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010'\u001a\u00020\u000bH\u0016J\u0010\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\"H\u0016J\u0010\u0010-\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0002H\u0016J\u0010\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\bJ\u0016\u00102\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u00103\u001a\u00020\u000bH\u0002J\b\u00104\u001a\u00020\u000bH\u0016J\b\u00105\u001a\u00020\u000bH\u0002J \u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u00109\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/annie/container/dialog/AnnieDialog;", "Lcom/bytedance/android/annie/container/dialog/BaseDialogFragment;", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "()V", "mCommonLifecycle", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "mJSBridgeListener", "mLatchProcess", "Lcom/bytedance/android/latch/Latch$Process;", "mOnDestroyCallback", "Lkotlin/Function0;", "", "mOriginalScheme", "", "mUrl", "adjustLandscapeParam", "screenHeight", "", "checkIsValidDialog", "createCommonLifecycleProxy", "commonLifecycle", "getAnnieFragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "popupHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/PopupHybridParamVo;", "getOrientation", "hideNavigation", "window", "Landroid/view/Window;", "landscapeNavigationSetting", "dialog", "Landroid/app/Dialog;", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "onDestroy", "onJSBridgeCreated", "manager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "parseBusinessArguments", "bundle", "setCommonLifecycle", "setJSBridgeListener", "listener", "setLatchProcess", "latchProcess", "setOnDestroyCallback", "updatePullDownClose", "updateVoParamsByCustom", "updateVoSizeParam", "isLandscape", "", "screenWidth", "updateVoSizeParamOnPad", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieDialog extends BaseDialogFragment implements IHybridComponent.c {

    /* renamed from: a, reason: collision with root package name */
    private String f1250a;

    /* renamed from: b, reason: collision with root package name */
    private String f1251b;

    /* renamed from: c, reason: collision with root package name */
    private ICommonLifecycle f1252c;
    private Latch.d d;
    private Function0<ab> e;
    private IHybridComponent.c f;
    private HashMap g;

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment
    public View a(int i) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment
    public void j() {
        HashMap hashMap = this.g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        j();
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String str;
        String fallbackSchema;
        if (this.f1252c == null && AnnieEnv.f1249c.j()) {
            ICommonLifecycle iCommonLifecycle = (ICommonLifecycle) ZeusTransformUtils.preCheckCast(new MonitorProxy(null), ICommonLifecycle.class, "com.byted.broadcast.lite");
            this.f1252c = iCommonLifecycle;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.a();
            }
            ICommonLifecycle iCommonLifecycle2 = this.f1252c;
            if (iCommonLifecycle2 != null) {
                BaseHybridParamVo l = getF1259b();
                String str2 = "";
                if (l == null || (str = l.getOriginSchema()) == null) {
                    str = "";
                }
                LynxHybridParamVo m = getF1260c();
                if (m != null && (fallbackSchema = m.getFallbackSchema()) != null) {
                    str2 = fallbackSchema;
                }
                iCommonLifecycle2.a(str, str2, false);
            }
        }
        super.onCreate(savedInstanceState);
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment
    public void a(Bundle bundle) {
        l.d(bundle, "bundle");
        this.f1250a = bundle.getString("url");
        this.f1251b = bundle.getString("original_scheme");
    }

    private final void s() {
        String url;
        BaseHybridParamVo l;
        BaseHybridParamVo l2 = getF1259b();
        if (l2 == null || (url = l2.getUrl()) == null || !DialogHelper.a(url) || (l = getF1259b()) == null) {
            return;
        }
        l.b(true);
    }

    private final void e(int i) {
        PopupHybridParamVo k = getF1258a();
        if (k != null) {
            if (OrientationUtils.f1588a.b(t())) {
                if (!k.getLandScapeCustomHeight()) {
                    k.c(8);
                    k.b((int) ResUtil.f1589a.a(i - (k.getMargin() * 2)));
                    k.a(300);
                }
                if (!k.getLandScapeCustomGravity()) {
                    k.h(GravityCompat.END);
                } else if (k.getGravity() == 80) {
                    k.h(8388693);
                }
                if (k.getHorizontalWidth() > 0) {
                    k.a(k.getHorizontalWidth());
                }
                if (k.getHorizontalHeight() > 0) {
                    k.b(k.getHorizontalHeight());
                }
                if (k.getE() > 0) {
                    k.b((int) ResUtil.f1589a.a((ResUtil.f1589a.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) * k.getE()) / 100));
                }
                k.a(false);
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context != null) {
                    ScreenUtils screenUtils = ScreenUtils.f1597a;
                    l.b(context, "context");
                    if (screenUtils.b(context)) {
                        k.m(ScreenUtils.f1597a.d(context));
                        return;
                    }
                    return;
                }
                return;
            }
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context2 != null) {
                ScreenUtils screenUtils2 = ScreenUtils.f1597a;
                l.b(context2, "context");
                if (screenUtils2.b(context2)) {
                    k.n(ScreenUtils.f1597a.d(context2));
                }
            }
        }
    }

    private final void a(boolean z, int i, int i2) {
        Map<String, Object> a2;
        FragmentActivity fragmentActivity;
        Window window;
        e(i2);
        if (Build.VERSION.SDK_INT >= 21 && (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null && (window = fragmentActivity.getWindow()) != null) {
            b(window.getStatusBarColor());
        }
        PopupHybridParamVo k = getF1258a();
        if (k != null) {
            d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.A;
            l.b(dVar, "AnnieConfigSettingKeys.ENABLE_FIX_SCREEN_WIDTH");
            Boolean a3 = dVar.a();
            l.b(a3, "AnnieConfigSettingKeys.E…LE_FIX_SCREEN_WIDTH.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(a3, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                k.a(RangesKt.coerceAtMost(k.getWidth(), (int) ResUtil.f1589a.a(i)));
            }
            if (k.getRateHeight() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z) {
                k.b((int) ResUtil.f1589a.a((int) ((k.getRateHeight() * i) / 375.0d)));
            }
            if (z && k.getHeight() > i2) {
                k.b((int) ResUtil.f1589a.a(i2 - (k.getMargin() * 2)));
            }
            if ((!z || !k.getLandScapeCustomHeight()) && k.getGravity() == 80) {
                int i3 = (int) (i2 * 0.85f);
                if (k.getHeight() > ResUtil.f1589a.a(i3)) {
                    k.b((int) ResUtil.f1589a.a(i3));
                }
            }
            if (k.getHeight() + k.getH() >= ((int) ResUtil.f1589a.a(i2))) {
                k.b(k.getHeight() - k.getH());
            }
            if (k.getHeightPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z) {
                k.b((int) ResUtil.f1589a.a((int) (i2 * (k.getHeightPercent() / 100.0f))));
            }
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z && k.getHeight() > i2) {
                k.b((int) ResUtil.f1589a.a(i2));
            }
            if (q()) {
                k.b((int) ResUtil.f1589a.a(ResUtil.f1589a.a((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).heightPixels - ScreenUtils.f1597a.d((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))));
            }
            if (k.getWidthPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z) {
                k.a((int) ResUtil.f1589a.a((int) (i * (k.getWidthPercent() / 100.0f))));
            }
            if (k.getLandScapeCustomWidth() && z) {
                k.a((int) ResUtil.f1589a.a(i2 + k.getMargin()));
            }
            BaseHybridParamVo l = getF1259b();
            if (l != null) {
                if (l.getHybridType().ordinal() != BaseHybridParamVo.b.LYNX.ordinal() && k.getHeight() <= 0) {
                    k.b(450);
                }
                if (l.getHybridType().ordinal() != BaseHybridParamVo.b.LYNX.ordinal() && k.getWidth() <= 0) {
                    k.a(300);
                }
            }
            if (k.getUseBottomClose()) {
                k.b(k.getHeight() + 48);
            }
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && k.getEnablePullUp()) {
                k.b(((int) ResUtil.f1589a.a(ScreenUtils.f1597a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")))) + 2);
                if (k.getT() > 0) {
                    k.k((int) ResUtil.f1589a.a((int) (ScreenUtils.f1597a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * (1 - RangesKt.coerceAtMost(k.getT() / 100.0f, 1.0f)))));
                }
                c(c.a(StringUtils.isEmpty(k.getUpStatusBarBgColor()) ? "#181C2D" : k.getUpStatusBarBgColor(), 0));
            }
            if (k.getD() == 1 && !OrientationUtils.f1588a.a()) {
                DynamicConfigProvider n = AnnieEnv.f1249c.a().getN();
                Object obj = (n == null || (a2 = n.a()) == null) ? null : a2.get("height_behind_player_widget");
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj, Integer.class) ? obj : null, Integer.class, "com.byted.broadcast.lite");
                if (num != null) {
                    ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
                    k.b((int) (ResUtil.f1589a.a(num.intValue()) + 0.5d));
                    k.d(0);
                    k.e(0);
                }
            }
            if (k.getRadius() < 0) {
                k.c(0);
            }
            if (k.getRadiusTopLeft() < 0) {
                k.d(0);
            }
            if (k.getRadiusTopRight() < 0) {
                k.e(0);
            }
            if (k.getRadiusBottomRight() < 0) {
                k.f(0);
            }
            if (k.getRadiusBottomLeft() < 0) {
                k.g(0);
            }
        }
    }

    private final int t() {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            return fragmentActivity.getRequestedOrientation();
        }
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0106, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void u() {
        /*
            r7 = this;
            android.content.Context r0 = r7.getContext()
            java.lang.String r1 = "com.byted.broadcast.lite"
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L4e
            com.bytedance.android.annie.service.r.d<java.lang.Boolean> r2 = com.bytedance.android.annie.service.setting.a.A
            java.lang.String r3 = "AnnieConfigSettingKeys.ENABLE_FIX_SCREEN_WIDTH"
            kotlin.jvm.internal.l.b(r2, r3)
            java.lang.Object r2 = r2.a()
            java.lang.String r3 = "AnnieConfigSettingKeys.E…LE_FIX_SCREEN_WIDTH.value"
            kotlin.jvm.internal.l.b(r2, r3)
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L47
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.b(r0, r2)
            android.content.res.Resources r0 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r0, r1)
            java.lang.String r2 = "it.resources"
            kotlin.jvm.internal.l.b(r0, r2)
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            goto L54
        L47:
            com.bytedance.android.annie.j.l r0 = com.bytedance.android.annie.util.ResUtil.f1589a
            int r0 = r0.b()
            goto L54
        L4e:
            com.bytedance.android.annie.j.l r0 = com.bytedance.android.annie.util.ResUtil.f1589a
            int r0 = r0.b()
        L54:
            com.bytedance.android.annie.j.l r2 = com.bytedance.android.annie.util.ResUtil.f1589a
            androidx.fragment.app.FragmentActivity r3 = r7.getActivity()
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            java.lang.Class<androidx.fragment.app.FragmentActivity> r4 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.content.Context r3 = (android.content.Context) r3
            android.util.DisplayMetrics r2 = r2.a(r3)
            int r2 = r2.heightPixels
            com.bytedance.android.annie.j.o r3 = com.bytedance.android.annie.util.ScreenUtils.f1597a
            androidx.fragment.app.FragmentActivity r4 = r7.getActivity()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<androidx.fragment.app.FragmentActivity> r5 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.content.Context r4 = (android.content.Context) r4
            int r3 = r3.d(r4)
            int r3 = r2 - r3
            com.bytedance.android.annie.c r4 = com.bytedance.android.annie.AnnieEnv.f1249c
            com.bytedance.android.annie.b.c r4 = r4.e()
            boolean r4 = r4.getF980b()
            if (r4 == 0) goto Lc3
            com.bytedance.android.annie.c r4 = com.bytedance.android.annie.AnnieEnv.f1249c
            com.bytedance.android.annie.b.c r4 = r4.e()
            boolean r4 = r4.getF979a()
            if (r4 != 0) goto Lc3
            com.bytedance.android.annie.j.k r1 = com.bytedance.android.annie.util.OrientationUtils.f1588a
            int r2 = r7.t()
            boolean r1 = r1.b(r2)
            r2 = 0
            if (r1 == 0) goto Lbf
            if (r0 >= r3) goto Lbf
            r7.a(r2, r3, r0)
            goto L10d
        Lbf:
            r7.a(r2, r0, r3)
            goto L10d
        Lc3:
            android.content.Context r4 = r7.getContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.app.Activity> r5 = android.app.Activity.class
            boolean r5 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r5)
            if (r5 != 0) goto Ldc
            r4 = 0
        Ldc:
            java.lang.Class<android.app.Activity> r5 = android.app.Activity.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.app.Activity r4 = (android.app.Activity) r4
            boolean r4 = com.bytedance.android.annie.util.OrientationUtils.a(r4)
            if (r4 == 0) goto L109
            com.bytedance.android.annie.service.r.d<java.lang.Boolean> r5 = com.bytedance.android.annie.service.setting.a.W
            java.lang.String r6 = "AnnieConfigSettingKeys.H…ID_FIX_HORI_SCREEN_HEIGHT"
            kotlin.jvm.internal.l.b(r5, r6)
            java.lang.Object r5 = r5.a()
            java.lang.String r6 = "AnnieConfigSettingKeys.H…_HORI_SCREEN_HEIGHT.value"
            kotlin.jvm.internal.l.b(r5, r6)
            java.lang.Class<java.lang.Boolean> r6 = java.lang.Boolean.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L109
            goto L10a
        L109:
            r2 = r3
        L10a:
            r7.a(r4, r0, r2)
        L10d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.c.dialog.AnnieDialog.u():void");
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment
    public void h() {
        s();
        u();
        v();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        l.d(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        v();
        PopupHybridParamVo k = getF1258a();
        if (k == null || getDialog() == null) {
            return;
        }
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        a(dialog, k.getWidth(), k.getHeight(), k.getGravity());
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(IHybridComponent.c cVar) {
        IHybridComponent.c cVar2 = (IHybridComponent.c) ZeusTransformUtils.wrapperContextForParams(cVar, IHybridComponent.c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "listener");
        this.f = cVar2;
        HybridFragment n = getD();
        if (n != null) {
            n.setJSBridgeListener(cVar2);
        }
    }

    private final void v() {
        PopupHybridParamVo k;
        int i;
        if (!AnnieEnv.f1249c.e().getF980b() || AnnieEnv.f1249c.e().getF979a() || (k = getF1258a()) == null) {
            return;
        }
        double height = k.getHeight() * (375.0d / k.getWidth());
        k.a(375);
        if (!k.getLandScapeCustomHeight()) {
            if (0 >= height || height >= 480) {
                i = OrientationUtils.f1588a.a() ? -1 : 700;
            } else {
                i = (int) height;
            }
            k.b(i);
        }
        k.j(0);
        k.i(0);
        k.a("right");
    }

    public final void a(ICommonLifecycle iCommonLifecycle) {
        this.f1252c = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
    }

    public final void a(Latch.d dVar) {
        this.d = (Latch.d) ZeusTransformUtils.wrapperContextForParams(dVar, Latch.d.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment
    public void i() {
        PopupHybridParamVo k;
        if (!r() && (k = getF1258a()) != null && k.getCanceledOnTouchOutside()) {
            d(true);
        } else {
            getDialog().hide();
        }
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment
    public HybridFragment a(PopupHybridParamVo popupHybridParamVo) {
        l.d(popupHybridParamVo, "popupHybridParamVo");
        AnnieFragment a2 = AnnieInner.a();
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_common_vo", (Parcelable) ZeusTransformUtils.preCheckCast(AnnieSchemeHelper.a(popupHybridParamVo, q()), Parcelable.class, "com.byted.broadcast.lite"));
        a2.setArguments(bundle);
        a2.setJSBridgeListener((IHybridComponent.c) ZeusTransformUtils.preCheckCast(this, IHybridComponent.c.class, "com.byted.broadcast.lite"));
        ICommonLifecycle iCommonLifecycle = this.f1252c;
        if (iCommonLifecycle != null) {
            a2.a(b(iCommonLifecycle));
        }
        a2.a(this.d);
        return (HybridFragment) ZeusTransformUtils.preCheckCast(a2, HybridFragment.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Function0<ab> function0 = this.e;
        if (function0 != null) {
        }
    }

    @Override // com.bytedance.android.annie.c.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            if (OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"))) {
                a(dialog);
            }
        }
    }

    private final void a(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window != null) {
            window.addFlags(8);
            a(window);
            window.setType(1000);
        }
        dialog.setOnShowListener((DialogInterface.OnShowListener) ZeusTransformUtils.preCheckCast(new b(dialog), DialogInterface.OnShowListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onShow"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements DialogInterface.OnShowListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Dialog f1257b;

        b(Dialog dialog) {
            this.f1257b = dialog;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            Window window = this.f1257b.getWindow();
            if (window != null) {
                window.clearFlags(8);
                AnnieDialog.this.a(window);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Window window) {
        if (Build.VERSION.SDK_INT >= 19) {
            View decorView = window.getDecorView();
            l.b(decorView, "window.decorView");
            decorView.setSystemUiVisibility(5894);
        }
    }

    /* compiled from: AnnieDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000Y\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0001J\u0011\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0096\u0001J\t\u0010\f\u001a\u00020\u0003H\u0096\u0001J\t\u0010\r\u001a\u00020\u0003H\u0096\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u0096\u0001J7\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0096\u0001J\u0011\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0096\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u0096\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u0096\u0001J#\u0010\u001c\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tH\u0096\u0001J\t\u0010 \u001a\u00020\u0003H\u0096\u0001J\t\u0010!\u001a\u00020\u0003H\u0096\u0001J\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0$H\u0096\u0001J\t\u0010%\u001a\u00020\u0003H\u0096\u0001J\t\u0010&\u001a\u00020\u0003H\u0096\u0001J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tH\u0016J\t\u0010(\u001a\u00020\u0003H\u0096\u0001J\u0015\u0010)\u001a\u00020\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+H\u0096\u0001J\t\u0010,\u001a\u00020\u0003H\u0096\u0001J\u0019\u0010-\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tH\u0096\u0001J\t\u0010.\u001a\u00020\u0003H\u0096\u0001J&\u0010/\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u00100\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u00101\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u00102\u001a\u00020\u0019H\u0016J\u0013\u00103\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0096\u0001J\t\u00104\u001a\u00020\u0003H\u0096\u0001J\t\u00105\u001a\u00020\u0003H\u0096\u0001J\t\u00106\u001a\u00020\u0003H\u0096\u0001J\t\u00107\u001a\u00020\u0003H\u0096\u0001J!\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u0019H\u0096\u0001J\u0011\u0010<\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0019H\u0096\u0001J\u0019\u0010<\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00192\u0006\u0010=\u001a\u00020\tH\u0096\u0001J\t\u0010>\u001a\u00020\u0003H\u0096\u0001J\t\u0010?\u001a\u00020\u0003H\u0096\u0001¨\u0006@"}, d2 = {"com/bytedance/android/annie/container/dialog/AnnieDialog$createCommonLifecycleProxy$1", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "onAttachView", "", "view", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "pageType", "", "onBeforeCreateRenderData", "hybridView", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "url", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "extraParam", "", "", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeOpenContainer", "onCardLoadStart", "onContainerError", "errorCode", "", "errorMessage", "onContainerInitEnd", "onContainerInitStart", "onCreateRenderData", "stateKeys", "", "onEngineLoadEnd", "onEngineLoadStart", "onFallback", "onGlobalPropsInitialized", "onInit", "bundle", "Landroid/os/Bundle;", "onInitialPropsInitialized", "onInnerFallback", "onJsbRegistered", "onLoadFail", "reason", "onLoadStart", "isOffline", "onLoadSuccess", "onLynxEnvInitialized", "onPrepareComponentEnd", "onPrepareComponentStart", "onPrepareInitDataEnd", "onPrepareInitDataStart", "scheme", "fallbackUrl", "isFallback", "onPrepareTemplateEnd", "resFrom", "onPrepareTemplateStart", "onRelease", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements ICommonLifecycle {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AnnieDialog f1253a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ICommonLifecycle f1254b;

        /* renamed from: c, reason: collision with root package name */
        private final /* synthetic */ ICommonLifecycle f1255c;

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a() {
            this.f1255c.a();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(int i, String str) {
            l.d(str, "errorMessage");
            this.f1255c.a(i, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(Bundle bundle) {
            this.f1255c.a(bundle);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view) {
            l.d(view, "hybridView");
            this.f1255c.a(view);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, int i, String str) {
            l.d(str, "errorMessage");
            this.f1255c.a(view, i, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, IHybridComponent.b bVar, String str) {
            l.d(view, "view");
            l.d(bVar, "hybridType");
            this.f1255c.a(view, bVar, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, Set<String> set) {
            Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
            l.d(view, "hybridView");
            l.d(set2, "stateKeys");
            this.f1255c.a(view, set2);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
            Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(str, "url");
            l.d(annieResType, "resType");
            l.d(bVar, "type");
            this.f1255c.a(str, annieResType, bVar, map2);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(String str, String str2, boolean z) {
            l.d(str, "scheme");
            l.d(str2, "fallbackUrl");
            this.f1255c.a(str, str2, z);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(boolean z) {
            this.f1255c.a(z);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(boolean z, String str) {
            l.d(str, "resFrom");
            this.f1255c.a(z, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void b() {
            this.f1255c.b();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void b(View view) {
            this.f1255c.b(view);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void b(boolean z) {
            this.f1255c.b(z);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void c() {
            this.f1255c.c();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void d() {
            this.f1255c.d();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void e() {
            this.f1255c.e();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void f() {
            this.f1255c.f();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void g() {
            this.f1255c.g();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void h() {
            this.f1255c.h();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void i() {
            this.f1255c.i();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void j() {
            this.f1255c.j();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void k() {
            this.f1255c.k();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void l() {
            this.f1255c.l();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void m() {
            this.f1255c.m();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void n() {
            this.f1255c.n();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void o() {
            this.f1255c.o();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void p() {
            this.f1255c.p();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void q() {
            this.f1255c.q();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void r() {
            this.f1255c.r();
        }

        a(AnnieDialog annieDialog, ICommonLifecycle iCommonLifecycle) {
            ICommonLifecycle iCommonLifecycle2 = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
            this.f1253a = annieDialog;
            this.f1254b = iCommonLifecycle2;
            this.f1255c = iCommonLifecycle2;
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public boolean b(int i, String str) {
            l.d(str, "errorMessage");
            boolean b2 = this.f1254b.b(i, str);
            if (b2) {
                this.f1253a.dismissAllowingStateLoss();
            }
            if (this.f1253a.getDialog() != null) {
                this.f1253a.d(true);
            }
            return b2;
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, String str, String str2) {
            this.f1254b.a(view, str, str2);
            if (this.f1253a.getDialog() != null) {
                AnnieDialog annieDialog = this.f1253a;
                PopupHybridParamVo k = annieDialog.getF1258a();
                annieDialog.d(k != null ? k.getCanceledOnTouchOutside() : true);
            }
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, boolean z) {
            this.f1254b.a(view, z);
            if (this.f1253a.getDialog() != null) {
                AnnieDialog annieDialog = this.f1253a;
                PopupHybridParamVo k = annieDialog.getF1258a();
                annieDialog.d(k != null ? k.getCanceledOnTouchOutside() : true);
            }
        }
    }

    private final ICommonLifecycle b(ICommonLifecycle iCommonLifecycle) {
        return (ICommonLifecycle) ZeusTransformUtils.preCheckCast(new a(this, (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite")), ICommonLifecycle.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent.c
    public void a(IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        l.d(iJSBridgeManager2, "manager");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(InnerMethodCollection.b((HybridDialog) ZeusTransformUtils.preCheckCast(this, HybridDialog.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (f) ZeusTransformUtils.preCheckCast(entry.getValue(), glide.class, "com.byted.broadcast.lite"));
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(InnerMethodCollection.a((HybridDialog) ZeusTransformUtils.preCheckCast(this, HybridDialog.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry2.getValue(), e.b.class, "com.byted.broadcast.lite"));
        }
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(JSBridgeService.f1694a.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it3.hasNext()) {
                BaseJSBridgeMethodFactory baseJSBridgeMethodFactory = (BaseJSBridgeMethodFactory) ZeusTransformUtils.preCheckCast(it3.next(), BaseJSBridgeMethodFactory.class, "com.byted.broadcast.lite");
                l.b(fragmentActivity, "activity");
                Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.b((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite"), (HybridDialog) ZeusTransformUtils.preCheckCast(this, HybridDialog.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it4.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry3.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
                }
                Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.a((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite"), (HybridDialog) ZeusTransformUtils.preCheckCast(this, HybridDialog.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it5.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) ZeusTransformUtils.preCheckCast(it5.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry4.getKey(), String.class, "com.byted.broadcast.lite"), (f) ZeusTransformUtils.preCheckCast(entry4.getValue(), glide.class, "com.byted.broadcast.lite"));
                }
            }
        }
        IHybridComponent.c cVar = this.f;
        if (cVar != null) {
            cVar.a(iJSBridgeManager2);
        }
    }
}
