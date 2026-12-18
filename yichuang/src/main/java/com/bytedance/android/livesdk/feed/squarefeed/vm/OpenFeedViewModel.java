package com.bytedance.android.livesdk.feed.squarefeed.vm;

import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.utils.ab;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.squarefeed.IFeedListConfig;
import com.bytedance.android.livesdk.feed.squarefeed.filter.FeedItemFilter;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: OpenFeedViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u00032\b\u0012\u0004\u0012\u00020\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J?\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020/\u0012\u0004\u0012\u00020\r0.0-2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020)H\u0016¢\u0006\u0002\u00105J\u0018\u00106\u001a\u0002072\u0006\u0010\u001c\u001a\u00020\f2\u0006\u00108\u001a\u00020\tH\u0016J6\u00109\u001a\u0002072\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%2\b\u0010*\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010:\u001a\u0004\u0018\u00010\u00022\u0006\u0010;\u001a\u00020\tJ\b\u0010<\u001a\u00020\tH\u0004J\b\u0010=\u001a\u00020\tH\u0004J\u0018\u0010>\u001a\u0002072\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\rH\u0002J\u0018\u0010A\u001a\u0002072\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\rH\u0002J\u0010\u0010B\u001a\u0002072\b\u0010*\u001a\u0004\u0018\u00010\tR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R'\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001c\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0011\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/vm/OpenFeedViewModel;", "Lcom/bytedance/android/live/core/paging/viewmodel/PagingViewModel;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lcom/bytedance/android/live/core/paging/datasource/PagingLoadCallback;", "Lcom/bytedance/android/livesdk/feed/squarefeed/vm/IOpenFeedViewModel;", "feedListConfig", "Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedListConfig;", "(Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedListConfig;)V", "enterSource", "", "extraCache", "Lcom/bytedance/android/live/core/cache/Cache;", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "getExtraCache", "()Lcom/bytedance/android/live/core/cache/Cache;", "extraCache$delegate", "Lkotlin/Lazy;", "feedApi", "Lcom/bytedance/android/live/core/feed/FeedApi;", "getFeedApi", "()Lcom/bytedance/android/live/core/feed/FeedApi;", "feedApi$delegate", "feedCache", "Lcom/bytedance/android/live/core/cache/ListCache;", "getFeedCache", "()Lcom/bytedance/android/live/core/cache/ListCache;", "feedCache$delegate", "feedDataKey", "feedItemFilter", "Lcom/bytedance/android/livesdk/feed/squarefeed/filter/FeedItemFilter;", "getFeedItemFilter", "()Lcom/bytedance/android/livesdk/feed/squarefeed/filter/FeedItemFilter;", "feedItemFilter$delegate", "listing", "Lcom/bytedance/android/live/core/paging/Listing;", "params", "", "", "pos", "Landroidx/lifecycle/MutableLiveData;", "", "reqFrom", IHostAction.BUNDLE_URL, "createObservable", "Lio/reactivex/Observable;", "Landroid/util/Pair;", "", "initial", "", "key", "", "pageSize", "(ZLjava/lang/Long;I)Lio/reactivex/Observable;", "deleteItem", "", "roomId", "fetch", "getFeedItem", "id", "getLoadMoreFrom", "getRefreshFrom", "handleFeedAdParams", "item", "extra", "handleRoomParams", "refresh", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenFeedViewModel extends com.bytedance.android.live.core.e.d.a<FeedItem> implements com.bytedance.android.live.core.e.c_.b<FeedItem>, IOpenFeedViewModel<FeedItem> {
    private String a;
    private Map<String, Object> b;
    private com.bytedance.android.livesdk.feed.k_.c c;
    private String d;
    private final g e;
    private final g f;
    private com.bytedance.android.live.core.e.b<FeedItem> g;
    private final g h;
    private final g i;
    private String j;
    private MutableLiveData<Integer> k;
    private final IFeedListConfig l;

    private final com.bytedance.android.live.core.a_.a<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.a> n() {
        return (com.bytedance.android.live.core.a_.a) ZeusTransformUtils.preCheckCast(this.f.a(), com.bytedance.android.live.core.a_.a.class, "com.byted.broadcast.lite");
    }

    private final FeedApi o() {
        return (FeedApi) ZeusTransformUtils.preCheckCast(this.h.a(), FeedApi.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedItemFilter p() {
        return (FeedItemFilter) ZeusTransformUtils.preCheckCast(this.i.a(), FeedItemFilter.class, "com.byted.broadcast.lite");
    }

    public com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> k() {
        return (com.bytedance.android.live.core.a_.b) ZeusTransformUtils.preCheckCast(this.e.a(), com.bytedance.android.live.core.a_.b.class, "com.byted.broadcast.lite");
    }

    public final String l() {
        return "feed_loadmore";
    }

    /* compiled from: OpenFeedViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00010\u00012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u00050\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "response", "Lcom/bytedance/android/live/network/response/BaseListResponse;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<T, R> {
        final /* synthetic */ boolean b;

        a(boolean z) {
            this.b = z;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.a_.class, "com.byted.broadcast.lite"));
        }

        public final Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> a(com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a> aVar) {
            l.d(aVar, "response");
            List<FeedItem> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            List<FeedItem> list2 = aVar.b;
            l.b(list2, "response.data");
            list.addAll((Collection) ZeusTransformUtils.preCheckCast(s.h((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")), Collection.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.base.model.feed.a aVar2 = aVar.c;
            l.b(aVar2, "response.extra");
            com.bytedance.android.live.base.model.feed.a aVar3 = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar2, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            if (list.isEmpty()) {
                return Pair.create(list, aVar3);
            }
            Iterator<FeedItem> it = list.iterator();
            while (it.hasNext()) {
                FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                OpenFeedViewModel.this.b(feedItem, aVar3);
                OpenFeedViewModel.this.a(feedItem, aVar3);
            }
            OpenFeedViewModel.this.p().onItemFilter(OpenFeedViewModel.b(OpenFeedViewModel.this), list, aVar3, this.b);
            return Pair.create(list, aVar3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenFeedViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "item", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements com.bytedance.android.live.core.a_.g<FeedItem> {
        final /* synthetic */ String a;

        f(String str) {
            this.a = str;
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(FeedItem feedItem) {
            l.d(feedItem, "item");
            if (feedItem.item != null) {
                com.bytedance.android.live.base.model.d dVar = feedItem.item;
                l.b(dVar, "item.item");
                if (ab.a(dVar.getMixId(), this.a)) {
                    return true;
                }
            }
            return false;
        }
    }

    public OpenFeedViewModel(IFeedListConfig iFeedListConfig) {
        IFeedListConfig iFeedListConfig2 = (IFeedListConfig) ZeusTransformUtils.wrapperContextForParams(iFeedListConfig, IFeedListConfig.class, "com.byted.broadcast.lite");
        l.d(iFeedListConfig2, "feedListConfig");
        this.l = iFeedListConfig2;
        this.a = "";
        this.b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.e = h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
        this.f = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        this.h = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
        this.i = h.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, "com.byted.broadcast.lite"));
        this.k = new MutableLiveData<>();
    }

    public static final /* synthetic */ String b(OpenFeedViewModel openFeedViewModel) {
        String str = openFeedViewModel.d;
        if (str == null) {
            l.c(IHostAction.BUNDLE_URL);
        }
        return str;
    }

    /* compiled from: OpenFeedViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/cache/MemoryListCache;", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<com.bytedance.android.live.core.a_.f<com.bytedance.android.livesdk.feed.k_.c, FeedItem>> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.core.a_.f<com.bytedance.android.livesdk.feed.k_.c, FeedItem> invoke() {
            return new com.bytedance.android.live.core.a_.f<>();
        }
    }

    /* compiled from: OpenFeedViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/cache/MemoryCache;", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<com.bytedance.android.live.core.a_.e<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.a>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.core.a_.e<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.a> invoke() {
            return new com.bytedance.android.live.core.a_.e<>();
        }
    }

    /* compiled from: OpenFeedViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/feed/FeedApi;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.b$c */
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

    /* compiled from: OpenFeedViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/squarefeed/filter/FeedItemFilter;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<FeedItemFilter> {
        public static final e a = new e();

        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FeedItemFilter invoke() {
            return new FeedItemFilter();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.vm.IOpenFeedViewModel
    public void a(com.bytedance.android.livesdk.feed.k_.c cVar, String str, Map<String, Object> map, String str2) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(cVar, "feedDataKey");
        l.d(str, "enterSource");
        l.d(map2, "params");
        this.c = cVar;
        String c2 = cVar.c();
        l.b(c2, "feedDataKey.url");
        this.d = c2;
        this.a = str;
        this.b = map2;
        this.j = str2;
        com.bytedance.android.live.core.e.b<FeedItem> r = new com.bytedance.android.live.core.e.b_.d().a((com.bytedance.android.live.core.e.c_.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.core.e.c_.b.class, "com.byted.broadcast.lite")).a(cVar).a(k(), n()).a(new PagedList.Config.Builder().setEnablePlaceholders(false).setPageSize(this.l.x()).setPrefetchDistance(this.l.y()).setInitialLoadSizeHint(this.l.x()).build()).r();
        this.g = r;
        a(r);
    }

    public final void a(String str) {
        this.j = str;
        if (super.f()) {
            this.k.postValue(0);
        }
    }

    public void a(com.bytedance.android.livesdk.feed.k_.c cVar, String str) {
        l.d(cVar, "feedDataKey");
        l.d(str, "roomId");
        FeedItem b2 = b(str);
        if (b2 != null) {
            k().delete(cVar, b2);
        }
        com.bytedance.android.live.core.e.b<FeedItem> bVar = this.g;
        if (bVar != null) {
            bVar.update();
        }
    }

    public final FeedItem b(String str) {
        l.d(str, "id");
        com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> k = k();
        com.bytedance.android.livesdk.feed.k_.c cVar = this.c;
        if (cVar == null) {
            l.c("feedDataKey");
        }
        return (FeedItem) ZeusTransformUtils.preCheckCast(k.a(cVar, (com.bytedance.android.live.core.a_.g) ZeusTransformUtils.preCheckCast(new f(str), com.bytedance.android.live.core.a_.g.class, "com.byted.broadcast.lite")), FeedItem.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FeedItem feedItem, com.bytedance.android.live.base.model.feed.a aVar) {
        if (feedItem.type == 3) {
            com.bytedance.android.live.base.model.d dVar = feedItem.item;
            if (dVar == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd");
            }
            HotsoonAd hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(dVar, HotsoonAd.class, "com.byted.broadcast.lite");
            if (aVar.a() != null) {
                hotsoonAd.setLog_pb(aVar.a().toString());
            }
            hotsoonAd.setRequestId(feedItem.resId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(FeedItem feedItem, com.bytedance.android.live.base.model.feed.a aVar) {
        if (feedItem.type == 1 || feedItem.type == 2) {
            com.bytedance.android.live.base.model.d dVar = feedItem.item;
            if (dVar == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
            }
            Room room = (Room) ZeusTransformUtils.preCheckCast(dVar, Room.class, "com.byted.broadcast.lite");
            if (aVar.a() != null) {
                feedItem.logPb = aVar.a().toString();
                room.setLog_pb(aVar.a().toString());
                if (room.getOwner() != null) {
                    User owner = room.getOwner();
                    l.b(owner, "room.owner");
                    owner.setLogPb(aVar.a().toString());
                }
            }
            room.setRequestId(feedItem.resId);
        }
        if (feedItem.type == 1 && ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
            com.bytedance.android.live.base.model.d dVar2 = feedItem.item;
            if (dVar2 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
            }
            Room room2 = (Room) ZeusTransformUtils.preCheckCast(dVar2, Room.class, "com.byted.broadcast.lite");
            room2.isFromRecommendCard = feedItem.isRecommendCard;
            room2.liveReason = feedItem.liveReason;
        }
    }

    public final String m() {
        String str = this.j;
        return str != null ? str : "feed_refresh";
    }

    public Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> a(boolean z, Long l, int i) {
        long j = 0;
        if (!z && l != null) {
            j = l.longValue();
        }
        long j2 = j;
        if (z) {
            m();
        } else {
            l();
        }
        FeedApi o = o();
        String str = this.d;
        if (str == null) {
            l.c(IHostAction.BUNDLE_URL);
        }
        Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> map = o.feed(str, j2, this.j, this.a, this.b).map((Function) ZeusTransformUtils.preCheckCast(new a(z), Function.class, "com.byted.broadcast.lite"));
        l.b(map, "feedApi.feed(url, maxTim… extra)\n                }");
        return map;
    }
}
