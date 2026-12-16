package com.bytedance.forest.chain;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.chain.fetchers.MemoryFetcher;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: ResourceFetchScheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/forest/chain/ResourceFetchScheduler;", "", "()V", "defaultSequence", "", "Lcom/bytedance/forest/model/FetcherType;", "createFetcherChain", "Lcom/bytedance/forest/chain/ResourceFetcherChain;", "forest", "Lcom/bytedance/forest/Forest;", "request", "Lcom/bytedance/forest/model/Request;", "createFetcherChain$forest_noasanRelease", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.chain.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ResourceFetchScheduler {
    public static final ResourceFetchScheduler a = new ResourceFetchScheduler();
    private static final List<FetcherType> b = s.c(new FetcherType[]{FetcherType.GECKO, FetcherType.BUILTIN, FetcherType.CDN});

    private ResourceFetchScheduler() {
    }

    public final ResourceFetcherChain a(Forest forest, Request request) {
        l.d(forest, "forest");
        l.d(request, "request");
        LinkedList linkedList = new LinkedList();
        if (request.getK()) {
            request.b(s.c(new FetcherType[]{FetcherType.CDN}));
        } else if (request.getP()) {
            request.r().add(0, FetcherType.MEMORY);
        }
        if (request.r().isEmpty()) {
            request.b(b);
        }
        if (request.getG()) {
            request.r().remove(FetcherType.BUILTIN);
        }
        if (request.getF()) {
            request.r().remove(FetcherType.CDN);
        }
        if (request.getH()) {
            request.r().remove(FetcherType.GECKO);
        }
        Iterator<FetcherType> it = request.r().iterator();
        while (it.hasNext()) {
            int i = b.a[((FetcherType) ZeusTransformUtils.preCheckCast(it.next(), FetcherType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).ordinal()];
            if (i == 1) {
                linkedList.add(GeckoFetcher.class);
            } else if (i == 2) {
                linkedList.add(MemoryFetcher.class);
            } else if (i == 3) {
                linkedList.add(BuiltinFetcher.class);
            } else if (i == 4) {
                linkedList.add(CDNFetcher.class);
            }
        }
        return new ResourceFetcherChain(linkedList, forest);
    }
}
