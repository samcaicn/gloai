package com.bytedance.forest;

import android.app.Application;
import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.chain.ResourceFetchScheduler;
import com.bytedance.forest.chain.ResourceFetcherChain;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.DownloadDepender;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.MemoryUtils;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.w;

/* compiled from: Forest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\u00020\u0001:\u0001%B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J,\u0010\u001b\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u001dJ\u0015\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0016H\u0000¢\u0006\u0002\b J,\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00102\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u001dH\u0002J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006&"}, d2 = {"Lcom/bytedance/forest/Forest;", "", "application", "Landroid/app/Application;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/forest/model/ForestConfig;", "(Landroid/app/Application;Lcom/bytedance/forest/model/ForestConfig;)V", "getApplication", "()Landroid/app/Application;", "getConfig", "()Lcom/bytedance/forest/model/ForestConfig;", "geckoXAdapter", "Lcom/bytedance/forest/chain/fetchers/GeckoXAdapter;", "getGeckoXAdapter", "()Lcom/bytedance/forest/chain/fetchers/GeckoXAdapter;", "checkParams", "", "url", "", Api.COL_PARAM, "Lcom/bytedance/forest/model/RequestParams;", "createSyncRequest", "Lcom/bytedance/forest/model/RequestOperation;", "deleteResource", "", "resource", "Lcom/bytedance/forest/model/Response;", "fetchResourceAsync", "callback", "Lkotlin/Function1;", "fetchSync", "operation", "fetchSync$forest_noasanRelease", "finishWithCallback", "response", "inMain", "isValidUrl", "Companion", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Forest {
    public static Application a;
    public static final a b = new a(null);
    private final GeckoXAdapter c;
    private final Application d;
    private final ForestConfig e;

    /* compiled from: Forest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function1<Response, ab> {
        final /* synthetic */ Forest a;
        final /* synthetic */ Request b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Forest forest, Request request, boolean z, Function1 function1) {
            super(1);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = forest;
            this.b = request;
            this.c = z;
            this.d = function12;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(final Response response) {
            l.d(response, "it");
            if (response.getIsSucceed() && this.b.getP()) {
                MemoryUtils.a.a(response);
            }
            if (response.getIsSucceed() && this.b.getJ()) {
                final w.d dVar = new w.d();
                dVar.a = (byte[]) null;
                if (ThreadUtils.a.b()) {
                    ThreadUtils.a.b((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.forest.a.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            dVar.a = LoaderUtils.a.a(response, true);
                            response.a((byte[]) dVar.a);
                            Forest.a(b.this.a, response, b.this.c, b.this.d);
                        }
                    }, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                } else {
                    dVar.a = LoaderUtils.a.a(response, true);
                    response.a((byte[]) dVar.a);
                }
            }
            Forest.a(this.a, response, this.c, this.d);
        }
    }

    /* compiled from: Forest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function1<Response, ab> {
        final /* synthetic */ Request a;
        final /* synthetic */ w.d b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Request request, w.d dVar) {
            super(1);
            this.a = request;
            this.b = dVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(Response response) {
            l.d(response, "it");
            if (response.getIsSucceed() && this.a.getP()) {
                MemoryUtils.a.a(response);
                if (this.a.getJ()) {
                    if (ThreadUtils.a.b()) {
                        LogUtils.a(LogUtils.a, "FOREST", "IO operation in UI thread", null, 4, null);
                    }
                    response.a(LoaderUtils.a.a(response, true));
                }
            }
            Response.a((Response) ZeusTransformUtils.preCheckCast(this.b.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "res_load_finish", null, 2, null);
            this.b.a = response;
        }
    }

    public Forest(Application application, ForestConfig forestConfig) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(application2, "application");
        l.d(forestConfig, MetadataParser.ParserState.START_CONFIG);
        this.d = application2;
        this.e = forestConfig;
        this.c = new GeckoXAdapter(application2, forestConfig);
        a = application2;
        MemoryUtils.a.a(forestConfig.getB());
        DownloadDepender.a.a(this);
    }

    public static final /* synthetic */ void a(Forest forest, Response response, boolean z, Function1 function1) {
        forest.a(response, z, (Function1<? super Response, ab>) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: b, reason: from getter */
    public final Application getD() {
        return this.d;
    }

    /* renamed from: c, reason: from getter */
    public final ForestConfig getE() {
        return this.e;
    }

    /* renamed from: a, reason: from getter */
    public final GeckoXAdapter getC() {
        return this.c;
    }

    /* compiled from: Forest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/forest/Forest$Companion;", "", "()V", HotsoonAd.AdType.TYPE_APP, "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "setApp", "(Landroid/app/Application;)V", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Application a() {
            Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Forest.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (application == null) {
                l.c(HotsoonAd.AdType.TYPE_APP);
            }
            return application;
        }
    }

    public final RequestOperation a(String str, RequestParams requestParams, Function1<? super Response, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "url");
        l.d(requestParams, Api.COL_PARAM);
        l.d(function12, "callback");
        long currentTimeMillis = System.currentTimeMillis();
        if (!b(str, requestParams)) {
            return null;
        }
        GlobalInterceptor.a.a(str, requestParams);
        long currentTimeMillis2 = System.currentTimeMillis();
        Request a2 = RequestFactory.a.a(str, this, requestParams, true);
        GlobalInterceptor.a.a(a2);
        LogUtils.a.a("fetchResourceAsync", "request:" + a2);
        Response response = new Response(a2, false, null, null, null, null, false, 0L, null, IDegradeManager.BUSINESS_REVENUE_PK, null);
        response.a("res_load_start", Long.valueOf(currentTimeMillis));
        response.a("init_start", Long.valueOf(currentTimeMillis2));
        ResourceFetcherChain a3 = ResourceFetchScheduler.a.a(this, a2);
        Response.a(response, "init_finish", null, 2, null);
        a3.a(a2, response, (Function1) ZeusTransformUtils.preCheckCast(new b(this, a2, ThreadUtils.a.b(), function12), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return new RequestOperation(requestParams, str, this, a3, true);
    }

    private final void a(Response response, boolean z, Function1<? super Response, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Response.a(response, "res_load_finish", null, 2, null);
        if (z) {
            ThreadUtils.a.a((Runnable) ZeusTransformUtils.preCheckCast(new d(function12, response), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            function12.invoke(response);
        }
        LogUtils.a.a("fetchResourceAsync", "response:" + response);
        GlobalInterceptor.a.a(response);
        ResourceReporter.a.a(response);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Forest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ Response b;

        d(Function1 function1, Response response) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = response;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    public final RequestOperation a(String str, RequestParams requestParams) {
        l.d(str, "url");
        l.d(requestParams, Api.COL_PARAM);
        LogUtils.a.a("createSyncRequest", "url:" + str + " params:" + requestParams);
        if (b(str, requestParams)) {
            return new RequestOperation(requestParams, str, this, null, false, 24, null);
        }
        return null;
    }

    public final Response a(RequestOperation requestOperation) {
        l.d(requestOperation, "operation");
        long currentTimeMillis = System.currentTimeMillis();
        GlobalInterceptor.a.a(requestOperation.getB(), requestOperation.getA());
        long currentTimeMillis2 = System.currentTimeMillis();
        Request a2 = RequestFactory.a.a(requestOperation.getB(), this, requestOperation.getA(), false);
        GlobalInterceptor.a.a(a2);
        LogUtils.a.a("fetchSync", "request:" + a2);
        w.d dVar = new w.d();
        dVar.a = new Response(a2, false, null, null, null, null, false, 0L, null, IDegradeManager.BUSINESS_REVENUE_PK, null);
        ((Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a("init_start", Long.valueOf(currentTimeMillis2));
        ((Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a("res_load_start", Long.valueOf(currentTimeMillis));
        ResourceFetcherChain a3 = ResourceFetchScheduler.a.a(this, a2);
        requestOperation.a(a3);
        Response.a((Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "init_finish", null, 2, null);
        a3.a(a2, (Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(new c(a2, dVar), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LogUtils.a.a("fetchSync", "response:" + ((Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        ResourceReporter.a.a((Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        GlobalInterceptor.a.a((Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return (Response) ZeusTransformUtils.preCheckCast(dVar.a, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final boolean b(String str, RequestParams requestParams) {
        return (LoaderUtils.a.a(requestParams.getC()) && LoaderUtils.a.a(requestParams.getD())) || a(str);
    }

    private final boolean a(String str) {
        if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            LogUtils.a(LogUtils.a, null, "url.isBlank", null, 5, null);
            return false;
        }
        Uri parse = Uri.parse(str);
        l.b(parse, AppConstants.BUNDLE_URI);
        String scheme = parse.getScheme();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(scheme, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!(charSequence == null || charSequence.length() == 0) && s.b(new String[]{HttpHost.DEFAULT_SCHEME_NAME, "https"}).contains(scheme)) {
            return true;
        }
        LogUtils.a(LogUtils.a, null, "not http(s)url", null, 5, null);
        return false;
    }
}
