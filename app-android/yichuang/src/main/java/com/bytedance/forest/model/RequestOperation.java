package com.bytedance.forest.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.ResourceFetcherChain;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: RequestOperation.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/bytedance/forest/model/RequestOperation;", "", "requestParams", "Lcom/bytedance/forest/model/RequestParams;", "url", "", "forest", "Lcom/bytedance/forest/Forest;", "chain", "Lcom/bytedance/forest/chain/ResourceFetcherChain;", "isExecuted", "", "(Lcom/bytedance/forest/model/RequestParams;Ljava/lang/String;Lcom/bytedance/forest/Forest;Lcom/bytedance/forest/chain/ResourceFetcherChain;Z)V", "getChain$forest_noasanRelease", "()Lcom/bytedance/forest/chain/ResourceFetcherChain;", "setChain$forest_noasanRelease", "(Lcom/bytedance/forest/chain/ResourceFetcherChain;)V", "getForest$forest_noasanRelease", "()Lcom/bytedance/forest/Forest;", "()Z", "setExecuted", "(Z)V", "getRequestParams$forest_noasanRelease", "()Lcom/bytedance/forest/model/RequestParams;", "getUrl$forest_noasanRelease", "()Ljava/lang/String;", "cancel", "", "execute", "Lcom/bytedance/forest/model/Response;", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RequestOperation {
    private final RequestParams a;
    private final String b;
    private final Forest c;
    private ResourceFetcherChain d;
    private volatile boolean e;

    public RequestOperation(RequestParams requestParams, String str, Forest forest, ResourceFetcherChain resourceFetcherChain, boolean z) {
        l.d(requestParams, "requestParams");
        l.d(str, "url");
        l.d(forest, "forest");
        this.a = requestParams;
        this.b = str;
        this.c = forest;
        this.d = resourceFetcherChain;
        this.e = z;
    }

    /* renamed from: c, reason: from getter */
    public final RequestParams getA() {
        return this.a;
    }

    /* renamed from: d, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public /* synthetic */ RequestOperation(RequestParams requestParams, String str, Forest forest, ResourceFetcherChain resourceFetcherChain, boolean z, int i, g gVar) {
        this(requestParams, str, forest, (i & 8) != 0 ? (ResourceFetcherChain) ZeusTransformUtils.preCheckCast((Object) null, ResourceFetcherChain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : resourceFetcherChain, (i & 16) != 0 ? false : z);
    }

    public final void a(ResourceFetcherChain resourceFetcherChain) {
        this.d = resourceFetcherChain;
    }

    public final Response a() {
        if (this.e) {
            return null;
        }
        this.e = true;
        return this.c.a(this);
    }

    public final void b() {
        ResourceFetcherChain resourceFetcherChain = this.d;
        if (resourceFetcherChain != null) {
            resourceFetcherChain.b();
        }
    }
}
