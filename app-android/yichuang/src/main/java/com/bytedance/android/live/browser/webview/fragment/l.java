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
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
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
import com.bytedance.android.live.browser.n;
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
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.schema.helper.HybridParamHelper;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.android.live.uikit.layout.FullscreenVideoFrame;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.chatroom.widget.g;
import com.bytedance.android.livesdk.f;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.base.ILiveBrowserActivity;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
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

/* compiled from: SimpleBrowserFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class l extends com.bytedance.android.live.browser.webview.fragment.a implements View.OnClickListener, a.InterfaceC0082a, e, l.a, a.b, ILiveBrowserFragment, WeakHandler.IHandler {

    @Inject
    H5Service A;

    @Inject
    IJsBridgeService B;
    private String C;
    private ILiveWebCommonApi.OnPageLoadListener D;
    private c E;
    private n F;
    private FullscreenVideoFrame H;
    private View I;
    private WebChromeClient.CustomViewCallback J;
    private WebView K;
    private FrameLayout L;
    private ViewGroup M;
    private View N;
    private View O;
    private int P;
    private com.bytedance.android.live.uikit.toast.a Q;
    private a R;
    private com.bytedance.android.live.browser.jsbridge.i.b S;
    private d T;
    private com.bytedance.android.live.browser.jsbridge.i.c U;
    private ab V;
    private aq W;
    private Handler Y;
    private JSONObject aa;
    private IJsBridgeManager ab;
    private WebHybridParamVo ac;
    private String ad;
    private String ae;
    private String af;
    private String ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private com.bytedance.android.livesdk.i.c.a ak;
    private com.bytedance.android.live.browser.jsbridge.i.a av;
    protected View y;

    @Inject
    IPrefetchProcessor z;
    private boolean G = true;
    private long X = 0;
    private boolean Z = true;
    private long al = 0;
    private long am = 0;
    private long an = 0;
    private long ao = 0;
    private String ap = null;
    private Map<String, Object> aq = new HashMap();
    private Map<String, Map<String, String>> ar = new HashMap();
    private DialogFragment as = null;
    private int at = 0;
    private View.OnClickListener au = new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$_juWr3GpkAmftCGplzOebtQlF88
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            l.this.b(view);
        }
    };
    private PublishSubject<Pair<Integer, int[]>> aw = PublishSubject.create();

    /* compiled from: SimpleBrowserFragment.java */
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

    public Fragment getFragment() {
        return this;
    }

    static /* synthetic */ WebChromeClient.CustomViewCallback a(l lVar, WebChromeClient.CustomViewCallback customViewCallback) {
        WebChromeClient.CustomViewCallback customViewCallback2 = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.wrapperContextForParams(customViewCallback, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
        lVar.J = customViewCallback2;
        return customViewCallback2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.web_retry, "id", "web_retry")) {
            p();
        }
    }

    public static l b(Bundle bundle) {
        l lVar = new l();
        lVar.setArguments(HybridParamHelper.a(bundle));
        return lVar;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c(getArguments());
        BrowserServiceImpl.INSTANCE.a().c().a(this);
        if (Build.VERSION.SDK_INT >= 19 && (k.a() || this.ah)) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        this.Y = new WeakHandler(this);
        this.Z = ((Boolean) ZeusTransformUtils.preCheckCast(j.f3248c.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                this.ah = arguments.getBoolean("bundle_webview_debug_enable", false);
                if (!StringUtils.isEmpty(this.ac.getHeadStr())) {
                    this.aa = new JSONObject(this.ac.getHeadStr());
                }
                this.ai = arguments.getBoolean("bundle_webiew_debug_inject", false);
            } catch (JSONException unused) {
            }
        }
        this.ac.a(this.A.a().b());
    }

    @Override // com.bytedance.android.live.container.ILiveHybridFragmentContainer
    public boolean a() {
        WebView webView = this.K;
        return webView != null && webView.canGoBack();
    }

    public void a(View view) {
        this.y = view.findViewById(ZeusTransformUtils.mapRes(R.id.root_view, "id", "root_view"));
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.title_bar_shadow, "id", "title_bar_shadow"));
        View findViewById2 = this.j.findViewById(ZeusTransformUtils.mapRes(R.id.back, "id", "back"));
        findViewById2.setOnClickListener(this.au);
        f.a(findViewById2, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")));
        this.M = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.N = view.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_fail, "id", "web_view_fail"));
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.web_retry, "id", "web_retry"));
        this.O = findViewById3;
        findViewById3.setOnClickListener(this.au);
        this.L = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ss_html_progessbar, "id", "ss_html_progessbar")), FrameLayout.class, "com.byted.broadcast.lite");
        this.L.addView(new g((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), new FrameLayout.LayoutParams(-2, -1));
        if (this.h.getHideLoading()) {
            this.L.setVisibility(8);
        }
        FullscreenVideoFrame fullscreenVideoFrame = (FullscreenVideoFrame) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.customview_layout, "id", "customview_layout")), FullscreenVideoFrame.class, "com.byted.broadcast.lite");
        this.H = fullscreenVideoFrame;
        fullscreenVideoFrame.setListener(new FullscreenVideoFrame.a() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$vdcoau6cwY_AoabOWh97hZeYCZk
            public final void onHideFullscreenVideoFrame() {
                l.this.G();
            }
        });
        if (this.h.getHideNavBar()) {
            findViewById.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        a aVar = this.R;
        if (aVar != null) {
            aVar.onHideCustomView();
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void b(String str) {
        com.bytedance.android.live.browser.webview.util.a.a(str, this.f3158a);
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void d() {
        s();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        try {
            View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_browser_fragment, "layout", "ttlive_browser_fragment"), viewGroup, false, "com.byted.broadcast.lite");
            a(inflate);
            this.al = System.currentTimeMillis();
            this.aq.put("webview_cache", 0);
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
            this.M.addView(webView);
            this.K.setScrollBarStyle(0);
            this.K.setBackgroundColor(this.f3160c);
            if (ZeusTransformUtils.instanceOf(this.K, RoundRectWebView.class)) {
                ((RoundRectWebView) ZeusTransformUtils.preCheckCast(this.K, RoundRectWebView.class, "com.byted.broadcast.lite")).setOnScrollChangeListener(new RoundRectWebView.a() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$Jnb8B7YPVEDW9KM7MpBFDp26KEg
                    @Override // com.bytedance.android.live.browser.webview.view.RoundRectWebView.a
                    public final void onScrollChange(WebView webView2, int i, int i2, int i3, int i4) {
                        l.this.a(webView2, i, i2, i3, i4);
                    }
                });
            }
            q();
            CookieManager.getInstance().setAcceptCookie(true);
            this.K.setVerticalScrollBarEnabled(false);
            com.bytedance.android.live.browser.webview.f.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).a(!this.ac.getNoHardwareAccelerated()).a(this.K);
            this.R = new a();
            if (this.ac.getLoadNoCache()) {
                this.K.getSettings().setCacheMode(2);
            } else {
                this.K.getSettings().setCacheMode(this.ac.getD() ? 1 : -1);
            }
            this.aq.put("page_cache", Integer.valueOf(this.K.getSettings().getCacheMode()));
            IJsBridgeManager a2 = this.B.a((ILiveHybridContainer) this, this.K, (WebViewClient) new b(null), (WebChromeClient) this.R, 1);
            this.ab = a2;
            this.z.a(a2);
            if (this.g != null) {
                this.g.a(this.ab);
            }
            x();
            this.an = System.currentTimeMillis();
            this.d = SecurityHelper.a(this.d);
            JSONObject jSONObject = this.aa;
            if (jSONObject != null && jSONObject.length() > 0) {
                HashMap hashMap = new HashMap();
                com.bytedance.android.live.browser.webview.util.c.a((HashMap<String, String>) hashMap, (String) null, this.aa);
                com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, hashMap);
            } else {
                com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, this.ac.getReferer(), true);
            }
            com.bytedance.android.livesdk.i.c.a aVar = new com.bytedance.android.livesdk.i.c.a(this.C, this.d, this.F);
            this.ak = aVar;
            aVar.a();
            this.K.setDownloadListener(new DownloadListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$IGO_lG-jBPu450EUR9vIwmkeLmw
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    l.this.a(str, str2, str3, str4, j);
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
    public /* synthetic */ void a(WebView webView, int i, int i2, int i3, int i4) {
        this.P = i2;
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
            Handler handler = this.Y;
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
        com.bytedance.android.live.uikit.toast.a aVar = this.Q;
        if (aVar != null) {
            aVar.h();
        }
        if (this.K != null && this.ac.getSaleShowStatus() != -1) {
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
        if (this.Y == null || generatePluginActivity == null || generatePluginActivity.isFinishing()) {
            return;
        }
        this.Y.sendEmptyMessageDelayed(10011, 120000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        com.bytedance.android.live.uikit.toast.a aVar = this.Q;
        if (aVar != null) {
            aVar.f();
            this.Q = null;
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.android.livesdk.i.c.a aVar = this.ak;
        if (aVar != null && this.X == 0) {
            aVar.c();
        }
        b(0);
        IJsBridgeManager iJsBridgeManager = this.ab;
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
        Handler handler = this.Y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.ar.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, Map<String, String>>> it = this.ar.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (!((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite")).containsKey("duration")) {
                ((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(System.currentTimeMillis() - this.am));
            }
            h.a().a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
        this.ar.clear();
    }

    public void c(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        WebHybridParamVo webHybridParamVo = (WebHybridParamVo) ZeusTransformUtils.preCheckCast(bundle.getParcelable("hybrid_web_vo"), WebHybridParamVo.class, "com.byted.broadcast.lite");
        this.ac = webHybridParamVo;
        if (webHybridParamVo == null) {
            this.ac = WebHybridParamVo.a(this.h);
        }
        com.bytedance.android.live.core.b.a.c("tag_hybrid_parse", "SimpleBrowserFragment->init" + this.ac.toString());
    }

    @Override // androidx.fragment.app.Fragment
    public boolean shouldShowRequestPermissionRationale(String str) {
        return super.shouldShowRequestPermissionRationale(str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        a aVar = this.R;
        if (aVar != null) {
            aVar.a(i, i2, intent);
        }
        com.bytedance.android.live.browser.jsbridge.i.b bVar = this.S;
        if (bVar != null) {
            bVar.a(i, i2, intent);
        }
        com.bytedance.android.live.browser.jsbridge.i.c cVar = this.U;
        if (cVar != null) {
            cVar.a(i, i2, intent);
        }
        d dVar = this.T;
        if (dVar != null) {
            dVar.a(i, i2, intent);
        }
        com.bytedance.android.live.browser.jsbridge.i.a aVar2 = this.av;
        if (aVar2 != null) {
            aVar2.a(i, i2, intent);
        }
        aq aqVar = this.W;
        if (aqVar != null) {
            aqVar.a(i, i2, intent);
        }
        ab abVar = this.V;
        if (abVar != null) {
            abVar.a(i, i2, intent, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    void p() {
        t();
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
            r();
        }
    }

    private void q() {
        if (k.a()) {
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            textView.setText("H5");
            textView.setBackgroundColor(Color.parseColor("#88008800"));
            textView.setTextColor(Color.parseColor("#FFFFFF"));
            textView.setTextSize(1, 14.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388661;
            this.M.addView(textView, layoutParams);
            HybridDebugTool.f2434a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.M, this.d, false, this.h.getOriginSchema());
        }
    }

    private void r() {
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(generatePluginActivity, ILiveBrowserActivity.class)) {
            generatePluginActivity.finish();
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a, com.bytedance.android.live.browser.jsbridge.e
    public <T> void a(String str, T t) {
        IJsBridgeManager iJsBridgeManager = this.ab;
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
        } else if (this.f3159b != null) {
            this.f3159b.b();
        }
        b("return");
    }

    private void s() {
        if (TextUtils.isEmpty(this.ad)) {
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void setOnPageLoadListener(ILiveWebCommonApi.OnPageLoadListener onPageLoadListener) {
        this.D = (ILiveWebCommonApi.OnPageLoadListener) ZeusTransformUtils.wrapperContextForParams(onPageLoadListener, ILiveWebCommonApi.OnPageLoadListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void a(String str) {
        this.ap = str;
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

    private void t() {
        WebView webView = this.K;
        if (webView != null) {
            webView.clearCache(false);
            JSONObject jSONObject = this.aa;
            if (jSONObject != null && jSONObject.length() > 0) {
                HashMap hashMap = new HashMap();
                com.bytedance.android.live.browser.webview.util.c.a((HashMap<String, String>) hashMap, (String) null, this.aa);
                com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, hashMap);
                return;
            }
            com.bytedance.android.live.browser.webview.util.c.a(this.d, this.K, this.ac.getReferer(), true);
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.newmethods.l.a
    public void b() {
        u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        FrameLayout frameLayout = this.L;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.b
    public boolean e() {
        return this.P > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SimpleBrowserFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a extends com.bytedance.android.live.browser.webview.a.b {
        a() {
            super(l.this);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, i);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (!l.this.ac.getUseReceivedTitle() || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(l.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || StringUtils.isEmpty(str) || TextUtils.equals("about:blank", str)) {
                return;
            }
            l.this.a((CharSequence) str);
            if (l.this.E != null) {
                l.this.E.a(str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            WebChromeClient.CustomViewCallback customViewCallback2 = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.wrapperContextForParams(customViewCallback, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
            if (l.this.Z) {
                if (l.this.I != null) {
                    customViewCallback2.onCustomViewHidden();
                    return;
                }
                l.this.l();
                l.a(l.this, customViewCallback2);
                l.this.H.addView(view);
                l.this.I = view;
                UIUtils.requestOrienation((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(l.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), true);
                l.this.H.setVisibility(0);
                l.this.H.requestFocus();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (l.this.I == null) {
                l.a(l.this, (WebChromeClient.CustomViewCallback) null);
                return;
            }
            l.this.m();
            l.this.H.setVisibility(8);
            l.this.H.removeView(l.this.I);
            UIUtils.requestOrienation((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(l.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), false);
            l.this.I = null;
            l.this.J.onCustomViewHidden();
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
            if (l.this.ab != null) {
                l.this.ab.a(str, callback2);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            if (l.this.ab != null) {
                l.this.ab.d();
            }
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            if (l.this.h.getHidePoster()) {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
            }
            return super.getDefaultVideoPoster();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str) {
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
            c2.c(parse).a(new com.facebook.b.b<Boolean>() { // from class: com.bytedance.android.live.browser.webview.b.l.1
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
    public boolean e(String str) {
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

    /* compiled from: SimpleBrowserFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class b extends com.bytedance.android.live.browser.webview.a.a {
        b(WebViewClient webViewClient) {
            super(webViewClient);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            com.bytedance.android.live.browser.webview.k.b();
            if (!TextUtils.isEmpty(str) && l.this.ac.getOfflineEnable()) {
                WebResourceResponse a2 = com.bytedance.android.live.browser.offline.c.f2473a.a(str, webView);
                if (a2 == null) {
                    if (l.this.e(str)) {
                        com.bytedance.android.live.browser.webview.k.a(l.this.C, str, 1);
                    }
                    LiveWebViewMonitorInnerHelper.f2460b.a().b(webView, str, false);
                } else {
                    if (TextUtils.equals("text/html", a2.getMimeType())) {
                        l.this.ao = System.currentTimeMillis();
                        l.this.aq.put("intercept_delay", Long.valueOf((l.this.ao - l.this.an) / 1000));
                        l.this.at = 1;
                    }
                    if (l.this.e(str)) {
                        com.bytedance.android.live.browser.webview.k.a(l.this.C, str, 0);
                    }
                    LiveWebViewMonitorInnerHelper.f2460b.a().b(webView, str, true);
                    if (l.this.d(str)) {
                        l.this.a(webView, str);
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
            if (l.this.h.getIsOutUrl().booleanValue()) {
                LiveSecLinkManager.a(webView, str);
            }
            if (super.shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
            try {
                Uri parse = Uri.parse(str);
                String lowerCase = parse.getScheme().toLowerCase();
                if (!TextUtils.isEmpty(lowerCase) && !"about".equals(lowerCase) && !"http".equals(lowerCase) && !"https".equals(lowerCase)) {
                    return ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(l.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), parse);
                }
            } catch (Exception e) {
                Logger.w("TAG", "view url " + str + " exception: " + e);
            }
            return false;
        }

        @Override // com.bytedance.android.live.browser.webview.a.a
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            l.this.X = System.currentTimeMillis();
            if (Logger.debug()) {
                Logger.v("LiveBrowserFragment", "onReceivedError " + str2 + ", time " + l.this.X);
            }
            l.this.u();
            l.this.aj = true;
            if (l.this.N != null) {
                l.this.N.setVisibility(0);
                l.this.M.setVisibility(8);
                UIUtils.setViewBackgroundWithPadding(l.this.y, ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white"));
            }
            if (l.this.D != null) {
                l.this.D.onPageReceivedError(i);
            }
            if (l.this.ak != null) {
                l.this.ak.a(i, str);
            }
            l.this.b(1);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, i, str, str2);
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
            super.onReceivedError(webView, webResourceRequest2, webResourceError);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, webResourceRequest2, webResourceError);
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
            super.onReceivedHttpError(webView, webResourceRequest2, webResourceResponse);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, webResourceRequest2, webResourceResponse);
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
            l.this.X = System.currentTimeMillis();
            if (Logger.debug()) {
                Logger.v("LiveBrowserFragment", "onPageFinished " + str + ", time " + l.this.X);
            }
            if (l.this.D != null) {
                l.this.D.onPageFinished();
            }
            if (l.this.G) {
                webView.clearHistory();
                l.this.G = false;
            }
            super.onPageFinished(webView, str);
            if (TextUtils.isEmpty(l.this.h.getTitle()) && l.this.K != null) {
                l.this.n.setText(l.this.K.getTitle());
            }
            if (!l.this.h.getHideLoading()) {
                l.this.u();
            }
            if (l.this.aj && l.this.N != null) {
                UIUtils.setViewVisibility(l.this.N, 0);
                UIUtils.setViewVisibility(l.this.M, 8);
                UIUtils.setViewBackgroundWithPadding(l.this.y, ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white"));
            }
            if (l.this.ai && l.this.K != null) {
                TTLiveWebViewInjectHelper.f3229a.a(webView);
            }
            l.this.k();
            l.this.v();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("visible", true);
                l.this.a("H5_visibilityChange", (String) jSONObject);
            } catch (Throwable unused) {
            }
        }

        @Override // com.bytedance.android.live.browser.webview.a.a
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            GlobalPropsParams a2 = HybridParamUtil.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(l.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), l.this.f, true, str);
            if (a2 != null) {
                a2.h(str);
                a2.i(l.this.i());
                a2.b(l.this.at);
            }
            l.this.a(a2);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(webView, str, bitmap);
            l.this.am = System.currentTimeMillis();
            l.this.aj = false;
            if (!TextUtils.equals(str, "about:blank")) {
                UIUtils.setViewBackgroundWithPadding(l.this.y, ZeusTransformUtils.mapRes(R.color.ttlive_transparent, "color", "ttlive_transparent"));
                UIUtils.setViewVisibility(l.this.N, 8);
                UIUtils.setViewVisibility(l.this.M, 0);
            }
            if (Logger.debug()) {
                Logger.v("LiveBrowserFragment", "onPageStarted " + str + ", time " + l.this.am);
            }
            l.this.ad = str;
            l.this.aq.put("constrution_duration", Long.valueOf((l.this.am - l.this.al) / 1000));
            if (l.this.D != null) {
                l.this.D.onPageStarted();
            }
            try {
                com.bytedance.android.live.browser.webview.util.c.a(l.this.K, "live/business-start", (ValueCallback<String>) null);
            } catch (Exception unused) {
            }
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
            HashMap hashMap = new HashMap();
            hashMap.put("event_name", "webview_receive_ssl_error");
            hashMap.put("error_detail", sslError.toString());
            com.bytedance.android.livesdk.u.j.b().c("ttlive_exception", hashMap);
            l.this.k();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("url", webView != null ? webView.getUrl() : "");
            hashMap2.put("error_url", sslError.getUrl());
            hashMap2.put("error_detail", sslError.toString());
            com.bytedance.android.live.core.monitor.f.a(com.bytedance.android.live.core.monitor.e.b("webview_receive_ssl_error"), sslError.getPrimaryError(), hashMap2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            w();
            return;
        }
        WebView webView = this.K;
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$AA6XwK_HOYgA0mHPVdWPDoNRNPA
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.w();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (!this.h.getEnableShare() || Build.VERSION.SDK_INT < 19) {
            return;
        }
        this.K.evaluateJavascript("document.title", new ValueCallback() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$uBMEIsmlhJwDSarCZc9sEj8dlYs
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                l.this.i((String) obj);
            }
        });
        this.K.evaluateJavascript("document.getElementsByName('description')[0].content", new ValueCallback() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$YKOb_VrFxPUl_-JiyrJOWrlWhPY
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                l.this.h((String) obj);
            }
        });
        this.K.evaluateJavascript("document.getElementsByTagName('link')[0].href", new ValueCallback() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$22Fmibs5eOkX1ECMd21YEoTIgiU
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                l.this.g((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(String str) {
        this.ae = f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        this.af = f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str) {
        this.ag = f(str);
    }

    private String f(String str) {
        return str.replace("\"", "");
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.aw.onNext(Pair.create(Integer.valueOf(i), iArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e F() {
        return new com.bytedance.android.live.browser.jsbridge.newmethods.l(this);
    }

    private void x() {
        this.ab.a("cancelLoading", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$UiadTPwqUM2R24BdK61Iyp6LoGc
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e F;
                F = l.this.F();
                return F;
            }
        });
        this.ab.a("uploadPhoto", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$IX67GRjieP8-wPvWfm6UaPv1cpY
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e E;
                E = l.this.E();
                return E;
            }
        });
        this.ab.a("uploadPicture", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$neAVoln4zNewYxq85yTNA28gdnc
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e D;
                D = l.this.D();
                return D;
            }
        });
        this.ab.a("uploadVideo", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$MeP6cB4Vb-wczpWac-3ljFQWoGY
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e C;
                C = l.this.C();
                return C;
            }
        });
        this.ab.a("ocrTakePhoto", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$hwASpqJRGAWig5u32Y-T8RQZpBA
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e B;
                B = l.this.B();
                return B;
            }
        });
        this.ab.a("phoneNumberPicker", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$la1nuGiX3_EZKjju-1SVSAWBI54
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e A;
                A = l.this.A();
                return A;
            }
        });
        final Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            this.ab.a("calendar", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$Sb-XwfOATEp0zj7wZpcbO2Iv-8k
                public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                    com.bytedance.ies.web.jsbridge2.e a2;
                    a2 = l.this.a(context);
                    return a2;
                }
            });
        }
        this.ab.a("ttliveMonitorPage", (com.bytedance.ies.web.a.d) new com.bytedance.android.live.browser.jsbridge.d.a(new WeakReference(this)));
        this.ab.a("upload", new e.b() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$9yE4KTyEkcIS-XjodANWFB46jYM
            public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                com.bytedance.ies.web.jsbridge2.e y;
                y = l.this.y();
                return y;
            }
        });
        this.ab.a("lynxReleaseSendLog", (com.bytedance.ies.web.jsbridge2.f) new com.bytedance.ies.web.jsbridge2.f<JsonObject, Object>() { // from class: com.bytedance.android.live.browser.webview.b.l.2
            public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
                return a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.live.browser.webview.b.l$2$1] */
            public Object a(JsonObject jsonObject, com.bytedance.ies.web.jsbridge2.g gVar) {
                JsonElement jsonElement = jsonObject.get("eventName");
                if (jsonElement != null && jsonElement.isJsonPrimitive() && !TextUtils.isEmpty(jsonElement.getAsJsonPrimitive().getAsString())) {
                    l.this.ar.put(jsonElement.getAsString(), GsonHelper.getDefault().fromJson(jsonObject.get("params"), new TypeToken<Map<String, String>>() { // from class: com.bytedance.android.live.browser.webview.b.l.2.1
                    }.getType()));
                }
                return null;
            }
        });
        this.ab.a("fullParamsSharePanel", (e.b) $$Lambda$T_JySdBugqeLruKdrylRIP83DQQ.INSTANCE);
        DialogFragment dialogFragment = this.as;
        if (dialogFragment != null) {
            this.ab.a(ILivePushWrapper.ClickTypeWrapper.CLOSE, (com.bytedance.ies.web.jsbridge2.f) this.B.a(dialogFragment));
            this.ab.a("closeAndOpen", (com.bytedance.ies.web.jsbridge2.f) this.B.b(this.as));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e E() {
        com.bytedance.android.live.browser.jsbridge.i.b bVar = new com.bytedance.android.live.browser.jsbridge.i.b(this);
        this.S = bVar;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e D() {
        com.bytedance.android.live.browser.jsbridge.i.c cVar = new com.bytedance.android.live.browser.jsbridge.i.c(this);
        this.U = cVar;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e C() {
        d dVar = new d(this);
        this.T = dVar;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e B() {
        aq aqVar = new aq(this);
        this.W = aqVar;
        return aqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e A() {
        ab abVar = new ab(this);
        this.V = abVar;
        return abVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e a(Context context) {
        return new CalendarMethod((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), new ICalendarManager.IPermissionHandler() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$aexl2G6TlttaSAGtE5GnAE0NZXQ
            public final Single requestCalendarPermission() {
                Single z;
                z = l.this.z();
                return z;
            }
        });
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
    public /* synthetic */ Single z() {
        Single firstOrError = this.aw.filter(new Predicate() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$MNQAJa0d-BV1Ms1vNklmGqafIfI
            public final boolean test(Object obj) {
                boolean b2;
                b2 = l.b((Pair) obj);
                return b2;
            }
        }).map(new Function() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$l$kadpigB5yNlKu_PVTvhE2IRtZ0U
            public final Object apply(Object obj) {
                int[] a2;
                a2 = l.a((Pair) obj);
                return a2;
            }
        }).firstOrError();
        ZeusTransformUtils.requestPermissions(this, new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}, 1000, "com.byted.broadcast.lite");
        return firstOrError;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.ies.web.jsbridge2.e y() {
        com.bytedance.android.live.browser.jsbridge.i.a aVar = new com.bytedance.android.live.browser.jsbridge.i.a(this);
        this.av = aVar;
        return aVar;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void f_() {
        this.aq.put("first_loaded", Long.valueOf((System.currentTimeMillis() - this.al) / 1000));
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void a(long j) {
        this.ak.b();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.a.InterfaceC0082a
    public void b(String str, Object obj) {
        this.aq.put(str, obj);
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public boolean g() {
        return this.h.getShowBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        if (TextUtils.isEmpty(this.ap)) {
            return;
        }
        com.bytedance.android.live.core.monitor.f.a(this.ap, i, this.aq);
        this.ap = null;
        this.aq = null;
    }
}
