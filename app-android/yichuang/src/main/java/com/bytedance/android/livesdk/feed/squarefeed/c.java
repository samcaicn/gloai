package com.bytedance.android.livesdk.feed.squarefeed;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.feed.l_;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FeedLiveAdapterProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    com.bytedance.android.livesdk.feed.c_.b a;
    com.bytedance.android.livesdk.feed.repository.a b;
    ILiveRoomListDataSource c;
    com.bytedance.android.livesdk.feed.dislike.a d;
    private d e;
    private FeedStyle f;
    private IFeedLiveParams g;

    public c(d dVar, FeedStyle feedStyle, IFeedLiveParams iFeedLiveParams) {
        IFeedLiveParams iFeedLiveParams2 = (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite");
        this.d = new com.bytedance.android.livesdk.feed.dislike.a((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite"));
        this.a = com.bytedance.android.livesdk.feed.n.c.a().b();
        this.b = com.bytedance.android.livesdk.feed.tab.b.c.a();
        this.c = LiveRoomListDataSource.instance();
        this.e = dVar;
        this.f = feedStyle;
        this.g = iFeedLiveParams2;
    }

    public b a() {
        return new b(b(), this.a, this.f);
    }

    Map<Integer, com.bytedance.android.live.core.g.b> b() {
        HashMap hashMap = new HashMap();
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_large, "layout", "ttlive_item_feed_live_large")), a(this.d, this.a, this.b, this.c));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small, "layout", "ttlive_item_feed_live_small")), d(this.d, this.a, this.b, this.c));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_douyin, "layout", "ttlive_item_feed_live_small_douyin")), b(this.d, this.a, this.b, this.c));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_xg, "layout", "ttlive_item_feed_live_small_xg")), c(this.d, this.a, this.b, this.c));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_tab, "layout", "ttlive_view_feed_live_tab")), a(this.e));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_banner, "layout", "ttlive_view_feed_live_banner")), a(new l() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.1
            @Override // com.bytedance.android.livesdk.feed.l
            public boolean a(Context context, String str) {
                return false;
            }
        }));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_rank, "layout", "ttlive_view_feed_live_rank")), c());
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_gap, "layout", "ttlive_view_feed_live_gap")), d());
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_follow_feed, "layout", "ttlive_item_follow_feed")), e());
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad")), e(this.d, this.a, this.b, this.c));
        return hashMap;
    }

    com.bytedance.android.live.core.g.b a(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$2BXoR4n29twyjtsGjKls6sBQkCc
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a e;
                e = c.this.e(aVar, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return e;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.live.core.g.a e(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.livesdk.feed.squarefeed.viewholder.c(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_large, "layout", "ttlive_item_feed_live_large"), viewGroup, false, "com.byted.broadcast.lite"), aVar, bVar2, (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a(), aVar3, iLiveRoomListDataSource2, (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[1], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite"), this.g);
    }

    com.bytedance.android.live.core.g.b b(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$31pmPmA5PjwXJhLK0s0zoJgJYC8
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a d;
                d = c.this.d(aVar, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return d;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.live.core.g.a d(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        return new com.bytedance.android.livesdk.feed.squarefeed.viewholder.a(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_douyin, "layout", "ttlive_item_feed_live_small_douyin"), viewGroup, false, "com.byted.broadcast.lite"), aVar, (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite"), (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a(), (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), viewGroup, this.g);
    }

    com.bytedance.android.live.core.g.b c(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$eRYiYHdkJvU7_FSAziDINSqYKLo
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a c;
                c = c.this.c(aVar, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return c;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.live.core.g.a c(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        return new com.bytedance.android.livesdk.feed.squarefeed.viewholder.g(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_xg, "layout", "ttlive_item_feed_live_small_xg"), viewGroup, false, "com.byted.broadcast.lite"), aVar, (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite"), (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a(), (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), viewGroup, this.g);
    }

    com.bytedance.android.live.core.g.b d(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$kEvPNa058_Pac-3rzbqGZQZR0CY
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a b;
                b = c.this.b(aVar, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return b;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.live.core.g.a b(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.livesdk.feed.i_.i(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small, "layout", "ttlive_item_feed_live_small"), viewGroup, false, "com.byted.broadcast.lite"), aVar, bVar2, (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a(), aVar3, iLiveRoomListDataSource2, (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[1], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite"), this.g);
    }

    com.bytedance.android.live.core.g.b a(final d dVar) {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$80yYOMrCigLM7JLdbfhj1NLq7c8
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = c.a(d.this, viewGroup, objArr);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a a(d dVar, ViewGroup viewGroup, Object[] objArr) {
        return new com.bytedance.android.livesdk.feed.i_.h(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_tab, "layout", "ttlive_view_feed_live_tab"), viewGroup, false, "com.byted.broadcast.lite"), dVar);
    }

    com.bytedance.android.live.core.g.b e(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$DuT3BGWTkvLz9ZuEsKURkBbjBP8
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = c.a(com.bytedance.android.livesdk.feed.dislike.a.this, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a a(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.livesdk.feed.i_.d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad"), viewGroup, false, "com.byted.broadcast.lite"), aVar, bVar2, (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a(), aVar3, iLiveRoomListDataSource2, (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[1], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite"));
    }

    com.bytedance.android.live.core.g.b a(l lVar) {
        final l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$GnPqy929AFWfPUA2IcHYkEqLP5E
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = c.a(l.this, viewGroup, objArr);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a a(l lVar, ViewGroup viewGroup, Object[] objArr) {
        BannerSwipeRefreshLayout.a aVar;
        com.bytedance.android.livesdk.feed.k_.c cVar;
        l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_banner, "layout", "ttlive_view_feed_live_banner"), viewGroup, false, "com.byted.broadcast.lite");
        if (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
            aVar = null;
            cVar = null;
        } else {
            com.bytedance.android.livesdk.feed.adapter.d dVar = (com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k_.c a = dVar.a();
            aVar = dVar.b();
            cVar = a;
        }
        return new com.bytedance.android.livesdk.feed.i_.e(inflate, aVar, cVar, (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), lVar2);
    }

    com.bytedance.android.live.core.g.b c() {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$nJOe7dfbdKWrZi81cBRWHmzYBtQ
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a c;
                c = c.c(viewGroup, objArr);
                return c;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a c(ViewGroup viewGroup, Object[] objArr) {
        return new com.bytedance.android.livesdk.feed.i_.g(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_rank, "layout", "ttlive_view_feed_live_rank"), viewGroup, false, "com.byted.broadcast.lite"), false);
    }

    com.bytedance.android.live.core.g.b d() {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$9hFFyYc8Ikp5MtnVyMW4DlcRVGU
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a b;
                b = c.b(viewGroup, objArr);
                return b;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a b(ViewGroup viewGroup, Object[] objArr) {
        return new com.bytedance.android.livesdk.feed.i_.f(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_gap, "layout", "ttlive_view_feed_live_gap"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    com.bytedance.android.live.core.g.b e() {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$c$2lRE9AdvaFDyTpIaDvmAeCnwOaY
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = c.a(viewGroup, objArr);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a a(ViewGroup viewGroup, Object[] objArr) {
        BannerSwipeRefreshLayout.a b = (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).b();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_follow_feed, "layout", "ttlive_item_follow_feed"), viewGroup, false, "com.byted.broadcast.lite");
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.DOUYIN_LIVE_FEED_TOP_HINT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_tv_story_hint, "id", "ttlive_tv_story_hint")).setVisibility(8);
        }
        return new com.bytedance.android.livesdk.feed.i_.c(inflate, b);
    }
}
