package com.bytedance.sdk.open.aweme.authorize.b_;

import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.auth.AuthWebViewCache;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.interceptors.FullPatchRetryInterceptor;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.c.a_;
import com.bytedance.sdk.open.aweme.f.g_;
import com.bytedance.sdk.open.aweme.init.DouYinSdkContext;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import me.ele.lancet.base.annotations.Insert;
import me.ele.lancet.base.annotations.TargetClass;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a extends GeneratePluginActivity implements com.bytedance.sdk.open.aweme.a_.a.a {
    protected WebView d;
    protected Authorization.Request e;
    protected AlertDialog f;
    protected RelativeLayout g;
    protected RelativeLayout h;
    protected FrameLayout i;
    protected boolean j;
    protected ImageView m;
    private int o;
    private Context p;
    int a = -12;
    int b = -13;
    int c = -15;
    protected boolean k = false;
    protected boolean l = false;
    protected long n = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b implements View.OnClickListener {
        final /* synthetic */ a a;

        b(a aVar) {
            this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.a(this.a, "aweme_auth_refuse");
            this.a.a(-2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class c implements DialogInterface.OnClickListener {
        final /* synthetic */ SslErrorHandler a;
        final /* synthetic */ a b;

        c(a aVar, SslErrorHandler sslErrorHandler) {
            this.b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.b.a(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class d implements DialogInterface.OnClickListener {
        final /* synthetic */ SslErrorHandler a;
        final /* synthetic */ a b;

        d(a aVar, SslErrorHandler sslErrorHandler) {
            this.b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.b.a(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class e implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ a b;

        e(a aVar, int i) {
            this.b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.b.a(this.a);
        }
    }

    static /* synthetic */ int a(a aVar) {
        return ((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o;
    }

    static /* synthetic */ int a(a aVar, int i) {
        ((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o = i;
        return i;
    }

    private void a(Context context) {
        a(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void a(a aVar, String str) {
        ((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(String str, String str2, int i) {
        Authorization.Response response = new Authorization.Response();
        response.authCode = str;
        response.errorCode = i;
        response.state = str2;
        a(this.e, response);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(String str, String str2, String str3, int i) {
        Authorization.Response response = new Authorization.Response();
        response.authCode = str;
        response.errorCode = i;
        response.state = str2;
        response.grantedPermissions = str3;
        a(this.e, response);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Authorization.Request request = this.e;
        if (request == null || (bundle = request.extras) == null) {
            return;
        }
        String string = bundle.getString("enter_from", "auth_login");
        String str2 = TextUtils.isEmpty(string) ? "auth_login" : string;
        String str3 = this.e.isThridAuthDialog ? "half" : FullPatchRetryInterceptor.BRANCH_FULL;
        StringBuilder sb = new StringBuilder();
        String str4 = this.e.scope;
        if (str4 != null) {
            sb.append(str4);
        }
        String str5 = this.e.optionalScope0;
        if (str5 != null) {
            sb.append(str5);
        }
        String str6 = this.e.optionalScope1;
        if (str6 != null) {
            sb.append(str6);
        }
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        new a.C0098a(str).a("params_for_special", "uc_login").a("enter_method", "other_inside").a("is_mobile_auth", 1).a("auth_source", "external_h5").a(Api.KEY_SDK_VERSION, "0.2.0.10").a("client_app_type", 1).a("enter_from", str2).a("is_skip_all", 0).a("is_new_process", 0).a("client_key", this.e.clientKey).a("refuse_type", "exit").a("client_name", applicationInfo != null ? (String) ZeusTransformUtils.preCheckCast(packageManager.getApplicationLabel(applicationInfo), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "").a("panel_type", str3).a("auth_info_all", sb.toString()).a("auth_info_show", sb.toString()).a("auth_info_select", "").a().b();
    }

    static /* synthetic */ boolean b(a aVar, String str) {
        return ((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(str);
    }

    private boolean c(String str) {
        Authorization.Request request;
        String str2;
        if (TextUtils.isEmpty(str) || (request = this.e) == null || (str2 = request.redirectUri) == null || !str.startsWith(str2)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        String queryParameter = parse.getQueryParameter("code");
        String queryParameter2 = parse.getQueryParameter("state");
        String queryParameter3 = parse.getQueryParameter("scopes");
        if (!TextUtils.isEmpty(queryParameter)) {
            a(queryParameter, queryParameter2, queryParameter3, 0);
            return true;
        }
        String queryParameter4 = parse.getQueryParameter("errCode");
        int i = -1;
        if (!TextUtils.isEmpty(queryParameter4)) {
            try {
                i = Integer.parseInt(queryParameter4);
            } catch (Exception e2) {
                com.bytedance.sdk.open.aweme.f.d_.d("BaseWebAuthorizeActivity", e2);
            }
        }
        a("", queryParameter2, i);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m() {
        this.h = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.open_rl_container, "id", "open_rl_container")), RelativeLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.open_header_view, "id", "open_header_view")), RelativeLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.m = imageView;
        imageView.setOnClickListener(new b(this));
        i();
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.open_loading_group, "id", "open_loading_group")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = frameLayout;
        View a = a(frameLayout);
        if (a != null) {
            this.i.removeAllViews();
            this.i.addView(a);
        }
        a((Context) this);
        if (this.d.getParent() != null) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.d.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(this.d);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.d.getLayoutParams(), RelativeLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        layoutParams.addRule(3, ZeusTransformUtils.mapRes(R.id.auth_top_divider, "id", "auth_top_divider"));
        this.d.setLayoutParams(layoutParams);
        this.d.setVisibility(4);
        this.d.setId(ZeusTransformUtils.mapRes(R.id.aweme_web_auth_content_webview, "id", "aweme_web_auth_content_webview"));
        this.h.addView(this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View a(ViewGroup viewGroup) {
        return ZeusTransformUtils.inflate(LayoutInflater.from(this), ZeusTransformUtils.mapRes(R.layout.layout_open_loading_view, "layout", "layout_open_loading_view"), viewGroup, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a(Authorization.Request request) {
        return com.bytedance.sdk.open.aweme.authorize.c.a(this, request, b(), c(), d());
    }

    public void a(int i) {
        Authorization.Request request = this.e;
        a("", request != null ? request.state : null, i);
    }

    @Override // com.bytedance.sdk.open.aweme.a_.a.a
    public void a(Intent intent) {
    }

    public void a(SslErrorHandler sslErrorHandler) {
        if (sslErrorHandler != null) {
            sslErrorHandler.cancel();
        }
        b(this.c);
        this.l = true;
    }

    public void a(SslErrorHandler sslErrorHandler, SslError sslError) {
        Context context;
        int i;
        String str;
        try {
            AlertDialog create = new AlertDialog.Builder(this.p).create();
            String string = this.p.getString(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_error, "string", "aweme_open_ssl_error"));
            int primaryError = sslError.getPrimaryError();
            if (primaryError == 0) {
                context = this.p;
                i = R.string.aweme_open_ssl_notyetvalid;
                str = "aweme_open_ssl_notyetvalid";
            } else if (primaryError == 1) {
                context = this.p;
                i = R.string.aweme_open_ssl_expired;
                str = "aweme_open_ssl_expired";
            } else if (primaryError == 2) {
                context = this.p;
                i = R.string.aweme_open_ssl_mismatched;
                str = "aweme_open_ssl_mismatched";
            } else {
                if (primaryError != 3) {
                    String str2 = string + this.p.getString(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_continue, "string", "aweme_open_ssl_continue"));
                    create.setTitle(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_warning, "string", "aweme_open_ssl_warning"));
                    create.setTitle(str2);
                    create.setButton(-1, this.p.getString(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_ok, "string", "aweme_open_ssl_ok")), new c(this, sslErrorHandler));
                    create.setButton(-2, this.p.getString(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_cancel, "string", "aweme_open_ssl_cancel")), new d(this, sslErrorHandler));
                    create.setCanceledOnTouchOutside(false);
                    create.show();
                }
                context = this.p;
                i = R.string.aweme_open_ssl_untrusted;
                str = "aweme_open_ssl_untrusted";
            }
            string = context.getString(ZeusTransformUtils.mapRes(i, "string", str));
            String str22 = string + this.p.getString(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_continue, "string", "aweme_open_ssl_continue"));
            create.setTitle(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_warning, "string", "aweme_open_ssl_warning"));
            create.setTitle(str22);
            create.setButton(-1, this.p.getString(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_ok, "string", "aweme_open_ssl_ok")), new c(this, sslErrorHandler));
            create.setButton(-2, this.p.getString(ZeusTransformUtils.mapRes(R.string.aweme_open_ssl_cancel, "string", "aweme_open_ssl_cancel")), new d(this, sslErrorHandler));
            create.setCanceledOnTouchOutside(false);
            create.show();
        } catch (Exception unused) {
            a(sslErrorHandler);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.open.aweme.a_.a.a
    public void a(com.bytedance.sdk.open.aweme.a_.b.a aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, Authorization.Request.class)) {
            Authorization.Request request = (Authorization.Request) ZeusTransformUtils.preCheckCast(aVar, Authorization.Request.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = request;
            request.redirectUri = com.bytedance.geckox.net.Api.SCHEMA_HTTPS + e() + "/oauth/authorize/callback/";
            setRequestedOrientation(-1);
            com.bytedance.sdk.open.aweme.c.a_.b.a(aVar, this.n);
            com.bytedance.sdk.open.aweme.c.a_.a aVar2 = aVar.openExtraData;
            if (aVar2 != null) {
                aVar2.a("auth_type", "h5");
            }
        }
    }

    @Override // com.bytedance.sdk.open.aweme.a_.a.a
    public void a(com.bytedance.sdk.open.aweme.a_.b.b bVar) {
    }

    public abstract void a(Authorization.Request request, com.bytedance.sdk.open.aweme.a_.b.b bVar);

    public abstract boolean a();

    public abstract boolean a(Intent intent, com.bytedance.sdk.open.aweme.a_.a.a aVar);

    public boolean a(String str) {
        String host;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            host = Uri.parse(str).getHost();
        } catch (Exception unused) {
        }
        if (TextUtils.equals(c(), host)) {
            return true;
        }
        List<String> list = com.bytedance.sdk.open.aweme.authorize.b_.a().a;
        if (list != null) {
            if (list.contains(host)) {
                return true;
            }
        }
        return false;
    }

    public boolean a(String str, Authorization.Request request, com.bytedance.sdk.open.aweme.a_.b.b bVar) {
        if (bVar == null || this.p == null || request == null || !bVar.checkArgs()) {
            return false;
        }
        bVar.openExtraData = request.openExtraData;
        com.bytedance.sdk.open.aweme.c.a_.b.a(request);
        Bundle bundle = new Bundle();
        bVar.toBundle(bundle);
        String packageName = this.p.getPackageName();
        String a = TextUtils.isEmpty(request.callerLocalEntry) ? com.bytedance.sdk.open.aweme.f.a_.a(packageName, str) : request.callerLocalEntry;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, a));
        intent.putExtras(bundle);
        intent.addFlags(67108864);
        intent.addFlags(536870912);
        try {
            ZeusTransformUtils.startActivity(this.p, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public abstract String b();

    /* JADX WARN: Multi-variable type inference failed */
    public void b(int i) {
        AlertDialog alertDialog = this.f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            if (this.f == null) {
                View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this), ZeusTransformUtils.mapRes(R.layout.layout_open_network_error_dialog, "layout", "layout_open_network_error_dialog"), (ViewGroup) null, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_confirm, "id", "tv_confirm")).setOnClickListener(new e(this, i));
                this.f = new AlertDialog.Builder(new ContextThemeWrapper((Context) this, android.R.style.Theme.Holo)).setView(inflate).setCancelable(false).create();
            }
            if (isFinishing()) {
                return;
            }
            this.f.show();
        }
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        String ppeProd;
        Authorization.Request request = this.e;
        if (request == null) {
            finish();
            return;
        }
        if (!a()) {
            this.l = true;
            b(this.a);
            return;
        }
        if (DouYinSdkContext.inst().isDebug()) {
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            WebView webView = this.d;
            textView.setText("isPreload:" + (ZeusTransformUtils.instanceOf(webView, com.bytedance.sdk.open.a.a.class) && ((com.bytedance.sdk.open.a.a) ZeusTransformUtils.preCheckCast(webView, com.bytedance.sdk.open.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()));
            this.h.addView(textView);
        }
        WebView webView2 = this.d;
        if (ZeusTransformUtils.instanceOf(webView2, com.bytedance.sdk.open.a.a.class) && ((com.bytedance.sdk.open.a.a) ZeusTransformUtils.preCheckCast(webView2, com.bytedance.sdk.open.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
            g.a(this.d, 0);
            ((com.bytedance.sdk.open.a.a) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.sdk.open.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new C0096a(this));
            return;
        }
        k();
        g();
        HashMap hashMap = new HashMap();
        if (!DouYinSdkContext.inst().isBoe() || DouYinSdkContext.inst().getBoeProd() == null) {
            if (DouYinSdkContext.inst().isPpe() && DouYinSdkContext.inst().getPpeProd() != null) {
                hashMap.put("x-use-ppe", "1");
                ppeProd = DouYinSdkContext.inst().getPpeProd();
            }
            this.d.loadUrl(a(request), hashMap);
        }
        hashMap.put("x-use-boe", "1");
        ppeProd = DouYinSdkContext.inst().getBoeProd();
        hashMap.put("x-tt-env", ppeProd);
        this.d.loadUrl(a(request), hashMap);
    }

    public void g() {
        this.d.setWebViewClient(new C0096a(this));
    }

    public String getPluginPkgName() {
        return BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
    }

    public void h() {
    }

    public void i() {
        RelativeLayout relativeLayout = this.h;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isDestroyed() {
        if (Build.VERSION.SDK_INT < 17) {
            return this.k;
        }
        try {
            return super/*android.app.Activity*/.isDestroyed();
        } catch (Throwable unused) {
            return this.k;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        super/*android.app.Activity*/.onDestroy();
        this.k = true;
        WebView webView = this.d;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(this.d);
            }
            this.d.stopLoading();
            this.d.setWebViewClient(null);
            this.d.removeAllViews();
            this.d.destroy();
        }
    }

    public void k() {
        g.a(this.i, 0);
    }

    public void l() {
        g.a(this.i, 8);
    }

    public void onBackPressed() {
        b("aweme_auth_refuse");
        Authorization.Request request = this.e;
        a("", request != null ? request.state : null, -2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        this.n = System.currentTimeMillis();
        super/*android.app.Activity*/.onCreate(bundle);
        this.p = ZeusTransformUtils.wrapperContext(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(getIntent(), this);
        setContentView(ZeusTransformUtils.mapRes(R.layout.layout_open_web_authorize, "layout", "layout_open_web_authorize"));
        m();
        h();
        f();
    }

    public void onDestroy() {
        b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPause() {
        super/*android.app.Activity*/.onPause();
        AlertDialog alertDialog = this.f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*android.app.Activity*/.onResume();
    }

    @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity")
    @Insert("initWebView")
    public static void a(a aVar, Context context) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        WebView require = AuthWebViewCache.require();
        require.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        WebSettings settings = require.getSettings();
        if (settings != null) {
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setJavaScriptEnabled(true);
            settings.setSaveFormData(false);
            settings.setSavePassword(false);
            settings.setAllowFileAccess(false);
        }
        aVar2.d = require;
    }

    @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity")
    @Insert("onDestroy")
    public static void b(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        WebView webView = aVar2.d;
        if (ZeusTransformUtils.instanceOf(webView, WebView.class)) {
            AuthWebViewCache.release((WebView) ZeusTransformUtils.preCheckCast(webView, WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar2.d = null;
        }
        aVar2.j();
    }

    /* renamed from: com.bytedance.sdk.open.aweme.authorize.b_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class C0096a extends WebViewClient {
        final /* synthetic */ a a;

        public C0096a(a aVar) {
            this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public void a(WebView webView, String str) {
            com.bytedance.sdk.open.aweme.f.d_.a("AuthWebViewClient", "onPageFinished, url=", str);
            a aVar = this.a;
            aVar.j = false;
            if (aVar.d != null) {
                aVar.l();
                if (a.a(this.a) == 0) {
                    a aVar2 = this.a;
                    if (aVar2.l) {
                        return;
                    }
                    g.a(aVar2.d, 0);
                }
            }
        }

        public void a(WebView webView, String str, Bitmap bitmap) {
            com.bytedance.sdk.open.aweme.f.d_.a("AuthWebViewClient", "onPageStarted, url=", str);
            a aVar = this.a;
            if (aVar.j) {
                return;
            }
            a.a(aVar, 0);
            a aVar2 = this.a;
            aVar2.j = true;
            aVar2.k();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            a(this, webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            a(this, webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            com.bytedance.sdk.open.aweme.f.d_.a("AuthWebViewClient", "onReceivedError, errCode=", Integer.valueOf(i), ", description=", str, ", failingUrl=", str2);
            a.a(this.a, i);
            a aVar = this.a;
            aVar.b(aVar.c);
            this.a.l = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            String url = sslError != null ? sslError.getUrl() : null;
            if (url == null && webView != null) {
                url = webView.getUrl();
            }
            com.bytedance.sdk.open.aweme.f.d_.b("BaseWebAuthorizeActivity", " onReceivedSslError, url=" + url + " error=" + sslError);
            if (url == null || !this.a.a(url)) {
                this.a.a(sslErrorHandler, sslError);
                return;
            }
            try {
                com.bytedance.sdk.open.aweme.f.d_.b("BaseWebAuthorizeActivity", " isTrusted=true, url=" + url);
                sslErrorHandler.proceed();
            } catch (Exception unused) {
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            com.bytedance.sdk.open.aweme.f.d_.d("BaseWebAuthorizeActivity", "onRenderProcessGone");
            webView.reload();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            com.bytedance.sdk.open.aweme.f.d_.a("AuthWebViewClient", "shouldOverrideUrlLoading, url=", str);
            if (!str.startsWith("intent://")) {
                if (!this.a.a()) {
                    a aVar = this.a;
                    aVar.b(aVar.a);
                } else {
                    if (a.b(this.a, str)) {
                        return true;
                    }
                    this.a.d.loadUrl(str);
                }
                return true;
            }
            try {
                Intent parseUri = Intent.parseUri(str, 1);
                if (parseUri != null) {
                    if (parseUri.getData() == null || parseUri.getData().getScheme() == null || !"https".equals(parseUri.getData().getScheme())) {
                        ActivityInfo resolveActivityInfo = parseUri.resolveActivityInfo(this.a.getPackageManager(), 65536);
                        if (resolveActivityInfo != null && resolveActivityInfo.exported) {
                        }
                    } else {
                        parseUri.addCategory("android.intent.category.BROWSABLE");
                    }
                    ZeusTransformUtils.startActivity(this.a, parseUri, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.open.aweme.f.d_.d("AuthWebViewClient", th);
            }
            return true;
        }

        @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$AuthWebViewClient")
        @Insert("onPageStarted")
        public static void a(C0096a c0096a, WebView webView, String str, Bitmap bitmap) {
            if (ZeusTransformUtils.instanceOf(webView, AuthWebViewCache.SSWebView.class)) {
                ((AuthWebViewCache.SSWebView) ZeusTransformUtils.preCheckCast(webView, AuthWebViewCache.SSWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setProgress(-1);
            }
            c0096a.a(webView, str, bitmap);
        }

        @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$AuthWebViewClient")
        @Insert("onPageFinished")
        public static void a(C0096a c0096a, WebView webView, String str) {
            if (ZeusTransformUtils.instanceOf(webView, AuthWebViewCache.SSWebView.class)) {
                ((AuthWebViewCache.SSWebView) ZeusTransformUtils.preCheckCast(webView, AuthWebViewCache.SSWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setProgress(100);
            }
            c0096a.a(webView, str);
        }
    }
}
