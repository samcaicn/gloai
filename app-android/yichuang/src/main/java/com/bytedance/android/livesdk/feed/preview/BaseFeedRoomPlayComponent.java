package com.bytedance.android.livesdk.feed.preview;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.uikit.refresh.b;
import com.bytedance.android.livehostapi.business.depend.ad.IAdVideoView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent;
import com.bytedance.android.livesdk.feed.preview.roomdetector.a;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdkapi.config.HostProperties;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.n;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseFeedRoomPlayComponent implements LifecycleObserver, IPreviewComponent {
    protected final RecyclerView a;
    protected final RecyclerView.LayoutManager b;
    protected final com.bytedance.android.livesdk.feed.adapter.a c;
    protected final BannerSwipeRefreshLayout d;
    protected final ViewGroup e;
    protected final IRenderView f;
    protected ILivePlayerClient g;
    protected final Activity h;
    protected com.bytedance.android.livesdk.feed.preview.roomdetector.a i;
    protected b j;
    protected IAdVideoView k;
    protected com.bytedance.android.livesdk.feed.ui.d l;
    protected boolean m;
    private final String n;
    private final WeakReference<Lifecycle> o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private final RecyclerView.AdapterDataObserver t;
    private final Runnable u;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        RecyclerView a();

        com.bytedance.android.livesdk.feed.adapter.a b();

        BannerSwipeRefreshLayout c();

        View d();

        IRenderView e();

        Lifecycle f();

        Activity g();

        String h();

        com.bytedance.android.livesdk.feed.ui.d i();
    }

    public void a(Object obj) {
    }

    abstract void b(boolean z);

    abstract boolean b();

    abstract b c();

    static /* synthetic */ void a(BaseFeedRoomPlayComponent baseFeedRoomPlayComponent, LifecycleOwner lifecycleOwner) {
        baseFeedRoomPlayComponent.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseFeedRoomPlayComponent(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.p = false;
        this.m = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = new RecyclerView.AdapterDataObserver() { // from class: com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.1
            public void onChanged() {
                super.onChanged();
                a(true);
            }

            public void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
                a(i <= BaseFeedRoomPlayComponent.this.j.a);
            }

            public void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
                a(i <= BaseFeedRoomPlayComponent.this.j.a || i2 <= BaseFeedRoomPlayComponent.this.j.a);
            }

            public void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
                a(i <= BaseFeedRoomPlayComponent.this.j.a);
            }

            private void a(boolean z) {
                boolean z2 = BaseFeedRoomPlayComponent.this.j != null && BaseFeedRoomPlayComponent.this.j.b > 0;
                boolean z3 = BaseFeedRoomPlayComponent.this.c.getItemCount() <= 0;
                if (BaseFeedRoomPlayComponent.this.k != null) {
                    if (z3 || z) {
                        BaseFeedRoomPlayComponent.this.c(false);
                        return;
                    }
                    return;
                }
                if (z2 && z3) {
                    BaseFeedRoomPlayComponent.this.c(false);
                    return;
                }
                if (!z2 && !z3) {
                    BaseFeedRoomPlayComponent.this.f();
                } else if (z2 && z) {
                    BaseFeedRoomPlayComponent.this.c(false);
                    BaseFeedRoomPlayComponent.this.f();
                }
            }
        };
        this.u = new Runnable() { // from class: com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.2
            @Override // java.lang.Runnable
            public void run() {
                if (!BaseFeedRoomPlayComponent.this.m || !BaseFeedRoomPlayComponent.this.q || BaseFeedRoomPlayComponent.this.a == null || BaseFeedRoomPlayComponent.this.a.getAdapter() == null || BaseFeedRoomPlayComponent.this.a.getAdapter().getItemCount() == 0 || !BaseFeedRoomPlayComponent.this.b() || BaseFeedRoomPlayComponent.this.j == null) {
                    return;
                }
                BaseFeedRoomPlayComponent.this.j.onScrollStateChanged(BaseFeedRoomPlayComponent.this.a, 0);
            }
        };
        this.e = (ViewGroup) ZeusTransformUtils.preCheckCast(aVar2.d(), ViewGroup.class, "com.byted.broadcast.lite");
        this.f = aVar2.e();
        this.g = LivePlayer.playerService().createClient(new LivePlayerConfig(LivePlayerScene.INSTANCE.getPREVIEW()));
        RecyclerView a2 = aVar2.a();
        this.a = a2;
        this.b = a2.getLayoutManager();
        this.c = aVar2.b();
        this.d = aVar2.c();
        this.h = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar2.g(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.n = aVar2.h();
        aVar2.f().addObserver(this);
        this.o = new WeakReference<>(aVar2.f());
        this.l = aVar2.i();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.r = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.r = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.m = true;
        this.s = true;
        f();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.m = false;
        if (b() && this.q) {
            c(false);
        }
        this.p = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.s = false;
        if (b() && this.h.isFinishing()) {
            c(true);
        }
        g();
    }

    public void a() {
        b bVar;
        if (!b()) {
            RecyclerView recyclerView = this.a;
            if (recyclerView == null || (bVar = this.j) == null) {
                return;
            }
            recyclerView.removeOnScrollListener(bVar);
            this.j.a();
            return;
        }
        if (e()) {
            if (this.j.b > 0) {
                c(false);
            }
            f();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.preview.IPreviewComponent
    public void a(boolean z) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (z) {
            f();
        } else if (b() && this.m) {
            c(false);
        }
    }

    public boolean a(Room room) {
        return (room == null || room.getMosaicStatus() != 0 || room.isLiveTypeAudio()) ? false : true;
    }

    private boolean e() {
        RecyclerView recyclerView = this.a;
        if (recyclerView == null) {
            return false;
        }
        b bVar = this.j;
        if (bVar != null) {
            recyclerView.removeOnScrollListener(bVar);
            this.j.a();
            this.c.unregisterAdapterDataObserver(this.t);
        }
        b c = c();
        this.j = c;
        if (c == null) {
            return false;
        }
        this.a.addOnScrollListener(c);
        this.c.registerAdapterDataObserver(this.t);
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.d;
        if (bannerSwipeRefreshLayout == null) {
            return true;
        }
        bannerSwipeRefreshLayout.setStartEndRefreshListener(new b.a() { // from class: com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.3
            boolean a = false;

            @Override // com.bytedance.android.live.uikit.refresh.b.a
            public void a() {
                if (BaseFeedRoomPlayComponent.this.j == null || BaseFeedRoomPlayComponent.this.j.b <= 0) {
                    return;
                }
                BaseFeedRoomPlayComponent.this.c(false);
                this.a = true;
            }

            @Override // com.bytedance.android.live.uikit.refresh.b.a
            public void b() {
                if (this.a) {
                    BaseFeedRoomPlayComponent.this.f();
                }
                this.a = false;
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (b() && this.m && this.q) {
            this.a.removeCallbacks(this.u);
            this.a.postDelayed(this.u, 1000L);
        }
    }

    public void c(boolean z) {
        g();
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(this.u);
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        b(false);
        ILivePlayerClient iLivePlayerClient = this.g;
        if (iLivePlayerClient != null) {
            if (z) {
                iLivePlayerClient.stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            } else {
                iLivePlayerClient.stop();
            }
        }
        IAdVideoView iAdVideoView = this.k;
        if (iAdVideoView != null) {
            if (z) {
                if (iAdVideoView.isPlaying()) {
                    this.k.sendPlayBreakStats();
                }
                this.k.release();
            } else {
                iAdVideoView.pausePlay();
            }
        }
        b bVar = this.j;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final Room room) {
        if (!this.s || room == null) {
            return;
        }
        if (this.i == null) {
            this.i = new com.bytedance.android.livesdk.feed.preview.roomdetector.c(room.getId(), room.getStreamId(), true, new a.InterfaceC0107a() { // from class: com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.4
                private boolean c = true;

                @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
                public void a(int i) {
                    this.c = false;
                    BaseFeedRoomPlayComponent.this.a(-1L);
                }

                @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
                public boolean a() {
                    return this.c && BaseFeedRoomPlayComponent.this.s && BaseFeedRoomPlayComponent.this.r;
                }

                @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
                public void b() {
                    this.c = false;
                    BaseFeedRoomPlayComponent.this.a(room.getId());
                }

                @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
                public void c() {
                    this.c = false;
                    BaseFeedRoomPlayComponent.this.a(room.getId());
                }

                @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a.InterfaceC0107a
                public void a(long j, long j2) {
                    this.c = false;
                    BaseFeedRoomPlayComponent.this.a(j, (int) j2);
                }
            });
        }
        this.i.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        com.bytedance.android.livesdk.feed.preview.roomdetector.a aVar = this.i;
        if (aVar != null) {
            aVar.b();
            this.i = null;
        }
    }

    private void a(LifecycleOwner lifecycleOwner) {
        IRoomEventHub eventHub;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        ILivePlayerClient iLivePlayerClient = this.g;
        if (iLivePlayerClient == null || (eventHub = iLivePlayerClient.getEventHub()) == null) {
            return;
        }
        eventHub.getVideoSizeChanged().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.feed.preview.-$$Lambda$BaseFeedRoomPlayComponent$KtFAI46dA9kguXSx9xryjJiOV2I
            public final void onChanged(Object obj) {
                BaseFeedRoomPlayComponent.this.a((n) obj);
            }
        });
        eventHub.getFirstFrame().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.feed.preview.-$$Lambda$BaseFeedRoomPlayComponent$LxZUV2KNGbb4wZJVJNnokhSsNe0
            public final void onChanged(Object obj) {
                BaseFeedRoomPlayComponent.this.a((Boolean) obj);
            }
        });
        eventHub.getSeiUpdate().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.feed.preview.-$$Lambda$BaseFeedRoomPlayComponent$7UV7tRbO4qY7T-7hxqbO7RQK-sc
            public final void onChanged(Object obj) {
                BaseFeedRoomPlayComponent.this.a((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(n nVar) {
        if (nVar != null && this.a.getScrollState() == 0) {
            if (this.e.getVisibility() != 0 && !this.p) {
                this.e.setVisibility(0);
                this.e.setAlpha(0.0f);
                this.e.animate().alpha(1.0f).setDuration(100L).start();
            }
            this.j.a(((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
            this.j.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        if (bool.booleanValue() && this.a.getScrollState() == 0) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null && viewGroup.getVisibility() != 0) {
                this.e.setVisibility(0);
                this.e.setAlpha(0.0f);
                this.e.animate().alpha(1.0f).setDuration(100L).start();
            }
            b(true);
            c((Room) null);
            n videoSize = this.g.getVideoSize();
            this.j.a(((Integer) ZeusTransformUtils.preCheckCast(videoSize.a(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(videoSize.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
            this.j.b();
            this.j.g();
            this.p = true;
            com.bytedance.android.live.core.performance.b.a().a(c.a.b.name());
            com.bytedance.android.live.core.performance.c.b(c.a.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (str != null && this.a.getScrollState() == 0) {
            a((Object) str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Room room) {
        Long l;
        if (room == null) {
            room = this.j.e();
        }
        if (room == null || (l = (Long) ZeusTransformUtils.preCheckCast(this.j.e.get(Long.valueOf(room.getId())), Long.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - l.longValue();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", "live_merge");
        hashMap.put("enter_method", "live_cover");
        hashMap.put("is_success", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("time", String.valueOf(currentThreadTimeMillis));
        hashMap.put("anchor_id", room.getOwnerUserId());
        hashMap.put("request_id", String.valueOf(room.getRequestId()));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        hashMap.put("event_belong", "live_view");
        hashMap.put("event_page", "live");
        hashMap.put("event_type", "other");
        hashMap.put("event_module", this.n);
        com.bytedance.android.livesdk.feed.log.b.a().a("live_window_show_finish", hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        b bVar;
        Room e;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || recyclerView.getScrollState() != 0 || (bVar = this.j) == null || (e = bVar.e()) == null) {
            return;
        }
        if (j == e.getId()) {
            this.g.stop();
            this.e.setVisibility(4);
            b(false);
            e.setStatus(4);
            this.j.f();
            return;
        }
        Iterator<FeedItem> it = this.c.x().iterator();
        while (it.hasNext()) {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem.type == 1) {
                Room room = (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite");
                if (room.getId() == j) {
                    room.setStatus(4);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, int i) {
        b bVar;
        if (!this.r || this.a == null || (bVar = this.j) == null || bVar.e() == null) {
            return;
        }
        Room e = this.j.e();
        if (j == e.getId()) {
            this.g.stop();
            this.e.setVisibility(4);
            b(false);
            e.setMosaicStatus(i);
            this.j.f();
            return;
        }
        Iterator<FeedItem> it = this.c.x().iterator();
        while (it.hasNext()) {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem.type == 1) {
                Room room = (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite");
                if (room.getId() == j) {
                    room.setMosaicStatus(i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public abstract class b extends RecyclerView.OnScrollListener {
        int a = -1;
        long b = -1;
        protected LinkedHashMap<Long, Long> c = new LinkedHashMap<>();
        protected LinkedHashMap<Long, Long> d = new LinkedHashMap<>();
        protected LinkedHashMap<Long, Long> e = new LinkedHashMap<>();

        public abstract int a(boolean z);

        public abstract void a(int i, int i2);

        public abstract void b();

        public void d() {
        }

        public abstract void f();

        public void g() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        public void a() {
            this.a = -1;
            this.b = -1L;
            if (BaseFeedRoomPlayComponent.this.e != null) {
                BaseFeedRoomPlayComponent.this.e.setVisibility(4);
            }
            BaseFeedRoomPlayComponent.this.b(false);
        }

        public int[] c() {
            return new int[]{-1, -1};
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Room e() {
            FeedItem d = BaseFeedRoomPlayComponent.this.c.d(this.a);
            if (d == null || d.type != 1) {
                return null;
            }
            return (Room) ZeusTransformUtils.preCheckCast(d.item, Room.class, "com.byted.broadcast.lite");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Room a(int i) {
            FeedItem d = BaseFeedRoomPlayComponent.this.c.d(i);
            if (d == null || d.type != 1) {
                return null;
            }
            return (Room) ZeusTransformUtils.preCheckCast(d.item, Room.class, "com.byted.broadcast.lite");
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && BaseFeedRoomPlayComponent.this.m) {
                int a = a(true);
                Logger.i("RoomPlayComponent", "event_v3 live_show: newPlayPosition--:" + a);
                b(a);
                int[] c = c();
                Logger.i("RoomPlayComponent", "event_v3 live_show: frogPos--:" + c);
                a(c);
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (BaseFeedRoomPlayComponent.this.e == null || BaseFeedRoomPlayComponent.this.e.getVisibility() == 0) {
                b();
            }
        }

        public void a(int[] iArr) {
            if (!BaseFeedRoomPlayComponent.this.m || !BaseFeedRoomPlayComponent.this.q || iArr[1] <= -1) {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b(int i) {
            HotsoonAd hotsoonAd;
            if (BaseFeedRoomPlayComponent.this.m && BaseFeedRoomPlayComponent.this.q) {
                if (i == this.a) {
                    FeedItem d = BaseFeedRoomPlayComponent.this.c.d(this.a);
                    if (d != null && d.type == 1) {
                        if (BaseFeedRoomPlayComponent.this.k != null) {
                            if (BaseFeedRoomPlayComponent.this.k.isPlaying()) {
                                BaseFeedRoomPlayComponent.this.k.sendPlayBreakStats();
                            }
                            BaseFeedRoomPlayComponent.this.k.release();
                            BaseFeedRoomPlayComponent.this.k = null;
                        }
                        Room room = (Room) ZeusTransformUtils.preCheckCast(d.item, Room.class, "com.byted.broadcast.lite");
                        this.b = room.getId();
                        if (!BaseFeedRoomPlayComponent.this.a(room)) {
                            if (BaseFeedRoomPlayComponent.this.g != null) {
                                BaseFeedRoomPlayComponent.this.g.stop();
                            }
                            if (BaseFeedRoomPlayComponent.this.e != null) {
                                BaseFeedRoomPlayComponent.this.e.setVisibility(4);
                            }
                            BaseFeedRoomPlayComponent.this.g();
                            BaseFeedRoomPlayComponent.this.b(false);
                            return;
                        }
                        if (BaseFeedRoomPlayComponent.this.g.isPlaying() && a(room, BaseFeedRoomPlayComponent.this.g)) {
                            a(room, i, "Live Preview - show live directly");
                            if (BaseFeedRoomPlayComponent.this.e != null && BaseFeedRoomPlayComponent.this.e.getVisibility() != 0) {
                                BaseFeedRoomPlayComponent.this.b(true);
                                BaseFeedRoomPlayComponent.this.c(room);
                                BaseFeedRoomPlayComponent.this.e.setVisibility(0);
                                n videoSize = BaseFeedRoomPlayComponent.this.g.getVideoSize();
                                a(((Integer) ZeusTransformUtils.preCheckCast(videoSize.a(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(videoSize.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                            }
                            b();
                            return;
                        }
                    } else if (d != null && d.type == 3 && ZeusTransformUtils.instanceOf(d.item, HotsoonAd.class) && ((HotsoonAd) ZeusTransformUtils.preCheckCast(d.item, HotsoonAd.class, "com.byted.broadcast.lite")).getDisplayType() == 0 && ((HotsoonAd) ZeusTransformUtils.preCheckCast(d.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo() != null) {
                        if (BaseFeedRoomPlayComponent.this.g != null && BaseFeedRoomPlayComponent.this.g.isPlaying()) {
                            if (BaseFeedRoomPlayComponent.this.g != null) {
                                BaseFeedRoomPlayComponent.this.g.stop();
                            }
                            if (BaseFeedRoomPlayComponent.this.e != null) {
                                BaseFeedRoomPlayComponent.this.e.setVisibility(4);
                            }
                            BaseFeedRoomPlayComponent.this.g();
                            BaseFeedRoomPlayComponent.this.b(false);
                        }
                        if (BaseFeedRoomPlayComponent.this.k != null && BaseFeedRoomPlayComponent.this.k.getState() == 4 && BaseFeedRoomPlayComponent.this.k.getCurrentId() == d.item.getId()) {
                            if (BaseFeedRoomPlayComponent.this.e != null && BaseFeedRoomPlayComponent.this.e.getVisibility() != 0) {
                                BaseFeedRoomPlayComponent.this.b(true);
                                BaseFeedRoomPlayComponent.this.e.setVisibility(0);
                                a(((HotsoonAd) ZeusTransformUtils.preCheckCast(d.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo().getThumbWidth(), ((HotsoonAd) ZeusTransformUtils.preCheckCast(d.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo().getThumbHeight());
                            }
                            b();
                            return;
                        }
                    } else {
                        this.b = 0L;
                    }
                }
                if (BaseFeedRoomPlayComponent.this.e != null) {
                    BaseFeedRoomPlayComponent.this.e.setVisibility(4);
                }
                d();
                this.a = i;
                Logger.d("RoomPlayComponent", "stop previous room.");
                BaseFeedRoomPlayComponent.this.g();
                FeedItem d2 = BaseFeedRoomPlayComponent.this.c.d(this.a);
                if (d2 == null || (d2.type != 1 && d2.type != 3)) {
                    this.b = 0L;
                    return;
                }
                if (d2.type == 1) {
                    if (BaseFeedRoomPlayComponent.this.k != null) {
                        if (BaseFeedRoomPlayComponent.this.k.isPlaying()) {
                            BaseFeedRoomPlayComponent.this.k.sendPlayBreakStats();
                        }
                        BaseFeedRoomPlayComponent.this.k.release();
                        BaseFeedRoomPlayComponent.this.k = null;
                    }
                    Room room2 = (Room) ZeusTransformUtils.preCheckCast(d2.item, Room.class, "com.byted.broadcast.lite");
                    this.b = room2.getId();
                    if (!NetworkUtils.isWifi((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && !com.bytedance.android.livesdk.feed.b.a) {
                        if (((float) (System.currentTimeMillis() - ((Long) ZeusTransformUtils.preCheckCast(HostProperties.LAST_TIME_SHOW_MOBILE_NETWORK_TIP.getValue(), Long.class, "com.byted.broadcast.lite")).longValue())) > ((Float) ZeusTransformUtils.preCheckCast(LiveFeedSettings.DEFAULT_DURATION_SHOW_PREVIEW_TIP.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * 8.64E7f) {
                            com.bytedance.android.live.uikit.c.a.a(BaseFeedRoomPlayComponent.this.h, ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_mobile_network_tips, "string", "ttlive_feed_live_mobile_network_tips"));
                            HostProperties.LAST_TIME_SHOW_MOBILE_NETWORK_TIP.setValue(Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                    if (room2.getStatus() == 4 || room2.getMosaicStatus() != 0 || !room2.isPullUrlValid() || room2.isLiveTypeAudio()) {
                        BaseFeedRoomPlayComponent.this.g.stop();
                        return;
                    }
                    try {
                        a(room2, i, "Live Preview - start new live");
                        BaseFeedRoomPlayComponent.this.g = LivePlayer.playerService().createClient(new LivePlayerConfig(LivePlayerScene.INSTANCE.getPREVIEW()));
                        BaseFeedRoomPlayComponent.this.g.bindRenderView(BaseFeedRoomPlayComponent.this.f);
                        if (room2.isMultiPullDataValid()) {
                            BaseFeedRoomPlayComponent.this.g.stream(new LiveRequest.Builder().streamData(room2.getMultiStreamData()).resolution(room2.getMultiStreamDefaultQualitySdkKey()).streamType(room2.getStreamType()).preview(true).mute(true).build(), new Function1() { // from class: com.bytedance.android.livesdk.feed.preview.-$$Lambda$BaseFeedRoomPlayComponent$b$0H6gU6S1PNOrjiIp17s0R_38Vok
                                public final Object invoke(Object obj) {
                                    ab b;
                                    b = BaseFeedRoomPlayComponent.b.this.b((LifecycleOwner) obj);
                                    return b;
                                }
                            });
                        } else {
                            LiveRequest build = new LiveRequest.Builder().streamType(room2.getStreamType()).preview(true).mute(true).build();
                            build.setLegacyPullUrl(room2.buildPullUrl());
                            build.setLegacySdkParams(room2.getSdkParams());
                            BaseFeedRoomPlayComponent.this.g.stream(build, new Function1() { // from class: com.bytedance.android.livesdk.feed.preview.-$$Lambda$BaseFeedRoomPlayComponent$b$9L5vBWMWPeFKz21XsqZBbWRHzwA
                                public final Object invoke(Object obj) {
                                    ab a;
                                    a = BaseFeedRoomPlayComponent.b.this.a((LifecycleOwner) obj);
                                    return a;
                                }
                            });
                        }
                        BaseFeedRoomPlayComponent.this.b(room2);
                        this.e.put(Long.valueOf(room2.getId()), Long.valueOf(SystemClock.currentThreadTimeMillis()));
                        a(room2);
                        com.bytedance.android.live.core.performance.b.a().a(c.a.b.name(), (Lifecycle) ZeusTransformUtils.preCheckCast(BaseFeedRoomPlayComponent.this.o.get(), Lifecycle.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BaseFeedRoomPlayComponent.this.f.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                        com.bytedance.android.live.core.performance.b.a().b(c.a.b.name(), (Lifecycle) ZeusTransformUtils.preCheckCast(BaseFeedRoomPlayComponent.this.o.get(), Lifecycle.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BaseFeedRoomPlayComponent.this.f.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                        com.bytedance.android.live.core.performance.c.a(c.a.b);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        this.b = 0L;
                        return;
                    }
                }
                if (d2.type == 3 && ZeusTransformUtils.instanceOf(d2.item, HotsoonAd.class) && (hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(d2.item, HotsoonAd.class, "com.byted.broadcast.lite")) != null && hotsoonAd.getDisplayType() == 0) {
                    BaseFeedRoomPlayComponent.this.a(d2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ab b(LifecycleOwner lifecycleOwner) {
            BaseFeedRoomPlayComponent.a(BaseFeedRoomPlayComponent.this, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ab a(LifecycleOwner lifecycleOwner) {
            BaseFeedRoomPlayComponent.a(BaseFeedRoomPlayComponent.this, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        private void a(Room room, int i, String str) {
            if (room == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, room.getIdStr());
            hashMap.put("event", str);
            hashMap.put("new_position", String.valueOf(i));
            hashMap.put("anchor_id", room.getOwnerUserId());
            hashMap.put("multi_stream", String.valueOf(room.getMultiStreamData()));
            hashMap.put("pull_url", String.valueOf(room.buildPullUrl()));
            j.b().a("ttvlive_feed", hashMap);
        }

        private boolean a(Room room, ILivePlayerClient iLivePlayerClient) {
            ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, "com.byted.broadcast.lite");
            if (room.isMultiPullDataValid()) {
                return TextUtils.equals(iLivePlayerClient2.getPullStreamData(), room.getMultiStreamData());
            }
            return false;
        }

        private void a(Room room) {
            if (room != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("enter_from_merge", "live_merge");
                hashMap.put("enter_method", "live_cover");
                hashMap.put("anchor_id", room.getOwnerUserId());
                hashMap.put("request_id", String.valueOf(room.getRequestId()));
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
                hashMap.put("is_success", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.put("time", String.valueOf(SystemClock.currentThreadTimeMillis() - ((Long) ZeusTransformUtils.preCheckCast(BaseFeedRoomPlayComponent.this.j.e.get(Long.valueOf(room.getId())), Long.class, "com.byted.broadcast.lite")).longValue()));
                hashMap.put("event_belong", "live_view");
                hashMap.put("event_page", "live");
                hashMap.put("event_type", "other");
                hashMap.put("event_module", BaseFeedRoomPlayComponent.this.n);
                com.bytedance.android.livesdk.feed.log.b.a().a("live_window_show_start", hashMap);
            }
        }

        public void h() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
        }
    }

    public void a(final FeedItem feedItem) {
        if (feedItem == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, HotsoonAd.class) || ((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo() == null || CollectionUtils.isEmpty(((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo().getStringList())) {
            return;
        }
        ILivePlayerClient iLivePlayerClient = this.g;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.stop();
        }
        if (this.k == null) {
            this.k = LiveFeedContext.hostService().hsHostFunc().createAdVideoView(this.h, feedItem.adJSONObject);
        }
        IAdVideoView iAdVideoView = this.k;
        if (iAdVideoView != null) {
            iAdVideoView.release();
            this.k.setStateListener(new IAdVideoView.StateListener() { // from class: com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.5
                @Override // com.bytedance.android.livehostapi.business.depend.ad.IAdVideoView.StateListener
                public void onEachPlayEnd() {
                }

                @Override // com.bytedance.android.livehostapi.business.depend.ad.IAdVideoView.StateListener
                public void onRender() {
                    if (BaseFeedRoomPlayComponent.this.a != null && BaseFeedRoomPlayComponent.this.a.getScrollState() == 0) {
                        if (BaseFeedRoomPlayComponent.this.e != null && BaseFeedRoomPlayComponent.this.e.getVisibility() != 0) {
                            BaseFeedRoomPlayComponent.this.e.setVisibility(0);
                            BaseFeedRoomPlayComponent.this.e.setAlpha(0.0f);
                            BaseFeedRoomPlayComponent.this.e.animate().alpha(1.0f).setDuration(100L).start();
                        }
                        BaseFeedRoomPlayComponent.this.c((Room) null);
                        BaseFeedRoomPlayComponent.this.j.a(((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo().getThumbWidth(), ((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo().getThumbHeight());
                        BaseFeedRoomPlayComponent.this.j.b();
                        BaseFeedRoomPlayComponent.this.j.g();
                        BaseFeedRoomPlayComponent.this.p = true;
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.ad.IAdVideoView.StateListener
                public void onStartPlay() {
                    FeedItem feedItem2 = feedItem;
                    if (feedItem2 == null || feedItem2.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, HotsoonAd.class)) {
                        return;
                    }
                    LiveFeedContext.hostService().hsHostFunc().provideViewTrackService().startPlay(((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getTrackMixId(1));
                }

                @Override // com.bytedance.android.livehostapi.business.depend.ad.IAdVideoView.StateListener
                public void onPausePlay() {
                    FeedItem feedItem2 = feedItem;
                    if (feedItem2 == null || feedItem2.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, HotsoonAd.class)) {
                        return;
                    }
                    LiveFeedContext.hostService().hsHostFunc().provideViewTrackService().pausePlay(((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getTrackMixId(1));
                }

                @Override // com.bytedance.android.livehostapi.business.depend.ad.IAdVideoView.StateListener
                public void onRelease() {
                    FeedItem feedItem2 = feedItem;
                    if (feedItem2 == null || feedItem2.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, HotsoonAd.class)) {
                        return;
                    }
                    LiveFeedContext.hostService().hsHostFunc().provideViewTrackService().pausePlay(((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getTrackMixId(1));
                }
            });
            if (feedItem.item.getId() != this.k.getCurrentId()) {
                this.k.setData(feedItem.adJSONObject);
            }
            this.k.setTextureView((TextureView) ZeusTransformUtils.preCheckCast(this.f, TextureView.class, "com.byted.broadcast.lite"));
            this.k.init();
            this.k.tryPlay();
        }
    }
}
