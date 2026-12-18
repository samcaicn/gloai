package com.bytedance.android.livesdk.feed.squarefeed.viewholder;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.dislike.a;
import com.bytedance.android.livesdk.feed.i_.b;
import com.bytedance.android.livesdk.feed.k_.c;
import com.bytedance.android.livesdk.feed.openui.view.XgSmallLiveCardView;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: XgSmallLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends b {
    private View a;
    private XgSmallLiveCardView y;

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String g() {
        return "live_double_card";
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public int j() {
        return 1;
    }

    public g(View view, a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<Boolean> publishSubject, ViewGroup viewGroup, IFeedLiveParams iFeedLiveParams) {
        super(view, aVar, (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite"), cVar, (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite"), null, publishSubject, null, null, (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite"));
        this.a = view.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container"));
        this.y = (XgSmallLiveCardView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_card, "id", "live_card")), XgSmallLiveCardView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b, com.bytedance.android.livesdk.feed.i_.a
    public void a(FeedItem feedItem, Room room, int i) {
        super.a(feedItem, room, i);
        if (room != null) {
            UIUtils.setViewVisibility(this.p, 8);
            UIUtils.setViewVisibility(this.a, 8);
            UIUtils.setViewVisibility(this.o, 8);
            this.y.setVisibility(0);
        }
        this.itemView.setOnClickListener(null);
        this.y.a(room, this.l.l(), k(), g(), this.l.h(), h().booleanValue(), new Function1() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$g$FdJ6C-PNX_pLGsM0HPpimGkV2mo
            public final Object invoke(Object obj) {
                ab d;
                d = g.this.d((Room) obj);
                return d;
            }
        });
    }

    public void a() {
        super.a();
        this.y.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ab d(final Room room) {
        if (room == null) {
            return ab.a;
        }
        a(this.b.a(room.getId(), room.getOwnerUserId(), room.getRequestId(), "", k(), g()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$g$kGnIus7Bqoad9M1DwD3KESdPvds
            public final void accept(Object obj) {
                g.this.a(room, (DislikeResult) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$g$5CggnVlCLjGmZq6nirfM5c4TfyQ
            public final void accept(Object obj) {
                g.this.a((Throwable) obj);
            }
        }));
        return ab.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, DislikeResult dislikeResult) throws Exception {
        this.c.b(this.d, String.valueOf(room.getId()));
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike_video_douyin, "string", "ttlive_feed_dislike_video_douyin"));
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
    }

    private void f() {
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

    private Boolean h() {
        return Boolean.valueOf(((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.c != null);
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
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

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String k() {
        return this.l.g() == FeedType.COMMON_FEED ? this.l.i() : "homepage_follow";
    }
}
