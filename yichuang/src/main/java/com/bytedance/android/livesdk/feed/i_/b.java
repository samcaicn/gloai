package com.bytedance.android.livesdk.feed.i_;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.fresco.ImageTypeRecorder;
import com.bytedance.android.live.core.utils.r;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;

/* compiled from: CommonLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b extends a {
    protected TextView n;
    protected HSImageView o;
    protected HSImageView p;
    TextView q;
    protected View r;
    protected TextView s;
    ImageView t;
    View u;
    TextView v;
    String w;
    com.bytedance.android.livesdk.feed.l_.c x;

    public void a(ImageModel imageModel) {
    }

    public abstract void a(FeedItem feedItem);

    public abstract int j();

    public b(View view, com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.k_.c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<FeedItem> publishSubject, PublishSubject<Boolean> publishSubject2, PublishSubject<Object> publishSubject3, PublishSubject<Object> publishSubject4, IFeedLiveParams iFeedLiveParams) {
        super(view, aVar, (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite"), cVar, (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite"), publishSubject, publishSubject2, (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite"));
        this.n = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
        this.o = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_cover, "id", "live_cover")), HSImageView.class, "com.byted.broadcast.lite");
        this.p = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_room_label, "id", "live_room_label")), HSImageView.class, "com.byted.broadcast.lite");
        this.q = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audience_count, "id", "audience_count")), TextView.class, "com.byted.broadcast.lite");
        this.r = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_locate, "id", "iv_locate"));
        this.s = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.locate, "id", "locate")), TextView.class, "com.byted.broadcast.lite");
        this.t = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_type, "id", "live_type")), ImageView.class, "com.byted.broadcast.lite");
        this.u = view.findViewById(ZeusTransformUtils.mapRes(R.id.live_state_ic, "id", "live_state_ic"));
        this.v = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_state, "id", "live_state")), TextView.class, "com.byted.broadcast.lite");
        this.w = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_mars, "string", "ttlive_feed_mars"));
    }

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public void a(final FeedItem feedItem, final Room room, int i) {
        a(this.u, 0);
        a((View) this.t, 8);
        User owner = room.getOwner();
        if (!TextUtils.isEmpty(room.getTitle())) {
            this.n.setText(r.a("#%s", new Object[]{room.getTitle()}));
        } else if (owner != null) {
            this.n.setText(owner.getRealNickNameByRoomAuth(room.mRoomAuthStatus));
        } else {
            this.n.setText((CharSequence) null);
        }
        ImageModel cover = room.getCover();
        if (cover == null || Lists.isEmpty(cover.getUrls())) {
            this.o.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err"));
            a(cover);
        } else {
            a(cover, room);
        }
        this.p.setVisibility(8);
        p();
        String city = owner != null ? owner.getCity() : null;
        if (StringUtils.isEmpty(city)) {
            this.s.setVisibility(8);
            a(this.r, 8);
        } else {
            this.s.setText(city);
            this.s.setVisibility(0);
            a(this.r, 0);
        }
        View view = this.itemView;
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_feed_on_user_live, "string", "ttlive_feed_on_user_live");
        Object[] objArr = new Object[1];
        objArr[0] = owner == null ? "" : owner.getRealNickName();
        LiveAccessibilityHelper.a(view, an.a(mapRes, objArr), false);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$b$TD_NMWYs0-wA8JWu-FAvSxGXGnk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.a(feedItem, room, view2);
            }
        });
        if (feedItem.logPb != null) {
            room.setLog_pb(feedItem.logPb);
        }
        room.setRequestId(feedItem.resId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FeedItem feedItem, Room room, View view) {
        a(feedItem);
        com.bytedance.android.livesdk.feed.log.a.b().a(view, room);
    }

    public void a(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void p() {
        Room m = m();
        if (m == null) {
            return;
        }
        this.v.setText(m.getStatus() == 4 ? an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_finished, "string", "ttlive_feed_finished")) : an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_on_live, "string", "ttlive_feed_on_live")));
        if (m.getStatus() == 4) {
            this.q.setVisibility(4);
        } else {
            this.q.setVisibility(0);
            this.q.setText(u.a(m));
        }
    }

    public void a(ImageModel imageModel, final Room room) {
        final long[] jArr = new long[1];
        final String f = this.g != null ? this.g.f() : "live_live";
        this.x = new com.bytedance.android.livesdk.feed.l_.c();
        x.a(imageModel).b(true).a(false).a(300).a(new z.a() { // from class: com.bytedance.android.livesdk.feed.i_.b.1
            public void a(ImageModel imageModel2) {
                jArr[0] = SystemClock.currentThreadTimeMillis();
                HashMap hashMap = new HashMap();
                hashMap.put("enter_from_merge", "live_merge");
                hashMap.put("enter_method", "live_cover");
                hashMap.put("anchor_id", room.getOwnerUserId());
                hashMap.put("request_id", room.getRequestId());
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
                hashMap.put("event_belong", "live_view");
                hashMap.put("event_page", "live");
                hashMap.put("event_type", "core");
                hashMap.put("event_module", f);
                com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show_start", hashMap);
                b.this.x.c();
            }

            public void a(ImageModel imageModel2, int i, int i2, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put("enter_from_merge", "live_merge");
                hashMap.put("enter_method", "live_cover");
                hashMap.put("anchor_id", room.getOwnerUserId());
                hashMap.put("request_id", room.getRequestId());
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
                hashMap.put("is_success", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                hashMap.put("time", String.valueOf(SystemClock.currentThreadTimeMillis() - jArr[0]));
                hashMap.put("event_belong", "live_view");
                hashMap.put("event_page", "live");
                hashMap.put("event_type", "core");
                hashMap.put("event_module", f);
                com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show_finish", hashMap);
                b.this.x.b(imageModel2 == null ? "" : imageModel2.getUri());
            }

            public void a(ImageModel imageModel2, Exception exc) {
                HashMap hashMap = new HashMap();
                hashMap.put("enter_from_merge", "live_merge");
                hashMap.put("enter_method", "live_cover");
                hashMap.put("anchor_id", room.getOwnerUserId());
                hashMap.put("request_id", room.getRequestId());
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
                hashMap.put("is_success", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.put("time", String.valueOf(SystemClock.currentThreadTimeMillis() - jArr[0]));
                hashMap.put("event_belong", "live_view");
                hashMap.put("event_page", "live");
                hashMap.put("event_type", "core");
                hashMap.put("event_module", f);
                com.bytedance.android.livesdk.feed.log.b.a().a("live_cover_show_finish", hashMap);
                b.this.x.a(exc, imageModel2.getUri());
            }
        }).a(this.o);
        if (com.bytedance.android.livesdk.feed.b.a) {
            ImageTypeRecorder.a().a(imageModel.getUrls(), j());
        }
    }
}
