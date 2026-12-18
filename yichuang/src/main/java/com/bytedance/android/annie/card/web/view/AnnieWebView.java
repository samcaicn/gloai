package com.bytedance.android.annie.card.web.view;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.android.annie.card.web.WebLifecycleCallback;
import com.bytedance.android.annie.card.web.base.ISecLinkHandler;
import com.bytedance.android.annie.card.web.secLink.LiveSecLinkManager;
import com.bytedance.e.c.a_.c;
import com.bytedance.e.c.a_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: AnnieWebView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\"\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J$\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0014J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\fH\u0016J\u001c\u0010\"\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/annie/card/web/view/AnnieWebView;", "Lcom/bytedance/android/annie/card/web/view/RoundRectWebView;", "Lcom/bytedance/android/annie/card/web/base/ISecLinkHandler;", "context", "Landroid/content/Context;", "webParams", "Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "mLifecycleCallbacks", "", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "(Landroid/content/Context;Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;Ljava/util/List;)V", "mCallback", "Lcom/bytedance/webx/seclink/base/SecLinkCheckCallback;", "mStrategy", "Lcom/bytedance/webx/seclink/base/ISecLinkStrategy;", "canGoBack", "", "destroy", "", "evaluateJavascript", "script", "", "resultCallback", "Landroid/webkit/ValueCallback;", "getRealSecUrl", "url", "goBack", "loadUrl", "additionalHttpHeaders", "", "onAttachedToWindow", "reload", "setCallback", "callback", "shouldOverrideUrlLoadingSecProcess", "view", "Landroid/webkit/WebView;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieWebView extends RoundRectWebView implements ISecLinkHandler {

    /* renamed from: a, reason: collision with root package name */
    private c f1421a;

    /* renamed from: b, reason: collision with root package name */
    private d f1422b;

    /* renamed from: c, reason: collision with root package name */
    private final List<WebLifecycleCallback> f1423c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnnieWebView(android.content.Context r5, com.bytedance.android.annie.scheme.vo.WebHybridParamVo r6, java.util.List<? extends com.bytedance.android.annie.card.web.WebLifecycleCallback> r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            java.util.List r7 = (java.util.List) r7
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "webParams"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "mLifecycleCallbacks"
            kotlin.jvm.internal.l.d(r7, r0)
            r4.<init>(r5)
            r4.f1423c = r7
            com.bytedance.android.annie.i.c.a r5 = r6.getCommonHybridParam()
            r0 = 0
            if (r5 == 0) goto L33
            java.lang.Boolean r5 = r5.getIsOutUrl()
            goto L34
        L33:
            r5 = r0
        L34:
            r2 = 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            boolean r5 = kotlin.jvm.internal.l.a(r5, r3)
            if (r5 == 0) goto L77
            com.bytedance.android.annie.card.web.secLink.LiveSecLinkManager.a()
            java.lang.Class<android.webkit.WebView> r5 = android.webkit.WebView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.webkit.WebView r5 = (android.webkit.WebView) r5
            com.bytedance.android.annie.i.c.a r6 = r6.getCommonHybridParam()
            java.lang.String r6 = r6.getScene()
            if (r6 == 0) goto L71
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r0 = r6.length()
            if (r0 != 0) goto L63
            goto L64
        L63:
            r2 = 0
        L64:
            if (r2 == 0) goto L68
            java.lang.String r6 = "deeplink"
        L68:
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            r0 = r6
            java.lang.String r0 = (java.lang.String) r0
        L71:
            com.bytedance.e.c.a_.c r5 = com.bytedance.android.annie.card.web.secLink.LiveSecLinkManager.a(r5, r0)
            r4.f1421a = r5
        L77:
            java.lang.Class<java.lang.Iterable> r5 = java.lang.Iterable.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r5, r1)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L83:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto La1
            java.lang.Object r6 = r5.next()
            java.lang.Class<com.bytedance.android.annie.card.web.c> r7 = com.bytedance.android.annie.card.web.WebLifecycleCallback.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            com.bytedance.android.annie.card.web.c r6 = (com.bytedance.android.annie.card.web.WebLifecycleCallback) r6
            java.lang.Class<android.webkit.WebView> r7 = android.webkit.WebView.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r7, r1)
            android.webkit.WebView r7 = (android.webkit.WebView) r7
            r6.a(r7)
            goto L83
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.view.AnnieWebView.<init>(android.content.Context, com.bytedance.android.annie.i.c.g, java.util.List):void");
    }

    @Override // com.bytedance.android.annie.card.web.view.SSWebView, android.webkit.WebView
    public void loadUrl(String url) {
        l.d(url, "url");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1423c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).c((WebView) ZeusTransformUtils.preCheckCast(this, WebView.class, "com.byted.broadcast.lite"), url);
        }
        super.loadUrl(a(url));
    }

    @Override // com.bytedance.android.annie.card.web.view.SSWebView, android.webkit.WebView
    public void loadUrl(String url, Map<String, String> additionalHttpHeaders) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(additionalHttpHeaders, Map.class, "com.byted.broadcast.lite");
        l.d(url, "url");
        l.d(map, "additionalHttpHeaders");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1423c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).c((WebView) ZeusTransformUtils.preCheckCast(this, WebView.class, "com.byted.broadcast.lite"), url);
        }
        super.loadUrl(a(url), map);
    }

    @Override // com.bytedance.android.annie.card.web.view.SSWebView, android.webkit.WebView
    public boolean canGoBack() {
        c cVar = this.f1421a;
        if (cVar != null) {
            return super.canGoBack() && cVar.a();
        }
        return super.canGoBack();
    }

    @Override // com.bytedance.android.annie.card.web.view.SSWebView, android.webkit.WebView
    public void goBack() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1423c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).b((WebView) ZeusTransformUtils.preCheckCast(this, WebView.class, "com.byted.broadcast.lite"));
        }
        c cVar = this.f1421a;
        if (cVar == null || !cVar.b()) {
            super.goBack();
        }
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String script, ValueCallback<String> resultCallback) {
        ValueCallback<String> valueCallback = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(resultCallback, ValueCallback.class, "com.byted.broadcast.lite");
        try {
            o.a aVar = o.a;
            super.evaluateJavascript(script, valueCallback);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1423c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(script, valueCallback);
            }
            o.f(ab.a);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    @Override // com.bytedance.android.annie.card.web.base.ISecLinkHandler
    public void a(WebView webView, String str) {
        c cVar = this.f1421a;
        if (cVar != null) {
            LiveSecLinkManager.a(webView, str, cVar);
        }
    }

    private final String a(String str) {
        String a2;
        c cVar = this.f1421a;
        return (cVar == null || (a2 = LiveSecLinkManager.a(str, cVar)) == null) ? str : a2;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1423c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).d((WebView) ZeusTransformUtils.preCheckCast(this, WebView.class, "com.byted.broadcast.lite"));
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.android.annie.card.web.view.SSWebView, android.webkit.WebView
    public void reload() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1423c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).c((WebView) ZeusTransformUtils.preCheckCast(this, WebView.class, "com.byted.broadcast.lite"));
        }
        super.reload();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1423c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).e((WebView) ZeusTransformUtils.preCheckCast(this, WebView.class, "com.byted.broadcast.lite"));
        }
        super.destroy();
    }

    @Override // com.bytedance.android.annie.card.web.base.ISecLinkHandler
    public void setCallback(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "callback");
        this.f1422b = dVar2;
        c cVar = this.f1421a;
        if (cVar != null) {
            cVar.a(dVar2);
        }
    }
}
