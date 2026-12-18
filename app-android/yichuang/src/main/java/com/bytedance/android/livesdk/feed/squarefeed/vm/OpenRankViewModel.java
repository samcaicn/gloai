package com.bytedance.android.livesdk.feed.squarefeed.vm;

import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.core.a_.e;
import com.bytedance.android.live.core.a_.f;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.livesdk.feed.squarefeed.IFeedListConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: OpenRankViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u00032\b\u0012\u0004\u0012\u00020\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J?\u0010&\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020)\u0012\u0004\u0012\u00020\u000b0(0'2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0002\u0010/J\u0018\u00100\u001a\u0002012\u0006\u0010\u001a\u001a\u00020\n2\u0006\u00102\u001a\u00020%H\u0016J6\u00103\u001a\u0002012\u0006\u0010\u001a\u001a\u00020\n2\u0006\u00104\u001a\u00020%2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u000207062\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u00108\u001a\u0002012\b\u0010$\u001a\u0004\u0018\u00010%R'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R'\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/vm/OpenRankViewModel;", "Lcom/bytedance/android/live/core/paging/viewmodel/PagingViewModel;", "Lcom/bytedance/android/live/base/model/rank/FeedRankItem;", "Lcom/bytedance/android/live/core/paging/datasource/PagingLoadCallback;", "Lcom/bytedance/android/livesdk/feed/squarefeed/vm/IOpenFeedViewModel;", "feedListConfig", "Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedListConfig;", "(Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedListConfig;)V", "extraCache", "Lcom/bytedance/android/live/core/cache/Cache;", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "getExtraCache", "()Lcom/bytedance/android/live/core/cache/Cache;", "extraCache$delegate", "Lkotlin/Lazy;", "feedApi", "Lcom/bytedance/android/live/core/feed/FeedApi;", "getFeedApi", "()Lcom/bytedance/android/live/core/feed/FeedApi;", "feedApi$delegate", "feedCache", "Lcom/bytedance/android/live/core/cache/ListCache;", "getFeedCache", "()Lcom/bytedance/android/live/core/cache/ListCache;", "feedCache$delegate", "feedDataKey", "listing", "Lcom/bytedance/android/live/core/paging/Listing;", "pos", "Landroidx/lifecycle/MutableLiveData;", "", "getPos", "()Landroid/arch/lifecycle/MutableLiveData;", "setPos", "(Landroid/arch/lifecycle/MutableLiveData;)V", "reqFrom", "", "createObservable", "Lio/reactivex/Observable;", "Landroid/util/Pair;", "", "initial", "", "key", "", "pageSize", "(ZLjava/lang/Long;I)Lio/reactivex/Observable;", "deleteItem", "", "roomId", "fetch", "enterSource", "params", "", "", "refresh", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenRankViewModel extends com.bytedance.android.live.core.e.d.a<com.bytedance.android.live.base.model.rank.a> implements com.bytedance.android.live.core.e.c_.b<com.bytedance.android.live.base.model.rank.a>, IOpenFeedViewModel<com.bytedance.android.live.base.model.rank.a> {
    private com.bytedance.android.livesdk.feed.k_.c a;
    private final g b;
    private final g c;
    private com.bytedance.android.live.core.e.b<com.bytedance.android.live.base.model.rank.a> d;
    private final g e;
    private String f;
    private MutableLiveData<Integer> g;
    private final IFeedListConfig h;

    private final com.bytedance.android.live.core.a_.a<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.a> m() {
        return (com.bytedance.android.live.core.a_.a) ZeusTransformUtils.preCheckCast(this.c.a(), com.bytedance.android.live.core.a_.a.class, "com.byted.broadcast.lite");
    }

    private final FeedApi n() {
        return (FeedApi) ZeusTransformUtils.preCheckCast(this.e.a(), FeedApi.class, "com.byted.broadcast.lite");
    }

    public com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.rank.a> k() {
        return (com.bytedance.android.live.core.a_.b) ZeusTransformUtils.preCheckCast(this.b.a(), com.bytedance.android.live.core.a_.b.class, "com.byted.broadcast.lite");
    }

    /* compiled from: OpenRankViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00010\u00012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u00050\u0007H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/rank/FeedRankItem;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/rank/HotRankResponse;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<T, R> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final Pair<List<com.bytedance.android.live.base.model.rank.a>, com.bytedance.android.live.base.model.feed.a> a(com.bytedance.android.live.network.response.b<com.bytedance.android.live.base.model.rank.b, com.bytedance.android.live.base.model.feed.a> bVar) {
            List list;
            l.d(bVar, "response");
            List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.base.model.rank.b bVar2 = (com.bytedance.android.live.base.model.rank.b) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.rank.b.class, "com.byted.broadcast.lite");
            if (bVar2 != null && (list = bVar2.a) != null && (!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                com.bytedance.android.live.base.model.rank.b bVar3 = (com.bytedance.android.live.base.model.rank.b) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.rank.b.class, "com.byted.broadcast.lite");
                List list3 = bVar3 != null ? bVar3.a : null;
                if (list3 == null) {
                    l.a();
                }
                list2.addAll((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.base.model.feed.a aVar = bVar.extra;
            l.b(aVar, "response.extra");
            com.bytedance.android.live.base.model.feed.a aVar2 = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            aVar2.hasMore = false;
            return Pair.create(list2, aVar2);
        }
    }

    public OpenRankViewModel(IFeedListConfig iFeedListConfig) {
        IFeedListConfig iFeedListConfig2 = (IFeedListConfig) ZeusTransformUtils.wrapperContextForParams(iFeedListConfig, IFeedListConfig.class, "com.byted.broadcast.lite");
        l.d(iFeedListConfig2, "feedListConfig");
        this.h = iFeedListConfig2;
        this.b = h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
        this.c = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        this.e = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
        this.g = new MutableLiveData<>();
    }

    /* compiled from: OpenRankViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/cache/MemoryListCache;", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "Lcom/bytedance/android/live/base/model/rank/FeedRankItem;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<f<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.rank.a>> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.rank.a> invoke() {
            return new f<>();
        }
    }

    /* compiled from: OpenRankViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/cache/MemoryCache;", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<e<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.a>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.a> invoke() {
            return new e<>();
        }
    }

    /* compiled from: OpenRankViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/feed/FeedApi;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<FeedApi> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FeedApi invoke() {
            return (FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite");
        }
    }

    public final MutableLiveData<Integer> l() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.vm.IOpenFeedViewModel
    public void a(com.bytedance.android.livesdk.feed.k_.c cVar, String str, Map<String, Object> map, String str2) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(cVar, "feedDataKey");
        l.d(str, "enterSource");
        l.d(map2, "params");
        this.a = cVar;
        com.bytedance.android.live.core.e.b<com.bytedance.android.live.base.model.rank.a> r = new com.bytedance.android.live.core.e.b_.d().a((com.bytedance.android.live.core.e.c_.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.core.e.c_.b.class, "com.byted.broadcast.lite")).a(cVar).a(k(), m()).a(new PagedList.Config.Builder().setEnablePlaceholders(false).setPageSize(this.h.x()).setPrefetchDistance(this.h.y()).setInitialLoadSizeHint(this.h.x()).build()).r();
        this.d = r;
        a(r);
    }

    public final void a(String str) {
        this.f = str;
        if (super.f()) {
            this.g.postValue(0);
        }
    }

    public Observable<Pair<List<com.bytedance.android.live.base.model.rank.a>, com.bytedance.android.live.base.model.feed.a>> a(boolean z, Long l, int i) {
        Observable<Pair<List<com.bytedance.android.live.base.model.rank.a>, com.bytedance.android.live.base.model.feed.a>> map = n().hotRank().map((Function) ZeusTransformUtils.preCheckCast(a.a, Function.class, "com.byted.broadcast.lite"));
        l.b(map, "feedApi.hotRank()\n      … extra)\n                }");
        return map;
    }

    public void a(com.bytedance.android.livesdk.feed.k_.c cVar, String str) {
        l.d(cVar, "feedDataKey");
        l.d(str, "roomId");
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new Exception("not support exception"), Throwable.class, "com.byted.broadcast.lite"));
    }
}
