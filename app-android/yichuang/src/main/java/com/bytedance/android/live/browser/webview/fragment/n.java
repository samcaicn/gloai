package com.bytedance.android.live.browser.webview.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.debug.HybridDebugTool;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.d.a;
import com.bytedance.android.live.browser.jsbridge.e;
import com.bytedance.android.live.browser.jsbridge.i.d;
import com.bytedance.android.live.browser.jsbridge.newmethods.CalendarMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ab;
import com.bytedance.android.live.browser.jsbridge.newmethods.aq;
import com.bytedance.android.live.browser.jsbridge.newmethods.l;
import com.bytedance.android.live.browser.mointor.LiveWebViewMonitorInnerHelper;
import com.bytedance.android.live.browser.security.SecurityHelper;
import com.bytedance.android.live.browser.utils.GlobalPropsParams;
import com.bytedance.android.live.browser.utils.HybridParamUtil;
import com.bytedance.android.live.browser.webview.WebViewDownloadConfig;
import com.bytedance.android.live.browser.webview.fragment.a;
import com.bytedance.android.live.browser.webview.j;
import com.bytedance.android.live.browser.webview.secLink.LiveSecLinkManager;
import com.bytedance.android.live.browser.webview.util.TTLiveWebViewInjectHelper;
import com.bytedance.android.live.browser.webview.view.RoundRectWebView;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.android.live.core.monitor.LiveHybridMonitor;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.live.core.monitor.a;
import com.bytedance.android.live.core.rxutils.autodispose.v;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.schema.helper.HybridParamHelper;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.android.live.uikit.layout.FullscreenVideoFrame;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.chatroom.widget.g;
import com.bytedance.android.livesdk.f;
import com.bytedance.android.livesdk.open.utils.ImmersedStatusBarUtils;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.base.ILiveBrowserActivity;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.common.util.HoneyCombV11Compat;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.web.jsbridge2.e;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTLiveBrowserFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n extends com.bytedance.android.live.browser.webview.fragment.a implements View.OnClickListener, a.InterfaceC0082a, e, l.a, a.b, ILiveBrowserFragment, WeakHandler.IHandler {

    @Inject
    H5Service A;

    @Inject
    IJsBridgeService B;
    private String C;
    private ILiveWebCommonApi.OnPageLoadListener D;
    private c E;
    private com.bytedance.android.live.browser.n F;
    private FullscreenVideoFrame H;
    private View I;
    private WebChromeClient.CustomViewCallback J;
    private WebView K;
    private ImageView L;
    private View M;
    private TextView N;
    private FrameLayout O;
    private ViewGroup P;
    private View Q;
    private View R;
    private int S;
    private com.bytedance.android.live.uikit.toast.a W;
    private a X;
    private com.bytedance.android.live.browser.jsbridge.i.b Y;
    private d Z;
    private RoundRectWebView.a aA;
    private com.bytedance.android.live.browser.jsbridge.i.a aC;
    private com.bytedance.android.live.browser.jsbridge.i.c aa;
    private ab ab;
    private aq ac;
    private Handler ae;
    private JSONObject ah;
    private IJsBridgeManager ai;
    private WebHybridParamVo aj;
    private String ak;
    private String al;
    private String am;
    private String an;
    private boolean ao;
    private com.bytedance.android.livesdk.i.c.a ap;
    private a.e az;
    protected View y;

    @Inject
    IPrefetchProcessor z;
    private boolean G = true;
    private boolean T = false;
    private boolean U = true;
    private boolean V = false;
    private long ad = 0;
    private boolean af = true;
    private boolean ag = false;
    private long aq = 0;
    private long ar = 0;
    private long as = 0;
    private long at = 0;
    private String au = null;
    private Map<String, Object> av = new HashMap();
    private Map<String, Map<String, String>> aw = new HashMap();
    private DialogFragment ax = null;
    private int ay = 0;
    private View.OnClickListener aB = new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$3fVd33jjBo_0ogUcMuhkKISeHz4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            n.this.b(view);
        }
    };
    private PublishSubject<Pair<Integer, int[]>> aD = PublishSubject.create();
    private boolean aE = false;

    /* compiled from: TTLiveBrowserFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(String str);
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.b
    public void a(int i, int i2, int i3, int i4) {
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.b
    public void a_(int i) {
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void d() {
    }

    public Fragment getFragment() {
        return this;
    }

    static /* synthetic */ WebChromeClient.CustomViewCallback a(n nVar, WebChromeClient.CustomViewCallback customViewCallback) {
        WebChromeClient.CustomViewCallback customViewCallback2 = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.wrapperContextForParams(customViewCallback, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
        nVar.J = customViewCallback2;
        return customViewCallback2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.web_retry, "id", "web_retry")) {
            p();
        }
    }

    public static ILiveBrowserFragment b(Bundle bundle) {
        boolean z = bundle.getBoolean("use_annie");
        Bundle a2 = HybridParamHelper.a(bundle);
        if (z && a2 != null) {
            return new com.bytedance.android.live.browser.webview.fragment.c(a2);
        }
        n nVar = new n();
        nVar.setArguments(a2);
        return nVar;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c(getArguments());
        BrowserServiceImpl.INSTANCE.a().c().a(this);
        if (Build.VERSION.SDK_INT >= 19 && (k.a() || this.T)) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        try {
            com.bytedance.android.live.user.b bVar = (com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                ((y) ZeusTransformUtils.preCheckCast(bVar.user().m().as(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$ilsDM3-C0sUG6sOucu1I-aeKCYM
                    public final void accept(Object obj) {
                        n.this.a((FollowPair) obj);
                    }
                });
            }
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.e("LiveBrowserFragment", "UserService 异常：" + e.getMessage());
        }
        this.ae = new WeakHandler(this);
        this.af = ((Boolean) ZeusTransformUtils.preCheckCast(j.f3248c.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                this.T = arguments.getBoolean("bundle_webview_debug_enable", false);
                if (!StringUtils.isEmpty(this.aj.getHeadStr())) {
                    this.ah = new JSONObject(this.aj.getHeadStr());
                }
                this.V = arguments.getBoolean("bundle_webiew_debug_inject", false);
            } catch (JSONException unused) {
            }
            this.U = arguments.getBoolean("bundle_live_webview_offline_enable", true);
            this.ag = arguments.getBoolean("bundle_webiew_half_screen", false);
        }
        this.aj.a(this.A.a().b());
        this.aE = arguments.getBoolean("auto_show_nav_bar", false);
        int i = Build.VERSION.SDK_INT;
    }

    @Override // com.bytedance.android.live.container.ILiveHybridFragmentContainer
    public boolean a() {
        WebView webView = this.K;
        return webView != null && webView.canGoBack();
    }

    public void a(View view) {
        this.y = view.findViewById(ZeusTransformUtils.mapRes(R.id.root_view, "id", "root_view"));
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.title_bar_shadow, "id", "title_bar_shadow"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
        this.N = textView;
        textView.setText(this.t);
        f.a(this.o, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")));
        this.P = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.Q = view.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_fail, "id", "web_view_fail"));
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.web_retry, "id", "web_retry"));
        this.R = findViewById2;
        findViewById2.setOnClickListener(this.aB);
        this.O = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ss_html_progessbar, "id", "ss_html_progessbar")), FrameLayout.class, "com.byted.broadcast.lite");
        this.O.addView(new g((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), new FrameLayout.LayoutParams(-2, -1));
        if (this.h.getHideLoading()) {
            this.O.setVisibility(8);
        }
        FullscreenVideoFrame fullscreenVideoFrame = (FullscreenVideoFrame) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.customview_layout, "id", "customview_layout")), FullscreenVideoFrame.class, "com.byted.broadcast.lite");
        this.H = fullscreenVideoFrame;
        fullscreenVideoFrame.setListener(new FullscreenVideoFrame.a() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$tR2-1oI-5rSENo-CTRKiAt_w6Jk
            public final void onHideFullscreenVideoFrame() {
                n.this.I();
            }
        });
        if (this.h.getHideNavBar()) {
            findViewById.setVisibility(8);
        }
        ((v) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().i().onBackpressureLatest().filter(new Predicate() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$kFbTyE91g5uPih57G2LXxThUMKo
            public final boolean test(Object obj) {
                boolean b2;
                b2 = n.b((com.bytedance.android.live.base.model.user.l) obj);
                return b2;
            }
        }).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) this)), v.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$u4URbz8_zVyyzCnNNHpqdUkEcQA
            public final void accept(Object obj) {
                n.this.a((com.bytedance.android.live.base.model.user.l) obj);
            }
        });
        this.L = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_activity_back, "id", "ttlive_activity_back")), ImageView.class, "com.byted.broadcast.lite");
        this.M = view.findViewById(ZeusTransformUtils.mapRes(R.id.navi_bar, "id", "navi_bar"));
        UIUtils.setViewVisibility(this.L, 8);
        this.L.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.n.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(n.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveBrowserActivity.class)) {
                    if (n.this.az != null) {
                        n.this.az.b();
                    }
                } else {
                    n.this.onBackPressed();
                }
                com.bytedance.android.live.browser.webview.util.a.a("return", n.this.f3158a);
            }
        });
        u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        a aVar = this.X;
        if (aVar != null) {
            aVar.onHideCustomView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(com.bytedance.android.live.base.model.user.l lVar) throws Exception {
        return lVar.c() == h.a.Login;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.base.model.user.l lVar) throws Exception {
        q();
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void b(String str) {
        com.bytedance.android.live.browser.webview.util.a.a(str, this.f3158a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        WebView webView;
        if (this.h.getShowBack() && ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveBrowserActivity.class)) {
            UIUtils.setViewVisibility(this.L, 0);
        } else if (this.h.getShowBack() && (webView = this.K) != null) {
            UIUtils.setViewVisibility(this.L, webView.canGoBack() ? 0 : 8);
        } else {
            UIUtils.setViewVisibility(this.L, 8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        try {
            View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_browser_fragment, "layout", "ttlive_browser_fragment"), viewGroup, false, "com.byted.broadcast.lite");
            a(inflate);
            this.aq = System.currentTimeMillis();
            this.av.put("webview_cache", 0);
            try {
                if (this.h.getIsOutUrl().booleanValue()) {
                    LiveSecLinkManager.a();
                    this.K = this.A.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.h.getScene());
                } else {
                    this.K = this.A.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            WebView webView = this.K;
            if (webView == null) {
                return inflate;
            }
            this.P.addView(webView);
            this.K.setScrollBarStyle(0);
            this.K.setBackgroundColor(this.f3160c);
            if (ZeusTransformUtils.instanceOf(this.K, RoundRectWebView.class)) {
                ((RoundRectWebView) ZeusTransformUtils.preCheckCast(this.K, RoundRectWebView.class, "com.byted.broadcast.lite")).setOnScrollChangeListener(new RoundRectWebView.a() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$_8NapTgHlWPyZg-TO1CpAyMVPFo
                    @Override // com.bytedance.android.live.browser.webview.view.RoundRectWebView.a
                    public final void onScrollChange(WebView webView2, int i, int i2, int i3, int i4) {
                        n.this.b(webView2, i, i2, i3, i4);
                    }
                });
            }
            s();
            CookieManager.getInstance().setAcceptCookie(true);
            this.K.setVerticalScrollBarEnabled(false);
            com.bytedance.android.live.browser.webview.f.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).a(!this.aj.getNoHardwareAccelerated()).a(this.K);
            this.X = new a();
            if (this.aj.getLoadNoCache()) {
                this.K.getSettings().setCacheMode(2);
            } else {
                this.K.getSettings().setCacheMode(this.aj.getD() ? 1 : -1);
            }
            this.av.put("page_cache", Integer.valueOf(this.K.getSettings().getCacheMode()));
            IJsBridgeManager a2 = this.B.a((ILiveHybridContainer) this, this.K, (WebViewClient) new b(null), (WebChromeClient) this.X, 1);
            this.ai = a2;
            this.z.a(a2);
            if (this.g != null) {
                this.g.a(this.ai);
            }
            z();
            this.as = System.currentTimeMillis();
            this.d = SecurityHelper.a(this.d);
            JSONObject jSONObject = this.ah;
            if (jSONObject != null && jSONObject.length() > 0) {
                HashMap hashMap = new HashMap();
                com.bytedance.android.live.browser.webview.util.c.a((HashMap<String, String>) hashMap, (String) null, this.ah);
                com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, hashMap);
            } else {
                com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, this.aj.getReferer(), true);
            }
            com.bytedance.android.livesdk.i.c.a aVar = new com.bytedance.android.livesdk.i.c.a(this.C, this.d, this.F);
            this.ap = aVar;
            aVar.a();
            this.K.setDownloadListener(new DownloadListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$4dNrzsMzOaqTlgAZu9tNQYnfdUg
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    n.this.a(str, str2, str3, str4, j);
                }
            });
            return inflate;
        } catch (Exception e2) {
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).finish();
            }
            com.bytedance.android.livesdk.u.j.b().a(6, e2.getStackTrace());
            return new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(WebView webView, int i, int i2, int i3, int i4) {
        this.S = i2;
        RoundRectWebView.a aVar = this.aA;
        if (aVar != null) {
            aVar.onScrollChange(webView, i, i2, i3, i4);
        }
        this.w = i2 <= 0 && i2 >= i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, String str3, String str4, long j) {
        TTLiveSDK.hostService().action().webViewDownload((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.K, str, str2, str3, str4, j, ((WebViewDownloadConfig) ZeusTransformUtils.preCheckCast(j.i.getValue(), WebViewDownloadConfig.class, "com.byted.broadcast.lite")).a(str));
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        WebView webView = this.K;
        if (webView != null) {
            webView.getSettings().setBlockNetworkLoads(false);
            Handler handler = this.ae;
            if (handler != null) {
                handler.removeMessages(10011);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("visible", true);
                a("H5_visibilityChange", (String) jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        super.onResume();
        HoneyCombV11Compat.resumeWebView(this.K);
        com.bytedance.android.live.uikit.toast.a aVar = this.W;
        if (aVar != null) {
            aVar.h();
        }
        if (this.K != null && this.aj.getSaleShowStatus() != -1) {
            this.K.reload();
        }
        com.bytedance.android.live.browser.webview.util.a.a(this.f3158a);
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.K != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("visible", false);
                a("H5_visibilityChange", (String) jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        HoneyCombV11Compat.pauseWebView(this.K);
        com.bytedance.android.live.browser.webview.n.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.A.a(), this.K);
        if (this.ae == null || generatePluginActivity == null || generatePluginActivity.isFinishing()) {
            return;
        }
        this.ae.sendEmptyMessageDelayed(10011, 120000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        com.bytedance.android.live.uikit.toast.a aVar = this.W;
        if (aVar != null) {
            aVar.f();
            this.W = null;
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.android.livesdk.i.c.a aVar = this.ap;
        if (aVar != null && this.ad == 0) {
            aVar.c();
        }
        b(0);
        IJsBridgeManager iJsBridgeManager = this.ai;
        if (iJsBridgeManager != null) {
            iJsBridgeManager.c();
        }
        WebView webView = this.K;
        if (webView != null) {
            try {
                com.bytedance.android.live.browser.webview.util.c.a(webView, "live/business-end", (ValueCallback<String>) null);
                this.A.a(this.K);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Handler handler = this.ae;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.aw.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, Map<String, String>>> it = this.aw.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (!((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite")).containsKey("duration")) {
                ((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(System.currentTimeMillis() - this.ar));
            }
            com.bytedance.android.livesdk.u.h.a().a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
        this.aw.clear();
    }

    public void c(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        WebHybridParamVo webHybridParamVo = (WebHybridParamVo) ZeusTransformUtils.preCheckCast(bundle.getParcelable("hybrid_web_vo"), WebHybridParamVo.class, "com.byted.broadcast.lite");
        this.aj = webHybridParamVo;
        if (webHybridParamVo == null) {
            this.aj = WebHybridParamVo.a(this.h);
        }
        com.bytedance.android.live.core.b.a.c("tag_hybrid_parse", "TTLiveBrowserFragment->init" + this.aj.toString());
    }

    @Override // androidx.fragment.app.Fragment
    public boolean shouldShowRequestPermissionRationale(String str) {
        return super.shouldShowRequestPermissionRationale(str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        a aVar = this.X;
        if (aVar != null) {
            aVar.a(i, i2, intent);
        }
        com.bytedance.android.live.browser.jsbridge.i.b bVar = this.Y;
        if (bVar != null) {
            bVar.a(i, i2, intent);
        }
        com.bytedance.android.live.browser.jsbridge.i.c cVar = this.aa;
        if (cVar != null) {
            cVar.a(i, i2, intent);
        }
        d dVar = this.Z;
        if (dVar != null) {
            dVar.a(i, i2, intent);
        }
        com.bytedance.android.live.browser.jsbridge.i.a aVar2 = this.aC;
        if (aVar2 != null) {
            aVar2.a(i, i2, intent);
        }
        aq aqVar = this.ac;
        if (aqVar != null) {
            aqVar.a(i, i2, intent);
        }
        ab abVar = this.ab;
        if (abVar != null) {
            abVar.a(i, i2, intent, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    void p() {
        v();
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public View f() {
        return this.K;
    }

    public void onBackPressed() {
        WebView webView = this.K;
        if (webView != null && webView.canGoBack()) {
            this.K.goBack();
        } else if (TextUtils.equals("1", Uri.parse(this.d).getQueryParameter("intercept_back"))) {
            a("H5_webcastPageQuit", (String) null);
        } else {
            t();
        }
    }

    private void s() {
        if (k.a()) {
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            textView.setText("H5");
            textView.setBackgroundColor(Color.parseColor("#88008800"));
            textView.setTextColor(Color.parseColor("#FFFFFF"));
            textView.setTextSize(1, 14.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388661;
            this.P.addView(textView, layoutParams);
            HybridDebugTool.f2434a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.P, this.d, false, this.h.getOriginSchema());
        }
    }

    private void t() {
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(generatePluginActivity, ILiveBrowserActivity.class)) {
            generatePluginActivity.finish();
        }
    }

    public void d(String str) {
        this.C = str;
    }

    public void q() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("code", "1");
            jSONObject.put("args", jSONObject2);
            a("H5_loginStatus", (String) jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a, com.bytedance.android.live.browser.jsbridge.e
    public <T> void a(String str, T t) {
        IJsBridgeManager iJsBridgeManager = this.ai;
        if (iJsBridgeManager != null) {
            iJsBridgeManager.a().a(str, t);
        }
    }

    public void a(GlobalPropsParams globalPropsParams) {
        if (this.K == null) {
            com.bytedance.android.live.core.b.a.c("LiveBrowserFragment", "injectionGlobalProps: webView is null");
            return;
        }
        String str = "javascript:window.__globalProps=" + HybridParamUtil.b((Object) globalPropsParams);
        if (Build.VERSION.SDK_INT >= 19) {
            com.bytedance.android.live.core.b.a.c("LiveBrowserFragment", "injectionGlobalProps: evaluateJavascript");
            this.K.evaluateJavascript(str, null);
        } else {
            com.bytedance.android.live.core.b.a.c("LiveBrowserFragment", "injectionGlobalProps: loadUrl");
            this.K.loadUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FollowPair followPair) {
        if (followPair == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", "follow");
            jSONObject2.put("user_id", String.valueOf(followPair.getUserId()));
            jSONObject2.put("sec_user_id", String.valueOf(followPair.getSecUserId()));
            jSONObject2.put("follow_status", followPair.getFollowStatus());
            jSONObject.put("args", jSONObject2);
            a("H5_userStatusChange", (String) jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.btn_share, "id", "btn_share") || id == ZeusTransformUtils.mapRes(R.id.btn_transparent_share, "id", "btn_transparent_share") || id != ZeusTransformUtils.mapRes(R.id.btn_transparent_close, "id", "btn_transparent_close")) {
            return;
        }
        onBackPressed();
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void c() {
        if (ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveBrowserActivity.class)) {
            onBackPressed();
        } else {
            a.e eVar = this.az;
            if (eVar != null) {
                eVar.b();
            }
        }
        b("return");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void a(float f) {
        super.a(f);
        UIUtils.updateLayoutMargin(this.L, -3, (int) ((this.s ? UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) + an.a(5.0f) : an.a(5.0f)) + (an.a(16.0f) * (1.0f - f))), -3, -3);
    }

    private void u() {
        if (this.ag) {
            this.L.setVisibility(8);
        }
        if (this.aE && (!this.ag || 2 != ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getConfiguration().orientation)) {
            this.M.setVisibility(0);
            this.M.setAlpha(0.0f);
            if (this.s) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.M.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                marginLayoutParams.height = (int) (ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_title_bar_height, "dimen", "ttlive_title_bar_height")) + UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                this.M.setLayoutParams(marginLayoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.L.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                marginLayoutParams2.topMargin = an.a(5.0f) + UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                this.L.setLayoutParams(marginLayoutParams2);
            }
            a(new RoundRectWebView.a() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$hR_zN1eMGR7lbGsv7JyKjpnBiMQ
                @Override // com.bytedance.android.live.browser.webview.view.RoundRectWebView.a
                public final void onScrollChange(WebView webView, int i, int i2, int i3, int i4) {
                    n.this.a(webView, i, i2, i3, i4);
                }
            });
            return;
        }
        this.M.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(WebView webView, int i, int i2, int i3, int i4) {
        int i5;
        String str;
        float height = this.M.getHeight();
        if (height > 0.0f) {
            float f = i2 / height;
            if ((this.ag && this.u == 3) || !this.ag) {
                b(f);
            } else {
                this.M.setAlpha(0.0f);
            }
        } else {
            this.M.setAlpha(0.0f);
        }
        ImageView imageView = this.L;
        if (this.M.getAlpha() >= 1.0f) {
            i5 = R.drawable.ttlive_ic_webview_back_black;
            str = "ttlive_ic_webview_back_black";
        } else {
            i5 = R.drawable.ttlive_ic_webview_back_black_bg;
            str = "ttlive_ic_webview_back_black_bg";
        }
        imageView.setImageResource(ZeusTransformUtils.mapRes(i5, "drawable", str));
    }

    private void b(float f) {
        this.M.setAlpha(f);
        if (this.v != null) {
            this.v.a(Boolean.valueOf(f >= 1.0f));
        }
        if (f >= 1.0f) {
            ImmersedStatusBarUtils.setStatusBarLightMode((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
        } else {
            ImmersedStatusBarUtils.setStatusBarDarkMode((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void setOnPageLoadListener(ILiveWebCommonApi.OnPageLoadListener onPageLoadListener) {
        this.D = (ILiveWebCommonApi.OnPageLoadListener) ZeusTransformUtils.wrapperContextForParams(onPageLoadListener, ILiveWebCommonApi.OnPageLoadListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void a(a.e eVar) {
        this.az = (a.e) ZeusTransformUtils.wrapperContextForParams(eVar, a.e.class, "com.byted.broadcast.lite");
    }

    void a(RoundRectWebView.a aVar) {
        this.aA = (RoundRectWebView.a) ZeusTransformUtils.wrapperContextForParams(aVar, RoundRectWebView.a.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(c cVar) {
        this.E = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.android.live.browser.n nVar) {
        this.F = (com.bytedance.android.live.browser.n) ZeusTransformUtils.wrapperContextForParams(nVar, com.bytedance.android.live.browser.n.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void a(String str) {
        this.au = str;
    }

    public void handleMsg(Message message) {
        WebView webView;
        if (message.what != 10011 || isActive() || (webView = this.K) == null) {
            return;
        }
        try {
            webView.getSettings().setBlockNetworkLoads(true);
        } catch (Exception unused) {
        }
    }

    private void v() {
        WebView webView = this.K;
        if (webView != null) {
            webView.clearCache(false);
            JSONObject jSONObject = this.ah;
            if (jSONObject != null && jSONObject.length() > 0) {
                HashMap hashMap = new HashMap();
                com.bytedance.android.live.browser.webview.util.c.a((HashMap<String, String>) hashMap, (String) null, this.ah);
                com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, hashMap);
                return;
            }
            com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, this.aj.getReferer(), true);
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.newmethods.l.a
    public void b() {
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        FrameLayout frameLayout = this.O;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.b
    public boolean e() {
        return this.S > 0;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        super.a(charSequence2);
        TextView textView = this.N;
        if (textView != null) {
            textView.setText(charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTLiveBrowserFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a extends com.bytedance.android.live.browser.webview.a.b {
        a() {
            super(n.this);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, i);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (!n.this.aj.getUseReceivedTitle() || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(n.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || StringUtils.isEmpty(str) || TextUtils.equals("about:blank", str)) {
                return;
            }
            n.this.a((CharSequence) str);
            if (n.this.E != null) {
                n.this.E.a(str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            WebChromeClient.CustomViewCallback customViewCallback2 = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.wrapperContextForParams(customViewCallback, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
            if (n.this.af) {
                if (n.this.I != null) {
                    customViewCallback2.onCustomViewHidden();
                    return;
                }
                n.this.l();
                n.a(n.this, customViewCallback2);
                n.this.H.addView(view);
                n.this.I = view;
                UIUtils.requestOrienation((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(n.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), true);
                n.this.H.setVisibility(0);
                n.this.H.requestFocus();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (n.this.I == null) {
                n.a(n.this, (WebChromeClient.CustomViewCallback) null);
                return;
            }
            n.this.m();
            n.this.H.setVisibility(8);
            n.this.H.removeView(n.this.I);
            UIUtils.requestOrienation((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(n.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), false);
            n.this.I = null;
            n.this.J.onCustomViewHidden();
        }

        @Override // android.webkit.WebChromeClient
        public void onConsoleMessage(String str, int i, String str2) {
            if (Logger.debug()) {
                Logger.d("LiveBrowserFragment", str + " -- line " + i);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) ZeusTransformUtils.wrapperContextForParams(callback, GeolocationPermissions.Callback.class, "com.byted.broadcast.lite");
            if (n.this.ai != null) {
                n.this.ai.a(str, callback2);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            if (n.this.ai != null) {
                n.this.ai.d();
            }
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            if (n.this.h.getHidePoster()) {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
            }
            return super.getDefaultVideoPoster();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        Uri parse = Uri.parse(str);
        String path = parse.getPath() == null ? "" : parse.getPath();
        return path.endsWith("jpg") || path.endsWith("jpeg") || path.endsWith("png") || path.endsWith("gif") || path.endsWith("ico");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final WebView webView, final String str) {
        Uri parse = Uri.parse(str);
        com.facebook.imagepipeline.core.h c2 = com.facebook.drawee.backends.pipeline.c.c();
        if (c2.a(parse)) {
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, str, true);
        } else {
            c2.c(parse).a(new com.facebook.b.b<Boolean>() { // from class: com.bytedance.android.live.browser.webview.b.n.2
                public void onNewResultImpl(com.facebook.b.c<Boolean> cVar) {
                    com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
                    if (!cVar2.b() || cVar2.d() == null) {
                        LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, str, false);
                    } else if (((Boolean) ZeusTransformUtils.preCheckCast(cVar2.d(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, str, true);
                    } else {
                        LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, str, false);
                    }
                }

                public void onFailureImpl(com.facebook.b.c<Boolean> cVar) {
                    LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, str, false);
                }
            }, AsyncTask.THREAD_POOL_EXECUTOR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String path = new URL(str).getPath();
            if (path.endsWith(".htm") || path.endsWith(".html") || path.endsWith(".css")) {
                return true;
            }
            return path.endsWith(".js");
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    /* compiled from: TTLiveBrowserFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class b extends com.bytedance.android.live.browser.webview.a.a {
        b(WebViewClient webViewClient) {
            super(webViewClient);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            com.bytedance.android.live.browser.webview.k.b();
            if (!TextUtils.isEmpty(str) && n.this.aj.getOfflineEnable()) {
                WebResourceResponse a2 = com.bytedance.android.live.browser.offline.c.f2473a.a(str, webView);
                if (a2 == null) {
                    if (n.this.f(str)) {
                        com.bytedance.android.live.browser.webview.k.a(n.this.C, str, 1);
                    }
                    LiveWebViewMonitorInnerHelper.f2460b.a().b(webView, str, false);
                } else {
                    if (TextUtils.equals("text/html", a2.getMimeType())) {
                        n.this.at = System.currentTimeMillis();
                        n.this.av.put("intercept_delay", Long.valueOf((n.this.at - n.this.as) / 1000));
                        n.this.ay = 1;
                    }
                    if (n.this.f(str)) {
                        com.bytedance.android.live.browser.webview.k.a(n.this.C, str, 0);
                    }
                    LiveWebViewMonitorInnerHelper.f2460b.a().b(webView, str, true);
                    if (n.this.e(str)) {
                        n.this.a(webView, str);
                    }
                    return a2;
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        public void onLoadResource(WebView webView, String str) {
            if (Logger.debug() && !com.bytedance.android.live.browser.webview.util.c.a(str)) {
                Logger.d("LiveBrowserFragment", "onLoadResource " + str);
            }
            super.onLoadResource(webView, str);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (Logger.debug()) {
                Logger.d("LiveBrowserFragment", "shouldOverrideUrlLoading " + str);
            }
            if (n.this.h.getIsOutUrl().booleanValue()) {
                LiveSecLinkManager.a(webView, str);
            }
            if (super.shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
            try {
                Uri parse = Uri.parse(str);
                String lowerCase = parse.getScheme().toLowerCase();
                if (!TextUtils.isEmpty(lowerCase) && !"about".equals(lowerCase) && !"http".equals(lowerCase) && !"https".equals(lowerCase)) {
                    return ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(n.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), parse);
                }
            } catch (Exception e) {
                Logger.w("TAG", "view url " + str + " exception: " + e);
            }
            return false;
        }

        @Override // com.bytedance.android.live.browser.webview.a.a
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            n.this.ad = System.currentTimeMillis();
            if (Logger.debug()) {
                Logger.v("LiveBrowserFragment", "onReceivedError " + str2 + ", time " + n.this.ad);
            }
            n.this.w();
            n.this.ao = true;
            if (n.this.Q != null) {
                n.this.Q.setVisibility(0);
                n.this.P.setVisibility(8);
                UIUtils.setViewBackgroundWithPadding(n.this.y, ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white"));
            }
            if (n.this.D != null) {
                n.this.D.onPageReceivedError(i);
            }
            if (n.this.ap != null) {
                n.this.ap.a(i, str);
            }
            n.this.b(1);
            LiveHybridMonitor.a("web", "", n.this.d, "TTLiveBrowserFragment#onReceivedError()", 1, str, null);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, i, str, str2);
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
            super.onReceivedError(webView, webResourceRequest2, webResourceError);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, webResourceRequest2, webResourceError);
            LiveHybridMonitor.a("web", "", n.this.d, "TTLiveBrowserFragment#onReceivedError()", 1, webResourceError.toString(), null);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hybrid_type", LiveTraceSchemaMonitor.a.WEB);
                LiveTraceSchemaMonitor.a(a.EnumC0099a.HYBRID, LiveTraceSchemaMonitor.b.HYBRID_WEB_LOAD_FAIL, "web页面加载失败：" + webResourceError.toString(), n.this.d, "TTLiveBrowserFragment", jSONObject);
            } catch (Throwable unused) {
            }
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
            super.onReceivedHttpError(webView, webResourceRequest2, webResourceResponse);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, webResourceRequest2, webResourceResponse);
            LiveHybridMonitor.a("web", "", n.this.d, "TTLiveBrowserFragment#onReceivedError()", 1, webResourceResponse.toString(), null);
        }

        public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
            if (Logger.debug()) {
                Logger.v("LiveBrowserFragment", "doUpdateVisitedHistory " + webView.getUrl() + " " + str + " " + z);
            }
            super.doUpdateVisitedHistory(webView, str, z);
        }

        @Override // com.bytedance.android.live.browser.webview.a.a
        public void onPageFinished(WebView webView, String str) {
            LiveWebViewMonitorInnerHelper.f2460b.a().b(webView, str);
            n.this.ad = System.currentTimeMillis();
            if (Logger.debug()) {
                Logger.v("LiveBrowserFragment", "onPageFinished " + str + ", time " + n.this.ad);
            }
            if (n.this.D != null) {
                n.this.D.onPageFinished();
            }
            if (n.this.G) {
                webView.clearHistory();
                n.this.G = false;
            }
            super.onPageFinished(webView, str);
            if (TextUtils.isEmpty(n.this.h.getTitle()) && n.this.K != null) {
                n.this.n.setText(n.this.K.getTitle());
            }
            if (!n.this.h.getHideLoading()) {
                n.this.w();
            }
            if (n.this.K != null) {
                n nVar = n.this;
                nVar.t = nVar.K.getTitle();
                n.this.N.setText(n.this.t);
            }
            if (n.this.ao && n.this.Q != null) {
                UIUtils.setViewVisibility(n.this.Q, 0);
                UIUtils.setViewVisibility(n.this.P, 8);
                UIUtils.setViewBackgroundWithPadding(n.this.y, ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white"));
            }
            if (n.this.V && n.this.K != null) {
                TTLiveWebViewInjectHelper.f3229a.a(webView);
            }
            n.this.k();
            n.this.x();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("visible", true);
                n.this.a("H5_visibilityChange", (String) jSONObject);
            } catch (Throwable unused) {
            }
            n.this.r();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("hybrid_type", LiveTraceSchemaMonitor.a.WEB);
                LiveTraceSchemaMonitor.a(a.EnumC0099a.HYBRID, LiveTraceSchemaMonitor.b.SUCCESS, "web页面加载成功", str, "TTLiveBrowserFragment", jSONObject2);
            } catch (Throwable unused2) {
            }
        }

        @Override // com.bytedance.android.live.browser.webview.a.a
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            GlobalPropsParams a2 = HybridParamUtil.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(n.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), n.this.f, true, str);
            if (a2 != null) {
                a2.h(str);
                a2.i(n.this.i());
                a2.b(n.this.ay);
            }
            n.this.a(a2);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, str, bitmap);
            n.this.ar = System.currentTimeMillis();
            n.this.ao = false;
            if (!TextUtils.equals(str, "about:blank")) {
                UIUtils.setViewBackgroundWithPadding(n.this.y, ZeusTransformUtils.mapRes(R.color.ttlive_transparent, "color", "ttlive_transparent"));
                UIUtils.setViewVisibility(n.this.Q, 8);
                UIUtils.setViewVisibility(n.this.P, 0);
            }
            if (Logger.debug()) {
                Logger.v("LiveBrowserFragment", "onPageStarted " + str + ", time " + n.this.ar);
            }
            n.this.ak = str;
            n.this.av.put("constrution_duration", Long.valueOf((n.this.ar - n.this.aq) / 1000));
            if (n.this.D != null) {
                n.this.D.onPageStarted();
            }
            try {
                com.bytedance.android.live.browser.webview.util.c.a(n.this.K, "live/business-start", (ValueCallback<String>) null);
            } catch (Exception unused) {
            }
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
            HashMap hashMap = new HashMap();
            hashMap.put("event_name", "webview_receive_ssl_error");
            hashMap.put("error_detail", sslError.toString());
            com.bytedance.android.livesdk.u.j.b().c("ttlive_exception", hashMap);
            n.this.k();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("url", webView != null ? webView.getUrl() : "");
            hashMap2.put("error_url", sslError.getUrl());
            hashMap2.put("error_detail", sslError.toString());
            com.bytedance.android.live.core.monitor.f.a(com.bytedance.android.live.core.monitor.e.b("webview_receive_ssl_error"), sslError.getPrimaryError(), hashMap2);
            LiveHybridMonitor.a("web", "", n.this.d, "TTLiveBrowserFragment#onReceivedError()", 1, sslError.toString(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            y();
            return;
        }
        WebView webView = this.K;
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$j80yjA1XX75u4ReuWLAeMIRzhKw
                @Override // java.lang.Runnable
                public final void run() {
                    n.this.y();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (!this.h.getEnableShare() || Build.VERSION.SDK_INT < 19) {
            return;
        }
        this.K.evaluateJavascript("document.title", new ValueCallback() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$Hp5J33M8_mJXbvjf3rZWZ0u_9Yc
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                n.this.j((String) obj);
            }
        });
        this.K.evaluateJavascript("document.getElementsByName('description')[0].content", new ValueCallback() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$mVj1_-0Z_UUR_f47AlOOw6tDlac
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                n.this.i((String) obj);
            }
        });
        this.K.evaluateJavascript("document.getElementsByTagName('link')[0].href", new ValueCallback() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$cQiRPrB-wcyzzQsOROnQWUyA6b8
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                n.this.h((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(String str) {
        this.al = g(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(String str) {
        this.am = g(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        this.an = g(str);
    }

    private String g(String str) {
        return str.replace("\"", "");
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.aD.onNext(Pair.create(Integer.valueOf(i), iArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e H() {
        return new l(this);
    }

    private void z() {
        this.ai.a("cancelLoading", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$Bqs85ao8tmOy1VXZC6yVaPfzweY
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e H;
                H = n.this.H();
                return H;
            }
        });
        this.ai.a("uploadPhoto", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$3UPbYs_QlTYMEhsGqeYm1BRWilg
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e G;
                G = n.this.G();
                return G;
            }
        });
        this.ai.a("uploadPicture", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$6b5uVucHEgslS5exWP-6Y27nKfs
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e F;
                F = n.this.F();
                return F;
            }
        });
        this.ai.a("uploadVideo", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$xAaenHrDK0o3r0nLqo4oW4BQUeo
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e E;
                E = n.this.E();
                return E;
            }
        });
        this.ai.a("ocrTakePhoto", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$srKhpebiOWaeJGBmS0QPPn6AyhU
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e D;
                D = n.this.D();
                return D;
            }
        });
        this.ai.a("phoneNumberPicker", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$MGOySW2OoAFFqIcUWvHyjy8P1Dw
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e C;
                C = n.this.C();
                return C;
            }
        });
        final Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            this.ai.a("calendar", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$RCVbIZ9q8iFM4p8yMP53Vujq2II
                public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                    com.bytedance.ies.web.jsbridge2.e a2;
                    a2 = n.this.a(context);
                    return a2;
                }
            });
        }
        this.ai.a("ttliveMonitorPage", (com.bytedance.ies.web.a.d) new com.bytedance.android.live.browser.jsbridge.d.a(new WeakReference(this)));
        this.ai.a("upload", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$udGIttOW_yVljDTXO6f_n_-hxDg
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e A;
                A = n.this.A();
                return A;
            }
        });
        this.ai.a("lynxReleaseSendLog", (com.bytedance.ies.web.jsbridge2.f) new com.bytedance.ies.web.jsbridge2.f<JsonObject, Object>() { // from class: com.bytedance.android.live.browser.webview.b.n.3
            public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
                return a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.live.browser.webview.b.n$3$1] */
            public Object a(JsonObject jsonObject, com.bytedance.ies.web.jsbridge2.g gVar) {
                JsonElement jsonElement = jsonObject.get("eventName");
                if (jsonElement != null && jsonElement.isJsonPrimitive() && !TextUtils.isEmpty(jsonElement.getAsJsonPrimitive().getAsString())) {
                    n.this.aw.put(jsonElement.getAsString(), GsonHelper.getDefault().fromJson(jsonObject.get("params"), new TypeToken<Map<String, String>>() { // from class: com.bytedance.android.live.browser.webview.b.n.3.1
                    }.getType()));
                }
                return null;
            }
        });
        this.ai.a("fullParamsSharePanel", (e.b) $$Lambda$T_JySdBugqeLruKdrylRIP83DQQ.INSTANCE);
        DialogFragment dialogFragment = this.ax;
        if (dialogFragment != null) {
            this.ai.a(ILivePushWrapper.ClickTypeWrapper.CLOSE, (com.bytedance.ies.web.jsbridge2.f) this.B.a(dialogFragment));
            this.ai.a("closeAndOpen", (com.bytedance.ies.web.jsbridge2.f) this.B.b(this.ax));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e G() {
        com.bytedance.android.live.browser.jsbridge.i.b bVar = new com.bytedance.android.live.browser.jsbridge.i.b(this);
        this.Y = bVar;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e F() {
        com.bytedance.android.live.browser.jsbridge.i.c cVar = new com.bytedance.android.live.browser.jsbridge.i.c(this);
        this.aa = cVar;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e E() {
        d dVar = new d(this);
        this.Z = dVar;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e D() {
        aq aqVar = new aq(this);
        this.ac = aqVar;
        return aqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e C() {
        ab abVar = new ab(this);
        this.ab = abVar;
        return abVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e a(Context context) {
        return new CalendarMethod((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), new ICalendarManager.IPermissionHandler() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$DoN8-05ny162YyZG8_TA6xegSKw
            public final Single requestCalendarPermission() {
                Single B;
                B = n.this.B();
                return B;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Single B() {
        Single firstOrError = this.aD.filter(new Predicate() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$hl5ZmC_Sxb5TO4JqTsJeI3whF3M
            public final boolean test(Object obj) {
                boolean b2;
                b2 = n.b((Pair) obj);
                return b2;
            }
        }).map(new Function() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$n$C9rLtRd5-GgXq5bMj6xLQBfFyIQ
            public final Object apply(Object obj) {
                int[] a2;
                a2 = n.a((Pair) obj);
                return a2;
            }
        }).firstOrError();
        ZeusTransformUtils.requestPermissions(this, new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}, 1000, "com.byted.broadcast.lite");
        return firstOrError;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int[] a(Pair pair) throws Exception {
        return (int[]) pair.second;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(Pair pair) throws Exception {
        return ((Integer) ZeusTransformUtils.preCheckCast(pair.first, Integer.class, "com.byted.broadcast.lite")).intValue() == 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e A() {
        com.bytedance.android.live.browser.jsbridge.i.a aVar = new com.bytedance.android.live.browser.jsbridge.i.a(this);
        this.aC = aVar;
        return aVar;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void f_() {
        this.av.put("first_loaded", Long.valueOf((System.currentTimeMillis() - this.aq) / 1000));
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void a(long j) {
        this.ap.b();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void b(String str, Object obj) {
        this.av.put(str, obj);
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public boolean g() {
        return this.h.getShowBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        if (TextUtils.isEmpty(this.au)) {
            return;
        }
        com.bytedance.android.live.core.monitor.f.a(this.au, i, this.av);
        this.au = null;
        this.av = null;
    }
}
