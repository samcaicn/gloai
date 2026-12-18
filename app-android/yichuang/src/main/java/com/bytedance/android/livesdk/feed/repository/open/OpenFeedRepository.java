package com.bytedance.android.livesdk.feed.repository.open;

import android.util.Pair;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.feed.log.OpenFeedLogger;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.feed.EnterParams;
import com.bytedance.android.livesdkapi.feed.FeedLoadingCallback;
import com.bytedance.android.livesdkapi.feed.IOpenFeedLogger;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.constant.FeedChannel;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenFeedRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0016J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/feed/repository/open/OpenFeedRepository;", "Lcom/bytedance/android/livesdkapi/feed/IOpenFeedRepository;", "()V", "channelName", "", "dispose", "Lio/reactivex/disposables/Disposable;", "enterFromMerge", "enterMethod", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "nextToken", "", "config", "", "enterParams", "Lcom/bytedance/android/livesdkapi/feed/EnterParams;", "detach", "getEnterSource", "getLogger", "Lcom/bytedance/android/livesdkapi/feed/IOpenFeedLogger;", "requestFeed", "isRefresh", "", "count", "", "loadingCallback", "Lcom/bytedance/android/livesdkapi/feed/FeedLoadingCallback;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.repository.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenFeedRepository implements IOpenFeedRepository {
    private long b;
    private String c;
    private String d;
    private Disposable a = (Disposable) ZeusTransformUtils.preCheckCast(new CompositeDisposable(), Disposable.class, "com.byted.broadcast.lite");
    private FeedType e = FeedType.COMMON_FEED;
    private String f = FeedChannel.DEFAULT.getChannelName();

    /* compiled from: OpenFeedRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00010\u00012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u00050\u0007H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "Landroid/util/Pair;", "", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "response", "Lcom/bytedance/android/live/network/response/BaseListResponse;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.repository.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<T, R> {
        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.a_.class, "com.byted.broadcast.lite"));
        }

        public final Pair<List<OpenRoom>, com.bytedance.android.live.base.model.feed.a> a(com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a> aVar) {
            JsonObject a;
            l.d(aVar, "response");
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            List<FeedItem> list2 = aVar.b;
            if (list2 != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                    Room room = feedItem.data;
                    if (room != null) {
                        l.b(feedItem, "feedItem");
                        FeedType feedType = OpenFeedRepository.this.e;
                        com.bytedance.android.live.base.model.feed.a aVar2 = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
                        list.add(OpenRoomConvert.a(room, feedItem, feedType, (aVar2 == null || (a = aVar2.a()) == null) ? null : a.toString()));
                    }
                }
            }
            return Pair.create(list, aVar.c);
        }
    }

    /* compiled from: OpenFeedRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012^\u0010\u0002\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007 \u0006*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.repository.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Pair<List<? extends OpenRoom>, com.bytedance.android.live.base.model.feed.a>> {
        final /* synthetic */ OpenFeedRepository a;
        final /* synthetic */ FeedLoadingCallback b;
        final /* synthetic */ String c;

        b(OpenFeedRepository openFeedRepository, FeedLoadingCallback feedLoadingCallback, String str) {
            FeedLoadingCallback feedLoadingCallback2 = (FeedLoadingCallback) ZeusTransformUtils.wrapperContextForParams(feedLoadingCallback, FeedLoadingCallback.class, "com.byted.broadcast.lite");
            this.a = openFeedRepository;
            this.b = feedLoadingCallback2;
            this.c = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
        }

        public final void a(Pair<List<OpenRoom>, com.bytedance.android.live.base.model.feed.a> pair) {
            OpenFeedRepository openFeedRepository = this.a;
            long j = ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).e;
            openFeedRepository.b = ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).e;
            FeedLoadingCallback feedLoadingCallback = this.b;
            Object obj = pair.first;
            l.b(obj, "pair.first");
            feedLoadingCallback.onSuccess((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"), ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).hasMore, this.c);
        }
    }

    /* compiled from: OpenFeedRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.repository.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ FeedLoadingCallback a;

        c(FeedLoadingCallback feedLoadingCallback) {
            this.a = (FeedLoadingCallback) ZeusTransformUtils.wrapperContextForParams(feedLoadingCallback, FeedLoadingCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            FeedLoadingCallback feedLoadingCallback = this.a;
            l.b(th, "it");
            feedLoadingCallback.onFailed(th);
        }
    }

    public void requestFeed(boolean isRefresh, int count, FeedLoadingCallback loadingCallback) {
        String str;
        FeedLoadingCallback feedLoadingCallback = (FeedLoadingCallback) ZeusTransformUtils.wrapperContextForParams(loadingCallback, FeedLoadingCallback.class, "com.byted.broadcast.lite");
        l.d(feedLoadingCallback, "loadingCallback");
        if (this.c == null && this.d == null && k.a()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("埋点参数异常，请检查config()方法是否正确调用"), Throwable.class, "com.byted.broadcast.lite"));
        }
        String a2 = a();
        if (isRefresh) {
            this.b = 0L;
            str = "feed_refresh";
        } else {
            str = "feed_loadmore";
        }
        String str2 = str;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("style", 7);
        if (count < 0) {
            count = 0;
        }
        map.put("count", Integer.valueOf(count));
        if (this.e == FeedType.COMMON_FEED) {
            map.put("content_type", 0);
            map.put("channel_name", this.f);
        } else if (this.e == FeedType.FOLLOW_FEED) {
            map.put("content_type", 3);
        }
        String str3 = this.c;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = this.d;
        String a3 = glide.a(str3, str4 != null ? str4 : "", this.e);
        Disposable subscribe = ((FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite")).feed(a3, this.b, str2, a2, map).map((Function) ZeusTransformUtils.preCheckCast(new a(), Function.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(this, feedLoadingCallback, a3), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(feedLoadingCallback), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…ed(it)\n                })");
        this.a = subscribe;
    }

    private final String a() {
        StringBuilder sb = new StringBuilder(this.c);
        String str = this.d;
        if (str != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                sb.append("-");
                sb.append(this.d);
            }
        }
        String sb2 = sb.toString();
        l.b(sb2, "builder.toString()");
        return sb2;
    }

    public void config(EnterParams enterParams, FeedType feedType) {
        l.d(enterParams, "enterParams");
        l.d(feedType, "feedType");
        this.c = enterParams.getEnterFromMerge();
        this.d = enterParams.getEnterMethod();
        this.e = feedType;
        i a2 = h.a().a(s.class);
        l.b(a2, FileUtils.FILTER);
        Map a3 = a2.a();
        l.b(a3, "filter.map");
        a3.put("enter_from_merge", this.c);
        Map a4 = a2.a();
        l.b(a4, "filter.map");
        a4.put("enter_method", this.d);
    }

    public void config(EnterParams enterParams, FeedType feedType, String channelName) {
        l.d(enterParams, "enterParams");
        l.d(feedType, "feedType");
        config(enterParams, feedType);
        if (channelName == null) {
            channelName = "";
        }
        this.f = channelName;
    }

    public IOpenFeedLogger getLogger() {
        return (IOpenFeedLogger) ZeusTransformUtils.preCheckCast(OpenFeedLogger.a, IOpenFeedLogger.class, "com.byted.broadcast.lite");
    }

    public void detach() {
        this.a.dispose();
    }
}
