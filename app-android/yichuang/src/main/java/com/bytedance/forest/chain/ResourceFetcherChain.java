package com.bytedance.forest.chain;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.ResourceFetcher;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LogUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ResourceFetcherChain.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001!B#\u0012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0005H\u0002J1\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u001dH\u0000¢\u0006\u0002\b\u001eJ,\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u001dH\u0002J,\u0010 \u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u001dH\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/bytedance/forest/chain/ResourceFetcherChain;", "", "fetchers", "Ljava/util/LinkedList;", "Ljava/lang/Class;", "Lcom/bytedance/forest/chain/fetchers/ResourceFetcher;", "forest", "Lcom/bytedance/forest/Forest;", "(Ljava/util/LinkedList;Lcom/bytedance/forest/Forest;)V", "current", "getCurrent", "()Lcom/bytedance/forest/chain/fetchers/ResourceFetcher;", "setCurrent", "(Lcom/bytedance/forest/chain/fetchers/ResourceFetcher;)V", "hasCanceled", "", "getHasCanceled", "()Z", "setHasCanceled", "(Z)V", "cancel", "", "createFetcher", "fetch", "request", "Lcom/bytedance/forest/model/Request;", "response", "Lcom/bytedance/forest/model/Response;", "callback", "Lkotlin/Function1;", "fetch$forest_noasanRelease", "fetchAsync", "fetchSync", "Companion", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.chain.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ResourceFetcherChain {
    public static final a a = new a(null);
    private ResourceFetcher b;
    private volatile boolean c;
    private final LinkedList<Class<? extends ResourceFetcher>> d;
    private final Forest e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ResourceFetcherChain.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.chain.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function1<Response, ab> {
        final /* synthetic */ ResourceFetcherChain a;
        final /* synthetic */ Response b;
        final /* synthetic */ Function1 c;
        final /* synthetic */ ResourceFetcher d;
        final /* synthetic */ Request e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ResourceFetcherChain resourceFetcherChain, Response response, Function1 function1, ResourceFetcher resourceFetcher, Request request) {
            super(1);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = resourceFetcherChain;
            this.b = response;
            this.c = function12;
            this.d = resourceFetcher;
            this.e = request;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(Response response) {
            l.d(response, "it");
            if (this.a.getC()) {
                this.b.a(true);
                this.b.getErrorInfo().a(2, "ResourceLoaderChain# on cancel load");
                LogUtils.a.a("ResourceFetcherChain", "ResourceLoaderChain# on cancel load");
                this.c.invoke(this.b);
                return;
            }
            if (response.getIsSucceed()) {
                String simpleName = this.d.getClass().getSimpleName();
                l.b(simpleName, "fetcher.javaClass.simpleName");
                response.c(simpleName);
                this.c.invoke(this.b);
                return;
            }
            LogUtils.a(LogUtils.a, "ResourceFetcherChain", "fetchAsync error:" + response.getErrorInfo(), null, 4, null);
            if (!((Collection) ZeusTransformUtils.preCheckCast(this.a.d, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                ResourceFetcherChain.a(this.a, this.e, this.b, this.c);
            } else {
                this.c.invoke(response);
            }
        }
    }

    public ResourceFetcherChain(LinkedList<Class<? extends ResourceFetcher>> linkedList, Forest forest) {
        l.d(linkedList, "fetchers");
        l.d(forest, "forest");
        this.d = linkedList;
        this.e = forest;
    }

    public static final /* synthetic */ void a(ResourceFetcherChain resourceFetcherChain, Request request, Response response, Function1 function1) {
        resourceFetcherChain.c(request, response, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: ResourceFetcherChain.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/forest/chain/ResourceFetcherChain$Companion;", "", "()V", "TAG", "", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.chain.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void a(Request request, Response response, Function1<? super Response, ab> function1) {
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(request, "request");
        l.d(response, "response");
        l.d(function12, "callback");
        LogUtils.a.a("ResourceFetcherChain", "fetch, request = " + request + '}');
        if (!request.r().contains(FetcherType.GECKO)) {
            response.getErrorInfo().b(1, "disabled_by_config");
        }
        if (this.d.isEmpty()) {
            response.getErrorInfo().a(1, "ResourceFetcherChain# no fetcher for url:" + request.getUrl() + " geckoModel:" + request.getB());
            function12.invoke(response);
            return;
        }
        if (request.getS()) {
            c(request, response, function12);
        } else {
            b(request, response, function12);
        }
    }

    private final void b(Request request, Response response, Function1<? super Response, ab> function1) {
        Class<?> cls;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        while (true) {
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(this.d, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
                break;
            }
            try {
                ResourceFetcher c = c();
                c.fetchSync(request, response);
                if (response.getIsSucceed()) {
                    String simpleName = c.getClass().getSimpleName();
                    l.b(simpleName, "fetcher.javaClass.simpleName");
                    response.c(simpleName);
                    function12.invoke(response);
                    return;
                }
            } catch (Throwable th) {
                if (this.d.isEmpty()) {
                    ErrorInfo errorInfo = response.getErrorInfo();
                    StringBuilder sb = new StringBuilder();
                    sb.append("catch error on ");
                    ResourceFetcher resourceFetcher = this.b;
                    sb.append((resourceFetcher == null || (cls = resourceFetcher.getClass()) == null) ? null : cls.getSimpleName());
                    sb.append(", error:");
                    sb.append(th.getMessage());
                    sb.append(' ');
                    Throwable cause = th.getCause();
                    sb.append(cause != null ? cause.getMessage() : null);
                    errorInfo.a(3, sb.toString());
                } else {
                    LogUtils.a.a("ResourceFetcherChain", "fetchSync catch error", th);
                }
            }
            if (this.c) {
                response.a(true);
                response.getErrorInfo().a(2, "ResourceFetcherChain# on cancel load");
                break;
            }
        }
        function12.invoke(response);
    }

    private final ResourceFetcher c() {
        Class cls = (Class) ZeusTransformUtils.preCheckCast(this.d.pop(), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LogUtils logUtils = LogUtils.a;
        StringBuilder sb = new StringBuilder();
        sb.append("try to create fetcher by class ");
        l.b(cls, "fetcherClz");
        sb.append(cls.getSimpleName());
        logUtils.b("ResourceFetcherChain", sb.toString());
        try {
            ResourceFetcher resourceFetcher = (ResourceFetcher) ZeusTransformUtils.preCheckCast(cls.getConstructor(Forest.class).newInstance(this.e), ResourceFetcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = resourceFetcher;
            l.b(resourceFetcher, "fetcher");
            return resourceFetcher;
        } catch (Exception e) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("create fetcher failed", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void c(Request request, Response response, Function1<? super Response, ab> function1) {
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            ResourceFetcher c = c();
            c.fetchAsync(request, response, (Function1) ZeusTransformUtils.preCheckCast(new b(this, response, function12, c, request), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Throwable th) {
            LogUtils.a.a("ResourceFetcherChain", " onException ", th);
            if (!((Collection) ZeusTransformUtils.preCheckCast(this.d, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                c(request, response, function12);
                return;
            }
            response.getErrorInfo().a(3, "ResourceFetcherChain# " + th.getMessage());
            function12.invoke(response);
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        this.c = true;
        ResourceFetcher resourceFetcher = this.b;
        if (resourceFetcher != null) {
            resourceFetcher.cancel();
        }
    }
}
