package com.bytedance.ies.web.jsbridge2;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.a;
import com.bytedance.ies.web.jsbridge2.n;
import com.facebook.imagepipeline.memory.BitmapPoolType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Environment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    WebView a;
    a b;
    b c;
    i e;
    Context f;
    boolean g;
    boolean h;
    boolean i;
    t k;
    boolean o;
    boolean p;
    n.b q;
    n.d r;
    boolean u;
    public m v;
    String d = "IESJSBridge";
    final Set<s> j = new LinkedHashSet();
    String l = "host";
    final Set<String> m = new LinkedHashSet();
    final Set<String> n = new LinkedHashSet();
    public List<TimeLineEvent> s = new CopyOnWriteArrayList();
    boolean t = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(WebView webView) {
        this.a = webView;
        this.b = new a.C0069a(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(a aVar) {
        this.b = aVar;
    }

    @Deprecated
    l() {
    }

    public l a(b bVar) {
        this.c = bVar;
        return this;
    }

    public l a(String str) {
        this.d = str;
        return this;
    }

    public l a(o oVar) {
        i a = i.a((o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.e = a;
        a.a(this.u);
        return this;
    }

    public l a(Collection<String> collection) {
        this.m.addAll((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this;
    }

    public l a(Context context) {
        this.f = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public l a(boolean z) {
        this.i = z;
        return this;
    }

    public l b(boolean z) {
        this.g = z;
        return this;
    }

    public l c(boolean z) {
        this.h = z;
        return this;
    }

    @Deprecated
    public l a(s sVar) {
        return b((s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public l b(s sVar) {
        this.j.add((s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this;
    }

    public l b(String str) {
        this.l = str;
        return this;
    }

    public l a() {
        this.p = true;
        return this;
    }

    public y b() {
        c();
        TimeLineEvent.a a = TimeLineEvent.a.a().a("jsObjectName", this.d).a("debug", Boolean.valueOf(this.g)).a("shouldFlattenData", Boolean.valueOf(this.h)).a("enablePermissionCheck", Boolean.valueOf(this.i)).a("namespace", this.l).a("safeHostSet", this.m).a("publicMethodSet", this.n).a(BitmapPoolType.DUMMY, Boolean.valueOf(this.o)).a("jsbPermissionValidator", Boolean.valueOf(this.q != null)).a("disableAllPermissionCheck", Boolean.valueOf(this.p)).a("isShowDebugToast", Boolean.valueOf(this.t));
        WebView webView = this.a;
        if (webView != null) {
            a.a("webView", webView.getClass().getSimpleName());
        }
        a.a(TimeLineEvent.b.aj, this.s);
        return new y(this);
    }

    public Context getContext() {
        return this.f;
    }

    private void c() {
        if ((this.a == null && !this.o && this.c == null) || ((TextUtils.isEmpty(this.d) && this.a != null) || this.e == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
        a(this.g, this.t, this.a);
    }

    public static void a(boolean z, boolean z2, final WebView webView) {
        if (!z || !z2 || webView == null || ZeusTransformUtils.instanceOf(webView, u.class)) {
            return;
        }
        webView.post(new Runnable() { // from class: com.bytedance.ies.web.jsbridge2.-$$Lambda$l$LamNYZCmzRfLvXL5TJnT_fFCYFM
            @Override // java.lang.Runnable
            public final void run() {
                l.a(webView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(WebView webView) {
        Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "【Security】\nThe current JSB authentication has security risks!\nPlease implement the ISafeWebView interface of JsBridge2\n", 1).show();
    }
}
