package com.bytedance.android.livesdk.gecko;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.falconx.debug.WebOfflineAnalyze;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: LiveResourcesDistribution.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J;\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042)\u0010\u001b\u001a%\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006j\u0002`\fH\u0016J\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R5\u0010\u0005\u001a)\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0006j\u0004\u0018\u0001`\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/gecko/LiveResourcesDistributionImpl;", "Lcom/bytedance/android/livesdk/gecko/ILiveResourcesDistribution;", "()V", "geckoClient", "Lcom/bytedance/android/livesdk/gecko/ILiveGeckoClient;", "hostInterceptRequestHandler", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "Landroid/webkit/WebResourceResponse;", "Lcom/bytedance/android/livesdk/gecko/InterceptRequestHandler;", "fileExists", "", "relativePath", "getChannelVersion", "", Api.KEY_CHANNEL, "(Ljava/lang/String;)Ljava/lang/Long;", "getDebugInfo", "Lcom/bytedance/android/livesdk/gecko/WebOfflineDebugInfo;", "getInputStream", "Ljava/io/InputStream;", "init", "", "client", "interceptRequestHandler", "interceptRequest", "webView", "Landroid/webkit/WebView;", "updateResource", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.r.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveResourcesDistributionImpl {
    private ILiveGeckoClient a;
    private Function1<? super String, ? extends WebResourceResponse> b;

    public WebResourceResponse a(WebView webView, String str) {
        WebResourceResponse a;
        ILiveGeckoClient iLiveGeckoClient = this.a;
        if (iLiveGeckoClient != null && (a = iLiveGeckoClient.a(webView, str)) != null) {
            return a;
        }
        Function1<? super String, ? extends WebResourceResponse> function1 = this.b;
        if (function1 != null) {
            return (WebResourceResponse) ZeusTransformUtils.preCheckCast(function1.invoke(str), WebResourceResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public InputStream a(String str, String str2) {
        l.d(str, "relativePath");
        l.d(str2, Api.KEY_CHANNEL);
        ILiveGeckoClient iLiveGeckoClient = this.a;
        if (iLiveGeckoClient != null) {
            return iLiveGeckoClient.a(str, str2);
        }
        return null;
    }

    public WebOfflineDebugInfo a() {
        WebOfflineDebugInfo webOfflineDebugInfo = new WebOfflineDebugInfo();
        webOfflineDebugInfo.a((List) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(WebOfflineAnalyze.getMatchResult(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return webOfflineDebugInfo;
    }
}
