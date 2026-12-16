package com.bytedance.android.annie.resource;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.service.external.AnnieExternalService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: AnnieResourceInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fJ\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieResourceInterceptor;", "", "()V", "TAG", "", "geckoClient", "Lcom/bytedance/android/annie/resource/AnnieGeckoClient;", "fileExists", "", "relativePath", "getAccessKey", "getAllChannels", "", "getChannelVersion", "", "channel", "(Ljava/lang/String;)Ljava/lang/Long;", "getDebugInfo", "Lcom/bytedance/android/annie/resource/WebOfflineDebugInfo;", "getInputStream", "Ljava/io/InputStream;", "getLynxRedirectImageUrl", "url", "init", "", "config", "Lcom/bytedance/android/annie/resource/AnnieGeckoConfig;", "interceptRequest", "Landroid/webkit/WebResourceResponse;", "webView", "Landroid/webkit/WebView;", "updateResource", "geckoUpdateListenerWrapper", "Lcom/bytedance/android/annie/resource/GeckoUpdateListenerWrapper;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieResourceInterceptor {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieResourceInterceptor f1510a = new AnnieResourceInterceptor();

    /* renamed from: b, reason: collision with root package name */
    private static AnnieGeckoClient f1511b;

    private AnnieResourceInterceptor() {
    }

    public final void a(AnnieGeckoConfig annieGeckoConfig) {
        l.d(annieGeckoConfig, "config");
        if (AnnieEnv.f1249c.j()) {
            f1511b = new AnnieGeckoClient(annieGeckoConfig);
        } else {
            ALogger.f1693a.a("AnnieResourceInterceptor", "annie env not init");
        }
    }

    public final WebResourceResponse a(WebView webView, String str) {
        WebResourceResponse a2;
        AnnieGeckoClient annieGeckoClient = f1511b;
        return (annieGeckoClient == null || (a2 = annieGeckoClient.a(webView, str)) == null) ? AnnieExternalService.f1722a.b(str) : a2;
    }

    public final void a(GeckoUpdateListenerWrapper geckoUpdateListenerWrapper) {
        l.d(geckoUpdateListenerWrapper, "geckoUpdateListenerWrapper");
        AnnieGeckoClient annieGeckoClient = f1511b;
        if (annieGeckoClient != null) {
            annieGeckoClient.update(geckoUpdateListenerWrapper);
        }
    }

    public final String a(String str) {
        AnnieGeckoClient annieGeckoClient = f1511b;
        if (annieGeckoClient != null) {
            return annieGeckoClient.c(str);
        }
        return null;
    }

    public final List<String> a() {
        List<String> a2;
        AnnieGeckoClient annieGeckoClient = f1511b;
        return (annieGeckoClient == null || (a2 = annieGeckoClient.a()) == null) ? s.a() : a2;
    }
}
