package com.bytedance.android.live.browser.webview.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.container.HybridContainerManager;
import com.bytedance.android.live.browser.debug.HybridJsbTools;
import com.bytedance.android.live.browser.event.HybridEvent;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.container.ILiveHybridFragmentContainer;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdkapi.base.ILiveBrowserActivity;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AbsHybridFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a extends com.bytedance.android.live.core.f.a implements ILiveHybridFragmentContainer, com.bytedance.android.live.browser.jsbridge.e, ILiveWebCommonApi {
    private View.OnLayoutChangeListener A;
    private View B;

    /* renamed from: b, reason: collision with root package name */
    protected e f3159b;
    protected String d;
    protected Uri e;
    protected String f;
    protected c g;
    protected BaseHybridParamVo h;
    protected View i;
    protected View j;
    protected View k;
    protected View l;
    protected View m;
    protected TextView n;
    protected View o;
    protected View p;
    protected View q;
    protected View r;
    protected String t;
    protected d v;
    private boolean y = false;
    private boolean z = false;

    /* renamed from: a, reason: collision with root package name */
    protected String f3158a = "panel_page";

    /* renamed from: c, reason: collision with root package name */
    protected int f3160c = 0;
    protected boolean s = false;
    protected int u = -1;
    protected boolean w = true;
    protected final String x = HybridContainerManager.f2404a.a();

    /* compiled from: AbsHybridFragment.java */
    /* renamed from: com.bytedance.android.live.browser.webview.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0096a {
        void a(float f);

        void a(int i);
    }

    /* compiled from: AbsHybridFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(int i, int i2, int i3, int i4);

        void a_(int i);

        boolean e();
    }

    /* compiled from: AbsHybridFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(IJsBridgeManager iJsBridgeManager);
    }

    /* compiled from: AbsHybridFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void a(Boolean bool);
    }

    /* compiled from: AbsHybridFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface e {
        void a();

        void b();
    }

    public void a(float f) {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.e
    public <T> void a(String str, T t) {
    }

    public void b(String str) {
    }

    public void d() {
    }

    public void e_() {
    }

    public abstract View f();

    public abstract boolean g();

    public abstract void setOnPageLoadListener(ILiveWebCommonApi.OnPageLoadListener onPageLoadListener);

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a(getArguments());
        u();
        HybridContainerManager.f2404a.a(this.x, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(getView());
        a(!this.h.getForbidRightBack());
        this.y = true;
        this.B = getView();
        v();
    }

    public void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        BaseHybridParamVo baseHybridParamVo = (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(bundle.getParcelable("hybrid_pop_vo"), BaseHybridParamVo.class, "com.byted.broadcast.lite");
        this.h = baseHybridParamVo;
        if (baseHybridParamVo == null) {
            return;
        }
        this.f = baseHybridParamVo.getOriginSchema();
        String url = this.h.getUrl();
        this.d = url;
        Uri parse = Uri.parse(url);
        this.e = Uri.parse(this.f);
        this.f3160c = com.bytedance.android.live.browser.webview.fragment.b.a(parse, this.h.getWebBgColor(), this.h.getBundleWebBgColor(), o());
    }

    private void a(View view) {
        if (view == null) {
            return;
        }
        this.i = view.findViewById(ZeusTransformUtils.mapRes(R.id.transparent_title_bar, "id", "transparent_title_bar"));
        this.k = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_activity_back, "id", "ttlive_activity_back"));
        this.l = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_activity_close, "id", "ttlive_activity_close"));
        this.m = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_activity_share, "id", "ttlive_activity_share"));
        this.j = view.findViewById(ZeusTransformUtils.mapRes(R.id.title_bar, "id", "title_bar"));
        this.o = view.findViewById(ZeusTransformUtils.mapRes(R.id.back, "id", "back"));
        this.n = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
        this.p = view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_share, "id", "btn_share"));
        this.r = view.findViewById(ZeusTransformUtils.mapRes(R.id.pull_down_close_indicator, "id", "pull_down_close_indicator"));
        this.q = view.findViewById(ZeusTransformUtils.mapRes(R.id.pull_down_close_indicator_container, "id", "pull_down_close_indicator_container"));
        r();
        q();
        p();
        s();
        b();
        if (this.j != null && this.n != null && this.h.getHideNavBar()) {
            this.j.setVisibility(8);
            this.n.setVisibility(8);
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (t()) {
            this.f3158a = "full_page";
        }
        if (com.bytedance.android.live.browser.webview.fragment.b.a(this.d) && com.bytedance.android.uicomponent.a.a.a()) {
            this.j.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_titlebar_white, "drawable", "ttlive_bg_titlebar_white"));
            this.n.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            if (ZeusTransformUtils.instanceOf(this.o, TextView.class)) {
                ((TextView) ZeusTransformUtils.preCheckCast(this.o, TextView.class, "com.byted.broadcast.lite")).setCompoundDrawables(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_black_return_selector, "drawable", "ttlive_bg_black_return_selector")), null, null, null);
            } else {
                this.o.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_black_return_selector, "drawable", "ttlive_bg_black_return_selector"));
            }
        }
    }

    private void b() {
        if (this.r == null || this.q == null) {
            return;
        }
        if (!this.h.getPullDownIndicatorNotShow() && this.h.getPullDownClose()) {
            this.q.setVisibility(0);
            if ("white".equals(this.h.getIndicatorColor())) {
                this.r.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pull_down_close_indicator_light, "drawable", "ttlive_bg_pull_down_close_indicator_light"));
                return;
            } else if ("dark".equals(this.h.getIndicatorColor())) {
                this.r.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pull_down_close_indicator_dark, "drawable", "ttlive_bg_pull_down_close_indicator_dark"));
                return;
            } else {
                this.r.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pull_down_close_indicator_light, "drawable", "ttlive_bg_pull_down_close_indicator_light"));
                return;
            }
        }
        this.q.setVisibility(8);
    }

    private void p() {
        View view = this.l;
        if (view != null) {
            UIUtils.setViewVisibility(view, this.h.getShowClose() ? 0 : 8);
            this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$a$wgALW7Omdo0b4mh3HR_vlL8xsdU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a.this.f(view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(generatePluginActivity, ILiveBrowserActivity.class)) {
            generatePluginActivity.finish();
            return;
        }
        e eVar = this.f3159b;
        if (eVar != null) {
            eVar.a();
        }
    }

    private void q() {
        View view = this.k;
        if (view != null) {
            UIUtils.setViewVisibility(view, 8);
            this.k.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$a$vqix_LEiSJ9F2paNMJCtqHZ3fWc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a.this.e(view2);
                }
            });
            if (t()) {
                UIUtils.updateLayoutMargin(this.k, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 30.0f), -3, -3);
            }
        }
        View view2 = this.o;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$a$dMPYMIp3NWPGq3mhYIUM16NFIGU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    a.this.d(view3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        c();
    }

    private void r() {
        if (this.n != null) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
            this.n = textView;
            textView.setText(this.t);
            a(this.h.getTitle());
        }
    }

    private void s() {
        View view = this.m;
        if (view != null) {
            if (view != null) {
                UIUtils.setViewVisibility(view, this.h.getEnableShare() ? 0 : 8);
                this.m.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$a$xtAKKC9XFvMOVS6JzVE_7aPcuhw
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        a.this.c(view2);
                    }
                });
            }
            if (t()) {
                UIUtils.updateLayoutMargin(this.m, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 30.0f), -3, -3);
            }
        }
        View view2 = this.p;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$a$2NBGnzXpsZZsIdZOKsBDpCMvHK4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    a.this.b(view3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        e_();
    }

    public void c() {
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(generatePluginActivity, ILiveBrowserActivity.class)) {
            generatePluginActivity.onBackPressed();
        } else {
            e eVar = this.f3159b;
            if (eVar != null) {
                eVar.b();
            }
        }
        b("return");
    }

    private boolean t() {
        return ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveBrowserActivity.class) || !this.h.getIsPopUp();
    }

    private void u() {
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (generatePluginActivity != null) {
            if (this.h.getSupportExchangeTheme()) {
                a((Activity) generatePluginActivity);
            } else {
                com.bytedance.android.live.browser.webview.fragment.b.a(generatePluginActivity, com.bytedance.android.live.browser.webview.fragment.b.a(this.d) && com.bytedance.android.uicomponent.a.a.a(), this.h.getStatusBarColor(), this.h.getStatusBarBgColor(), this.h.getHideStatusBar(), this.h.getU());
            }
            if (this.h.getIsFullScreen() && this.h.getHideStatusBar()) {
                this.s = true;
                if (n.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), false, false)) {
                    com.bytedance.android.live.browser.webview.fragment.b.b(generatePluginActivity, this.h.getStatusBarColor());
                    return;
                } else {
                    aq.b((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
            if (this.h.getIsFullScreen() && this.h.getU()) {
                com.bytedance.android.live.browser.webview.fragment.b.b(generatePluginActivity, this.h.getStatusBarColor());
            }
        }
    }

    public void a(e eVar) {
        this.f3159b = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
    }

    public void a(c cVar) {
        this.g = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(d dVar) {
        this.v = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.container.ILiveHybridContainer
    public Activity h() {
        return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.container.ILiveHybridContainer
    public String i() {
        return this.x;
    }

    @Override // com.bytedance.android.live.container.ILiveHybridContainer
    public void j() {
        if (this.h.getIsFullScreen()) {
            GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (generatePluginActivity != null) {
                generatePluginActivity.finish();
                return;
            }
            return;
        }
        if (this.h.getIsPopUp() && getParentFragment() != null && ZeusTransformUtils.instanceOf(getParentFragment(), DialogFragment.class)) {
            ((DialogFragment) ZeusTransformUtils.preCheckCast(getParentFragment(), DialogFragment.class, "com.byted.broadcast.lite")).dismissAllowingStateLoss();
        }
    }

    @Override // com.bytedance.android.live.container.ILiveHybridFragmentContainer
    public void a(final boolean z) {
        View view = getView();
        if (view != null) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnKeyListener(new View.OnKeyListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$a$5XiOZOQNIKKLGrVzxbIO6BgCRUQ
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    boolean a2;
                    a2 = a.a(z, view2, i, keyEvent);
                    return a2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(boolean z, View view, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        com.bytedance.ies.xbridge.c.b.a(new com.bytedance.ies.xbridge.c.a("on_key_back", System.currentTimeMillis(), (com.bytedance.ies.xbridge.n) null));
        return !z;
    }

    public void k() {
        if (this.h.getIsPopUp() || !ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveBrowserActivity.class)) {
            UIUtils.setViewVisibility(this.k, (a() && this.h.getShowBack()) ? 0 : 8);
        } else {
            UIUtils.setViewVisibility(this.k, this.h.getShowBack() ? 0 : 8);
        }
    }

    public void l() {
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void m() {
        if (this.j == null || this.h.getHideNavBar()) {
            return;
        }
        this.j.setVisibility(0);
    }

    public void a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(charSequence2);
        }
    }

    @Override // com.bytedance.android.live.container.ILiveHybridContainer
    public void c(String str) {
        a(str);
    }

    private void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        boolean a2 = com.bytedance.android.uicomponent.a.a.a();
        this.h.e(a2 ? "black" : "white");
        this.h.f(a2 ? "white" : "black");
        this.f3160c = Color.parseColor(a2 ? "#FFFFFFFF" : "#00000000");
        if ("white".equals(this.h.getStatusBarColor())) {
            com.bytedance.android.live.browser.utils.e.b(activity2);
        } else if ("black".equals(this.h.getStatusBarColor())) {
            com.bytedance.android.live.browser.utils.e.a(activity2);
        }
        com.bytedance.android.live.browser.utils.e.c(activity2);
        com.bytedance.android.live.browser.webview.fragment.b.a(activity2, this.h.getStatusBarBgColor());
    }

    private void v() {
        if (this.B == null) {
            return;
        }
        this.A = new View.OnLayoutChangeListener() { // from class: com.bytedance.android.live.browser.webview.b.a.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (!a.this.y || Math.abs(i4 - i8) < 200) {
                    return;
                }
                if (i4 < an.a() * 0.75f) {
                    if (a.this.z) {
                        return;
                    }
                    a.this.z = true;
                    a.this.b(true);
                    return;
                }
                if (a.this.z) {
                    a.this.z = false;
                    a.this.b(false);
                }
            }
        };
        if (ZeusTransformUtils.instanceOf(this.B.getParent(), ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.B.getParent(), ViewGroup.class, "com.byted.broadcast.lite")).addOnLayoutChangeListener(this.A);
        }
    }

    private void w() {
        View.OnLayoutChangeListener onLayoutChangeListener;
        View view = this.B;
        if (view == null || (onLayoutChangeListener = this.A) == null) {
            return;
        }
        view.removeOnLayoutChangeListener(onLayoutChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            a("H5_keyboardStatusChange", (String) jSONObject);
        } catch (JSONException e2) {
            j b2 = j.b();
            StringBuilder sb = new StringBuilder();
            sb.append("sendKeyboardJsEvent error: ");
            sb.append(!TextUtils.isEmpty(e2.getMessage()) ? e2.getMessage() : "");
            b2.b("AbsHybridFragment", sb.toString());
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HybridEvent.f2458a.a(this.d, this.x);
        com.bytedance.android.livesdk.ak.a.a().a(new y(48));
        HybridContainerManager.f2404a.a(this.x);
        HybridJsbTools.a(this.d);
        this.y = false;
        w();
    }

    public void a(int i) {
        this.u = i;
    }

    public InterfaceC0096a n() {
        return new InterfaceC0096a() { // from class: com.bytedance.android.live.browser.webview.b.a.2
            @Override // com.bytedance.android.live.browser.webview.fragment.a.InterfaceC0096a
            public void a(int i) {
                if (a.this.q != null) {
                    a.this.q.setVisibility(i);
                }
            }

            @Override // com.bytedance.android.live.browser.webview.fragment.a.InterfaceC0096a
            public void a(float f) {
                if (a.this.r != null) {
                    a.this.r.setAlpha(f);
                }
            }
        };
    }

    public int o() {
        return Color.parseColor("#00FFFFFF");
    }
}
