package com.bytedance.android.live.browser;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.service.external.IExternalService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* compiled from: LiveExternalService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0016J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0016\u0010\u0018\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/browser/LiveExternalService;", "Lcom/bytedance/android/annie/service/external/IExternalService;", "()V", "resourceInterceptor", "Lcom/bytedance/android/live/browser/offline/FileResourceInterceptor;", "getResourceInterceptor", "()Lcom/bytedance/android/live/browser/offline/FileResourceInterceptor;", "createJsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "context", "Landroid/content/Context;", "jsb2", "getHeaderMap", "", "", "url", "getHostGeckoCacheDir", "getSafeJsbHostList", "", "getShareCookie", "initXBridge", "", "interceptRequest", "Landroid/webkit/WebResourceResponse;", "setCachePrefix", "patterns", "Ljava/util/regex/Pattern;", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.v, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveExternalService implements IExternalService {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3145a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static String f3146c = "";

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.android.live.browser.offline.a f3147b = new com.bytedance.android.live.browser.offline.a();

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public void a(List<Pattern> list) {
        kotlin.jvm.internal.l.d((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), "patterns");
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public void c() {
    }

    /* compiled from: LiveExternalService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/LiveExternalService$Companion;", "", "()V", "protectPath", "", "getProtectPath", "()Ljava/lang/String;", "setProtectPath", "(Ljava/lang/String;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.v$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "<set-?>");
            LiveExternalService.f3146c = str;
        }
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public Map<String, String> a(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        HashMap hashMap = new HashMap();
        if (com.bytedance.android.livesdk.utils.k.a() && BDLiveSdk.getAppInfo().isPPE()) {
            hashMap.put("x-use-ppe", "1");
            hashMap.put("X-Tt-Env", BDLiveSdk.getAppInfo().ppeLane());
        }
        return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public WebResourceResponse b(String str) {
        this.f3147b.a(f3146c);
        return this.f3147b.a(Uri.parse(str), null);
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public List<String> a() {
        return kotlin.collections.s.a("lf-webcast-sourcecdn-tos.bytegecko.com");
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public String b() {
        IService a2 = com.bytedance.android.live.m.e.a(IHostWebView.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IHostWebView::class.java)");
        return ((IHostWebView) ZeusTransformUtils.preCheckCast(a2, IHostWebView.class, "com.byted.broadcast.lite")).getHostGeckoCacheDir();
    }
}
