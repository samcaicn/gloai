package com.bytedance.android.live.browser.webview.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.ILynxService;
import com.bytedance.android.live.browser.IRoundRectWebView;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.e;
import com.bytedance.android.live.browser.jsbridge.event.SetPullDownCloseEvent;
import com.bytedance.android.live.browser.jsbridge.event.SetPullDownHeightEvent;
import com.bytedance.android.live.browser.jsbridge.event.WebDialogShowEvent;
import com.bytedance.android.live.browser.jsbridge.event.c;
import com.bytedance.android.live.browser.jsbridge.newmethods.bh;
import com.bytedance.android.live.browser.n;
import com.bytedance.android.live.browser.webview.fragment.a;
import com.bytedance.android.live.browser.webview.view.RoundRectWebView;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.OrientationUtils;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.schema.helper.HybridParamHelper;
import com.bytedance.android.live.schema.helper.b;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.bytedance.android.livesdk.open.utils.ImmersedStatusBarUtils;
import com.bytedance.android.livesdk.utils.bl;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WebDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class r extends BaseWebDialogFragment implements e, a.c, a.e, ILiveWebCommonApi.OnPageLoadListener, IVideoFloatManager.AutoFloatEnable {
    private LynxHybridParamVo A;

    /* renamed from: a, reason: collision with root package name */
    n f3216a;

    /* renamed from: b, reason: collision with root package name */
    LynxCallback f3217b;

    /* renamed from: c, reason: collision with root package name */
    Function0<ab> f3218c;

    @Inject
    H5Service d;

    @Inject
    ILynxService e;

    @Inject
    IJsBridgeService f;
    private View g;
    private ConstraintLayout h;
    private View i;
    private FrameLayout j;
    private ImageView k;
    private a.InterfaceC0096a l;
    private String m;
    private String n;
    private a o;
    private long p;
    private long q;
    private int w;
    private PopupHybridParamVo y;
    private BaseHybridParamVo z;
    private Function1<? super IJsBridgeManager, ab> r = null;
    private boolean s = true;
    private boolean t = true;
    private boolean u = false;
    private int v = ViewCompat.MEASURED_STATE_MASK;
    private String x = "#181C2D";
    private int B = 0;

    public String getRequestPage() {
        return "web_dialog_fragment";
    }

    public boolean isAutoFloatEnable() {
        return true;
    }

    public void onPageReceivedError(int i) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (TTLiveService.getLiveService() == null) {
            com.bytedance.android.live.core.b.a.e("WebDialogFragment", "livesdk not init!");
            dismissAllowingStateLoss();
            return;
        }
        BrowserServiceImpl.INSTANCE.a().c().a(this);
        j();
        if (OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"))) {
            setVertical(false);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (isVertical()) {
                setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_ShowWebDialog, "style", "ttlive_ShowWebDialog"));
            } else {
                setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_ShowNotFloatingWebDialog, "style", "ttlive_ShowNotFloatingWebDialog"));
            }
        }
        if (!TextUtils.isEmpty(this.m)) {
            com.bytedance.android.livesdk.r.a.a().a(this.m);
        }
        k();
        com.bytedance.android.live.core.b.a.c("tag_hybrid_parse", "WebDialogFragment-> onCreate berfor " + this.y.toString());
        this.d.a(this.m, this);
        this.d.a(this);
        c();
    }

    private void c() {
        int b2 = an.b();
        int a2 = an.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
        a(a2);
        a(OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), b2, a2);
    }

    private void a(int i) {
        if (OrientationUtils.b(d())) {
            if (!this.y.getLandScapeCustomHeight()) {
                this.y.c(8);
                PopupHybridParamVo popupHybridParamVo = this.y;
                popupHybridParamVo.b((int) an.e(i - (popupHybridParamVo.getMargin() * 2)));
                this.y.a(300);
            }
            if (!this.y.getLandScapeCustomGravity()) {
                this.y.h(8388693);
            } else if (this.y.getGravity() == 80) {
                this.y.h(8388693);
            }
            if (this.y.getHorizontalWidth() > 0) {
                PopupHybridParamVo popupHybridParamVo2 = this.y;
                popupHybridParamVo2.a(popupHybridParamVo2.getHorizontalWidth());
            }
            if (this.y.getHorizontalHeight() > 0) {
                PopupHybridParamVo popupHybridParamVo3 = this.y;
                popupHybridParamVo3.b(popupHybridParamVo3.getHorizontalHeight());
            }
            this.y.a(false);
        }
    }

    private void a(boolean z, int i, int i2) {
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow() != null && Build.VERSION.SDK_INT >= 21) {
            this.v = ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getStatusBarColor();
        }
        if (this.y.getRateHeight() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z) {
            this.y.b((int) an.e((int) ((r0.getRateHeight() * i) / 375.0d)));
        }
        if (z && this.y.getHeight() > i2) {
            PopupHybridParamVo popupHybridParamVo = this.y;
            popupHybridParamVo.b((int) an.e(i2 - (popupHybridParamVo.getMargin() * 2)));
        }
        if (this.y.getGravity() == 80) {
            int i3 = (int) (i2 * 0.85f);
            if (this.y.getHeight() > an.e(i3)) {
                this.y.b((int) an.e(i3));
            }
        }
        if (this.y.getHeightPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z) {
            this.y.b((int) an.e((int) (i2 * (this.y.getHeightPercent() / 100.0f))));
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z && this.y.getHeight() > i2) {
            this.y.b((int) an.e(i2));
        }
        if (this.y.getWidthPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !z) {
            this.y.a((int) an.e((int) (i * (this.y.getWidthPercent() / 100.0f))));
        }
        if (this.y.getLandScapeCustomWidth() && z) {
            PopupHybridParamVo popupHybridParamVo2 = this.y;
            popupHybridParamVo2.a((int) an.e(popupHybridParamVo2.getMargin() + i2));
        }
        if (this.z.getHybridType().ordinal() != BaseHybridParamVo.b.LYNX.ordinal() && this.y.getHeight() <= 0) {
            this.y.b(450);
        }
        if (this.z.getHybridType().ordinal() != BaseHybridParamVo.b.LYNX.ordinal() && this.y.getWidth() <= 0) {
            this.y.a(300);
        }
        if (this.y.getUseBottomClose()) {
            PopupHybridParamVo popupHybridParamVo3 = this.y;
            popupHybridParamVo3.b(popupHybridParamVo3.getHeight() + 48);
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && this.s && isVertical()) {
            this.y.b((int) an.e(bl.d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) + 2));
            String upStatusBarBgColor = StringUtils.isEmpty(this.y.getUpStatusBarBgColor()) ? this.x : this.y.getUpStatusBarBgColor();
            if (this.y.getA() > 0) {
                this.y.i((int) an.e((int) (bl.d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * (1.0f - (this.y.getA() / 100.0f)))));
            }
            this.w = b.a(upStatusBarBgColor, 0, k.a(), "up_status_bar_bg_color");
        }
        if (this.y.getRadius() < 0) {
            this.y.c(0);
        }
        if (this.y.getRadiusTopLeft() < 0) {
            this.y.d(0);
        }
        if (this.y.getRadiusTopRight() < 0) {
            this.y.e(0);
        }
        if (this.y.getRadiusBottomRight() < 0) {
            this.y.f(0);
        }
        if (this.y.getRadiusBottomLeft() < 0) {
            this.y.g(0);
        }
        if (z) {
            a(i, i2);
        }
        if (this.s && isVertical()) {
            this.w = Color.parseColor(TextUtils.isEmpty(this.y.getUpStatusBarBgColor()) ? this.x : this.y.getUpStatusBarBgColor());
        }
    }

    private void a(int i, int i2) {
        float min = Math.min(this.y.getE(), 100) / 100.0f;
        if (min > 0.0f) {
            this.y.b((int) an.e((int) (i2 * min)));
        }
        float min2 = Math.min(this.y.getHorizontalWidthPercent(), 100) / 100.0f;
        if (min2 > 0.0f) {
            this.y.a((int) an.e((int) (i * min2)));
        }
        int i3 = this.y.getI();
        if (i3 > 0) {
            this.y.c(i3);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.y != null) {
            a(getDialog(), this.y.getWidth(), this.y.getHeight(), this.y.getGravity());
        }
    }

    private int d() {
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
            return ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getRequestedOrientation();
        }
        return 1;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.s) {
            ImmersedStatusBarUtils.setStatusBarDarkMode((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
            ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().setStatusBarColor(this.v);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.d.c(this);
        this.d.b(this);
        com.bytedance.android.livesdk.r.a.a().a();
        Function0<ab> function0 = this.f3218c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void a(String str, int i, int i2, int i3, int i4, BaseHybridParamVo.b bVar) {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return;
        }
        getDialog().show();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.clearFlags(32);
            if (o()) {
                window.clearFlags(6);
                window.setDimAmount(0.0f);
            } else {
                window.getAttributes().dimAmount = 0.6f;
            }
        }
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (generatePluginActivity == null) {
            return;
        }
        boolean z = !OrientationUtils.a(generatePluginActivity.getRequestedOrientation());
        if (bVar == BaseHybridParamVo.b.LYNX) {
            b(i3);
            if (z && this.y.getUseBottomClose()) {
                i2 += 48;
            }
            a(getDialog(), i, i2, this.y.getGravity());
            a(i4 == 1);
            return;
        }
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, f())) {
            return;
        }
        b(i3);
        if (z) {
            if (this.y.getUseBottomClose()) {
                i2 += 48;
            }
            a(getDialog(), i, i2, this.y.getGravity());
        }
        a(i4 == 1);
    }

    private boolean e() {
        return this.y.getWidth() == 0 && this.y.getHeight() == 0;
    }

    private String f() {
        a aVar = this.o;
        return (aVar == null || !ZeusTransformUtils.instanceOf(aVar.f(), WebView.class)) ? "" : ((WebView) ZeusTransformUtils.preCheckCast(this.o.f(), WebView.class, "com.byted.broadcast.lite")).getUrl();
    }

    public void a(boolean z) {
        setCancelable(z);
        getDialog().setCanceledOnTouchOutside(z);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        g.a aVar = new g.a() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$6O9qsiStDzDlD9PaVHvcL2aWA10
            public final void onOutsideClick(boolean z) {
                r.this.e(z);
            }
        };
        if (ZeusTransformUtils.instanceOf(onCreateDialog, g.class)) {
            ((g) ZeusTransformUtils.preCheckCast(onCreateDialog, g.class, "com.byted.broadcast.lite")).setLiveBottomSheetOutsideListener(aVar);
            ((g) ZeusTransformUtils.preCheckCast(onCreateDialog, g.class, "com.byted.broadcast.lite")).setEnablePullUp(this.s, this.y.getHeight(), this.y.getUpOffsetHeight());
        }
        onCreateDialog.setCanceledOnTouchOutside(this.y.getCanceledOnTouchOutside());
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (!this.y.getWindowFloating()) {
                window.setSoftInputMode(48);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (this.y.getNeedAnimation()) {
                if (an.getResources() != null && an.getResources().getConfiguration().orientation == 2) {
                    attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.ttlive_webview_dialog_bottom_popup_anim_horizontal, "style", "ttlive_webview_dialog_bottom_popup_anim_horizontal");
                } else if (TextUtils.equals(this.y.getE(), "right")) {
                    attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.ttlive_webview_dialog_bottom_popup_anim_horizontal, "style", "ttlive_webview_dialog_bottom_popup_anim_horizontal");
                } else {
                    attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.ttlive_webview_dialog_bottom_popup_anim_vertical, "style", "ttlive_webview_dialog_bottom_popup_anim_vertical");
                }
            }
            window.setAttributes(attributes);
            if (this.y.getMaskAlpha() > 0.0f) {
                window.addFlags(2);
                window.setDimAmount(this.y.getMaskAlpha());
            } else if (o()) {
                window.clearFlags(6);
                window.setDimAmount(0.0f);
            }
        }
        a(onCreateDialog);
        if (this.s && isVertical()) {
            b(onCreateDialog);
        }
        return onCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(boolean z) {
        if (z) {
            return;
        }
        a("H5_tapWebMaskView", (String) new JSONObject());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        long currentTimeMillis = System.currentTimeMillis();
        this.p = currentTimeMillis;
        Logger.d("onCreateView", String.valueOf(currentTimeMillis));
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_activity_show_web_dialog, "layout", "ttlive_activity_show_web_dialog"), viewGroup, false, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.web_browser_fragment, "id", "web_browser_fragment"));
        this.g = findViewById;
        findViewById.setVisibility(0);
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.web_browser_container, "id", "web_browser_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        this.h = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$bVodr5pRhttXcwDxbsxBk_dH8lI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.this.d(view);
            }
        });
        this.i = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bottom_close, "id", "iv_bottom_close"));
        if (this.y.getUpCloseIconPosition() == 0) {
            this.k = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_top_close, "id", "iv_top_close")), ImageView.class, "com.byted.broadcast.lite");
        } else {
            this.k = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_top_close_right, "id", "iv_top_close_right")), ImageView.class, "com.byted.broadcast.lite");
        }
        if (!e() && this.y.getCanceledOnTouchOutside()) {
            a(true);
        } else {
            getDialog().hide();
        }
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        } else {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        }
        marginLayoutParams.setMargins(an.a(this.y.getMargin()), an.a(this.y.getMargin()), an.a(this.y.getMargin()), an.a(this.y.getMargin()));
        this.g.setLayoutParams(marginLayoutParams);
        this.j = (FrameLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.float_window_layout, "id", "float_window_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        a i = i();
        this.o = i;
        if (i != null && TTLiveService.getLiveService() != null) {
            this.l = this.o.n();
            this.o.a((a.e) this);
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.replace(ZeusTransformUtils.mapRes(R.id.web_browser_fragment, "id", "web_browser_fragment"), this.o);
            beginTransaction.commitAllowingStateLoss();
            this.o.setOnPageLoadListener(this);
            inflate.post(new Runnable() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$XX1KQFPT4EnszWXL4Ed29jDCp_Q
                @Override // java.lang.Runnable
                public final void run() {
                    r.this.p();
                }
            });
            if (this.y.getUseBottomClose()) {
                this.i.setVisibility(0);
                this.i.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$4xYUJQApSwkMuUNL_NFRroREyIg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        r.this.c(view);
                    }
                });
            }
            if (this.s && this.y.getUpCloseIconPosition() != -1) {
                if (this.y.getCloseIconPositionRight()) {
                    this.k = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_top_close_right, "id", "iv_top_close_right")), ImageView.class, "com.byted.broadcast.lite");
                }
                this.k.setVisibility(0);
                this.k.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$l7hlNKcfOShIcq-Ga5od-bOrvVo
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        r.this.b(view);
                    }
                });
            } else {
                this.k.setVisibility(8);
            }
            if (this.s) {
                this.k.setVisibility(0);
                this.k.setAlpha(0.0f);
                this.k.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$I4sCK4Inwkng9eODswnDAijS3uA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        r.this.a(view);
                    }
                });
                this.o.a(new a.d() { // from class: com.bytedance.android.live.browser.webview.b.r.1
                    @Override // com.bytedance.android.live.browser.webview.b.a.d
                    public void a(Boolean bool) {
                        int i2;
                        if (!bool.booleanValue()) {
                            r.this.k.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_webview_close_black_bg, "drawable", "ttlive_ic_webview_close_black_bg"));
                            ImmersedStatusBarUtils.setStatusBarDarkMode((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(r.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
                            i2 = r.this.v;
                        } else {
                            r.this.k.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_webview_close_black, "drawable", "ttlive_ic_webview_close_black"));
                            ImmersedStatusBarUtils.setStatusBarLightMode((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(r.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
                            i2 = -1;
                        }
                        if (Build.VERSION.SDK_INT >= 21) {
                            ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(r.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().setStatusBarColor(i2);
                        }
                    }
                });
            }
            this.l.a((this.s && isVertical()) ? 0 : 4);
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        if (!this.y.getCanceledOnTouchOutside() || getDialog() == null) {
            return;
        }
        getDialog().cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        if (this.y.getRadius() != 0) {
            b(this.y.getRadius());
        } else {
            a(this.y.getRadiusTopLeft(), this.y.getRadiusTopRight(), this.y.getRadiusBottomRight(), this.y.getRadiusBottomLeft());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        b();
    }

    public void onStart() {
        m();
        super.onStart();
        l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityCreated(Bundle bundle) {
        int width;
        super.onActivityCreated(bundle);
        if (getDialog() == null) {
            return;
        }
        a(getDialog(), this.y.getWidth(), this.y.getHeight(), this.y.getGravity());
        if (this.y.getRadius() != 0) {
            b(this.y.getRadius());
        } else {
            a(this.y.getRadiusTopLeft(), this.y.getRadiusTopRight(), this.y.getRadiusBottomRight(), this.y.getRadiusBottomLeft());
        }
        Window window = getDialog().getWindow();
        if (window != null) {
            if (this.y.getWidth() > 0) {
                width = an.a(this.y.getWidth());
            } else {
                width = this.y.getWidth();
            }
            window.setLayout(width, -1);
            if (e()) {
                window.addFlags(32);
                window.getAttributes().dimAmount = 0.0f;
            }
            if (!g() || ImmersedStatusBarUtils.hasWindowFullscreenFlag(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow())) {
                window.setFlags(1024, 1024);
            }
        }
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(SetPullDownHeightEvent.class).compose(j.a((Fragment) this)).as(d.a((Fragment) this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$LqlhOvvqLckOAqooxp0JK9YOjdg
            public final void accept(Object obj) {
                r.this.a((SetPullDownHeightEvent) obj);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(SetPullDownCloseEvent.class).compose(j.a((Fragment) this)).as(d.a((Fragment) this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$kO582_NJi4s2sG1M3vR_IUT0cJ0
            public final void accept(Object obj) {
                r.this.a((SetPullDownCloseEvent) obj);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(c.class).compose(j.a((Fragment) this)).as(d.a((Fragment) this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$r$1fq3mJF-xmNEn_D8_dMrK5MpiJ8
            public final void accept(Object obj) {
                r.this.a((c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar) {
        dismissAllowingStateLoss();
    }

    private boolean g() {
        return this.s || 100 <= this.y.getHeightPercent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SetPullDownHeightEvent setPullDownHeightEvent) {
        this.z.a(setPullDownHeightEvent.getPullDownHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SetPullDownCloseEvent setPullDownCloseEvent) {
        this.z.b(setPullDownCloseEvent.getPullDownClose() == 1);
    }

    private void a(Dialog dialog, int i, int i2, int i3) {
        a(dialog, i, i2, i3, false);
    }

    private void b(int i) {
        a aVar = this.o;
        if (aVar == null || aVar.f() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.o.f(), IRoundRectWebView.class)) {
            ((RoundRectWebView) ZeusTransformUtils.preCheckCast(this.o.f(), RoundRectWebView.class, "com.byted.broadcast.lite")).setRadius(an.a(i));
        } else if (ZeusTransformUtils.instanceOf(this.o, a.b.class)) {
            ((a.b) ZeusTransformUtils.preCheckCast(this.o, a.b.class, "com.byted.broadcast.lite")).a_(an.a(i));
        }
    }

    private void a(int i, int i2, int i3, int i4) {
        a aVar = this.o;
        if (aVar == null || aVar.f() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.o.f(), RoundRectWebView.class)) {
            ((RoundRectWebView) ZeusTransformUtils.preCheckCast(this.o.f(), RoundRectWebView.class, "com.byted.broadcast.lite")).setRadius(an.a(i), an.a(i2), an.a(i3), an.a(i4));
        } else if (ZeusTransformUtils.instanceOf(this.o, a.b.class)) {
            ((a.b) ZeusTransformUtils.preCheckCast(this.o, a.b.class, "com.byted.broadcast.lite")).a(an.a(i), an.a(i2), an.a(i3), an.a(i4));
        }
    }

    private void a(Dialog dialog, int i, int i2, int i3, boolean z) {
        Window window;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = i3;
        if (this.s) {
            attributes.height = an.a(i2);
        }
        if (i > 0) {
            attributes.width = an.a(i);
        }
        if (this.y.getWidthPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && an.getResources().getConfiguration().orientation != 2) {
            attributes.width = (int) (UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * (this.y.getWidthPercent() / 100.0f));
        }
        window.setAttributes(attributes);
        a(i, i2, i3);
    }

    private void a(int i, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        if (i > 0) {
            i = an.a(i);
        }
        layoutParams.width = i;
        if (i2 > 0) {
            i2 = an.a(i2);
        }
        layoutParams.height = i2;
        if (!this.s && this.y.getHeightPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && an.getResources().getConfiguration().orientation != 2 && !this.s) {
            layoutParams.height = (int) (UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * (this.y.getHeightPercent() / 100.0f));
        }
        if (this.y.getWidthPercent() > 0 && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && an.getResources().getConfiguration().orientation != 2) {
            layoutParams.width = (int) (UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * (this.y.getWidthPercent() / 100.0f));
        }
        if (i3 == 0 || (i3 & 17) == 17) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.h);
            constraintSet.connect(ZeusTransformUtils.mapRes(R.id.web_browser_fragment, "id", "web_browser_fragment"), 3, 0, 3);
            constraintSet.applyTo(this.h);
        } else if ((i3 & 80) == 80) {
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(this.h);
            constraintSet2.clear(ZeusTransformUtils.mapRes(R.id.web_browser_fragment, "id", "web_browser_fragment"), 3);
            constraintSet2.applyTo(this.h);
        }
        this.g.setLayoutParams(layoutParams);
        this.g.requestLayout();
    }

    private BaseHybridParamVo h() {
        BaseHybridParamVo baseHybridParamVo = new BaseHybridParamVo();
        baseHybridParamVo.h(false);
        baseHybridParamVo.i(true);
        baseHybridParamVo.f(this.z.getShowBack());
        baseHybridParamVo.e(this.z.getShowClose());
        baseHybridParamVo.d(this.z.getHidePoster());
        baseHybridParamVo.g(this.z.getEnableShare());
        baseHybridParamVo.l(this.z.getHideLoading());
        if ((this.y.getGravity() & 80) == 80) {
            baseHybridParamVo.c(this.z.getIndicatorColor());
            baseHybridParamVo.c(this.z.getPullDownIndicatorNotShow());
            baseHybridParamVo.a(this.z.getPullDownHeight());
        } else {
            baseHybridParamVo.d("center_dialog");
        }
        if (this.z.getN() != null) {
            baseHybridParamVo.a(this.z.getN());
        }
        baseHybridParamVo.b(this.z.getPullDownClose());
        baseHybridParamVo.j(true);
        baseHybridParamVo.h(this.z.getUrl());
        baseHybridParamVo.g(this.z.getWebBgColor());
        baseHybridParamVo.b(this.z.getBundleWebBgColor());
        baseHybridParamVo.a(this.z.getN());
        baseHybridParamVo.i(this.z.getOriginSchema());
        return baseHybridParamVo;
    }

    private a i() {
        Bundle bundle = new Bundle();
        BaseHybridParamVo h = h();
        bundle.putParcelable("hybrid_pop_vo", h);
        BaseHybridParamVo baseHybridParamVo = this.z;
        if (baseHybridParamVo != null && baseHybridParamVo.getHybridType().ordinal() == BaseHybridParamVo.b.LYNX.ordinal()) {
            Uri parse = Uri.parse(this.A.getFallbackSchema());
            this.A.a(an.a(this.y.getWidth()));
            bundle.putParcelable("hybrid_lynx_vo", this.A);
            bundle.putString("bundle_fallback_url", this.A.getFallbackSchema());
            bundle.putString("url", parse.getQueryParameter("url"));
            bundle.putBoolean("abandon_coordinate", this.A.getE());
            Fragment a2 = this.e.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle, this.f3217b);
            if (a2 == null) {
                try {
                    if (!TextUtils.equals("webcast_webview", parse.getHost())) {
                        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.A.getFallbackSchema());
                        dismissAllowingStateLoss();
                        return null;
                    }
                } catch (Exception unused) {
                }
            }
            if (ZeusTransformUtils.instanceOf(a2, a.class)) {
                ((a) ZeusTransformUtils.preCheckCast(a2, a.class, "com.byted.broadcast.lite")).a((a.c) this);
                return (a) ZeusTransformUtils.preCheckCast(a2, a.class, "com.byted.broadcast.lite");
            }
            h.h(parse.getQueryParameter("url"));
            bundle.putParcelable("hybrid_pop_vo", h);
            bundle.putString("url", parse.getQueryParameter("url"));
        } else if (this.z.getHybridType().ordinal() == BaseHybridParamVo.b.HOST_H5.ordinal()) {
            return LiveHostBrowserFragment.y.a(bundle);
        }
        n nVar = new n();
        bundle.putBoolean("auto_show_nav_bar", this.y.getAutoShowNavBar());
        bundle.putBoolean("bundle_webiew_half_screen", true);
        nVar.setArguments(bundle);
        nVar.d(this.z.getFromLabel());
        nVar.a((a.c) this);
        nVar.a(this.f3216a);
        nVar.a(this.z.getF4287c());
        return nVar;
    }

    public void onPageStarted() {
        long currentTimeMillis = System.currentTimeMillis();
        this.q = currentTimeMillis;
        Logger.d("onPageStarted", String.valueOf(currentTimeMillis - this.p));
        if (isViewValid() && ZeusTransformUtils.instanceOf(this.o.f(), RoundRectWebView.class) && an.getResources().getConfiguration().orientation != 2) {
            ((RoundRectWebView) ZeusTransformUtils.preCheckCast(this.o.f(), RoundRectWebView.class, "com.byted.broadcast.lite")).setEnableTouchEventCheck(this.z.getPullDownClose());
        }
    }

    public void onPageFinished() {
        Logger.d("onPageStarted", String.valueOf(System.currentTimeMillis() - this.q));
        if (isViewValid()) {
            if (this.y.getUseBottomClose()) {
                if (this.y.getRadius() > 0) {
                    b(this.y.getRadius());
                } else {
                    a(this.y.getRadiusTopLeft(), this.y.getRadiusTopRight(), this.y.getRadiusBottomLeft(), this.y.getRadiusBottomRight());
                }
            }
            if (!ZeusTransformUtils.instanceOf(this.o.f(), WebView.class) || an.getResources().getConfiguration().orientation == 2) {
                return;
            }
            d(!((WebView) ZeusTransformUtils.preCheckCast(this.o.f(), WebView.class, "com.byted.broadcast.lite")).canGoBack() && this.y.getUpCloseIconPosition() == this.B);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.browser.webview.b.a.c
    public void a(IJsBridgeManager iJsBridgeManager) {
        IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
        iJsBridgeManager2.a(ILivePushWrapper.ClickTypeWrapper.CLOSE, (f) this.f.a((DialogFragment) this));
        iJsBridgeManager2.a("closeAndOpen", (f) this.f.b(this));
        iJsBridgeManager2.a("setHotsoon", (f) new bh(this));
        iJsBridgeManager2.a("setLive", (f) new bh(this));
        iJsBridgeManager2.a("open_live", (com.bytedance.ies.web.a.d) new com.bytedance.android.live.browser.jsbridge.d.a.a(new WeakReference((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), this));
        iJsBridgeManager2.a("halfFullSwitch", (f) new com.bytedance.android.live.browser.jsbridge.d.a.b(this));
        iJsBridgeManager2.a("fullParamsSharePanel", (e.b) $$Lambda$T_JySdBugqeLruKdrylRIP83DQQ.INSTANCE);
        Function1<? super IJsBridgeManager, ab> function1 = this.r;
        if (function1 != null) {
            function1.invoke(iJsBridgeManager2);
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.e
    public <T> void a(String str, T t) {
        if (ZeusTransformUtils.instanceOf(this.o, com.bytedance.android.live.browser.jsbridge.e.class)) {
            this.o.a(str, (String) t);
        }
    }

    private void j() {
        Uri parse;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        Bundle b2 = HybridParamHelper.b(arguments);
        this.y = (PopupHybridParamVo) ZeusTransformUtils.preCheckCast(b2.getParcelable("hybrid_pop_vo"), PopupHybridParamVo.class, "com.byted.broadcast.lite");
        this.m = b2.getString("arg_url");
        this.n = b2.getString("arg_original_scheme");
        PopupHybridParamVo popupHybridParamVo = this.y;
        if (popupHybridParamVo == null || popupHybridParamVo.getCommonHybridParam() == null) {
            return;
        }
        this.z = this.y.getCommonHybridParam();
        this.A = this.y.getLynxHybridParamVo();
        com.bytedance.android.live.core.b.a.c("WebDialogFragment", this.y.toString());
        this.u = this.y.getGravity() == 17 && this.y.getCloseType() == 1;
        this.s = this.y.getEnablePullUp();
        if (TextUtils.isEmpty(this.m) || (parse = Uri.parse(this.m)) == null) {
            return;
        }
        try {
            String queryParameter = parse.getQueryParameter("open_animate");
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            this.y.b("1".equals(queryParameter));
        } catch (Exception unused) {
        }
    }

    private void k() {
        Uri parse;
        if (TextUtils.isEmpty(this.m) || (this.y.getGravity() & 80) != 80 || (parse = Uri.parse(this.m)) == null) {
            return;
        }
        try {
            String queryParameter = parse.getQueryParameter("pull_down_close");
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            this.z.b("1".equals(queryParameter));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(Dialog dialog) {
        if (this.z.getPullDownClose() && ZeusTransformUtils.instanceOf(dialog, g.class)) {
            ((g) ZeusTransformUtils.preCheckCast(dialog, g.class, "com.byted.broadcast.lite")).setStateCallback(new LiveBottomSheetBehavior.a() { // from class: com.bytedance.android.live.browser.webview.b.r.2
                public void a(View view, float f) {
                }

                public void a(View view, int i) {
                    if (i == 3) {
                        com.bytedance.android.live.browser.webview.util.a.a("drop_drag", "panel_page");
                    } else if (i == 5) {
                        com.bytedance.android.live.browser.webview.util.a.a("drop_close", "panel_page");
                    }
                }
            });
        }
    }

    private void b(Dialog dialog) {
        if (ZeusTransformUtils.instanceOf(dialog, g.class)) {
            ((g) ZeusTransformUtils.preCheckCast(dialog, g.class, "com.byted.broadcast.lite")).setStateCallback(new LiveBottomSheetBehavior.a() { // from class: com.bytedance.android.live.browser.webview.b.r.3
                public void a(View view, int i) {
                    if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(r.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(r.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    Objects.requireNonNull(fragmentActivity);
                    Window window = ((FragmentActivity) ZeusTransformUtils.preCheckCast(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite")).getWindow();
                    if (r.this.o != null) {
                        r.this.o.a(i);
                    }
                    if (window == null || Build.VERSION.SDK_INT < 21) {
                        return;
                    }
                    if (i == 3) {
                        r.this.c(2);
                    } else if (i == 4) {
                        r.this.c(1);
                    } else {
                        if (i != 5) {
                            return;
                        }
                        r.this.c(3);
                    }
                }

                public void a(View view, float f) {
                    r.this.l.a(1.0f - f);
                    r.this.k.setAlpha(f);
                    if (r.this.o == null || !ZeusTransformUtils.instanceOf(r.this.o.f(), WebView.class) || an.getResources().getConfiguration().orientation == 2 || !((WebView) ZeusTransformUtils.preCheckCast(r.this.o.f(), WebView.class, "com.byted.broadcast.lite")).canGoBack()) {
                        return;
                    }
                    r.this.o.a(f);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, i);
            jSONObject.put("code", 1);
            a("H5_halfFullStatusChange", (String) jSONObject);
        } catch (JSONException unused) {
        }
    }

    private void l() {
        setBottomSheetSlideProcessor(new g.c() { // from class: com.bytedance.android.live.browser.webview.b.r.4
            public boolean disableDragDown() {
                return (!r.this.z.getPullDownClose() && r.this.z.getPullDownHeight() <= 0) || OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(r.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) || (ZeusTransformUtils.instanceOf(r.this.o, a.b.class) ? ((a.b) ZeusTransformUtils.preCheckCast(r.this.o, a.b.class, "com.byted.broadcast.lite")).e() : false);
            }

            public boolean a(int i) {
                return i > an.a() - (r.this.z.getPullDownHeight() == 0 ? r.this.g.getHeight() : (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(r.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (float) r.this.z.getPullDownHeight()));
            }
        });
    }

    public void b(boolean z) {
        this.t = z;
    }

    public void c(boolean z) {
        this.s = z;
    }

    public void d(boolean z) {
        if (this.s && z) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
    }

    private void m() {
        setBottomSheetPullUpProcessor(new g.b() { // from class: com.bytedance.android.live.browser.webview.b.r.5
            public boolean enablePullUp() {
                return r.this.s;
            }

            public boolean a() {
                return r.this.t;
            }

            public boolean b() {
                return r.this.s;
            }

            public boolean c() {
                if (r.this.o != null) {
                    return r.this.o.w;
                }
                return true;
            }
        });
        if (this.s) {
            c(1);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.e
    public void a() {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return;
        }
        dismiss();
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.e
    public void b() {
        if (n() || getDialog() == null || getDialog().getWindow() == null) {
            return;
        }
        dismiss();
    }

    public boolean onBackPressed() {
        if (n()) {
            return true;
        }
        return super.onBackPressed();
    }

    private boolean n() {
        a aVar = this.o;
        if (aVar != null && aVar.f() != null && this.o.g() && ZeusTransformUtils.instanceOf(this.o.f(), WebView.class)) {
            WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.o.f(), WebView.class, "com.byted.broadcast.lite");
            if (webView.canGoBack()) {
                try {
                    webView.goBack();
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    return true;
                }
            }
        }
        return false;
    }

    private boolean o() {
        boolean z = (this.y.getGravity() & 80) == 80;
        if (this.y.getShowDim()) {
            return z && !this.y.getShowDimForce();
        }
        return true;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.b.a().c();
    }

    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
        com.bytedance.android.livesdk.b.a().b();
        com.bytedance.android.livesdk.ak.a.a().a(new WebDialogShowEvent(this.m));
    }

    public int show(FragmentTransaction fragmentTransaction, String str) {
        com.bytedance.android.livesdk.b.a().b();
        com.bytedance.android.livesdk.ak.a.a().a(new WebDialogShowEvent(this.m));
        return super.show(fragmentTransaction, str);
    }

    public void showNow(FragmentManager fragmentManager, String str) {
        com.bytedance.android.livesdk.b.a().b();
        com.bytedance.android.livesdk.ak.a.a().a(new WebDialogShowEvent(this.m));
        super.showNow(fragmentManager, str);
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void a(n nVar) {
        this.f3216a = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void a(LynxCallback lynxCallback) {
        this.f3217b = lynxCallback;
    }

    public void finish() {
        dismiss();
    }
}
