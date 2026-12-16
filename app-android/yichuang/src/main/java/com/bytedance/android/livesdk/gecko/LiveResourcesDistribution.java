package com.bytedance.android.livesdk.gecko;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.applog.server.Api;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveResourcesDistribution.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096\u0001J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0002\u0010\nJ\u000b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0001J\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0096\u0001J<\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122)\u0010\u0013\u001a%\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014j\u0002`\u0019H\u0096\u0001J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0096\u0001J\t\u0010\u001d\u001a\u00020\u0010H\u0096\u0001¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/gecko/LiveResourcesDistribution;", "Lcom/bytedance/android/livesdk/gecko/ILiveResourcesDistribution;", "()V", "fileExists", "", "relativePath", "", "getChannelVersion", "", Api.KEY_CHANNEL, "(Ljava/lang/String;)Ljava/lang/Long;", "getDebugInfo", "Lcom/bytedance/android/livesdk/gecko/WebOfflineDebugInfo;", "getInputStream", "Ljava/io/InputStream;", "init", "", "client", "Lcom/bytedance/android/livesdk/gecko/ILiveGeckoClient;", "interceptRequestHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "Landroid/webkit/WebResourceResponse;", "Lcom/bytedance/android/livesdk/gecko/InterceptRequestHandler;", "interceptRequest", "webView", "Landroid/webkit/WebView;", "updateResource", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.r.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveResourcesDistribution {
    public static final LiveResourcesDistribution a = new LiveResourcesDistribution();
    private final /* synthetic */ LiveResourcesDistributionImpl b = new LiveResourcesDistributionImpl();

    public WebResourceResponse a(WebView webView, String str) {
        return this.b.a(webView, str);
    }

    public WebOfflineDebugInfo a() {
        return this.b.a();
    }

    public InputStream a(String str, String str2) {
        l.d(str, "relativePath");
        l.d(str2, Api.KEY_CHANNEL);
        return this.b.a(str, str2);
    }

    private LiveResourcesDistribution() {
    }
}
