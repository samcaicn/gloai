package com.bytedance.android.annie.monitor.web;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.android.annie.service.monitor.web.IWebMonitorService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: AnnieMonitorWebViewEnv.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/monitor/web/AnnieMonitorWebViewEnv;", "", "()V", "addMonitorContext", "Lcom/bytedance/android/annie/monitor/web/AnnieMonitorWebViewEnv$IAddMonitorContext;", "getAddMonitorContext", "()Lcom/bytedance/android/annie/monitor/web/AnnieMonitorWebViewEnv$IAddMonitorContext;", "setAddMonitorContext", "(Lcom/bytedance/android/annie/monitor/web/AnnieMonitorWebViewEnv$IAddMonitorContext;)V", "", "monitorContext", "init", "IAddMonitorContext", "annie-monitor-web_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.f.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieMonitorWebViewEnv {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieMonitorWebViewEnv f1444a = new AnnieMonitorWebViewEnv();

    /* renamed from: b, reason: collision with root package name */
    private static a f1445b;

    /* compiled from: AnnieMonitorWebViewEnv.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/monitor/web/AnnieMonitorWebViewEnv$IAddMonitorContext;", "", "addContext", "", "webView", "Landroid/webkit/WebView;", "annie-monitor-web_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.f.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
    }

    private AnnieMonitorWebViewEnv() {
    }

    public final void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "monitorContext");
        f1445b = aVar2;
    }

    /* compiled from: AnnieMonitorWebViewEnv.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JT\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H\u0016¨\u0006\u0016"}, d2 = {"com/bytedance/android/annie/monitor/web/AnnieMonitorWebViewEnv$init$1", "Lcom/bytedance/android/annie/service/monitor/web/IWebMonitorService;", "provideCustomReport", "", "webView", "Landroid/view/View;", "eventType", "", "url", "category", "Lorg/json/JSONObject;", "metric", "extra", "common", "canSample", "", "provideJsbMonitors", "", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "view", "provideLifecycleCallbacks", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "annie-monitor-web_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.f.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements IWebMonitorService {
        b() {
        }

        @Override // com.bytedance.android.annie.service.monitor.web.IWebMonitorService
        public List<IBaseLifecycleCallback> a() {
            return s.a(new AnnieWebMonitorCallback());
        }

        @Override // com.bytedance.android.annie.service.monitor.web.IWebMonitorService
        public List<com.bytedance.ies.web.jsbridge2.s> a(View view) {
            l.d(view, "view");
            if (!ZeusTransformUtils.instanceOf(view, WebView.class)) {
                view = null;
            }
            WebView webView = (WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite");
            if (webView != null) {
                return s.a(new AnnieWebMonitorJSBListener(webView));
            }
            return s.a();
        }
    }

    public final void a() {
        AnnieEnv.f1249c.a(IWebMonitorService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new b(), IAnnieService.class, "com.byted.broadcast.lite"));
    }
}
