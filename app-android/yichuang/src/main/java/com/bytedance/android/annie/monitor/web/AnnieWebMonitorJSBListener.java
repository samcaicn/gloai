package com.bytedance.android.annie.monitor.web;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.e.d;
import com.bytedance.android.monitorV2.e.e;
import com.bytedance.android.monitorV2.webview.m;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.ak;
import com.bytedance.ies.web.jsbridge2.s;
import com.bytedance.ies.web.jsbridge2.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AnnieWebMonitorJSBListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J$\u0010\r\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002J\u001c\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0017\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\fH\u0016J8\u0010\u0017\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/annie/monitor/web/AnnieWebMonitorJSBListener;", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "webview", "Landroid/webkit/WebView;", "(Landroid/webkit/WebView;)V", "webviewSoftReference", "Ljava/lang/ref/SoftReference;", "createJsbError", "Lcom/bytedance/android/monitorV2/entity/JSBError;", "methodName", "", "errorCode", "", "createJsbInfo", "Lcom/bytedance/android/monitorV2/entity/JSBInfo;", "statusCode", "timeLineEventSummary", "Lcom/bytedance/ies/web/jsbridge2/TimeLineEventSummary;", "getErrorCode", "reason", "onInvoked", "", "url", "onRejected", "log", "Companion", "annie-monitor-web_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.f.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieWebMonitorJSBListener implements s {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1449a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final SoftReference<WebView> f1450b;

    private final int a(int i) {
        if (i == 1) {
            return -1;
        }
        if (i != 2) {
            return i != 3 ? 0 : -3;
        }
        return -2;
    }

    public /* synthetic */ void a(x xVar, int i, Object obj) {
        s.-CC.$default$a(this, xVar, i, obj);
    }

    public void a(String str, String str2) {
    }

    public void a(String str, String str2, int i) {
    }

    public /* synthetic */ void a(String str, String str2, int i, String str3) {
        s.-CC.$default$a(this, str, str2, i, str3);
    }

    /* compiled from: AnnieWebMonitorJSBListener.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/monitor/web/AnnieWebMonitorJSBListener$Companion;", "", "()V", "STATUS_CODE_FAILED", "", "STATUS_CODE_INVALID_PARAM", "STATUS_CODE_NO_SUCH_METHOD", "STATUS_CODE_PERMISSION_DENIED", "STATUS_CODE_SUCCESS", "TAG", "", "annie-monitor-web_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.f.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public AnnieWebMonitorJSBListener(WebView webView) {
        l.d(webView, "webview");
        this.f1450b = new SoftReference<>(webView);
    }

    public void a(String str, String str2, ak akVar) {
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.f1450b.get(), WebView.class, "com.byted.broadcast.lite");
        if (webView == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        m.a().a(webView, a(str2, 1, akVar));
    }

    public void a(String str, String str2, int i, String str3, ak akVar) {
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.f1450b.get(), WebView.class, "com.byted.broadcast.lite");
        if (webView == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        m.a().a(webView, a(str2, a(i), akVar));
        m.a().a(webView, a(str2, a(i)));
    }

    private final e a(String str, int i, ak akVar) {
        long j;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        e eVar = new e();
        eVar.a = str;
        eVar.b = i;
        if ((akVar != null ? akVar.c : null) != null) {
            Iterator it = akVar.c.iterator();
            while (it.hasNext()) {
                TimeLineEvent timeLineEvent = (TimeLineEvent) ZeusTransformUtils.preCheckCast(it.next(), TimeLineEvent.class, "com.byted.broadcast.lite");
                if (timeLineEvent != null && l.a(TimeLineEvent.b.ar, timeLineEvent.getLabel())) {
                    j = timeLineEvent.getElapsedTimestamp();
                    break;
                }
            }
        }
        j = 0;
        eVar.f = j;
        if (eVar.f != 0) {
            eVar.g = elapsedRealtime;
            eVar.e = eVar.g - eVar.f;
        }
        return eVar;
    }

    private final d a(String str, int i) {
        d dVar = new d();
        dVar.c = str;
        dVar.a = i;
        return dVar;
    }
}
