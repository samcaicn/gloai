package com.bytedance.android.livesdk.feed.i_;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.depend.feed.IHostAvatarBorderController;
import com.bytedance.android.livehostapi.business.depend.feed.IHostLiveCircleView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.i_.c;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: HorFollowLiveFeedViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends com.bytedance.android.live.core.g.a<FeedItem> {
    private RecyclerView a;
    private List<FeedItem> b;
    private Context c;
    private BannerSwipeRefreshLayout.a d;

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view, BannerSwipeRefreshLayout.a aVar) {
        super(view);
        BannerSwipeRefreshLayout.a aVar2 = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.wrapperContextForParams(aVar, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
        this.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.d = aVar2;
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_item_recyclerview, "id", "ttlive_item_recyclerview")), RecyclerView.class, "com.byted.broadcast.lite");
        this.a = recyclerView;
        recyclerView.setLayoutManager(new SSLinearLayoutManager(this.c, 0, false));
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$c$mKss_doeJGva6y1X7NPwxE5GqJw
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a2;
                a2 = c.this.a(view2, motionEvent);
                return a2;
            }
        });
        this.d.a(this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            this.a.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
        this.a.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public void a(FeedItem feedItem, int i) {
        if (ZeusTransformUtils.instanceOf(feedItem, com.bytedance.android.livesdk.feed.k_.d.class)) {
            this.b = ((com.bytedance.android.livesdk.feed.k_.d) ZeusTransformUtils.preCheckCast(feedItem, com.bytedance.android.livesdk.feed.k_.d.class, "com.byted.broadcast.lite")).a;
            this.a.setAdapter(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HorFollowLiveFeedViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a extends RecyclerView.Adapter<com.bytedance.android.live.core.g.a> {
        private a() {
        }

        public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a((com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite"), i);
        }

        public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            a((com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.bytedance.android.live.core.g.a onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new b(ZeusTransformUtils.mapRes(R.layout.ttlive_follow_hor_item_view, "layout", "ttlive_follow_hor_item_view"), viewGroup, i);
        }

        public void a(com.bytedance.android.live.core.g.a aVar, int i) {
            if (i < 0 || i >= c.this.b.size() || c.this.b.get(i) == null) {
                return;
            }
            aVar.a(c.this.b.get(i), i);
        }

        public int getItemCount() {
            return c.this.b.size();
        }

        public void a(com.bytedance.android.live.core.g.a aVar) {
            super.onViewAttachedToWindow(aVar);
            int position = aVar.getPosition();
            if (position < 0 || position >= c.this.b.size() || ((FeedItem) ZeusTransformUtils.preCheckCast(c.this.b.get(position), FeedItem.class, "com.byted.broadcast.lite")) == null || !ZeusTransformUtils.instanceOf(((FeedItem) ZeusTransformUtils.preCheckCast(c.this.b.get(position), FeedItem.class, "com.byted.broadcast.lite")).item, Room.class)) {
                return;
            }
            Room room = (Room) ZeusTransformUtils.preCheckCast(((FeedItem) ZeusTransformUtils.preCheckCast(c.this.b.get(position), FeedItem.class, "com.byted.broadcast.lite")).item, Room.class, "com.byted.broadcast.lite");
            HashMap hashMap = new HashMap();
            hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
            hashMap.put("anchor_id", room.getOwner() == null ? "" : room.getOwner().getId());
            hashMap.put("request_id", room.getRequestId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            hashMap.put("show_type", "stay");
            hashMap.put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
            hashMap.put("streaming_type", room.isThirdParty ? "thirdparty" : "general");
            hashMap.put("enter_from_merge", "live_merge");
            hashMap.put("enter_method", "follow_live");
            hashMap.put("event_belong", "live_view");
            hashMap.put("event_page", "live");
            hashMap.put("event_type", "core");
            hashMap.put("event_module", "live");
            hashMap.put("action_type", "click");
            if (room.extra != null && room.extra.xiguaUid != 0) {
                hashMap.put("xg_uid", String.valueOf(room.extra.xiguaUid));
            }
            if (room.appId != 0) {
                hashMap.put("anchor_aid", String.valueOf(room.appId));
            }
            hashMap.putAll(ar.a.a(room));
            com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_show", hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HorFollowLiveFeedViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class b extends com.bytedance.android.live.core.g.a<FeedItem> {
        private HSImageView b;
        private TextView c;
        private View d;
        private IHostAvatarBorderController e;
        private View.OnAttachStateChangeListener f;

        public /* synthetic */ void a(Object obj, int i) {
            a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
        }

        b(int i, ViewGroup viewGroup, int i2) {
            super(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), i, viewGroup, false, "com.byted.broadcast.lite"));
            this.f = new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.livesdk.feed.i_.c.b.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    b.this.g();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    b.this.f();
                }
            };
            this.b = (HSImageView) ZeusTransformUtils.preCheckCast(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_item_avatar_image, "id", "ttlive_item_avatar_image")), HSImageView.class, "com.byted.broadcast.lite");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_item_user_name, "id", "ttlive_item_user_name")), TextView.class, "com.byted.broadcast.lite");
            IHostLiveCircleView liveCircleView = TTLiveSDK.hostService().hostApp().liveCircleView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            if (ZeusTransformUtils.instanceOf(liveCircleView, View.class)) {
                View view = (View) ZeusTransformUtils.preCheckCast(liveCircleView, View.class, "com.byted.broadcast.lite");
                this.d = view;
                view.setLayoutParams(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_item_live_circle, "id", "ttlive_item_live_circle")).getLayoutParams());
                int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3.0f);
                this.d.setPadding(dip2Px, dip2Px, dip2Px, dip2Px);
                ((FrameLayout) ZeusTransformUtils.preCheckCast(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_avatar, "id", "ttlive_avatar")), FrameLayout.class, "com.byted.broadcast.lite")).addView(this.d, 0);
                this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.icon_tag, "id", "icon_tag")).setVisibility(0);
            }
        }

        public void a(final FeedItem feedItem, int i) {
            if (feedItem != null && ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
                User owner = ((Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite")).getOwner();
                if (owner != null) {
                    ImageModel avatarThumb = owner.getAvatarThumb();
                    if (avatarThumb != null && !Lists.isEmpty(avatarThumb.getUrls())) {
                        this.b.setImageURI((String) ZeusTransformUtils.preCheckCast(avatarThumb.getUrls().get(0), String.class, "com.byted.broadcast.lite"));
                    }
                    this.c.setText(owner.getNickName());
                }
                this.b.setVisibility(8);
                this.b.setVisibility(0);
                IHostAvatarBorderController avatarBorderController = LiveFeedContext.hostService().hostApp().avatarBorderController();
                this.e = avatarBorderController;
                if (avatarBorderController != null) {
                    avatarBorderController.bindAvatarAndBorder(this.b, this.d, true);
                    this.e.setBorderVisibility(0);
                    this.e.playAnimation();
                    this.b.addOnAttachStateChangeListener(this.f);
                }
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$c$b$eszgYfU8fZJff-0hJT0gSQeQdzQ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c.b.this.a(feedItem, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(FeedItem feedItem, View view) {
            if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = c.this.b.iterator();
            while (it.hasNext()) {
                FeedItem feedItem2 = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(feedItem2.item, Room.class)) {
                    Room room = (Room) ZeusTransformUtils.preCheckCast(feedItem2.item, Room.class, "com.byted.broadcast.lite");
                    room.setRequestId(feedItem2.requestId());
                    room.setLog_pb(feedItem2.logPb());
                    arrayList.add(room);
                }
            }
            int max = Math.max(arrayList.indexOf(feedItem.item), 0);
            LiveRoomListDataSource.instance().setCurrentRoomList(com.bytedance.android.livesdk.feed.h_.c.a(arrayList));
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live");
            bundle.putString("source", "");
            bundle.putString("live.intent.extra.USER_FROM", IHostAction.IBeautyValueChangeService.GENDER_ALL);
            bundle.putString("request_id", ((Room) ZeusTransformUtils.preCheckCast(arrayList.get(max), Room.class, "com.byted.broadcast.lite")).getRequestId());
            bundle.putString(DefaultLivePlayerActivity.LOG_PB, ((Room) ZeusTransformUtils.preCheckCast(arrayList.get(max), Room.class, "com.byted.broadcast.lite")).getLog_pb());
            bundle.putString("enter_from_merge", "live_merge");
            bundle.putString("enter_method", "follow_live");
            Bundle buildMultiIntent = LiveRoomIntentBuilder.buildMultiIntent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), max, "live", (String) null, 2, false, bundle);
            if (buildMultiIntent != null && buildMultiIntent.get("live.intent.extra.USER_ID") == null) {
                buildMultiIntent.putString("live.intent.extra.USER_ID", ((Room) ZeusTransformUtils.preCheckCast(arrayList.get(max), Room.class, "com.byted.broadcast.lite")).getOwnerUserId());
            }
            LiveFeedContext.hostService().action().startLive((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((Room) ZeusTransformUtils.preCheckCast(arrayList.get(max), Room.class, "com.byted.broadcast.lite")).getId(), buildMultiIntent);
        }

        public void c() {
            super.c();
            g();
        }

        public void d() {
            super.d();
            f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            IHostAvatarBorderController iHostAvatarBorderController = this.e;
            if (iHostAvatarBorderController != null) {
                iHostAvatarBorderController.stopAnimation();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            IHostAvatarBorderController iHostAvatarBorderController = this.e;
            if (iHostAvatarBorderController != null) {
                iHostAvatarBorderController.playAnimation();
            }
        }
    }
}
