package com.bytedance.android.livesdk.feed.drawerfeed;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.feed.i.f;
import com.bytedance.android.livesdk.feed.i.g;
import com.bytedance.android.livesdk.feed.l;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DrawerFeedLiveAdapterProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    private e e;
    com.bytedance.android.livesdk.feed.dislike.a d = new com.bytedance.android.livesdk.feed.dislike.a((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite"));
    com.bytedance.android.livesdk.feed.c.b a = com.bytedance.android.livesdk.feed.n.c.a().b();
    com.bytedance.android.livesdk.feed.repository.a b = com.bytedance.android.livesdk.feed.tab.b.c.a();
    ILiveRoomListDataSource c = LiveRoomListDataSource.instance();

    public d(e eVar) {
        this.e = eVar;
    }

    public c a() {
        return new c(b(), this.a, FeedStyle.DOUBLE_LIST_D);
    }

    Map<Integer, com.bytedance.android.live.core.g.b> b() {
        HashMap hashMap = new HashMap();
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_large, "layout", "ttlive_item_feed_live_large")), a(this.d, this.a, this.b, this.c));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small")), b(this.d, this.a, this.b, this.c));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_tab, "layout", "ttlive_view_feed_live_tab")), a(this.e));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_view_drawer_banner, "layout", "ttlive_feed_view_drawer_banner")), a(new l() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.d.1
            @Override // com.bytedance.android.livesdk.feed.l
            public boolean a(Context context, String str) {
                return false;
            }
        }));
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_rank, "layout", "ttlive_view_feed_live_rank")), c());
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_gap, "layout", "ttlive_view_feed_live_gap")), d());
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_follow_feed, "layout", "ttlive_item_follow_feed")), e());
        hashMap.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad")), c(this.d, this.a, this.b, this.c));
        return hashMap;
    }

    com.bytedance.android.live.core.g.b a(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$pHTZyhiDIGYP186nBDSLaJf3PxQ
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a c;
                c = d.this.c(aVar, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return c;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.live.core.g.a c(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.livesdk.feed.squarefeed.viewholder.c(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_large, "layout", "ttlive_item_feed_live_large"), viewGroup, false, "com.byted.broadcast.lite"), aVar, bVar2, (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a(), aVar3, iLiveRoomListDataSource2, (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[1], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite"), this.e);
    }

    com.bytedance.android.live.core.g.b b(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$636k62TfTqTDXCsQkrwR8iJUR3k
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a b;
                b = d.this.b(aVar, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return b;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.live.core.g.a b(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small"), viewGroup, false, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.k.c a = (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a();
        PublishSubject publishSubject = (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[1], PublishSubject.class, "com.byted.broadcast.lite");
        PublishSubject publishSubject2 = (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite");
        PublishSubject publishSubject3 = (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite");
        PublishSubject publishSubject4 = (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite");
        e eVar = this.e;
        return new com.bytedance.android.livesdk.feed.drawerfeed.b.d(inflate, aVar, bVar2, a, aVar3, iLiveRoomListDataSource2, publishSubject, publishSubject4, publishSubject2, publishSubject3, viewGroup, eVar != null ? eVar.w() : null, this.e);
    }

    com.bytedance.android.live.core.g.b a(final e eVar) {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$CyiOgPFttPw_cULXzm3DwYoaUlw
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = d.a(e.this, viewGroup, objArr);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a a(e eVar, ViewGroup viewGroup, Object[] objArr) {
        return new com.bytedance.android.livesdk.feed.drawerfeed.b.c(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_tab, "layout", "ttlive_view_feed_live_tab"), viewGroup, false, "com.byted.broadcast.lite"), eVar);
    }

    com.bytedance.android.live.core.g.b c(final com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        final com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
        final com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        final ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$L0L3u4M1oZUTN50fUOJhg3kifOo
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = d.a(com.bytedance.android.livesdk.feed.dislike.a.this, bVar2, aVar3, iLiveRoomListDataSource2, viewGroup, objArr);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a a(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, ViewGroup viewGroup, Object[] objArr) {
        com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.livesdk.feed.i.d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad"), viewGroup, false, "com.byted.broadcast.lite"), aVar, bVar2, (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) ? null : ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a(), aVar3, iLiveRoomListDataSource2, (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[1], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite"));
    }

    com.bytedance.android.live.core.g.b a(l lVar) {
        final l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$Q2RD1jAXrYYueOA4zglNWzzP9vc
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = d.a(l.this, viewGroup, objArr);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a a(l lVar, ViewGroup viewGroup, Object[] objArr) {
        BannerSwipeRefreshLayout.a aVar;
        com.bytedance.android.livesdk.feed.k.c cVar;
        l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_view_drawer_banner, "layout", "ttlive_feed_view_drawer_banner"), viewGroup, false, "com.byted.broadcast.lite");
        if (objArr.length <= 0 || !ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
            aVar = null;
            cVar = null;
        } else {
            com.bytedance.android.livesdk.feed.adapter.d dVar = (com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k.c a = dVar.a();
            aVar = dVar.b();
            cVar = a;
        }
        return new com.bytedance.android.livesdk.feed.drawerfeed.b.a(inflate, aVar, cVar, (objArr.length <= 2 || !ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[2], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[3], PublishSubject.class, "com.byted.broadcast.lite"), (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) ? null : (PublishSubject) ZeusTransformUtils.preCheckCast(objArr[4], PublishSubject.class, "com.byted.broadcast.lite"), lVar2, viewGroup);
    }

    com.bytedance.android.live.core.g.b c() {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$Lgj8vJvBm9cM_QoAjtc0pVEaf8s
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a c;
                c = d.c(viewGroup, objArr);
                return c;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a c(ViewGroup viewGroup, Object[] objArr) {
        return new g(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_rank, "layout", "ttlive_view_feed_live_rank"), viewGroup, false, "com.byted.broadcast.lite"), false);
    }

    com.bytedance.android.live.core.g.b d() {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$K38KTbLVE2JV_HsFg10DLEY0ee0
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a b;
                b = d.b(viewGroup, objArr);
                return b;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.core.g.a b(ViewGroup viewGroup, Object[] objArr) {
        return new f(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_gap, "layout", "ttlive_view_feed_live_gap"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    com.bytedance.android.live.core.g.b e() {
        return new com.bytedance.android.live.core.g.b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$d$iT4ocKQbRQtspw6NIZIDBfOvSdE
            public final com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
                com.bytedance.android.live.core.g.a a;
                a = d.a(viewGroup, objArr);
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
        return new com.bytedance.android.livesdk.feed.i.c(inflate, b);
    }
}
