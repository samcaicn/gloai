package com.bytedance.android.livesdk.feed.h_;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.repository.FeedRepository;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.feed.IPullable;
import com.bytedance.android.livesdkapi.feed.NeedScrollList;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FeedRoomListProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends ILiveRoomListProvider implements IPullable<Integer>, NeedScrollList {
    private final FeedRepository a;
    private final List<Bundle> b;
    private final List<Room> c;
    private IPullable.IPullCallback d;
    private PagedList<FeedItem> e;
    private final PagedList.Callback f;
    private final Observer<PagedList<FeedItem>> g;
    private final Observer<com.bytedance.android.live.core.d.b> h;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PagedList pagedList) {
        if (pagedList == null) {
            return;
        }
        boolean z = false;
        PagedList<FeedItem> pagedList2 = this.e;
        if (pagedList2 != null) {
            pagedList2.removeWeakCallback(this.f);
            z = true;
        }
        this.e = pagedList;
        pagedList.addWeakCallback((List) null, this.f);
        if (z) {
            a();
            dispatchChange();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.d.b bVar) {
        if (this.d != null) {
            if (bVar.b()) {
                this.d.onError(bVar.b);
                this.d = null;
            } else if (bVar.c()) {
                this.d.onSuccess(Integer.valueOf(size()));
                this.d = null;
            }
        }
    }

    public a(com.bytedance.android.livesdk.feed.k_.c cVar, com.bytedance.android.livesdk.feed.c_.b bVar) {
        com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = null;
        this.f = new PagedList.Callback() { // from class: com.bytedance.android.livesdk.feed.h_.a.1
            public void onChanged(int i, int i2) {
                a();
            }

            public void onInserted(int i, int i2) {
                a();
            }

            public void onRemoved(int i, int i2) {
                a();
            }

            private void a() {
                a.this.a();
                a.this.dispatchChange();
            }
        };
        Observer<PagedList<FeedItem>> observer = new Observer() { // from class: com.bytedance.android.livesdk.feed.h_.-$$Lambda$a$Q1r6VIsI_HoXnhNK2zb1ZiCxLcQ
            public final void onChanged(Object obj) {
                a.this.a((PagedList) obj);
            }
        };
        this.g = observer;
        Observer<com.bytedance.android.live.core.d.b> observer2 = new Observer() { // from class: com.bytedance.android.livesdk.feed.h_.-$$Lambda$a$qN29EJtPJDKaSURlEVByN16HQMU
            public final void onChanged(Object obj) {
                a.this.a((com.bytedance.android.live.core.d.b) obj);
            }
        };
        this.h = observer2;
        FeedRepository feedRepository = (FeedRepository) ZeusTransformUtils.preCheckCast(bVar2.a(cVar), FeedRepository.class, "com.byted.broadcast.lite");
        this.a = feedRepository;
        a();
        if (feedRepository == null || feedRepository.l() == null) {
            return;
        }
        feedRepository.l().a().observeForever(observer);
        feedRepository.l().c().observeForever(observer2);
    }

    public Bundle getRoomArgs(int i) {
        return (Bundle) ZeusTransformUtils.preCheckCast(this.b.get(i), Bundle.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.b.clear();
        this.c.clear();
        FeedRepository feedRepository = this.a;
        if (feedRepository == null || Lists.isEmpty(feedRepository.f())) {
            return;
        }
        Iterator<FeedItem> it = this.a.f().iterator();
        while (it.hasNext()) {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
                this.b.add(ArgumentsBuilder.buildRoomArgs((Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite")));
                this.c.add((Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public int size() {
        return this.b.size();
    }

    public int indexOf(Bundle bundle) {
        long j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
        for (int i = 0; i < this.b.size(); i++) {
            if (((Bundle) ZeusTransformUtils.preCheckCast(this.b.get(i), Bundle.class, "com.byted.broadcast.lite")).getLong("live.intent.extra.ROOM_ID", 0L) == j) {
                return i;
            }
        }
        return -1;
    }

    public void pullToRefresh(IPullable.IPullCallback<Integer> iPullCallback) {
        com.bytedance.android.live.core.e.b<FeedItem> l;
        IPullable.IPullCallback iPullCallback2 = (IPullable.IPullCallback) ZeusTransformUtils.wrapperContextForParams(iPullCallback, IPullable.IPullCallback.class, "com.byted.broadcast.lite");
        FeedRepository feedRepository = this.a;
        if (feedRepository == null || (l = feedRepository.l()) == null) {
            return;
        }
        this.d = iPullCallback2;
        this.a.a("detail_pull_refresh", (String) null);
        l.g();
    }

    public void loadMore(int i) {
        com.bytedance.android.live.core.e.b<FeedItem> l;
        Boolean bool;
        FeedRepository feedRepository = this.a;
        if (feedRepository == null || (l = feedRepository.l()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(l.e().getValue(), Boolean.class, "com.byted.broadcast.lite")) == null || !bool.booleanValue()) {
            return;
        }
        this.a.a((String) null, "detail_loadmore");
        if (this.a.l() == null || this.a.l().a().getValue() == null || ((PagedList) ZeusTransformUtils.preCheckCast(this.a.l().a().getValue(), PagedList.class, "com.byted.broadcast.lite")).isEmpty()) {
            return;
        }
        ((PagedList) ZeusTransformUtils.preCheckCast(this.a.l().a().getValue(), PagedList.class, "com.byted.broadcast.lite")).loadAround(a(i));
    }

    private int a(int i) {
        PagedList<FeedItem> pagedList = this.e;
        return (pagedList == null || pagedList.size() <= 0) ? i + 6 : this.e.size();
    }

    public void removeRoom(long j) {
        FeedRepository feedRepository = this.a;
        if (feedRepository != null) {
            feedRepository.a(String.valueOf(j));
        }
    }

    public void release() {
        FeedRepository feedRepository = this.a;
        if (feedRepository != null && feedRepository.l() != null) {
            this.a.l().a().removeObserver(this.g);
            this.a.l().c().removeObserver(this.h);
        }
        PagedList<FeedItem> pagedList = this.e;
        if (pagedList != null) {
            pagedList.removeWeakCallback(this.f);
            this.e = null;
        }
        this.b.clear();
        this.c.clear();
    }

    public int a(long j) {
        for (int i = 0; i < this.b.size(); i++) {
            if (((Bundle) ZeusTransformUtils.preCheckCast(this.b.get(i), Bundle.class, "com.byted.broadcast.lite")).getLong("live.intent.extra.ROOM_ID") == j) {
                return i;
            }
        }
        return 0;
    }

    public List<Room> getRoomList() {
        return this.c;
    }

    public void updatePos(long j) {
        FeedItem b;
        int indexOf;
        FeedRepository feedRepository = this.a;
        if (feedRepository == null || (b = feedRepository.b(String.valueOf(j))) == null || (indexOf = this.a.f().indexOf(b)) < 0 || this.a.query() == null || this.a.query().b == null) {
            return;
        }
        ((com.bytedance.android.livesdk.feed.k_.b) ZeusTransformUtils.preCheckCast(this.a.query().b, com.bytedance.android.livesdk.feed.k_.b.class, "com.byted.broadcast.lite")).a.setValue(Integer.valueOf(indexOf));
    }

    public void alterSpecificItem(int i, FeedItem feedItem) {
        if (feedItem == null || i >= this.b.size() || i < 0) {
            return;
        }
        FeedItem b = this.a.b(String.valueOf(getRoomArgs(i).getLong("live.intent.extra.ROOM_ID")));
        if (b == null) {
            return;
        }
        int b2 = this.a.l().b(b);
        b.banners = feedItem.banners;
        b.setRoomFrom(feedItem);
        b.item = feedItem.item;
        b.logPb = feedItem.logPb;
        b.object = feedItem.object;
        b.repeatDisable = feedItem.repeatDisable;
        b.resId = feedItem.resId;
        b.searchId = feedItem.searchId;
        b.tags = feedItem.tags;
        b.searchReqId = feedItem.searchReqId;
        b.type = feedItem.type;
        this.a.l().a(b2);
    }
}
