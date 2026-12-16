package com.bytedance.forest.pollyfill;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.DefaultConfig;
import com.bytedance.forest.model.Response;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: DownloadDepender.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019J&\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u000fJ \u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/forest/pollyfill/DownloadDepender;", "", "()V", "DEFAULT_EXTENSION", "", "IS_CACHE", "KEY_HTTP_HEADERS", "KEY_VERSION", "TAG", "TYPE", "accessHeaderKeys", "", "getAccessHeaderKeys", "()Ljava/util/List;", "defaultDownloadDepender", "Lcom/bytedance/forest/pollyfill/IDownloadDepender;", "cancel", "", "forest", "Lcom/bytedance/forest/Forest;", "sourceUrl", "checkExpired", "", "url", "file", "Ljava/io/File;", "downloadResourceFileSync", "destination", "response", "Lcom/bytedance/forest/model/Response;", "getDefaultDownloader", "getMimeType", "init", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DownloadDepender {
    public static final DownloadDepender a = new DownloadDepender();
    private static final List<String> b = s.b(new String[]{"x-gecko-proxy-pkgid", "content-type", "content-length", "content-encoding", "x-gecko-proxy-logid", "x-gecko-proxy-tvid", "x-tos-version-id", "x-bdcdn-cache-status", "x-cache", "x-response-cache", "x-tt-trace-host", "via"});
    private static final IDownloadDepender c = (IDownloadDepender) ZeusTransformUtils.preCheckCast(new DefaultDownloadDepender(), IDownloadDepender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private DownloadDepender() {
    }

    public final List<String> a() {
        return b;
    }

    public final void a(Forest forest) {
        l.d(forest, "forest");
        forest.getE().getA().a((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(forest.getD(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final boolean a(Forest forest, String str, File file, Response response) {
        l.d(forest, "forest");
        l.d(str, "sourceUrl");
        l.d(file, "destination");
        l.d(response, "response");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        w.a aVar = new w.a();
        aVar.a = false;
        IDownloadDepender a2 = forest.getE().getA();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(forest.getD(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "forest.application.applicationContext");
        a2.a(context, str, file, response, (DownloadListener) ZeusTransformUtils.preCheckCast(new a(response, aVar, countDownLatch), DownloadListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        countDownLatch.await(DefaultConfig.a.d(), TimeUnit.MILLISECONDS);
        return aVar.a;
    }

    /* compiled from: DownloadDepender.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¨\u0006\f"}, d2 = {"com/bytedance/forest/pollyfill/DownloadDepender$downloadResourceFileSync$1", "Lcom/bytedance/forest/pollyfill/DownloadListener;", "onCanceled", "", "onFailure", PlayerMonitorEvent.LEVEL_ERROR, "", "onSuccess", "map", "", "", "", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements DownloadListener {
        final /* synthetic */ Response a;
        final /* synthetic */ w.a b;
        final /* synthetic */ CountDownLatch c;

        a(Response response, w.a aVar, CountDownLatch countDownLatch) {
            this.a = response;
            this.b = aVar;
            this.c = countDownLatch;
        }

        @Override // com.bytedance.forest.pollyfill.DownloadListener
        public void a(Map<String, ? extends Object> map) {
            Long d;
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(map2, "map");
            Response response = this.a;
            Object obj = map2.get("is_cache");
            if (obj == null) {
                obj = false;
            }
            if (obj == null) {
                throw new u("null cannot be cast to non-null type kotlin.Boolean");
            }
            response.d(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            Response response2 = this.a;
            Object obj2 = map2.get("type");
            if (obj2 == null) {
                obj2 = "";
            }
            if (obj2 == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            response2.a((String) ZeusTransformUtils.preCheckCast(obj2, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Object obj3 = map2.get("http_response_headers");
            if (!ZeusTransformUtils.instanceOf(obj3, Map.class)) {
                obj3 = null;
            }
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(obj3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map3 != null) {
                Response response3 = this.a;
                String str = (String) ZeusTransformUtils.preCheckCast(map3.get("x-gecko-proxy-pkgid"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                response3.a((str == null || (d = n.d(str)) == null) ? 0L : d.longValue());
                this.a.getRequest().t().put("http_response_headers", map3.toString());
            }
            this.b.a = true;
            this.c.countDown();
        }

        @Override // com.bytedance.forest.pollyfill.DownloadListener
        public void a(Throwable th) {
            l.d(th, PlayerMonitorEvent.LEVEL_ERROR);
            this.c.countDown();
        }

        @Override // com.bytedance.forest.pollyfill.DownloadListener
        public void a() {
            this.c.countDown();
        }
    }

    public final boolean a(Forest forest, String str, File file) {
        l.d(forest, "forest");
        l.d(str, "url");
        l.d(file, "file");
        if (!file.exists()) {
            return true;
        }
        DownloadInfo a2 = forest.getE().getA().a(str, file);
        return (a2 == null || a2.a(file)) ? false : true;
    }

    public final String b(Forest forest, String str, File file) {
        l.d(forest, "forest");
        l.d(str, "url");
        l.d(file, "file");
        DownloadInfo a2 = forest.getE().getA().a(str, file);
        if (a2 != null) {
            return a2.a();
        }
        return null;
    }

    public final void a(Forest forest, String str) {
        l.d(forest, "forest");
        l.d(str, "sourceUrl");
        forest.getE().getA().a(str);
    }

    public final IDownloadDepender b() {
        return c;
    }
}
