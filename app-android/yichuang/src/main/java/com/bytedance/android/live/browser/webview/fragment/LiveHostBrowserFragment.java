package com.bytedance.android.live.browser.webview.fragment;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.webview.fragment.a;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.SimpleShareCallback;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.ILivePageLoadListener;
import com.bytedance.android.livehostapi.foundation.depend.IWebScrollStateChangeListener;
import com.bytedance.android.livehostapi.foundation.depend.IWebViewContainer;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.widget.roundcorner.LiveRoundedFrameLayout;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveHostBrowserFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001AB\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u0005H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0002J\b\u0010&\u001a\u00020\u0005H\u0016J\b\u0010'\u001a\u00020#H\u0002J\b\u0010(\u001a\u00020#H\u0002J\b\u0010)\u001a\u00020#H\u0002J\b\u0010*\u001a\u00020#H\u0002J&\u0010+\u001a\u0004\u0018\u00010\n2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001a\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u0014\u00104\u001a\u0004\u0018\u00010\u00102\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u00106\u001a\u00020#H\u0002J\u0012\u00107\u001a\u00020#2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020<H\u0016J(\u0010:\u001a\u00020#2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<2\u0006\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020<H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/LiveHostBrowserFragment;", "Lcom/bytedance/android/live/browser/webview/fragment/AbsHybridFragment;", "Lcom/bytedance/android/live/browser/webview/fragment/AbsHybridFragment$IHybridContainer;", "()V", "hidePoster", "", "isTouchingWebView", "isWebViewScrollReachTop", "mEnableActivityShare", "mHostActivityShareBtn", "Landroid/view/View;", "mHostBackView", "mPageLoadListener", "Lcom/bytedance/android/livehostapi/foundation/depend/ILivePageLoadListener;", "mPullDownClose", "mPullDownIndicatorColor", "", "mPullDownIndicatorNotShow", "mRootView", "mShareDesc", "mShareImageUrl", "mShareTitle", "mShareUrl", "mWebViewContainer", "Lcom/bytedance/android/livesdk/widget/roundcorner/LiveRoundedFrameLayout;", "mWebViewHolder", "Lcom/bytedance/android/livehostapi/foundation/depend/IWebViewContainer;", "webView", "Landroid/webkit/WebView;", "appendParam", "url", "canBack", "disableDragDown", "getHybridView", "initArgs", "", "initViews", "initWebView", "isBackIconShow", "load", "loadShareInfo", "loadShareInfoSafely", "onActivityShareClick", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "processInvalidChar", "value", "setBackViewVisibilityOnLoadFinish", "setOnPageLoadListener", "onPageLoadListener", "Lcom/bytedance/android/livesdkapi/base/ILiveWebCommonApi$OnPageLoadListener;", "setRadius", "radius", "", "topLeft", "topRight", "bottomRight", "bottomLeft", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.b.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveHostBrowserFragment extends com.bytedance.android.live.browser.webview.fragment.a implements a.b {
    public static final a y = new a(null);
    private WebView A;
    private View B;
    private LiveRoundedFrameLayout C;
    private View D;
    private View E;
    private ILivePageLoadListener F;
    private String G;
    private String H;
    private String I;
    private String J;
    private boolean K;
    private boolean L;
    private String M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private HashMap R;
    private IWebViewContainer z;

    public void b() {
        HashMap hashMap = this.R;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "value", "", "onReceiveValue"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<T> implements ValueCallback<String> {
        f() {
        }

        @Override // android.webkit.ValueCallback
        public /* synthetic */ void onReceiveValue(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            LiveHostBrowserFragment liveHostBrowserFragment = LiveHostBrowserFragment.this;
            liveHostBrowserFragment.H = liveHostBrowserFragment.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "value", "", "onReceiveValue"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<T> implements ValueCallback<String> {
        g() {
        }

        @Override // android.webkit.ValueCallback
        public /* synthetic */ void onReceiveValue(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            LiveHostBrowserFragment liveHostBrowserFragment = LiveHostBrowserFragment.this;
            liveHostBrowserFragment.I = liveHostBrowserFragment.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "value", "", "onReceiveValue"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h<T> implements ValueCallback<String> {
        h() {
        }

        @Override // android.webkit.ValueCallback
        public /* synthetic */ void onReceiveValue(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            LiveHostBrowserFragment liveHostBrowserFragment = LiveHostBrowserFragment.this;
            liveHostBrowserFragment.J = liveHostBrowserFragment.a(str);
        }
    }

    public LiveHostBrowserFragment() {
        IWebViewContainer iWebViewContainer = this.z;
        this.A = iWebViewContainer != null ? iWebViewContainer.getWebView() : null;
        this.K = true;
        this.N = true;
    }

    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/LiveHostBrowserFragment$Companion;", "", "()V", "CONTENT_SCRIPT", "", "IMAGE_URL_SCRIPT", "TITLE_SCRIPT", "newInstance", "Lcom/bytedance/android/live/browser/webview/fragment/LiveHostBrowserFragment;", "args", "Landroid/os/Bundle;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LiveHostBrowserFragment a(Bundle bundle) {
            LiveHostBrowserFragment liveHostBrowserFragment = new LiveHostBrowserFragment();
            liveHostBrowserFragment.setArguments(bundle);
            return liveHostBrowserFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_aweme_browser_fragment, "layout", "ttlive_aweme_browser_fragment"), container, false, "com.byted.broadcast.lite");
        this.B = inflate;
        return inflate;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        p();
        r();
        q();
    }

    private final void p() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.M = arguments.getString("pull_down_indicator_color", "");
            this.N = arguments.getBoolean("pull_down_indicator_not_show", true);
            this.O = arguments.getBoolean("pull_down_close", false);
            this.P = arguments.getBoolean("hide_system_video_poster", false);
            this.Q = arguments.getBoolean("enable_share", false);
        }
    }

    private final void q() {
        WebView webView;
        String str = this.d;
        l.b(str, "url");
        boolean z = false;
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            Uri.Builder buildUpon = Uri.parse(this.d).buildUpon();
            if (this.P) {
                buildUpon.appendQueryParameter("hide_system_video_poster", String.valueOf(true));
            }
            Uri build = buildUpon.build();
            IService a2 = com.bytedance.android.live.m.e.a(IHostWebView.class);
            l.b(a2, "ServiceManager.getServic…IHostWebView::class.java)");
            List safeJsbHostList = ((IHostWebView) ZeusTransformUtils.preCheckCast(a2, IHostWebView.class, "com.byted.broadcast.lite")).getSafeJsbHostList();
            l.b(build, "uri");
            if (build.getHost() != null) {
                Iterator it = safeJsbHostList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (com.bytedance.android.live.browser.webview.util.c.a(build.getHost(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                        z = true;
                        break;
                    }
                }
            }
            String uri = build.toString();
            l.b(uri, "uri.toString()");
            if (z) {
                IService a3 = com.bytedance.android.live.m.e.a(INetworkService.class);
                l.b(a3, "ServiceManager.getServic…tworkService::class.java)");
                Map commonParams = ((INetworkService) ZeusTransformUtils.preCheckCast(a3, INetworkService.class, "com.byted.broadcast.lite")).getCommonParams();
                Iterator it2 = commonParams.keySet().iterator();
                while (it2.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                    String str3 = (String) ZeusTransformUtils.preCheckCast(commonParams.get(str2), String.class, "com.byted.broadcast.lite");
                    if (!StringUtils.isEmpty(str2) && !StringUtils.isEmpty(str3)) {
                        buildUpon.appendQueryParameter(str2, str3);
                    }
                }
                uri = com.bytedance.android.live.browser.webview.util.c.b(buildUpon.build().toString());
                l.b(uri, "WebViewUtil.appendLiveCo…ilder.build().toString())");
            }
            IWebViewContainer iWebViewContainer = this.z;
            if (iWebViewContainer != null) {
                iWebViewContainer.loadUrl(uri);
            }
            IWebViewContainer iWebViewContainer2 = this.z;
            if (iWebViewContainer2 == null || (webView = iWebViewContainer2.getWebView()) == null) {
                return;
            }
            webView.setBackgroundColor(this.f3160c);
        }
    }

    private final void r() {
        View view = this.B;
        View findViewById = view != null ? view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_activity_back, "id", "ttlive_activity_back")) : null;
        this.E = findViewById;
        UIUtils.setViewVisibility(findViewById, 8);
        View view2 = this.E;
        if (view2 != null) {
            view2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view3 = this.B;
        View findViewById2 = view3 != null ? view3.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_activity_share, "id", "ttlive_activity_share")) : null;
        this.D = findViewById2;
        UIUtils.setViewVisibility(findViewById2, this.Q ? 0 : 8);
        View view4 = this.D;
        if (view4 != null) {
            view4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.e eVar = LiveHostBrowserFragment.this.f3159b;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveHostBrowserFragment.this.w();
        }
    }

    private final void s() {
        View containerView;
        LiveRoundedFrameLayout liveRoundedFrameLayout;
        View view = this.B;
        this.C = view != null ? (LiveRoundedFrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container")), LiveRoundedFrameLayout.class, "com.byted.broadcast.lite") : null;
        IWebViewContainer createHostWebViewHolder = ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).createHostWebViewHolder((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        this.z = createHostWebViewHolder;
        if (createHostWebViewHolder != null && (containerView = createHostWebViewHolder.getContainerView()) != null && (liveRoundedFrameLayout = this.C) != null) {
            liveRoundedFrameLayout.addView(containerView, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        IWebViewContainer iWebViewContainer = this.z;
        if (iWebViewContainer != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            iWebViewContainer.init(arguments);
        }
        IWebViewContainer iWebViewContainer2 = this.z;
        if (iWebViewContainer2 != null) {
            iWebViewContainer2.setOnPageLoadListener(this.F);
        }
        IWebViewContainer iWebViewContainer3 = this.z;
        if (iWebViewContainer3 != null) {
            iWebViewContainer3.setOnScrollStateChangeListener((IWebScrollStateChangeListener) ZeusTransformUtils.preCheckCast(new d(), IWebScrollStateChangeListener.class, "com.byted.broadcast.lite"));
        }
        IWebViewContainer iWebViewContainer4 = this.z;
        if (iWebViewContainer4 != null) {
            iWebViewContainer4.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new e(), View.OnTouchListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/browser/webview/fragment/LiveHostBrowserFragment$initWebView$2", "Lcom/bytedance/android/livehostapi/foundation/depend/IWebScrollStateChangeListener;", "onScroll", "", "scrollX", "", "scrollY", "oldScrollX", "oldScrollY", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements IWebScrollStateChangeListener {
        d() {
        }

        public void onScroll(int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
            LiveHostBrowserFragment.this.K = scrollY <= 0;
        }
    }

    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/webview/fragment/LiveHostBrowserFragment$initWebView$3", "Landroid/view/View$OnTouchListener;", "downY", "", "onTouch", "", "v", "Landroid/view/View;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnTouchListener {

        /* renamed from: b, reason: collision with root package name */
        private float f3191b;

        e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event != null) {
                float rawY = event.getRawY();
                int action = event.getAction();
                if (action == 0) {
                    this.f3191b = rawY;
                    LiveHostBrowserFragment.this.L = true;
                } else if (action == 1 || action == 3) {
                    LiveHostBrowserFragment.this.L = false;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (this.h.getShowBack() && ZeusTransformUtils.instanceOf(f(), WebView.class)) {
            View view = this.E;
            View f2 = f();
            if (f2 == null) {
                throw new u("null cannot be cast to non-null type android.webkit.WebView");
            }
            UIUtils.setViewVisibility(view, ((WebView) ZeusTransformUtils.preCheckCast(f2, WebView.class, "com.byted.broadcast.lite")).canGoBack() ? 0 : 8);
            return;
        }
        UIUtils.setViewVisibility(this.E, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        if (l.a(Looper.myLooper(), Looper.getMainLooper())) {
            v();
            return;
        }
        WebView webView = this.A;
        if (webView == null || webView == null) {
            return;
        }
        webView.post((Runnable) ZeusTransformUtils.preCheckCast(new i(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveHostBrowserFragment.this.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        if (!this.Q || Build.VERSION.SDK_INT < 19) {
            return;
        }
        WebView webView = this.A;
        if (webView != null) {
            webView.evaluateJavascript("document.title", (ValueCallback) ZeusTransformUtils.preCheckCast(new f(), ValueCallback.class, "com.byted.broadcast.lite"));
        }
        WebView webView2 = this.A;
        if (webView2 != null) {
            webView2.evaluateJavascript("document.getElementsByName('description')[0].content", (ValueCallback) ZeusTransformUtils.preCheckCast(new g(), ValueCallback.class, "com.byted.broadcast.lite"));
        }
        WebView webView3 = this.A;
        if (webView3 != null) {
            webView3.evaluateJavascript("document.getElementsByTagName('link')[0].href", (ValueCallback) ZeusTransformUtils.preCheckCast(new h(), ValueCallback.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        if (str != null) {
            return n.a(str, "\"", "", false, 4, (Object) null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.G, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        ShareParams.Builder buildShareScene = ShareParams.buildShareScene(ShareScene.H5);
        com.bytedance.android.livesdk.an.a share = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).share();
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        ShareParams.Builder url = buildShareScene.setUrl(d(this.G));
        String str = this.I;
        if (str == null) {
            str = "";
        }
        ShareParams.Builder description = url.setDescription(str);
        String str2 = this.J;
        if (str2 == null) {
            str2 = "";
        }
        ShareParams.Builder imageUrl = description.setImageUrl(str2);
        String str3 = this.H;
        share.a(activity, imageUrl.setTitle(str3 != null ? str3 : "").build(), (IShareCallback) ZeusTransformUtils.preCheckCast(new SimpleShareCallback(), IShareCallback.class, "com.byted.broadcast.lite"));
    }

    private final String d(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        buildUpon.appendQueryParameter("__live_platform__", "webcast");
        return buildUpon.build().toString();
    }

    /* compiled from: LiveHostBrowserFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000M\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J.\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u0014\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J&\u0010\u0017\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u001aH\u0016¨\u0006\u001b"}, d2 = {"com/bytedance/android/live/browser/webview/fragment/LiveHostBrowserFragment$setOnPageLoadListener$1", "Lcom/bytedance/android/livehostapi/foundation/depend/ILivePageLoadListener;", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "errorCode", "", "description", "failingUrl", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.k$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j implements ILivePageLoadListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveHostBrowserFragment f3196a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ILiveWebCommonApi.OnPageLoadListener f3197b;

        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        }

        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        }

        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        }

        j(LiveHostBrowserFragment liveHostBrowserFragment, ILiveWebCommonApi.OnPageLoadListener onPageLoadListener) {
            ILiveWebCommonApi.OnPageLoadListener onPageLoadListener2 = (ILiveWebCommonApi.OnPageLoadListener) ZeusTransformUtils.wrapperContextForParams(onPageLoadListener, ILiveWebCommonApi.OnPageLoadListener.class, "com.byted.broadcast.lite");
            this.f3196a = liveHostBrowserFragment;
            this.f3197b = onPageLoadListener2;
        }

        public void onPageFinished(WebView view, String url) {
            ILiveWebCommonApi.OnPageLoadListener onPageLoadListener = this.f3197b;
            if (onPageLoadListener != null) {
                onPageLoadListener.onPageFinished();
            }
            this.f3196a.t();
            this.f3196a.u();
        }

        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            ILiveWebCommonApi.OnPageLoadListener onPageLoadListener = this.f3197b;
            if (onPageLoadListener != null) {
                onPageLoadListener.onPageReceivedError(errorCode);
            }
        }

        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            ILiveWebCommonApi.OnPageLoadListener onPageLoadListener = this.f3197b;
            if (onPageLoadListener != null) {
                onPageLoadListener.onPageStarted();
            }
            this.f3196a.G = url;
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public void setOnPageLoadListener(ILiveWebCommonApi.OnPageLoadListener onPageLoadListener) {
        this.F = (ILivePageLoadListener) ZeusTransformUtils.preCheckCast(new j(this, (ILiveWebCommonApi.OnPageLoadListener) ZeusTransformUtils.wrapperContextForParams(onPageLoadListener, ILiveWebCommonApi.OnPageLoadListener.class, "com.byted.broadcast.lite")), ILivePageLoadListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public View f() {
        IWebViewContainer iWebViewContainer = this.z;
        return (View) ZeusTransformUtils.preCheckCast(iWebViewContainer != null ? iWebViewContainer.getWebView() : null, View.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.a
    public boolean g() {
        return this.h.getShowBack();
    }

    @Override // com.bytedance.android.live.container.ILiveHybridFragmentContainer
    public boolean a() {
        WebView webView = this.A;
        if (webView != null) {
            Boolean valueOf = webView != null ? Boolean.valueOf(webView.canGoBack()) : null;
            if (valueOf == null) {
                l.a();
            }
            if (valueOf.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.b
    public void a_(int i2) {
        LiveRoundedFrameLayout liveRoundedFrameLayout = this.C;
        if (liveRoundedFrameLayout != null) {
            liveRoundedFrameLayout.setRadius(i2);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.b
    public void a(int i2, int i3, int i4, int i5) {
        LiveRoundedFrameLayout liveRoundedFrameLayout = this.C;
        if (liveRoundedFrameLayout != null) {
            liveRoundedFrameLayout.a(i2, i3, i4, i5);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.b
    public boolean e() {
        return this.L && !this.K;
    }
}
