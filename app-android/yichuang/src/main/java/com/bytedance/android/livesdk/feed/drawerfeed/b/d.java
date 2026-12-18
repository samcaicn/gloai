package com.bytedance.android.livesdk.feed.drawerfeed.b;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.room.EnterConfig;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.drawerfeed.event.DrawerItemLongPressEvent;
import com.bytedance.android.livesdk.feed.drawerfeed.widget.FixedRatioRelativeLayout;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.c.j;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.k;
import com.bytedance.android.livesdk.widget.LiveCoverOptView;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: DrawerSmallLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends b {
    public static int a = -1;
    private ImageView A;
    private TextView B;
    private ViewGroup C;
    private FixedRatioRelativeLayout D;
    private boolean E;
    private Disposable F;
    private LiveCoverConfigExtend G;
    private LiveCoverOptView H;
    private ViewGroup y;
    private ViewGroup z;

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.b, com.bytedance.android.livesdk.feed.i_.a
    public String g() {
        return "drawer_cover";
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.b
    public String h() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public int j() {
        return 2;
    }

    static /* synthetic */ Disposable a(d dVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        dVar.F = disposable2;
        return disposable2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d(View view, com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.k_.c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<FeedItem> publishSubject, PublishSubject<Boolean> publishSubject2, PublishSubject<Object> publishSubject3, PublishSubject<Object> publishSubject4, ViewGroup viewGroup, Map<String, String> map, IFeedLiveParams iFeedLiveParams) {
        super(view, aVar, r3, cVar, r5, r6, publishSubject, publishSubject2, publishSubject3, publishSubject4, r16);
        com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IFeedLiveParams iFeedLiveParams2 = (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite");
        this.E = false;
        this.G = null;
        this.y = viewGroup;
        this.z = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ViewGroup.class, "com.byted.broadcast.lite");
        this.A = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_dislike, "id", "iv_dislike")), ImageView.class, "com.byted.broadcast.lite");
        this.B = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_dislike, "id", "tv_dislike")), TextView.class, "com.byted.broadcast.lite");
        this.C = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.H = (LiveCoverOptView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_cover_opt_view, "id", "live_cover_opt_view")), LiveCoverOptView.class, "com.byted.broadcast.lite");
        this.D = (FixedRatioRelativeLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_small_container, "id", "drawer_small_container")), FixedRatioRelativeLayout.class, "com.byted.broadcast.lite");
        if (iFeedLiveParams2 != null && iFeedLiveParams2.h() != null && ZeusTransformUtils.instanceOf(iFeedLiveParams2.h(), LiveCoverConfigExtend.class)) {
            this.G = (LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(iFeedLiveParams2.h(), LiveCoverConfigExtend.class, "com.byted.broadcast.lite");
        }
        this.j = map2;
        this.D.setRatio(0.7619048f);
    }

    private void a(boolean z) {
        if (z) {
            t();
            this.E = true;
            UIUtils.setViewVisibility(this.z, 0);
            UIUtils.setViewVisibility(this.C, 8);
            UIUtils.setViewVisibility(this.H, 8);
            return;
        }
        UIUtils.setViewVisibility(this.z, 8);
        this.E = false;
        UIUtils.setViewVisibility(this.H, 0);
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b, com.bytedance.android.livesdk.feed.i_.a
    public void a(FeedItem feedItem, Room room, int i) {
        super.a(feedItem, room, i);
        a(this.r, 8);
        if (room.isMediaRoom()) {
            a((View) this.s, 8);
            User owner = room.getOwner();
            if (owner != null && !TextUtils.isEmpty(owner.getRealNickName())) {
                a((View) this.n, 0);
                this.n.setText(owner.getRealNickName());
            }
        }
        c(room);
        if (room != null) {
            UIUtils.setViewVisibility(this.p, 8);
            UIUtils.setViewVisibility(this.C, 8);
            this.H.setVisibility(0);
        }
        this.H.a(room, true, true, true);
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.d.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (d.this.F == null || d.this.F.isDisposed()) {
                    return;
                }
                d.this.F.dispose();
                d.a(d.this, (Disposable) null);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public void a(Room room, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            map2.putAll(i());
        }
        super.a(room, map2);
        if (room == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", k());
        hashMap.put("enter_method", g());
        String str = "";
        hashMap.put("anchor_id", room.getOwner() == null ? "" : room.getOwner().getId());
        hashMap.put("request_id", room.getRequestId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        hashMap.put("action_type", "click");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("content_tag", room.contentTag);
            jSONObject.put("user_count", (!room.isMediaRoom() || room.getStats() == null) ? room.getUserCount() : room.getStats().getTotalUser());
            if (room.getOwner() != null) {
                str = room.getOwner().getCity();
            }
            jSONObject.put("location", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (room.contentLabel != null) {
            hashMap.put("main_info", String.valueOf(room.contentLabel.getImageType()));
        }
        if (room.operationLabel != null) {
            hashMap.put("sub_info", String.valueOf(room.operationLabel.getImageType()));
        }
        hashMap.put("basic_info", jSONObject.toString());
        hashMap.putAll(i());
        h.a().a("live_cover_info", hashMap, new Object[0]);
    }

    private boolean q() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_LONG_PRESS_IN_ROOM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    private void c(final Room room) {
        if (q()) {
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$U3TcI0ZfTGra_IAlzDT3oKRlai8
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean e;
                    e = d.this.e(room, view);
                    return e;
                }
            });
            this.z.setVisibility(8);
            ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getReqFrom();
            this.z.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$qaOHNaPGDbMg0cCRXrjfl1tlGRc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.this.b(view);
                }
            });
            if (f()) {
                this.A.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_mask_layer_unfollow, "drawable", "ttlive_mask_layer_unfollow"));
                this.B.setText(ZeusTransformUtils.mapRes(R.string.ttlive_feed_unfollow, "string", "ttlive_feed_unfollow"));
                this.A.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$3DzzP5ir8jtiHcGJ39DFoPMk9tc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        d.this.d(room, view);
                    }
                });
                this.B.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$0tcpX-k60lLxIXIwqF8MCLDkjW0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        d.this.c(room, view);
                    }
                });
            } else {
                this.A.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_dislike, "drawable", "ttlive_dislike"));
                this.B.setText(ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike, "string", "ttlive_feed_dislike"));
                this.A.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$I9dwP4n7Rk258R7_PBDkO3L6jBc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        d.this.b(room, view);
                    }
                });
                this.B.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$Ao5ivL97qOuXVLOvdJRCrdXpc5A
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        d.this.a(room, view);
                    }
                });
            }
            Disposable subscribe = com.bytedance.android.livesdk.ak.a.a().a(DrawerItemLongPressEvent.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$IH9No7PNF4WCJOfrq0PpannrsIM
                public final void accept(Object obj) {
                    d.this.a(room, (DrawerItemLongPressEvent) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$d4MGgYc4mWwHc6BOktdQDo7oxPg
                public final void accept(Object obj) {
                    d.b((Throwable) obj);
                }
            });
            this.F = subscribe;
            if (subscribe != null) {
                a(subscribe);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean e(Room room, View view) {
        ViewGroup viewGroup = this.z;
        if (viewGroup != null && viewGroup.getVisibility() != 0) {
            com.bytedance.android.livesdk.ak.a.a().a(new DrawerItemLongPressEvent(room.getId()));
            a(true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Room room, View view) {
        d(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Room room, View view) {
        d(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Room room, View view) {
        e(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, View view) {
        e(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, DrawerItemLongPressEvent drawerItemLongPressEvent) throws Exception {
        if (!this.E || drawerItemLongPressEvent.getA() == room.getId()) {
            return;
        }
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.b
    public boolean f() {
        return "homepage_follow".equals(((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getReqFrom());
    }

    private void d(final Room room) {
        if (room == null || room.getOwner() == null) {
            return;
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(glide.q().a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(this.itemView), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")), k.b.class, "com.byted.broadcast.lite")).a((int) room.getOwner().getFollowInfo().getFollowStatus()), k.b.class, "com.byted.broadcast.lite")).a(room.getId()), k.b.class, "com.byted.broadcast.lite")).a(room.getOwnerUserId()), k.b.class, "com.byted.broadcast.lite")).e()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FollowPair>() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.d.2
            public void onComplete() {
            }

            public /* synthetic */ void onNext(Object obj) {
                a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                if (disposable2 != null) {
                    d.this.a(disposable2);
                }
            }

            public void a(FollowPair followPair) {
                d.this.c.b(d.this.d, String.valueOf(room.getId()));
                d.this.s();
            }

            public void onError(Throwable th) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
            }
        });
    }

    private void e(final Room room) {
        if (room == null) {
            return;
        }
        a(this.b.a(room.getId(), room.getOwnerUserId(), room.getRequestId(), "", k(), g()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$G-w2ah5AXJJGxD1_udHIhtL5GgI
            public final void accept(Object obj) {
                d.this.a(room, (DislikeResult) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$d$CCWQoTuee6rQIbBSjb0rsJIyX8g
            public final void accept(Object obj) {
                d.this.a((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, DislikeResult dislikeResult) throws Exception {
        this.c.b(this.d, String.valueOf(room.getId()));
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike_video_douyin, "string", "ttlive_feed_dislike_video_douyin"));
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public void a(ImageModel imageModel, Room room) {
        a(imageModel.getWidth(), imageModel.getHeight());
        super.a(imageModel, room);
        LiveCoverConfigExtend liveCoverConfigExtend = this.G;
        if (liveCoverConfigExtend == null || liveCoverConfigExtend.getF() == null || this.G.getF().intValue() <= 0) {
            return;
        }
        com.facebook.drawee.e.e c = ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.o.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).c();
        if (c != null) {
            c.a(this.G.getF().intValue());
        }
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.o.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).a(c);
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public void a(FeedItem feedItem) {
        b(feedItem);
        Bundle bundle = new Bundle();
        String a2 = this.d.a();
        if (a2.contains("live") && this.g != null) {
            a2 = this.g.f();
        }
        bundle.putString("source", a2);
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_source", "live_small_picture");
        bundle2.putString("subtab", a2);
        bundle2.putString("pull_type", (this.j == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.j.get("pull_type"), CharSequence.class, "com.byted.broadcast.lite"))) ? "" : (String) ZeusTransformUtils.preCheckCast(this.j.get("pull_type"), String.class, "com.byted.broadcast.lite"));
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, feedItem.logPb);
        bundle.putString("request_id", feedItem.resId);
        bundle.putString("enter_from", "live");
        if (this.g != null) {
            bundle.putString("live.intent.extra.USER_FROM", String.valueOf(this.g.k()));
        }
        bundle.putString("enter_from_merge", k());
        bundle.putString("enter_method", g());
        bundle.putInt("live.intent.extra.ENTER_LIVE_ORDER", this.m);
        if (feedItem.isRecommendCard) {
            bundle.putString("enter_from_merge_recommend", "pop_card");
        }
        if (!TextUtils.isEmpty(feedItem.liveReason)) {
            bundle.putString("live_reason", feedItem.liveReason);
        }
        bundle.putString("drawer_page", com.bytedance.android.live.m.e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getEnterFromMerge() : "");
        bundle.putString("drawer_inner_req_from", h());
        IEnterConfigManager enterConfigManager = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager();
        if (enterConfigManager != null && enterConfigManager.a() != null && enterConfigManager.a().getC()) {
            EnterConfig enterConfig = (EnterConfig) ZeusTransformUtils.preCheckCast(enterConfigManager.a(), EnterConfig.class, "com.byted.broadcast.lite");
            enterConfig.a(false);
            enterConfig.h(true);
            enterConfig.a(bundle);
        }
        a(feedItem, false, "small_picture", bundle);
    }

    private void a(int i, int i2) {
        if (a <= 0) {
            a = (this.y.getMeasuredWidth() - 3) / 2;
        }
        int i3 = (i <= 0 || i2 <= 0) ? a : (int) (a / 0.7619048f);
        ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
        if (layoutParams.width == a && layoutParams.height == i3) {
            return;
        }
        layoutParams.width = a;
        layoutParams.height = i3;
        this.o.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public void a(ImageModel imageModel) {
        if (imageModel == null) {
            a(0, 0);
        } else {
            a(imageModel.width, imageModel.height);
        }
    }

    public static Activity a(View view) {
        Context context;
        if (view == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        for (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"); ZeusTransformUtils.instanceOf(context, ContextWrapper.class); context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) {
            if (ZeusTransformUtils.instanceOf(context, Activity.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    private void r() {
        String str;
        if (m() == null) {
            return;
        }
        h.a().a(s.class);
        String k = k();
        String g = g();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", k);
        hashMap.put("enter_method", g);
        if (m().getOwner() != null) {
            str = m().getOwner().getId() + "";
        } else {
            str = "";
        }
        hashMap.put("anchor_id", str);
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, m().getRoomId() + "");
        hashMap.put("request_id", m().getRequestId() + "");
        hashMap.put("action_type", "click");
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, m().getLog_pb());
        hashMap.put("room_in_or_out", "out");
        hashMap.put("is_ad", "no_ad");
        hashMap.put("to_user_id", m().getOwnerUserId());
        hashMap.putAll(i());
        h.a().a("livesdk_dislike", hashMap, new Object[]{s.class, Room.class, j.a()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (m() == null) {
            return;
        }
        h.a().a(s.class);
        String k = k();
        String g = g();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", k);
        hashMap.put("enter_method", g);
        hashMap.put("action_type", "click");
        hashMap.put("request_page", "long_press");
        hashMap.put("to_user_id", m().getOwnerUserId());
        hashMap.put("event_page", "live_cover");
        hashMap.putAll(i());
        h.a().a("livesdk_unfollow", hashMap, new Object[]{Room.class, j.a()});
    }

    private void t() {
        if (m() == null) {
            return;
        }
        i a2 = h.a().a(s.class);
        String k = k();
        String g = g();
        String str = a2.a().containsKey("action_type") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("action_type"), String.class, "com.byted.broadcast.lite") : "";
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", k);
        hashMap.put("enter_method", g);
        hashMap.put("action_type", str);
        hashMap.put("event_page", "live_cover");
        hashMap.putAll(i());
        h.a().a("livesdk_click_trans_layer", hashMap, new Object[]{Room.class});
    }

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String k() {
        IEnterConfigManager.a a2;
        IEnterConfigManager.a a3;
        if (this.l == null || this.l.d() == null) {
            return "homepage_follow".equals(super.k()) ? "drawer_follow" : (((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager() == null || (a2 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a()) == null || !a2.getC()) ? "drawer_hot" : "drawer_hot_task";
        }
        String g = this.l.d().g();
        String f = this.l.d().f();
        if (TextUtils.isEmpty(g)) {
            g = !TextUtils.isEmpty(f) ? f : null;
        }
        if (g == null || ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager() == null || (a3 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a()) == null || !a3.getC() || g.endsWith("_task")) {
            return g;
        }
        return g + "_task";
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.b.b
    public HashMap<String, String> i() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("drawer_page", com.bytedance.android.live.m.e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getEnterFromMerge() : "");
        return hashMap;
    }

    private void b(FeedItem feedItem) {
        if (feedItem == null || feedItem.getRoom() == null) {
            return;
        }
        HashMap<String, String> i = i();
        i a2 = h.a().a(com.bytedance.android.livesdk.u.c.k.class);
        if (a2 == null || a2.a() == null) {
            return;
        }
        a2.a().putAll(i);
        a2.a(new com.bytedance.android.livesdk.u.c.k().a(feedItem.getRoom().getId()));
    }
}
