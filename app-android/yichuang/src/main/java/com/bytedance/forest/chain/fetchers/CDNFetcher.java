package com.bytedance.forest.chain.fetchers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.DownloadDepender;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.MemoryUtils;
import com.bytedance.forest.utils.ThreadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CDNFetcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0011H\u0016J4\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00110\u0019H\u0002J,\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00110\u0019H\u0016J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J4\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00110\u0019H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/bytedance/forest/chain/fetchers/CDNFetcher;", "Lcom/bytedance/forest/chain/fetchers/ResourceFetcher;", "forest", "Lcom/bytedance/forest/Forest;", "(Lcom/bytedance/forest/Forest;)V", "cancel", "", "getCancel", "()Z", "setCancel", "(Z)V", "lastDownloadUrl", "", "getLastDownloadUrl", "()Ljava/lang/String;", "setLastDownloadUrl", "(Ljava/lang/String;)V", "", "doFetch", "request", "Lcom/bytedance/forest/model/Request;", "response", "Lcom/bytedance/forest/model/Response;", "syncCall", "callback", "Lkotlin/Function1;", "fetchAsync", "fetchSync", "tryLoadFromCDN", "destination", "Ljava/io/File;", "isCache", "Companion", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class CDNFetcher extends ResourceFetcher {
    public static final String DIR_NAME = "rl_resource_offline";
    private volatile boolean cancel;
    private String lastDownloadUrl;

    /* compiled from: CDNFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function1<Response, ab> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public final void a(Response response) {
            l.d(response, "it");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CDNFetcher(Forest forest) {
        super(forest);
        l.d(forest, "forest");
    }

    public static final /* synthetic */ void access$doFetch(CDNFetcher cDNFetcher, Request request, Response response, boolean z, Function1 function1) {
        cDNFetcher.doFetch(request, response, z, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final boolean getCancel() {
        return this.cancel;
    }

    public final void setCancel(boolean z) {
        this.cancel = z;
    }

    public final String getLastDownloadUrl() {
        return this.lastDownloadUrl;
    }

    public final void setLastDownloadUrl(String str) {
        this.lastDownloadUrl = str;
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        l.d(request, "request");
        l.d(response, "response");
        doFetch(request, response, true, (Function1) ZeusTransformUtils.preCheckCast(c.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: CDNFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Runnable {
        final /* synthetic */ CDNFetcher a;
        final /* synthetic */ Request b;
        final /* synthetic */ Response c;
        final /* synthetic */ Function1 d;

        b(CDNFetcher cDNFetcher, Request request, Response response, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = cDNFetcher;
            this.b = request;
            this.c = response;
            this.d = function12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CDNFetcher.access$doFetch(this.a, this.b, this.c, false, this.d);
        }
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchAsync(Request request, Response response, Function1<? super Response, ab> function1) {
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(request, "request");
        l.d(response, "response");
        l.d(function12, "callback");
        if (ThreadUtils.a.b()) {
            ThreadUtils.a.b((Runnable) ZeusTransformUtils.preCheckCast(new b(this, request, response, function12), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            doFetch(request, response, false, function12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a9, code lost:
    
        if (r12 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void doFetch(com.bytedance.forest.model.Request r17, com.bytedance.forest.model.Response r18, boolean r19, kotlin.jvm.functions.Function1<? super com.bytedance.forest.model.Response, kotlin.ab> r20) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.chain.fetchers.CDNFetcher.doFetch(com.bytedance.forest.b.l, com.bytedance.forest.b.q, boolean, kotlin.jvm.functions.Function1):void");
    }

    private final void tryLoadFromCDN(Response response, File file, boolean z, Function1<? super Response, ab> function1) {
        String b2;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Response.a(response, "cdn_finish", null, 2, null);
        Response.a(response, "cdn_cache_finish", null, 2, null);
        if (!LoaderUtils.a.a(response, file, ResourceFrom.CDN, z)) {
            if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(response.getErrorInfo().getH(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                response.getErrorInfo().c(4, "file not exists or a directory");
            }
        } else {
            if (!response.getIsCache()) {
                MemoryUtils.a.b(response);
            }
            if (response.e() && (b2 = DownloadDepender.a.b(getForest(), response.getRequest().getUrl(), file)) != null) {
                response.a(b2);
            }
        }
        Response.a(response, "cdn_total_finish", null, 2, null);
        function12.invoke(response);
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
        this.cancel = true;
        if (this.lastDownloadUrl == null) {
            return;
        }
        DownloadDepender downloadDepender = DownloadDepender.a;
        Forest forest = getForest();
        String str = this.lastDownloadUrl;
        if (str == null) {
            l.a();
        }
        downloadDepender.a(forest, str);
    }
}
