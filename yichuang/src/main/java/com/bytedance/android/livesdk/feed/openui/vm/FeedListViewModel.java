package com.bytedance.android.livesdk.feed.openui.vm;

import android.util.Pair;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonObject;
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
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: FeedListViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\"B\u0005¢\u0006\u0002\u0010\u0004J?\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016¢\u0006\u0002\u0010\u001eJ*\u0010\u001f\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000eJ\u001a\u0010!\u001a\u00020 2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/vm/FeedListViewModel;", "Lcom/bytedance/android/live/core/paging/viewmodel/PagingViewModel;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lcom/bytedance/android/live/core/paging/datasource/PagingLoadCallback;", "()V", "enterSource", "", "feedApi", "Lcom/bytedance/android/live/core/feed/FeedApi;", "getFeedApi", "()Lcom/bytedance/android/live/core/feed/FeedApi;", "feedApi$delegate", "Lkotlin/Lazy;", "params", "", "", "predicate", "Lkotlin/Function1;", "", IHostAction.BUNDLE_URL, "createObservable", "Lio/reactivex/Observable;", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "initial", "key", "", "pageSize", "", "(ZLjava/lang/Long;I)Lio/reactivex/Observable;", "fetch", "", "setDataFilter", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FeedListViewModel extends com.bytedance.android.live.core.e.d.a<FeedItem> implements com.bytedance.android.live.core.e.c_.b<FeedItem> {
    public static final a a = new a(null);
    private final g b = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
    private String c = "";
    private Map<String, Object> d = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    private String e = "";
    private Function1<? super FeedItem, Boolean> f = (Function1) ZeusTransformUtils.preCheckCast(d.a, Function1.class, "com.byted.broadcast.lite");

    private final FeedApi k() {
        return (FeedApi) ZeusTransformUtils.preCheckCast(this.b.a(), FeedApi.class, "com.byted.broadcast.lite");
    }

    /* compiled from: FeedListViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00010\u00012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u00050\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "response", "Lcom/bytedance/android/live/network/response/BaseListResponse;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T, R> implements Function<T, R> {
        b() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.a_.class, "com.byted.broadcast.lite"));
        }

        public final Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> a(com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a> aVar) {
            List list;
            JsonObject a;
            JsonObject a2;
            l.d(aVar, "response");
            List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            List<FeedItem> list3 = aVar.b;
            if (list3 != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (T t : iterable) {
                    FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(t, FeedItem.class, "com.byted.broadcast.lite");
                    Function1 function1 = FeedListViewModel.this.f;
                    l.b(feedItem, "feedItem");
                    if (((Boolean) ZeusTransformUtils.preCheckCast(function1.invoke(feedItem), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        collection.add(t);
                    }
                }
                list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
            } else {
                list = null;
            }
            if (list != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    FeedItem feedItem2 = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                    Room room = feedItem2.data;
                    if (room != null) {
                        room.setRequestId(feedItem2.resId);
                        com.bytedance.android.live.base.model.feed.a aVar2 = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
                        room.setLog_pb((aVar2 == null || (a2 = aVar2.a()) == null) ? null : a2.toString());
                    }
                    com.bytedance.android.live.base.model.feed.a aVar3 = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
                    feedItem2.logPb = (aVar3 == null || (a = aVar3.a()) == null) ? null : a.toString();
                    l.b(feedItem2, "feedItem");
                    list2.add(feedItem2);
                }
            }
            ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).hasMore = false;
            return Pair.create(list2, aVar.c);
        }
    }

    /* compiled from: FeedListViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.c.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function1<FeedItem, Boolean> {
        public static final d a = new d();

        d() {
            super(1);
        }

        public final boolean a(FeedItem feedItem) {
            l.d(feedItem, "<anonymous parameter 0>");
            return true;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: FeedListViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/vm/FeedListViewModel$Companion;", "", "()V", "PAGE_SIZE", "", "PREFETCH_DISTANCE", "mapToUrl", "", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: FeedListViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/feed/FeedApi;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.c.a$c */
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

    public final void a(String str, String str2, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "enterSource");
        l.d(map2, "params");
        this.e = str;
        this.c = str2;
        this.d = map2;
        a(new com.bytedance.android.live.core.e.b_.c().a((com.bytedance.android.live.core.e.c_.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.core.e.c_.b.class, "com.byted.broadcast.lite")).a(new PagedList.Config.Builder().setEnablePlaceholders(false).setPageSize(6).setPrefetchDistance(4).build()).i());
    }

    public final void a(Function1<? super FeedItem, Boolean> function1) {
        Function1<? super FeedItem, Boolean> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "predicate");
        this.f = function12;
    }

    public Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> a(boolean z, Long l, int i) {
        long j = 0;
        if (!z && l != null) {
            j = l.longValue();
        }
        Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> map = k().feed(this.e, j, "feed_refresh", this.c, this.d).map((Function) ZeusTransformUtils.preCheckCast(new b(), Function.class, "com.byted.broadcast.lite"));
        l.b(map, "feedApi.feed(url, maxTim….extra)\n                }");
        return map;
    }
}
