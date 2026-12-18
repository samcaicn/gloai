package com.bytedance.android.livesdk.feed.squarefeed.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.squarefeed.viewholder.d;
import com.bytedance.android.livesdk.feed.squarefeed.viewholder.e;
import com.bytedance.android.livesdk.feed.squarefeed.viewholder.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: OpenFeedAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\u001bH\u0002R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/OpenFeedViewModelFactory;", "", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "feedLiveParams", "Lcom/bytedance/android/livesdk/feed/IFeedLiveParams;", "feedDataKey", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "userVisibility", "Lio/reactivex/subjects/PublishSubject;", "", "feedActionCallback", "Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedActionCallback;", "(Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;Lcom/bytedance/android/livesdk/feed/IFeedLiveParams;Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;Lio/reactivex/subjects/PublishSubject;Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedActionCallback;)V", "getFeedActionCallback", "()Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedActionCallback;", "getFeedDataKey", "()Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "getUserVisibility", "()Lio/reactivex/subjects/PublishSubject;", "get", "Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/OpenFeedAdapter;", "getRankAdapter", "Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/OpenRankAdapter;", "getViewHolderFactory", "", "", "Lcom/bytedance/android/live/core/viewholder/IViewHolderFactory;", "provideRankViewHolderFactory", "provideSimpleViewHolderFactory", "provideTTViewHolderFactory", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OpenFeedViewModelFactory {
    private final FeedStyle a;
    private final IFeedLiveParams b;
    private final com.bytedance.android.livesdk.feed.k_.c c;
    private final PublishSubject<Boolean> d;
    private final IFeedActionCallback e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenFeedAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032,\u0010\u0005\u001a(\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/squarefeed/viewholder/SimpleRankViewHolder;", "parent", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/squarefeed/viewholder/SimpleRankViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements com.bytedance.android.live.core.g.b {
        a() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final e a(ViewGroup viewGroup, Object[] objArr) {
            l.b(viewGroup, "parent");
            return new e(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_rank, "layout", "ttlive_feed_item_rank"), viewGroup, false, "com.byted.broadcast.lite"), OpenFeedViewModelFactory.this.getC(), OpenFeedViewModelFactory.this.d(), OpenFeedViewModelFactory.this.b, OpenFeedViewModelFactory.this.getE());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenFeedAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032,\u0010\u0005\u001a(\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/squarefeed/viewholder/SimpleLiveViewHolder;", "parent", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/squarefeed/viewholder/SimpleLiveViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.bytedance.android.live.core.g.b {
        b() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final d a(ViewGroup viewGroup, Object[] objArr) {
            l.b(viewGroup, "parent");
            return new d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_simple, "layout", "ttlive_item_feed_live_simple"), viewGroup, false, "com.byted.broadcast.lite"), OpenFeedViewModelFactory.this.getC(), OpenFeedViewModelFactory.this.d(), OpenFeedViewModelFactory.this.b, OpenFeedViewModelFactory.this.getE());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenFeedAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032,\u0010\u0005\u001a(\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/squarefeed/viewholder/TTLargeLiveViewHolder;", "parent", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/squarefeed/viewholder/TTLargeLiveViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.live.core.g.b {
        c() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final f a(ViewGroup viewGroup, Object[] objArr) {
            l.b(viewGroup, "parent");
            return new f(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_large_toutiao, "layout", "ttlive_item_feed_live_large_toutiao"), viewGroup, false, "com.byted.broadcast.lite"), OpenFeedViewModelFactory.this.getC(), OpenFeedViewModelFactory.this.d(), OpenFeedViewModelFactory.this.b, OpenFeedViewModelFactory.this.getE());
        }
    }

    public OpenFeedViewModelFactory(FeedStyle feedStyle, IFeedLiveParams iFeedLiveParams, com.bytedance.android.livesdk.feed.k_.c cVar, PublishSubject<Boolean> publishSubject, IFeedActionCallback iFeedActionCallback) {
        IFeedLiveParams iFeedLiveParams2 = (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite");
        IFeedActionCallback iFeedActionCallback2 = (IFeedActionCallback) ZeusTransformUtils.wrapperContextForParams(iFeedActionCallback, IFeedActionCallback.class, "com.byted.broadcast.lite");
        l.d(feedStyle, "feedStyle");
        l.d(iFeedLiveParams2, "feedLiveParams");
        l.d(cVar, "feedDataKey");
        l.d(publishSubject, "userVisibility");
        l.d(iFeedActionCallback2, "feedActionCallback");
        this.a = feedStyle;
        this.b = iFeedLiveParams2;
        this.c = cVar;
        this.d = publishSubject;
        this.e = iFeedActionCallback2;
    }

    /* renamed from: c, reason: from getter */
    public final com.bytedance.android.livesdk.feed.k_.c getC() {
        return this.c;
    }

    public final PublishSubject<Boolean> d() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final IFeedActionCallback getE() {
        return this.e;
    }

    public final OpenFeedAdapter a() {
        return new OpenFeedAdapter(f(), this.a);
    }

    public final OpenRankAdapter b() {
        return new OpenRankAdapter(f(), this.a);
    }

    private final Map<Integer, com.bytedance.android.live.core.g.b> f() {
        return ak.a(new n[]{t.a(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_large_toutiao, "layout", "ttlive_item_feed_live_large_toutiao")), g()), t.a(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_simple, "layout", "ttlive_item_feed_live_simple")), h()), t.a(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_rank, "layout", "ttlive_feed_item_rank")), i())});
    }

    private final com.bytedance.android.live.core.g.b g() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b h() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b i() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(new a(), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }
}
