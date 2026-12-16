package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.webkit.WebView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: WebViewNavigationMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0002J\u0019\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/WebViewNavigationMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lorg/json/JSONObject;", "webView", "Landroid/webkit/WebView;", "(Landroid/webkit/WebView;)V", "getWebView", "()Landroid/webkit/WebView;", "buildResult", "code", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bv, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebViewNavigationMethod extends com.bytedance.ies.web.jsbridge2.f<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2971a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final WebView f2972b;

    /* compiled from: WebViewNavigationMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/WebViewNavigationMethod$Companion;", "", "()V", "BACK", "", "FORWARD", "STATUS", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bv$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public WebViewNavigationMethod(WebView webView) {
        this.f2972b = webView;
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r3.equals(androidx.core.app.NotificationCompat.CATEGORY_STATUS) != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject a(org.json.JSONObject r3, com.bytedance.ies.web.jsbridge2.g r4) {
        /*
            r2 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r4 = "type"
            java.lang.String r3 = r3.optString(r4)
            r4 = 1
            if (r3 != 0) goto L15
            goto L53
        L15:
            int r0 = r3.hashCode()
            r1 = -892481550(0xffffffffcacdcff2, float:-6744057.0)
            if (r0 == r1) goto L49
            r1 = -677145915(0xffffffffd7a392c5, float:-3.59701531E14)
            if (r0 == r1) goto L39
            r1 = 3015911(0x2e04e7, float:4.226191E-39)
            if (r0 == r1) goto L29
            goto L53
        L29:
            java.lang.String r0 = "back"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L53
            android.webkit.WebView r3 = r2.f2972b
            if (r3 == 0) goto L54
            r3.goBack()
            goto L54
        L39:
            java.lang.String r0 = "forward"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L53
            android.webkit.WebView r3 = r2.f2972b
            if (r3 == 0) goto L54
            r3.goForward()
            goto L54
        L49:
            java.lang.String r0 = "status"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L53
            goto L54
        L53:
            r4 = 0
        L54:
            org.json.JSONObject r3 = r2.a(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.newmethods.WebViewNavigationMethod.a(org.json.JSONObject, com.bytedance.ies.web.jsbridge2.g):org.json.JSONObject");
    }

    private final JSONObject a(int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        JSONObject jSONObject2 = new JSONObject();
        WebView webView = this.f2972b;
        int i2 = 0;
        jSONObject2.put("canGoBack", (webView == null || !webView.canGoBack()) ? 0 : 1);
        WebView webView2 = this.f2972b;
        if (webView2 != null && webView2.canGoForward()) {
            i2 = 1;
        }
        jSONObject2.put("canGoForward", i2);
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }
}
