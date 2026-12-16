package com.bytedance.android.livesdk.feed.preview;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.c.f;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent;
import com.bytedance.android.livesdk.feed.preview.LiveFeedRoomPlayComponent;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveFeedRoomPlayComponent extends BaseFeedRoomPlayComponent {
    private String n;
    private BaseFeedRoomPlayComponent.b o;
    private BaseFeedRoomPlayComponent.b p;
    private IFeedLiveParams q;
    private boolean r;
    private long s;
    private boolean t;

    /* JADX INFO: Access modifiers changed from: private */
    public String h() {
        return "live_window";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveFeedRoomPlayComponent(com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a r3, com.bytedance.android.livesdk.feed.IFeedLiveParams r4) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent$a> r0 = com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent$a r3 = (com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a) r3
            java.lang.Class<com.bytedance.android.livesdk.feed.j> r0 = com.bytedance.android.livesdk.feed.IFeedLiveParams.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdk.feed.j r4 = (com.bytedance.android.livesdk.feed.IFeedLiveParams) r4
            r2.<init>(r3)
            r0 = 0
            r2.r = r0
            r2.t = r0
            java.lang.String r3 = r3.h()
            r2.n = r3
            r2.q = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.preview.LiveFeedRoomPlayComponent.<init>(com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent$a, com.bytedance.android.livesdk.feed.j):void");
    }

    @Override // com.bytedance.android.livesdk.feed.preview.IPreviewComponent
    public void d(boolean z) {
        this.r = z;
        super.a();
    }

    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent
    boolean b() {
        if (this.r) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_ENABLE_PREVIEW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent
    void b(boolean z) {
        if (z) {
            f();
        } else {
            e();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent
    BaseFeedRoomPlayComponent.b c() {
        if (this.r) {
            if (this.o == null) {
                this.o = new b();
            }
            return this.o;
        }
        if (this.p == null) {
            this.p = new a();
        }
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.s < 0 || this.j == null || this.j.e() == null) {
            return;
        }
        this.t = false;
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live_view");
        hashMap.put("event_page", "live");
        IFeedLiveParams iFeedLiveParams = this.q;
        if (iFeedLiveParams != null && iFeedLiveParams.getQ() != null) {
            this.n = this.q.getQ().f();
        }
        hashMap.put("enter_from_merge", g());
        hashMap.put("enter_method", h());
        hashMap.put("event_module", this.n);
        if (this.j != null && this.j.e() != null) {
            Room e = this.j.e();
            hashMap.put(DefaultLivePlayerActivity.LOG_PB, e.getLog_pb());
            hashMap.put("anchor_id", e.getOwnerUserId());
            hashMap.put("request_id", e.getRequestId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(e.getId()));
            hashMap.put("action_type", "click");
            hashMap.put("live_type", ar.a.a(e.getStreamType()));
            hashMap.putAll(ar.a.a(e));
            if (e.extra != null && e.extra.xiguaUid != 0) {
                hashMap.put("xg_uid", String.valueOf(e.extra.xiguaUid));
            }
            if (e.appId != 0) {
                hashMap.put("anchor_aid", String.valueOf(e.appId));
            }
        }
        hashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.s));
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_window_duration_v2", hashMap);
        this.s = -1L;
    }

    private void f() {
        this.s = System.currentTimeMillis();
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live_view");
        hashMap.put("event_page", "live");
        IFeedLiveParams iFeedLiveParams = this.q;
        if (iFeedLiveParams != null && iFeedLiveParams.getQ() != null) {
            this.n = this.q.getQ().f();
        }
        hashMap.put("enter_from_merge", g());
        hashMap.put("enter_method", h());
        hashMap.put("event_module", this.n);
        if (this.j != null && this.j.e() != null) {
            Room e = this.j.e();
            hashMap.put(DefaultLivePlayerActivity.LOG_PB, e.getLog_pb());
            hashMap.put("anchor_id", e.getOwnerUserId());
            hashMap.put("request_id", e.getRequestId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(e.getId()));
        }
        com.bytedance.android.livesdk.feed.log.b.a().a("live_window_show", hashMap);
    }

    @Override // com.bytedance.android.livesdk.feed.preview.IPreviewComponent
    public void d() {
        Log.i("RoomPlayComponent", "event_v3 live_show: clearFrogCache--:clear cache");
        BaseFeedRoomPlayComponent.b bVar = this.p;
        if (bVar != null) {
            bVar.h();
        }
        BaseFeedRoomPlayComponent.b bVar2 = this.o;
        if (bVar2 != null) {
            bVar2.h();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent
    public void a(Object obj) {
        super.a(obj);
        if (this.h == null || !ZeusTransformUtils.instanceOf(obj, String.class)) {
            return;
        }
        b(obj);
    }

    private void b(Object obj) {
        try {
            boolean a2 = f.a(new JSONObject((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")), 5);
            if (a2 != this.t) {
                this.t = a2;
                this.l.a(this.t);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                if (this.t) {
                    layoutParams.leftMargin = (int) (-UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.5f));
                    layoutParams.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.5f);
                } else {
                    layoutParams.leftMargin = 0;
                    layoutParams.rightMargin = 0;
                }
                this.f.setLayoutParams(layoutParams);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a extends BaseFeedRoomPlayComponent.b {
        a() {
            super();
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void f() {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition;
            if (LiveFeedRoomPlayComponent.this.a == null || (findViewHolderForAdapterPosition = LiveFeedRoomPlayComponent.this.a.findViewHolderForAdapterPosition(this.a)) == null || !ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.feed.i.b.class)) {
                return;
            }
            ((com.bytedance.android.livesdk.feed.i.b) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.feed.i.b.class, "com.byted.broadcast.lite")).p();
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public int a(boolean z) {
            int i;
            if (LiveFeedRoomPlayComponent.this.a == null) {
                return -1;
            }
            int findFirstVisibleItemPosition = ((GridLayoutManager) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getLayoutManager(), GridLayoutManager.class, "com.byted.broadcast.lite")).findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = ((GridLayoutManager) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getLayoutManager(), GridLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition();
            if (findFirstVisibleItemPosition != -1 && findLastVisibleItemPosition != -1) {
                int height = LiveFeedRoomPlayComponent.this.a.getHeight() / 2;
                while (findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                    View findViewByPosition = LiveFeedRoomPlayComponent.this.a.getLayoutManager().findViewByPosition(findFirstVisibleItemPosition);
                    if (findViewByPosition.getTop() <= height && findViewByPosition.getBottom() >= height) {
                        return findFirstVisibleItemPosition;
                    }
                    if (findViewByPosition.getTop() > height && findFirstVisibleItemPosition - 1 >= 0) {
                        View findViewByPosition2 = LiveFeedRoomPlayComponent.this.a.getLayoutManager().findViewByPosition(i);
                        return (findViewByPosition2 != null && findViewByPosition.getTop() - height >= height - findViewByPosition2.getBottom()) ? i : findFirstVisibleItemPosition;
                    }
                    findFirstVisibleItemPosition++;
                }
            }
            return -1;
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void a(int[] iArr) {
            super.a(iArr);
            FeedItem d = LiveFeedRoomPlayComponent.this.c.d(iArr[1]);
            if (d == null || d.type != 1) {
                return;
            }
            Room room = (Room) ZeusTransformUtils.preCheckCast(d.item, Room.class, "com.byted.broadcast.lite");
            if (this.c.get(Long.valueOf(room.getId())) != null) {
                Log.i("RoomPlayComponent", "event_v3 live_show: checkAndSendFrog--:room has been froged");
                return;
            }
            this.c.put(Long.valueOf(room.getId()), Long.valueOf(System.currentTimeMillis()));
            HashMap hashMap = new HashMap();
            hashMap.put("enter_from_merge", LiveFeedRoomPlayComponent.this.g());
            hashMap.put("enter_method", LiveFeedRoomPlayComponent.this.h());
            hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
            hashMap.put("anchor_id", room.getOwnerUserId());
            hashMap.put("request_id", room.getRequestId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            hashMap.put("show_type", "stay");
            hashMap.put("event_belong", "live_view");
            hashMap.put("event_page", "live");
            hashMap.put("event_type", "core");
            hashMap.put("action_type", LiveFeedRoomPlayComponent.this.n);
            com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show", hashMap);
            c(iArr[1]);
        }

        private void c(int i) {
            if (i != -1) {
                while (i > 0) {
                    i--;
                    FeedItem d = LiveFeedRoomPlayComponent.this.c.d(i);
                    if (d != null && d.type == 1) {
                        Room room = (Room) ZeusTransformUtils.preCheckCast(d.item, Room.class, "com.byted.broadcast.lite");
                        if (this.c.get(Long.valueOf(room.getId())) == null && this.d.get(Long.valueOf(room.getId())) == null) {
                            this.d.put(Long.valueOf(room.getId()), Long.valueOf(System.currentTimeMillis()));
                            HashMap hashMap = new HashMap();
                            hashMap.put("enter_from_merge", LiveFeedRoomPlayComponent.this.g());
                            hashMap.put("enter_method", LiveFeedRoomPlayComponent.this.h());
                            hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
                            hashMap.put("anchor_id", room.getOwnerUserId());
                            hashMap.put("request_id", room.getRequestId());
                            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
                            hashMap.put("show_type", "streak");
                            hashMap.put("event_belong", "live_view");
                            hashMap.put("event_page", "live");
                            hashMap.put("event_type", "core");
                            hashMap.put("event_module", LiveFeedRoomPlayComponent.this.n);
                            com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show", hashMap);
                        }
                    }
                }
            }
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public int[] c() {
            FeedItem d;
            int[] iArr = {-1, -1};
            if (LiveFeedRoomPlayComponent.this.a == null) {
                return iArr;
            }
            int findFirstVisibleItemPosition = ((GridLayoutManager) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getLayoutManager(), GridLayoutManager.class, "com.byted.broadcast.lite")).findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = ((GridLayoutManager) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getLayoutManager(), GridLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition();
            if (findFirstVisibleItemPosition != -1 && findLastVisibleItemPosition != -1) {
                int height = LiveFeedRoomPlayComponent.this.a.getHeight();
                while (findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                    View findViewByPosition = LiveFeedRoomPlayComponent.this.a.getLayoutManager().findViewByPosition(findFirstVisibleItemPosition);
                    float bottom = (findViewByPosition.getBottom() - findViewByPosition.getTop()) * 0.7f;
                    int i = (int) (height - bottom);
                    if (findViewByPosition.getTop() > 0 && findViewByPosition.getTop() <= i && (d = LiveFeedRoomPlayComponent.this.c.d(findFirstVisibleItemPosition)) != null) {
                        if (d.type == 1) {
                            iArr[1] = findFirstVisibleItemPosition;
                        } else if (d.type == 3 && ZeusTransformUtils.instanceOf(d.item, HotsoonAd.class) && ((HotsoonAd) ZeusTransformUtils.preCheckCast(d.item, HotsoonAd.class, "com.byted.broadcast.lite")).getVideoInfo() != null) {
                            iArr[1] = findFirstVisibleItemPosition;
                        }
                    }
                    if (findViewByPosition.getBottom() > 0 && findViewByPosition.getBottom() < bottom) {
                        iArr[0] = findFirstVisibleItemPosition;
                    }
                    findFirstVisibleItemPosition++;
                }
            }
            return iArr;
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void b() {
            View findViewByPosition = LiveFeedRoomPlayComponent.this.a.getLayoutManager().findViewByPosition(this.a);
            if (findViewByPosition == null || findViewByPosition.getBottom() <= 0 || LiveFeedRoomPlayComponent.this.a.getParent() == null) {
                LiveFeedRoomPlayComponent.this.e.setVisibility(4);
                LiveFeedRoomPlayComponent.this.e();
                return;
            }
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.e.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            marginLayoutParams.topMargin = (findViewByPosition.getBottom() - marginLayoutParams.height) + ((View) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getParent(), View.class, "com.byted.broadcast.lite")).getPaddingTop();
            marginLayoutParams.rightMargin = (int) (LiveFeedRoomPlayComponent.this.a.getPaddingRight() + com.bytedance.android.livesdk.feed.ui.a.c());
            if (Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId()) {
                LiveFeedRoomPlayComponent.this.e.setLayoutParams(marginLayoutParams);
                if (LiveFeedRoomPlayComponent.this.h == null || ZeusTransformUtils.getWindow(LiveFeedRoomPlayComponent.this.h, "com.byted.broadcast.lite") == null || ZeusTransformUtils.getWindow(LiveFeedRoomPlayComponent.this.h, "com.byted.broadcast.lite").getDecorView() == null) {
                    return;
                }
                ZeusTransformUtils.getWindow(LiveFeedRoomPlayComponent.this.h, "com.byted.broadcast.lite").getDecorView().requestLayout();
                return;
            }
            LiveFeedRoomPlayComponent.this.e.post(new Runnable() { // from class: com.bytedance.android.livesdk.feed.preview.-$$Lambda$LiveFeedRoomPlayComponent$a$5-iK1yh9Px87CGUlftPRpLnXZu4
                @Override // java.lang.Runnable
                public final void run() {
                    LiveFeedRoomPlayComponent.a.this.a(marginLayoutParams);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            LiveFeedRoomPlayComponent.this.e.setLayoutParams(marginLayoutParams);
            if (LiveFeedRoomPlayComponent.this.h == null || ZeusTransformUtils.getWindow(LiveFeedRoomPlayComponent.this.h, "com.byted.broadcast.lite") == null || ZeusTransformUtils.getWindow(LiveFeedRoomPlayComponent.this.h, "com.byted.broadcast.lite").getDecorView() == null) {
                return;
            }
            ZeusTransformUtils.getWindow(LiveFeedRoomPlayComponent.this.h, "com.byted.broadcast.lite").getDecorView().requestLayout();
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void a(final int i, final int i2) {
            if (i == 0 || i2 == 0) {
                LiveFeedRoomPlayComponent.this.e.setVisibility(4);
                LiveFeedRoomPlayComponent.this.e();
                return;
            }
            if (LiveFeedRoomPlayComponent.this.a.getLayoutManager().findViewByPosition(this.a) == null) {
                return;
            }
            LiveFeedRoomPlayComponent.this.b(e());
            final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.e.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            FeedItem d = LiveFeedRoomPlayComponent.this.c.d(this.a);
            boolean z = (d == null || d.item == null || !ZeusTransformUtils.instanceOf(d.item, HotsoonAd.class)) ? false : true;
            if (i > i2) {
                layoutParams.width = (int) (r0.getWidth() * (z ? 0.72f : 0.8f));
                layoutParams.height = (int) (((layoutParams.width * 1.0f) * i2) / i);
            } else {
                layoutParams.height = (int) (r0.getHeight() * 0.8f);
                layoutParams.width = (int) (((layoutParams.height * 1.0f) * i) / i2);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                if (LiveFeedRoomPlayComponent.this.t) {
                    layoutParams2.leftMargin = (int) (-UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.5f));
                    layoutParams2.rightMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.5f);
                } else {
                    layoutParams2.leftMargin = 0;
                    layoutParams2.rightMargin = 0;
                }
                LiveFeedRoomPlayComponent.this.f.setLayoutParams(layoutParams2);
            }
            if (Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId()) {
                LiveFeedRoomPlayComponent.this.f.setVideoSize(i, i2);
                LiveFeedRoomPlayComponent.this.e.setLayoutParams(layoutParams);
            } else {
                LiveFeedRoomPlayComponent.this.e.post(new Runnable() { // from class: com.bytedance.android.livesdk.feed.preview.-$$Lambda$LiveFeedRoomPlayComponent$a$jxiyqBUmVgLEaD3Pe2GtY12Jh-Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveFeedRoomPlayComponent.a.this.a(i, i2, layoutParams);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i, int i2, FrameLayout.LayoutParams layoutParams) {
            if (LiveFeedRoomPlayComponent.this.e == null || LiveFeedRoomPlayComponent.this.e.getVisibility() != 0) {
                return;
            }
            LiveFeedRoomPlayComponent.this.f.setVideoSize(i, i2);
            LiveFeedRoomPlayComponent.this.e.setLayoutParams(layoutParams);
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void d() {
            LiveFeedRoomPlayComponent.this.e();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    class b extends BaseFeedRoomPlayComponent.b {
        private Random h;
        private final List<Integer> i;
        private final List<Integer> j;
        private Handler k;

        b() {
            super();
            this.h = new Random();
            this.i = new ArrayList();
            this.j = new ArrayList();
            this.k = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.android.livesdk.feed.preview.LiveFeedRoomPlayComponent.b.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    if (LiveFeedRoomPlayComponent.this.m) {
                        int a = b.this.a(false);
                        if (a == -1) {
                            a = b.this.a(true);
                        }
                        b.this.b(a);
                    }
                }
            };
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            this.i.clear();
            this.j.clear();
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void a() {
            Logger.d("SmallPerspectiveWindow", "reset() called");
            super.a();
            this.i.clear();
            this.j.clear();
            this.k.removeCallbacksAndMessages(null);
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void a(int i, int i2) {
            Logger.d("SmallPerspectiveWindow", "resizeSurfaceContainer() called with: videoWidth = [" + i + "], videoHeight = [" + i2 + "]");
            if (i == 0 || i2 == 0) {
                LiveFeedRoomPlayComponent.this.e.setVisibility(4);
                LiveFeedRoomPlayComponent.this.e();
                return;
            }
            View findViewByPosition = LiveFeedRoomPlayComponent.this.a.getLayoutManager().findViewByPosition(this.a);
            if (findViewByPosition == null) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.e.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams.height = findViewByPosition.getHeight();
            layoutParams.width = findViewByPosition.getWidth();
            LiveFeedRoomPlayComponent.this.f.setVideoSize(i, i2);
            LiveFeedRoomPlayComponent.this.e.setLayoutParams(layoutParams);
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void b() {
            Logger.d("SmallPerspectiveWindow", "layoutSurfaceContainer() called");
            View findViewByPosition = LiveFeedRoomPlayComponent.this.a.getLayoutManager().findViewByPosition(this.a);
            if (findViewByPosition == null || findViewByPosition.getBottom() <= 0 || LiveFeedRoomPlayComponent.this.a.getParent() == null) {
                LiveFeedRoomPlayComponent.this.e.setVisibility(4);
                LiveFeedRoomPlayComponent.this.e();
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.e.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                marginLayoutParams.topMargin = findViewByPosition.getTop() + ((View) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getParent(), View.class, "com.byted.broadcast.lite")).getPaddingTop();
                marginLayoutParams.rightMargin = (((((View) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getParent(), View.class, "com.byted.broadcast.lite")).getWidth() - findViewByPosition.getLeft()) - findViewByPosition.getWidth()) - LiveFeedRoomPlayComponent.this.a.getPaddingLeft()) + LiveFeedRoomPlayComponent.this.a.getPaddingRight();
                LiveFeedRoomPlayComponent.this.e.setLayoutParams(marginLayoutParams);
            }
        }

        private void i() {
            int childAdapterPosition;
            FeedItem d;
            Logger.d("SmallPerspectiveWindow", "getValidItems() called");
            if (Lists.isEmpty(this.i)) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(LiveFeedRoomPlayComponent.this.a.getLayoutManager(), GridLayoutManager.class, "com.byted.broadcast.lite");
                int childCount = gridLayoutManager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = gridLayoutManager.getChildAt(i);
                    if (gridLayoutManager.isViewPartiallyVisible(childAt, true, true) && (d = LiveFeedRoomPlayComponent.this.c.d((childAdapterPosition = LiveFeedRoomPlayComponent.this.a.getChildAdapterPosition(childAt)))) != null && d.type == 1) {
                        this.i.add(Integer.valueOf(childAdapterPosition));
                    }
                }
            }
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void f() {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition;
            Logger.d("SmallPerspectiveWindow", "refreshCurrentRoomStatus() called");
            if (LiveFeedRoomPlayComponent.this.a == null || (findViewHolderForAdapterPosition = LiveFeedRoomPlayComponent.this.a.findViewHolderForAdapterPosition(this.a)) == null || !ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.feed.i.b.class)) {
                return;
            }
            ((com.bytedance.android.livesdk.feed.i.b) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.feed.i.b.class, "com.byted.broadcast.lite")).p();
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public int a(boolean z) {
            Logger.d("SmallPerspectiveWindow", "findPlayPosition() called");
            if (LiveFeedRoomPlayComponent.this.a == null) {
                return -1;
            }
            if (Lists.isEmpty(this.i)) {
                i();
            }
            if (Lists.isEmpty(this.j)) {
                this.j.addAll(this.i);
            }
            if (this.j.contains(Integer.valueOf(this.a))) {
                this.j.remove(Integer.valueOf(this.a));
                if (z) {
                    return this.a;
                }
            }
            Logger.d("SmallPerspectiveWindow", "findPlayPosition() called -> " + this.j);
            while (this.j.size() > 0) {
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.j.remove(this.h.nextInt(this.j.size())), Integer.class, "com.byted.broadcast.lite");
                Room a = a(num.intValue());
                if (a != null && a.getMosaicStatus() == 0 && !a.isLiveTypeAudio() && a.getStatus() == 2) {
                    return num.intValue();
                }
            }
            return -1;
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void g() {
            Logger.d("SmallPerspectiveWindow", "setNextPlay() called");
            this.k.removeCallbacksAndMessages(null);
            this.k.sendEmptyMessageDelayed(0, 10000L);
        }

        @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.b
        public void d() {
            LiveFeedRoomPlayComponent.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Room room) {
        if (room == null) {
            if (this.l != null) {
                this.l.setVisibility(8);
            }
        } else if (this.l != null) {
            this.l.setRoomInfo(room);
            this.l.setVisibility(0);
            if (this.t) {
                return;
            }
            this.l.a(this.t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g() {
        return this.q.g() == FeedType.FOLLOW_FEED ? "homepage_follow" : "homepage_hot";
    }
}
