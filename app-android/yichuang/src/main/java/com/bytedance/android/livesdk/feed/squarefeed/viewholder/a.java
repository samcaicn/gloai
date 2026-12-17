package com.bytedance.android.livesdk.feed.squarefeed.viewholder;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.drawerfeed.b.d;
import com.bytedance.android.livesdk.feed.drawerfeed.event.DrawerItemLongPressEvent;
import com.bytedance.android.livesdk.feed.drawerfeed.event.EnterDislikeEvent;
import com.bytedance.android.livesdk.feed.i.b;
import com.bytedance.android.livesdk.feed.k.c;
import com.bytedance.android.livesdk.feed.openui.view.DouyinSmallLiveCardView;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.k;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;

/* compiled from: DouyinSmallLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends b {
    private ImageView A;
    private TextView B;
    private boolean C;
    private Disposable D;
    private View a;
    private DouyinSmallLiveCardView y;
    private ViewGroup z;

    @Override // com.bytedance.android.livesdk.feed.i.b
    public int j() {
        return 1;
    }

    static /* synthetic */ Disposable a(a aVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        aVar.D = disposable2;
        return disposable2;
    }

    public a(View view, com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<Boolean> publishSubject, ViewGroup viewGroup, IFeedLiveParams iFeedLiveParams) {
        super(view, aVar, (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite"), cVar, (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite"), null, publishSubject, null, null, (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite"));
        this.C = false;
        this.z = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.dislike_layout, "id", "dislike_layout")), ViewGroup.class, "com.byted.broadcast.lite");
        this.A = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_dislike, "id", "iv_dislike")), ImageView.class, "com.byted.broadcast.lite");
        this.B = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_dislike, "id", "tv_dislike")), TextView.class, "com.byted.broadcast.lite");
        this.a = view.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container"));
        this.y = (DouyinSmallLiveCardView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_card, "id", "live_card")), DouyinSmallLiveCardView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.i.b, com.bytedance.android.livesdk.feed.i.a
    public void a(FeedItem feedItem, final Room room, int i) {
        super.a(feedItem, room, i);
        if (room != null) {
            UIUtils.setViewVisibility(this.p, 8);
            UIUtils.setViewVisibility(this.a, 8);
            UIUtils.setViewVisibility(this.o, 8);
            this.y.setVisibility(0);
        }
        c(room);
        this.y.a(room, this.l.l(), k(), g(), this.l.h(), h() ? new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$3qZToZ1ntDoXyXMtgCZq7EHq6NQ
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean e;
                e = a.this.e(room, view);
                return e;
            }
        } : null);
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.a.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (a.this.D == null || a.this.D.isDisposed()) {
                    return;
                }
                a.this.D.dispose();
                a.a(a.this, (Disposable) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean e(Room room, View view) {
        ViewGroup viewGroup = this.z;
        if (viewGroup == null) {
            return true;
        }
        if (viewGroup.getWidth() == 0) {
            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(this.z.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
            this.z.setLayoutParams(new RelativeLayout.LayoutParams(viewGroup2.getWidth(), viewGroup2.getWidth()));
        }
        if (this.z.getVisibility() != 0) {
            com.bytedance.android.livesdk.ak.a.a().a(new DrawerItemLongPressEvent(room.getId()));
            a(true);
        }
        return true;
    }

    private boolean h() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.c != null;
    }

    private void c(final Room room) {
        if (h()) {
            this.z.setVisibility(8);
            ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getReqFrom();
            this.z.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$tQLn1U2ar1kAcTVmnqWAyJmqfz0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(view);
                }
            });
            if (f()) {
                this.A.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_mask_layer_unfollow, "drawable", "ttlive_mask_layer_unfollow"));
                this.B.setText(ZeusTransformUtils.mapRes(R.string.ttlive_feed_unfollow, "string", "ttlive_feed_unfollow"));
                this.A.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$CRn3i61ciOzQ9PBFZ6i81iIyX4g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a.this.d(room, view);
                    }
                });
                this.B.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$FoXKQbaLIKcXHprqEOvS0sPp8Dw
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a.this.c(room, view);
                    }
                });
            } else {
                this.A.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_dislike, "drawable", "ttlive_dislike"));
                this.B.setText(ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike, "string", "ttlive_feed_dislike"));
                this.A.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$pW56UUrFuo42sprYyeqVD1ZkqGA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a.this.b(room, view);
                    }
                });
                this.B.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$iCrwbQo0YlPhd-XcsPQ07XhhzjE
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a.this.a(room, view);
                    }
                });
            }
            Disposable subscribe = com.bytedance.android.livesdk.ak.a.a().a(DrawerItemLongPressEvent.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$AWAgJkbPzV7lutEpRtFkj7sBO9U
                public final void accept(Object obj) {
                    a.this.a(room, (DrawerItemLongPressEvent) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$wcnNk7VjPpuDXc6sOESTxkjWkxI
                public final void accept(Object obj) {
                    a.b((Throwable) obj);
                }
            });
            this.D = subscribe;
            if (subscribe != null) {
                a(subscribe);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Room room, View view) {
        e(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Room room, View view) {
        e(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Room room, View view) {
        d(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, View view) {
        d(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, DrawerItemLongPressEvent drawerItemLongPressEvent) throws Exception {
        if (!this.C || drawerItemLongPressEvent.getA() == room.getId()) {
            return;
        }
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }

    private void d(final Room room) {
        if (room == null) {
            return;
        }
        a(this.b.a(room.getId(), room.getOwnerUserId(), room.getRequestId(), "", k(), g()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$xNbajkO3VPBty5ZJVx8GdBJZWn0
            public final void accept(Object obj) {
                a.this.a(room, (DislikeResult) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$a$5F66dfNqls-UmirTtVhlFeknKd0
            public final void accept(Object obj) {
                a.this.a((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, DislikeResult dislikeResult) throws Exception {
        this.c.b(this.d, String.valueOf(room.getId()));
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike_video_douyin, "string", "ttlive_feed_dislike_video_douyin"));
        i();
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
    }

    private void i() {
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
        h.a().a("livesdk_dislike", hashMap, new Object[]{s.class, Room.class, j.a()});
    }

    private void e(final Room room) {
        if (room == null || room.getOwner() == null) {
            return;
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(f.-CC.q().a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.a(this.itemView), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")), k.b.class, "com.byted.broadcast.lite")).a((int) room.getOwner().getFollowInfo().getFollowStatus()), k.b.class, "com.byted.broadcast.lite")).a(room.getId()), k.b.class, "com.byted.broadcast.lite")).a(room.getOwnerUserId()), k.b.class, "com.byted.broadcast.lite")).e()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FollowPair>() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.a.2
            public void onComplete() {
            }

            public /* synthetic */ void onNext(Object obj) {
                a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                if (disposable2 != null) {
                    a.this.a(disposable2);
                }
            }

            public void a(FollowPair followPair) {
                a.this.c.b(a.this.d, String.valueOf(room.getId()));
                a.this.q();
            }

            public void onError(Throwable th) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (m() == null) {
            return;
        }
        i a = h.a().a(s.class);
        String k = k();
        String g = g();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", k);
        hashMap.put("enter_method", g);
        hashMap.put("action_type", "click");
        hashMap.put("request_page", "long_press");
        hashMap.put("to_user_id", m().getOwnerUserId());
        hashMap.put("event_page", "live_cover");
        hashMap.put("from_room_id", l.-CC.a("from_room_id", a));
        h.a().a("livesdk_unfollow", hashMap, new Object[]{Room.class, j.a()});
    }

    @Override // com.bytedance.android.livesdk.feed.i.b
    public void a(FeedItem feedItem) {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_source", "live_small_picture");
        String a = this.d.a();
        if (a.contains("live") && this.g != null) {
            a = this.g.f();
            if (TextUtils.isEmpty(a)) {
                a = "live_merge_null";
            }
        }
        bundle2.putString("subtab", a);
        bundle.putString("source", a);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, feedItem.logPb);
        bundle.putString("request_id", feedItem.resId);
        if (this.g != null) {
            bundle.putString("live.intent.extra.USER_FROM", String.valueOf(this.g.k()));
        }
        bundle.putString("enter_from", "live");
        bundle.putString("enter_from_merge", a);
        if (feedItem.isRecommendCard) {
            bundle.putString("enter_from_merge_recommend", "pop_card");
        }
        if (!TextUtils.isEmpty(feedItem.liveReason)) {
            bundle.putString("live_reason", feedItem.liveReason);
        }
        bundle.putString("enter_method", g());
        a(feedItem, true, "small_picture", bundle);
    }

    private void a(boolean z) {
        if (z) {
            r();
            this.C = true;
            UIUtils.setViewVisibility(this.z, 0);
            com.bytedance.android.livesdk.ak.a.a().a(new EnterDislikeEvent(true, m().getId()));
            return;
        }
        UIUtils.setViewVisibility(this.z, 8);
        this.C = false;
        com.bytedance.android.livesdk.ak.a.a().a(new EnterDislikeEvent(false, m().getId()));
    }

    private void r() {
        if (m() == null) {
            return;
        }
        i a = h.a().a(s.class);
        String k = k();
        String g = g();
        String str = a.a().containsKey("action_type") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("action_type"), String.class, "com.byted.broadcast.lite") : "";
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", k);
        hashMap.put("enter_method", g);
        hashMap.put("action_type", str);
        hashMap.put("event_page", "live_cover");
        h.a().a("livesdk_click_trans_layer", hashMap, new Object[]{Room.class});
    }

    public boolean f() {
        return this.l.g() == FeedType.FOLLOW_FEED;
    }

    public void d() {
        super.d();
    }

    @Override // com.bytedance.android.livesdk.feed.i.a
    public String k() {
        return this.l.i();
    }

    @Override // com.bytedance.android.livesdk.feed.i.a
    public String g() {
        String j = this.l.j();
        return TextUtils.isEmpty(j) ? "live_double_window" : j;
    }

    @Override // com.bytedance.android.livesdk.feed.i.a
    public String o() {
        return this.l.k();
    }
}
