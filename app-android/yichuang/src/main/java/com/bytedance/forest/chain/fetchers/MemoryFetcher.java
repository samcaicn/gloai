package com.bytedance.forest.chain.fetchers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.DownloadDepender;
import com.bytedance.forest.utils.MemoryUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: MemoryFetcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J,\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\u0011"}, d2 = {"Lcom/bytedance/forest/chain/fetchers/MemoryFetcher;", "Lcom/bytedance/forest/chain/fetchers/ResourceFetcher;", "forest", "Lcom/bytedance/forest/Forest;", "(Lcom/bytedance/forest/Forest;)V", "cancel", "", "fetchAsync", "request", "Lcom/bytedance/forest/model/Request;", "response", "Lcom/bytedance/forest/model/Response;", "callback", "Lkotlin/Function1;", "fetchSync", "finishWithCallback", "recordFinish", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MemoryFetcher extends ResourceFetcher {
    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
    }

    /* compiled from: MemoryFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function1<Response, ab> {
        public static final a a = new a();

        a() {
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
    public MemoryFetcher(Forest forest) {
        super(forest);
        l.d(forest, "forest");
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        l.d(request, "request");
        l.d(response, "response");
        fetchAsync(request, response, (Function1) ZeusTransformUtils.preCheckCast(a.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchAsync(Request request, Response response, Function1<? super Response, ab> function1) {
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(request, "request");
        l.d(response, "response");
        l.d(function12, "callback");
        Response.a(response, "memory_start", null, 2, null);
        String a2 = MemoryUtils.a.a(request);
        if (a2 == null) {
            response.getErrorInfo().d(1, "cannot get cache identifier");
            finishWithCallback(response, function12);
            return;
        }
        Response b = MemoryUtils.a.b(a2);
        if (b == null) {
            response.getErrorInfo().d(2, "could not found memory cache");
            finishWithCallback(response, function12);
            return;
        }
        File file = new File(b.getFilePath());
        if (!file.exists() || file.isDirectory()) {
            response.getErrorInfo().d(4, file.getAbsoluteFile() + " not exists or a directory");
            MemoryUtils.a.b(b);
            finishWithCallback(response, function12);
            return;
        }
        if (b.getFrom() == ResourceFrom.CDN) {
            String url = b.getRequest().getUrl();
            if (b.getFilePath() != null && DownloadDepender.a.a(getForest(), url, file)) {
                MemoryUtils.a.b(b);
                response.getErrorInfo().d(3, "cdn cache expired");
                finishWithCallback(response, function12);
                return;
            }
        }
        response.c(true);
        response.b(b.getFilePath());
        response.b(b.getFrom());
        response.d(true);
        response.a(b.getVersion());
        byte[] c = MemoryUtils.a.c(a2);
        if (c != null) {
            response.a(c);
            response.b(ResourceFrom.MEMORY);
            response.c(b.getFrom());
        }
        finishWithCallback(response, function12);
    }

    private final void finishWithCallback(Response response, Function1<? super Response, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        recordFinish(response);
        function12.invoke(response);
    }

    private final void recordFinish(Response response) {
        Response.a(response, "memory_finish", null, 2, null);
    }
}
