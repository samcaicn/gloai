package com.bytedance.android.annie.resource;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.d.subscribe.GsonUtil;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.service.external.AnnieExternalService;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.network.f;
import com.bytedance.falconx.WebOffline;
import com.bytedance.falconx.WebOfflineConfig;
import com.bytedance.falconx.loader.GeckoResLoader;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.d.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.o;
import kotlin.p;

/* compiled from: AnnieGeckoClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 -2\u00020\u0001:\u0003-./B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006J\u0010\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006J\b\u0010#\u001a\u00020\u000bH\u0002J\b\u0010$\u001a\u00020\u0012H\u0002J\u001c\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010\"\u001a\u0004\u0018\u00010\u0006J\b\u0010)\u001a\u00020\u0014H\u0002J\u000e\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieGeckoClient;", "", "mGeckoConfig", "Lcom/bytedance/android/annie/resource/AnnieGeckoConfig;", "(Lcom/bytedance/android/annie/resource/AnnieGeckoConfig;)V", "mAccessKey", "", "getMAccessKey", "()Ljava/lang/String;", "mDeviceID", "mGeckoClient", "Lcom/bytedance/geckox/GeckoClient;", "mResRootDir", "Ljava/io/File;", "mResourceLoader", "Lcom/bytedance/falconx/loader/GeckoResLoader;", "mRootDirPath", "mWebOffline", "Lcom/bytedance/falconx/WebOffline;", "downloadResources", "", "fileExists", "", "relativePath", "getAllChannels", "", "getChannelPath", "channel", "getChannelVersion", "", "(Ljava/lang/String;)Ljava/lang/Long;", "getInputStream", "Ljava/io/InputStream;", "getLynxRedirectImageUrl", "url", "initGeckoClient", "initWebOffline", "interceptRequest", "Landroid/webkit/WebResourceResponse;", "webView", "Landroid/webkit/WebView;", "setExternalCachePrefix", "update", "listenerWrapper", "Lcom/bytedance/android/annie/resource/GeckoUpdateListenerWrapper;", "Companion", "NetWorkImpl", "RxExecutor", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieGeckoClient {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1498a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final File f1499b;

    /* renamed from: c, reason: collision with root package name */
    private final GeckoClient f1500c;
    private final WebOffline d;
    private final GeckoResLoader e;
    private final String f;
    private final String g;
    private final String h;
    private final AnnieGeckoConfig i;

    /* compiled from: AnnieGeckoClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0018\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00012\u000e\u0010\u0005\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "", "ch", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends m implements Function1<String, n<? extends String, ? extends Integer>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1505a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(1);
            this.f1505a = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final n<String, Integer> a(String str) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.f1505a, CharSequence.class, "com.byted.broadcast.lite");
            l.b(str, "ch");
            Integer valueOf = Integer.valueOf(kotlin.e.n.a(charSequence, str, 0, false, 6, (Object) null));
            if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() > -1)) {
                valueOf = null;
            }
            if (valueOf != null) {
                return new n<>(str, Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue()));
            }
            return null;
        }
    }

    public AnnieGeckoClient(AnnieGeckoConfig annieGeckoConfig) {
        l.d(annieGeckoConfig, "mGeckoConfig");
        this.i = annieGeckoConfig;
        ALogger.f1693a.b("AnnieGeckoClientImpl", "init start");
        this.f = ResourceHelper.b();
        String a2 = ResourceHelper.a();
        this.h = a2;
        File file = new File(a2);
        this.f1499b = file;
        String a3 = ResourceHelper.a(annieGeckoConfig);
        this.g = a3;
        this.f1500c = d();
        this.d = c();
        this.e = new GeckoResLoader((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a3, file);
        e();
        b();
        ALogger.f1693a.b("AnnieGeckoClientImpl", "init end");
    }

    private final void b() {
        AnnieExternalService annieExternalService = AnnieExternalService.f1722a;
        List<Pattern> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        com.bytedance.android.annie.service.setting.d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.f1880c;
        l.b(dVar, "AnnieConfigSettingKeys.LIVE_GURD_PATTERNS");
        List<String> a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.LIVE_GURD_PATTERNS.value");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Pattern compile = Pattern.compile((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            l.b(compile, "Pattern.compile(it)");
            list.add(compile);
        }
        annieExternalService.a(list);
    }

    private final WebOffline c() {
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        com.bytedance.android.annie.service.setting.d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.f1879b;
        l.b(dVar, "AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS");
        List<String> a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.value");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Pattern compile = Pattern.compile((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            l.b(compile, "Pattern.compile(it)");
            list.add(compile);
        }
        return new WebOffline(new WebOfflineConfig.Builder((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).accessKey(this.g).cachePrefix(list).cacheDirs(s.c(new Uri[]{Uri.fromFile(this.f1499b)})).host(CJPayConstant.TT_CJ_PAY_GECKO_HOST).deviceId(this.f).region("cn").build());
    }

    private final GeckoClient d() {
        if (AnnieEnv.f1249c.a().getF977b()) {
            GeckoLogger.enable();
        }
        GeckoConfig.Builder builder = new GeckoConfig.Builder((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        builder.accessKey(new String[]{this.g});
        builder.allLocalAccessKeys(new String[]{this.g});
        builder.appVersion(AnnieEnv.f1249c.a().getG());
        builder.appId(AnnieEnv.f1249c.a().getE());
        builder.host(CJPayConstant.TT_CJ_PAY_GECKO_HOST);
        builder.deviceId(this.f);
        builder.resRootDir(this.f1499b);
        builder.netStack((INetWork) ZeusTransformUtils.preCheckCast(new b(), INetWork.class, "com.byted.broadcast.lite"));
        c cVar = new c();
        builder.checkUpdateExecutor((Executor) ZeusTransformUtils.preCheckCast(cVar, Executor.class, "com.byted.broadcast.lite"));
        builder.updateExecutor((Executor) ZeusTransformUtils.preCheckCast(cVar, Executor.class, "com.byted.broadcast.lite"));
        IStatisticMonitor f1507a = this.i.getF1507a();
        if (f1507a != null) {
            builder.statisticMonitor(f1507a);
        }
        GeckoClient create = GeckoClient.create(builder.build());
        l.b(create, "GeckoClient.create(it)");
        l.b(create, "GeckoConfig.Builder(Anni…ient.create(it)\n        }");
        return create;
    }

    private final void e() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put(this.g, s.a());
        if (this.i.getF1509c()) {
            OptionCheckUpdateParams enableThrottle = new OptionCheckUpdateParams().setCustomParam((Map) null).setEnableThrottle(false);
            GeckoClient geckoClient = this.f1500c;
            String f1508b = this.i.getF1508b();
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map2.put(this.g, s.a());
            geckoClient.checkUpdateMulti(f1508b, map2, enableThrottle);
            return;
        }
        this.f1500c.checkUpdateMulti(this.i.getF1508b(), map);
    }

    public final WebResourceResponse a(WebView webView, String str) {
        return this.d.shouldInterceptRequest(webView, str);
    }

    public final boolean a(String str) {
        Object f;
        l.d(str, "relativePath");
        try {
            o.a aVar = o.a;
            f = o.f(Boolean.valueOf(((AnnieGeckoClient) ZeusTransformUtils.preCheckCast(this, AnnieGeckoClient.class, "com.byted.broadcast.lite")).e.exist(str)));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = false;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(f, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final Long b(String str) {
        l.d(str, "channel");
        return (Long) ZeusTransformUtils.preCheckCast(this.e.getChannelVersion().get(str), Long.class, "com.byted.broadcast.lite");
    }

    public final String c(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || kotlin.e.n.a(charSequence)) && !kotlin.e.n.b(str, "data:image", false, 2, (Object) null)) {
            if (kotlin.e.n.b(str, "app://", false, 2, (Object) null)) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                String substring = str.substring(6);
                l.c(substring, "(this as java.lang.String).substring(startIndex)");
                return "res:///" + substring;
            }
            com.bytedance.android.annie.service.setting.d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.h;
            l.b(dVar, "AnnieConfigSettingKeys.L…E_LYNX_GECKO_CHANNEL_LIST");
            List<String> a2 = dVar.a();
            l.b(a2, "AnnieConfigSettingKeys.L…_GECKO_CHANNEL_LIST.value");
            n nVar = (n) ZeusTransformUtils.preCheckCast(h.b(h.d(s.r((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(new d(str), Function1.class, "com.byted.broadcast.lite"))), n.class, "com.byted.broadcast.lite");
            if (nVar != null) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(nVar.c(), String.class, "com.byted.broadcast.lite");
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(nVar.d(), Number.class, "com.byted.broadcast.lite")).intValue() + str2.length() + 1;
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                String substring2 = str.substring(intValue);
                l.c(substring2, "(this as java.lang.String).substring(startIndex)");
                if (a(str2 + '/' + substring2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.h);
                    sb.append('/');
                    sb.append(this.g);
                    sb.append('/');
                    sb.append(str2);
                    sb.append('/');
                    l.b(str2, "channel");
                    sb.append(b(str2));
                    sb.append("/res");
                    sb.append('/');
                    sb.append(substring2);
                    String sb2 = sb.toString();
                    try {
                        o.a aVar = o.a;
                        if (!new File(sb2).exists()) {
                            o.f(ab.a);
                        } else {
                            return "file://" + sb2;
                        }
                    } catch (Throwable th) {
                        o.a aVar2 = o.a;
                        o.f(p.a(th));
                    }
                }
            }
        }
        return "";
    }

    public final void update(GeckoUpdateListenerWrapper geckoUpdateListenerWrapper) {
        l.d(geckoUpdateListenerWrapper, "listenerWrapper");
        if (AnnieEnv.f1249c.a().getF977b()) {
            e eVar = new e(geckoUpdateListenerWrapper);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put(this.g, s.a());
            if (this.i.getF1509c()) {
                OptionCheckUpdateParams listener = new OptionCheckUpdateParams().setCustomParam((Map) null).setEnableThrottle(false).setListener((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(eVar, GeckoUpdateListener.class, "com.byted.broadcast.lite"));
                GeckoClient geckoClient = this.f1500c;
                String f1508b = this.i.getF1508b();
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                map2.put(this.g, s.a());
                geckoClient.checkUpdateMulti(f1508b, map2, listener);
                return;
            }
            this.f1500c.checkUpdateMulti(this.i.getF1508b(), (Map) null, map, (GeckoUpdateListener) ZeusTransformUtils.preCheckCast(eVar, GeckoUpdateListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: AnnieGeckoClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016JD\u0010\t\u001a\u00020\u000320\u0010\n\u001a,\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u001e\u0012\u001c\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e\u0018\u00010\r\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\\\u0010\u0010\u001a\u00020\u000320\u0010\n\u001a,\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u001e\u0012\u001c\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e\u0018\u00010\r\u0018\u00010\u000b2 \u0010\u0011\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\r\u0018\u00010\u000bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\u0014\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0019"}, d2 = {"com/bytedance/android/annie/resource/AnnieGeckoClient$update$geckoUpdateListener$1", "Lcom/bytedance/geckox/listener/GeckoUpdateListener;", "onActivateFail", "", "updatePackage", "Lcom/bytedance/geckox/model/UpdatePackage;", "e", "", "onActivateSuccess", "onCheckServerVersionFail", "requestMap", "", "", "", "Landroid/util/Pair;", "", "onCheckServerVersionSuccess", "responseMap", "onClean", "channel", "onDownloadFail", "onDownloadSuccess", "onUpdateFinish", "onUpdateStart", "onUpdating", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e extends GeckoUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ GeckoUpdateListenerWrapper f1506a;

        e(GeckoUpdateListenerWrapper geckoUpdateListenerWrapper) {
            this.f1506a = geckoUpdateListenerWrapper;
        }

        public void onCheckServerVersionSuccess(Map<String, ? extends List<? extends Pair<String, Long>>> requestMap, Map<String, ? extends List<? extends UpdatePackage>> responseMap) {
            this.f1506a.a("onCheckServerVersionSuccess", (Map) ZeusTransformUtils.wrapperContextForParams(requestMap, Map.class, "com.byted.broadcast.lite"), GsonUtil.f962a.a((Map) ZeusTransformUtils.wrapperContextForParams(responseMap, Map.class, "com.byted.broadcast.lite")));
        }

        public void onCheckServerVersionFail(Map<String, ? extends List<? extends Pair<String, Long>>> requestMap, Throwable e) {
            this.f1506a.a("onCheckServerVersionFail", (Map) ZeusTransformUtils.wrapperContextForParams(requestMap, Map.class, "com.byted.broadcast.lite"), e);
        }

        public void onUpdateStart(UpdatePackage updatePackage) {
            this.f1506a.a("onUpdateStart", GsonUtil.f962a.a(updatePackage));
        }

        public void onUpdating(String channel) {
            this.f1506a.a("onUpdating", channel);
        }

        public void onActivateSuccess(UpdatePackage updatePackage) {
            this.f1506a.a("onActivateSuccess", GsonUtil.f962a.a(updatePackage));
        }

        public void onActivateFail(UpdatePackage updatePackage, Throwable e) {
            this.f1506a.a("onActivateFail", updatePackage, e);
        }

        public void onDownloadSuccess(UpdatePackage updatePackage) {
            this.f1506a.a("onDownloadSuccess", GsonUtil.f962a.a(updatePackage));
        }

        public void onDownloadFail(UpdatePackage updatePackage, Throwable e) {
            this.f1506a.a("onDownloadFail", updatePackage, e);
        }

        public void onUpdateFinish() {
            this.f1506a.a("onUpdateFinish", new Object[0]);
        }

        public void onClean(String channel) {
            this.f1506a.a("onClean", new Object[0]);
        }
    }

    public final List<String> a() {
        List allLocalChannels = ResLoadUtils.getAllLocalChannels(this.f1499b, this.g);
        l.b(allLocalChannels, "ResLoadUtils.getAllLocal…s(mResRootDir,mAccessKey)");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(allLocalChannels, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite")).first, String.class, "com.byted.broadcast.lite"));
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AnnieGeckoClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieGeckoClient$Companion;", "", "()V", "TAG", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnnieGeckoClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieGeckoClient$RxExecutor;", "Ljava/util/concurrent/Executor;", "()V", "execute", "", "command", "Ljava/lang/Runnable;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements Executor {

        /* compiled from: AnnieGeckoClient.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Runnable;", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.h.c$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a<T> implements Consumer<Runnable> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f1503a;

            a(Runnable runnable) {
                this.f1503a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            }

            public /* synthetic */ void accept(Object obj) {
                a((Runnable) ZeusTransformUtils.preCheckCast(obj, Runnable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Runnable runnable) {
                Runnable runnable2 = this.f1503a;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }

        /* compiled from: AnnieGeckoClient.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.h.c$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class b<T> implements Consumer<Throwable> {

            /* renamed from: a, reason: collision with root package name */
            public static final b f1504a = new b();

            b() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            Runnable runnable = (Runnable) ZeusTransformUtils.wrapperContextForParams(command, Runnable.class, "com.byted.broadcast.lite");
            Single.just(runnable).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(runnable), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.f1504a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnnieGeckoClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016J,\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0011\u0018\u00010\u0010H\u0016J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\f\u0010\u0018\u001a\u00020\n*\u00020\u0019H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieGeckoClient$NetWorkImpl;", "Lcom/bytedance/geckox/net/INetWork;", "()V", "hostNetwork", "Lcom/bytedance/android/annie/service/network/IAnnieNetworkService;", "getHostNetwork", "()Lcom/bytedance/android/annie/service/network/IAnnieNetworkService;", "hostNetwork$delegate", "Lkotlin/Lazy;", "doGet", "Lcom/bytedance/geckox/net/Response;", "url", "", "doPost", "json", "params", "", "Landroid/util/Pair;", "downloadFile", "", "length", "", "outputStream", "Lcom/bytedance/geckox/buffer/stream/BufferOutputStream;", "toGeckoResponse", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements INetWork {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.g f1501a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1502a, Function0.class, "com.byted.broadcast.lite"));

        private final IAnnieNetworkService a() {
            return (IAnnieNetworkService) ZeusTransformUtils.preCheckCast(this.f1501a.a(), IAnnieNetworkService.class, "com.byted.broadcast.lite");
        }

        /* compiled from: AnnieGeckoClient.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/network/IAnnieNetworkService;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.h.c$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a extends m implements Function0<IAnnieNetworkService> {

            /* renamed from: a, reason: collision with root package name */
            public static final a f1502a = new a();

            a() {
                super(0);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IAnnieNetworkService invoke() {
                return (IAnnieNetworkService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAnnieNetworkService.class), IAnnieNetworkService.class, "com.byted.broadcast.lite");
            }
        }

        public Response doPost(String url, List<Pair<String, String>> params) {
            List list = (List) ZeusTransformUtils.wrapperContextForParams(params, List.class, "com.byted.broadcast.lite");
            l.d(url, "url");
            IAnnieNetworkService a2 = a();
            List<Pair<String, String>> a3 = s.a();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                    if (byteArrayOutputStream.size() > 0) {
                        byteArrayOutputStream.write(38);
                    }
                    String encode = URLEncoder.encode((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), "UTF-8");
                    String str = (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite");
                    if (str == null) {
                        str = "";
                    }
                    String encode2 = URLEncoder.encode(str, "UTF-8");
                    l.b(encode, "name");
                    Charset forName = Charset.forName("UTF-8");
                    l.b(forName, "Charset.forName(\"UTF-8\")");
                    Objects.requireNonNull(encode, "null cannot be cast to non-null type java.lang.String");
                    byte[] bytes = encode.getBytes(forName);
                    l.c(bytes, "(this as java.lang.String).getBytes(charset)");
                    byteArrayOutputStream.write(bytes);
                    byteArrayOutputStream.write(61);
                    l.b(encode2, "value");
                    Charset forName2 = Charset.forName("UTF-8");
                    l.b(forName2, "Charset.forName(\"UTF-8\")");
                    Objects.requireNonNull(encode2, "null cannot be cast to non-null type java.lang.String");
                    byte[] bytes2 = encode2.getBytes(forName2);
                    l.c(bytes2, "(this as java.lang.String).getBytes(charset)");
                    byteArrayOutputStream.write(bytes2);
                }
            }
            f a4 = a2.post(url, a3, "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).a();
            l.b(a4, "hostNetwork.post(\n      …)\n            ).execute()");
            return a((f) ZeusTransformUtils.preCheckCast(a4, f.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0020, code lost:
        
            if (r6 != null) goto L8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.bytedance.geckox.net.Response doPost(java.lang.String r5, java.lang.String r6) {
            /*
                r4 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.d(r5, r0)
                com.bytedance.android.annie.service.network.IAnnieNetworkService r0 = r4.a()
                java.util.List r1 = kotlin.collections.s.a()
                if (r6 == 0) goto L23
                java.nio.charset.Charset r2 = kotlin.e.d.b
                java.lang.String r3 = "null cannot be cast to non-null type java.lang.String"
                java.util.Objects.requireNonNull(r6, r3)
                byte[] r6 = r6.getBytes(r2)
                java.lang.String r2 = "(this as java.lang.String).getBytes(charset)"
                kotlin.jvm.internal.l.c(r6, r2)
                if (r6 == 0) goto L23
                goto L26
            L23:
                r6 = 0
                byte[] r6 = new byte[r6]
            L26:
                java.lang.String r2 = "application/json; charset=UTF-8"
                com.bytedance.android.annie.service.network.c r5 = r0.post(r5, r1, r2, r6)
                java.lang.Object r5 = r5.a()
                java.lang.String r6 = "hostNetwork.post(\n      …)\n            ).execute()"
                kotlin.jvm.internal.l.b(r5, r6)
                java.lang.Class<com.bytedance.android.annie.service.network.f> r6 = com.bytedance.android.annie.service.network.f.class
                java.lang.String r0 = "com.byted.broadcast.lite"
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r0)
                com.bytedance.android.annie.service.network.f r5 = (com.bytedance.android.annie.service.network.f) r5
                com.bytedance.geckox.net.Response r5 = r4.a(r5)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.resource.AnnieGeckoClient.b.doPost(java.lang.String, java.lang.String):com.bytedance.geckox.net.Response");
        }

        public Response doGet(String url) {
            l.d(url, "url");
            f a2 = a().get(url, s.a()).a();
            l.b(a2, "hostNetwork.get(url, listOf()).execute()");
            return a((f) ZeusTransformUtils.preCheckCast(a2, f.class, "com.byted.broadcast.lite"));
        }

        public void downloadFile(String url, long length, BufferOutputStream outputStream) {
            l.d(url, "url");
            if (outputStream != null) {
                f a2 = a().downloadFileStreaming(false, (int) length, url, s.a(), null).a();
                l.b(a2, "hostNetwork.downloadFile…               .execute()");
                InputStream e = ((f) ZeusTransformUtils.preCheckCast(a2, f.class, "com.byted.broadcast.lite")).e();
                if (e != null) {
                    Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(e, Closeable.class, "com.byted.broadcast.lite");
                    Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                    try {
                        Long.valueOf(kotlin.io.b.a((InputStream) ZeusTransformUtils.preCheckCast(closeable, InputStream.class, "com.byted.broadcast.lite"), (OutputStream) ZeusTransformUtils.preCheckCast(outputStream, OutputStream.class, "com.byted.broadcast.lite"), 2048));
                        kotlin.io.c.a(closeable, th);
                        return;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            kotlin.io.c.a(closeable, th2);
                            throw th3;
                        }
                    }
                }
                ALogger.f1693a.a("AnnieGeckoClientImpl", "null stream!");
            }
        }

        private final Response a(f fVar) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            List<Pair<String, String>> c2 = fVar.c();
            l.b(c2, "headers");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                Object obj = pair.first;
                l.b(obj, "it.first");
                Object obj2 = pair.second;
                l.b(obj2, "it.second");
                map.put(obj, obj2);
            }
            byte[] d = fVar.d();
            l.b(d, "body");
            return new Response(map, new String(d, kotlin.e.d.b), fVar.b(), fVar.a());
        }
    }
}
