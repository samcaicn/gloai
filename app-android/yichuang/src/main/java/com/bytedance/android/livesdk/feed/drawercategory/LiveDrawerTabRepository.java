package com.bytedance.android.livesdk.feed.drawercategory;

import android.content.Context;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.k;
import com.bytedance.android.livesdk.feed.n;
import com.bytedance.android.livesdk.feed.tab.api.FeedTabApi;
import com.bytedance.android.livesdk.feed.tab.b.e;
import com.bytedance.android.livesdk.feed.tab.b.f;
import com.bytedance.android.livesdk.feed.tab.config.FeedLocalDataConfig;
import com.bytedance.android.livesdk.feed.tab.config.c;
import com.bytedance.android.livesdk.feed.tab.config.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveDrawerTabRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/LiveDrawerTabRepository;", "Lcom/bytedance/android/livesdk/feed/tab/repository/BaseFeedTabRepository;", "local", "Lcom/bytedance/android/livesdk/feed/tab/repository/IFeedTabLocalDataSource;", "remote", "Lcom/bytedance/android/livesdk/feed/tab/repository/IFeedTabRemoteDataSource;", "(Lcom/bytedance/android/livesdk/feed/tab/repository/IFeedTabLocalDataSource;Lcom/bytedance/android/livesdk/feed/tab/repository/IFeedTabRemoteDataSource;)V", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDrawerTabRepository extends com.bytedance.android.livesdk.feed.tab.b.a {
    public static final a a = new a(null);
    private static final g b = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveDrawerTabRepository(com.bytedance.android.livesdk.feed.tab.b.d r3, com.bytedance.android.livesdk.feed.tab.b.e r4) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.feed.tab.b.d> r0 = com.bytedance.android.livesdk.feed.tab.b.d.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.feed.tab.b.d r3 = (com.bytedance.android.livesdk.feed.tab.b.d) r3
            java.lang.Class<com.bytedance.android.livesdk.feed.tab.b.e> r0 = com.bytedance.android.livesdk.feed.tab.b.e.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdk.feed.tab.b.e r4 = (com.bytedance.android.livesdk.feed.tab.b.e) r4
            java.lang.String r0 = "local"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "remote"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawercategory.LiveDrawerTabRepository.<init>(com.bytedance.android.livesdk.feed.tab.b.d, com.bytedance.android.livesdk.feed.tab.b.e):void");
    }

    /* compiled from: LiveDrawerTabRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/LiveDrawerTabRepository$Companion;", "", "()V", "inst", "Lcom/bytedance/android/livesdk/feed/drawercategory/LiveDrawerTabRepository;", "getInst", "()Lcom/bytedance/android/livesdk/feed/drawercategory/LiveDrawerTabRepository;", "inst$delegate", "Lkotlin/Lazy;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final LiveDrawerTabRepository a() {
            g gVar = LiveDrawerTabRepository.b;
            a aVar = LiveDrawerTabRepository.a;
            return (LiveDrawerTabRepository) ZeusTransformUtils.preCheckCast(gVar.a(), LiveDrawerTabRepository.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LiveDrawerTabRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/drawercategory/LiveDrawerTabRepository;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<LiveDrawerTabRepository> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveDrawerTabRepository invoke() {
            com.bytedance.android.livesdk.feed.tab.config.b bVar = (com.bytedance.android.livesdk.feed.tab.config.b) ZeusTransformUtils.preCheckCast(new FeedLocalDataConfig(), com.bytedance.android.livesdk.feed.tab.config.b.class, "com.byted.broadcast.lite");
            c cVar = (c) ZeusTransformUtils.preCheckCast(new d(), c.class, "com.byted.broadcast.lite");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveFeedContext.appContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "LiveFeedContext.appContext()");
            return new LiveDrawerTabRepository((com.bytedance.android.livesdk.feed.tab.b.d) ZeusTransformUtils.preCheckCast(new f(bVar, cVar, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (k) ZeusTransformUtils.preCheckCast(new n(), k.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.feed.tab.b.d.class, "com.byted.broadcast.lite"), (e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.feed.tab.b.g((FeedTabApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(FeedTabApi.class), FeedTabApi.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite"));
        }
    }
}
