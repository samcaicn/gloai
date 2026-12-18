package com.bytedance.android.livesdk.feed.squarefeed.viewholder;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.dislike.a;
import com.bytedance.android.livesdk.feed.i_.b;
import com.bytedance.android.livesdk.feed.openui.view.HSLargeLiveCardView;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;

/* compiled from: LargeLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends b {
    public static int a = -1;
    private HSLargeLiveCardView A;
    private View y;
    private View z;

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String g() {
        return "live_window";
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public int j() {
        return 1;
    }

    public c(View view, a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.k_.c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<FeedItem> publishSubject, PublishSubject<Boolean> publishSubject2, PublishSubject<Object> publishSubject3, PublishSubject<Object> publishSubject4, IFeedLiveParams iFeedLiveParams) {
        super(view, aVar, (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite"), cVar, (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite"), publishSubject, publishSubject2, publishSubject3, publishSubject4, (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite"));
        this.y = view.findViewById(ZeusTransformUtils.mapRes(R.id.content_mask, "id", "content_mask"));
        this.z = view.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container"));
        this.A = (HSLargeLiveCardView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_card, "id", "live_card")), HSLargeLiveCardView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b, com.bytedance.android.livesdk.feed.i_.a
    public void a(FeedItem feedItem, final Room room, int i) {
        super.a(feedItem, room, i);
        if (room != null) {
            UIUtils.setViewVisibility(this.p, 8);
            UIUtils.setViewVisibility(this.z, 8);
            UIUtils.setViewVisibility(this.o, 8);
            this.A.setVisibility(0);
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$c$D9EqKmP355R2VpAZlm2f7HhGH1M
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean a2;
                    a2 = c.this.a(room, view);
                    return a2;
                }
            });
        }
        this.A.a(room, this.l.l(), false, k(), this.l.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(Room room, View view) {
        boolean b = b(room);
        if (b) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return b;
    }

    @Override // com.bytedance.android.livesdk.feed.i_.b
    public void a(FeedItem feedItem) {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_source", "live_big_picture");
        String a2 = this.d.a();
        if (a2.contains("live") && this.g != null) {
            a2 = this.g.f();
            if (TextUtils.isEmpty(a2)) {
                a2 = "live_merge_null";
            }
        }
        bundle2.putString("subtab", a2);
        bundle.putString("source", a2);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, feedItem.logPb);
        bundle.putString("request_id", feedItem.resId);
        if (feedItem.getRoom() != null) {
            bundle.putString("anchor_id", feedItem.getRoom().getOwnerUserId());
        }
        if (this.g != null) {
            bundle.putString("live.intent.extra.USER_FROM", String.valueOf(this.g.k()));
        }
        bundle.putString("enter_from", "live");
        bundle.putString("enter_from_merge", k());
        if (feedItem.isRecommendCard) {
            bundle.putString("enter_from_merge_recommend", "pop_card");
        }
        if (!TextUtils.isEmpty(feedItem.liveReason)) {
            bundle.putString("live_reason", feedItem.liveReason);
        }
        bundle.putString("enter_method", g());
        bundle.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.l.l());
        a(feedItem, true, "big_picture", bundle);
    }

    @Override // com.bytedance.android.livesdk.feed.i_.a
    public String k() {
        return this.l.i();
    }
}
