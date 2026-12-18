package com.bytedance.android.livesdk.feed.i_;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.live.EntryType;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: BaseLiveViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends com.bytedance.android.live.core.g.a<FeedItem> {
    private final PublishSubject<FeedItem> a;
    protected final com.bytedance.android.livesdk.feed.dislike.a b;
    protected final com.bytedance.android.livesdk.feed.c_.b c;
    protected final com.bytedance.android.livesdk.feed.k_.c d;
    protected final boolean e;
    protected final ILiveRoomListDataSource f;
    public com.bytedance.android.livesdk.feed.k_.f g;
    protected boolean h;
    protected boolean i;
    protected Map<String, String> j;
    protected com.bytedance.android.livesdk.feed.repository.a k;
    protected IFeedLiveParams l;
    protected int m;
    private final PublishSubject<Boolean> n;
    private Room o;
    private FeedItem p;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    public abstract void a(FeedItem feedItem, Room room, int i);

    public String g() {
        return "live_cover";
    }

    public String l() {
        return "";
    }

    public String o() {
        return "";
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.k_.c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<FeedItem> publishSubject, PublishSubject<Boolean> publishSubject2, IFeedLiveParams iFeedLiveParams) {
        super(view);
        com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        IFeedLiveParams iFeedLiveParams2 = (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite");
        this.o = null;
        this.p = null;
        this.b = aVar;
        this.c = bVar2;
        this.d = cVar;
        this.e = (cVar == null || aVar3 == null || !aVar3.b(cVar.b())) ? false : true;
        this.f = iLiveRoomListDataSource2;
        this.a = publishSubject;
        this.n = publishSubject2;
        this.l = iFeedLiveParams2;
        this.k = aVar3;
    }

    public void a(FeedItem feedItem, int i) {
        IFeedLiveParams iFeedLiveParams = this.l;
        this.g = iFeedLiveParams != null ? iFeedLiveParams.getQ() : null;
        if (feedItem == null || !ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
            this.itemView.setOnLongClickListener(null);
            this.o = null;
            return;
        }
        this.p = feedItem;
        this.o = (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite");
        this.m = i;
        if (this.e) {
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$_--5bCZlqJ4VkT5AIiIQ7T2Z1qk
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean a;
                    a = a.this.a(view);
                    return a;
                }
            });
        } else {
            this.itemView.setOnLongClickListener(null);
        }
        a(feedItem, this.o, i);
        PublishSubject<Boolean> publishSubject = this.n;
        if (publishSubject != null) {
            a(publishSubject.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$2hTUmdH4u2Jz9DljMfiu5yskvRM
                public final void accept(Object obj) {
                    a.this.a((Boolean) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$0BO5-QR9U37RyD3WAwmgiHz9YYg
                public final void accept(Object obj) {
                    a.b((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        boolean b = b(this.o);
        if (b) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) throws Exception {
        if (bool.booleanValue() && e()) {
            a(this.o);
        }
    }

    public void c() {
        super.c();
        a(this.o);
    }

    public void a(Room room) {
        a(room, new HashMap());
    }

    public void a(Room room, Map<String, String> map) {
        List<com.bytedance.android.livesdk.feed.k_.f> d;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (room == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (map2 != null) {
            hashMap.putAll(map2);
        }
        com.bytedance.android.livesdk.feed.repository.a aVar = this.k;
        if (aVar != null) {
            d = aVar.d();
        } else {
            d = com.bytedance.android.livesdk.feed.tab.b.c.a().d();
        }
        if (d != null && d.size() > 0 && !TextUtils.isEmpty(((com.bytedance.android.livesdk.feed.k_.f) ZeusTransformUtils.preCheckCast(d.get(0), com.bytedance.android.livesdk.feed.k_.f.class, "com.byted.broadcast.lite")).f())) {
            ((com.bytedance.android.livesdk.feed.k_.f) ZeusTransformUtils.preCheckCast(d.get(0), com.bytedance.android.livesdk.feed.k_.f.class, "com.byted.broadcast.lite")).f();
        }
        hashMap.put("enter_from_merge", k());
        hashMap.put("enter_method", g());
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        String str = "";
        hashMap.put("anchor_id", room.getOwner() == null ? "" : room.getOwner().getId());
        hashMap.put("request_id", room.getRequestId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        hashMap.put("show_type", "stay");
        hashMap.put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
        hashMap.put("streaming_type", room.isThirdParty ? "thirdparty" : "general");
        hashMap.put("event_belong", "live_view");
        hashMap.put("event_page", "live");
        hashMap.put("event_type", "core");
        if (room.extra != null && room.extra.xiguaUid != 0) {
            hashMap.put("xg_uid", String.valueOf(room.extra.xiguaUid));
        }
        if (room.appId != 0) {
            hashMap.put("anchor_aid", String.valueOf(room.appId));
        }
        Map<String, String> map3 = this.j;
        if (map3 != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(map3.get("pull_type"), CharSequence.class, "com.byted.broadcast.lite"))) {
            str = (String) ZeusTransformUtils.preCheckCast(this.j.get("pull_type"), String.class, "com.byted.broadcast.lite");
        }
        hashMap.put("pull_type", str);
        hashMap.put("event_module", "live");
        hashMap.put("action_type", "click");
        if (this.h) {
            hashMap.put("live_window_mode", "small_picture");
        }
        hashMap.put("order", String.valueOf(this.m));
        FeedItem feedItem = this.p;
        if (feedItem != null && feedItem.isRecommendCard) {
            hashMap.put("is_popcard", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        hashMap.put("room_layout", room.isMediaRoom() ? "media" : "normal");
        if (room.getAutoCover() != 0) {
            hashMap.put("cover_type", room.getAutoCover() == 1 ? "autocover" : "other");
        }
        FeedItem feedItem2 = this.p;
        if (feedItem2 != null && !TextUtils.isEmpty(feedItem2.liveReason)) {
            hashMap.put("live_reason", this.p.liveReason);
        }
        String o = o();
        if (!TextUtils.isEmpty(o)) {
            hashMap.put("drawer_page", o);
        }
        com.bytedance.android.livesdk.feed.log.b.a().a(hashMap, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        hashMap.putAll(ar.a.a(room));
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_show", hashMap);
    }

    public Room m() {
        return this.o;
    }

    public boolean a(FeedItem feedItem, boolean z, String str, Bundle bundle) {
        if (feedItem == null || !ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
            return false;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite");
        if (!room.isPullUrlValid()) {
            return false;
        }
        room.setLog_pb(feedItem.logPb);
        room.setRequestId(feedItem.resId);
        if (ZeusTransformUtils.instanceOf(feedItem.item, Room.class) && ((Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite")).getAutoCover() != 0) {
            bundle.putString("cover_type", ((Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite")).getAutoCover() == 1 ? "autocover" : "other");
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            com.bytedance.android.live.uikit.c.a.a(context, ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
            return false;
        }
        bundle.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.l.l());
        a(context, feedItem, z, str, bundle);
        return true;
    }

    private void a(Context context, FeedItem feedItem, boolean z, String str, Bundle bundle) {
        FeedItem feedItem2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveRoomService.class), ILiveRoomService.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        HashMap hashMap = new HashMap();
        if (iLiveRoomService != null) {
            iLiveRoomService.recordEnterStart(EntryType.FEED);
        }
        bundle.putString("anchor_id", this.o.getOwnerUserId());
        if (z) {
            com.bytedance.android.livesdk.feed.h_.a aVar = new com.bytedance.android.livesdk.feed.h_.a(this.d, this.c);
            int a = aVar.a(this.o.getId());
            this.f.setCurrentRoomList(aVar);
            Bundle buildMultiIntent = LiveRoomIntentBuilder.buildMultiIntent(context2, a, "live_cover", str, 1, this.e, bundle);
            if (buildMultiIntent != null) {
                hashMap.put("time", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
                hashMap.put("location", "before start activity");
                if (buildMultiIntent.get("live.intent.extra.USER_ID") == null) {
                    buildMultiIntent.putString("live.intent.extra.USER_ID", this.o.getOwnerUserId());
                }
                com.bytedance.android.livesdk.feed.k_.f fVar = this.g;
                if (fVar != null && fVar.n()) {
                    buildMultiIntent.putString("double_stream_feed_url", this.d.c());
                }
                if (TextUtils.isEmpty(buildMultiIntent.getString("anchor_id"))) {
                    buildMultiIntent.putString("anchor_id", this.o.getOwnerUserId());
                }
                buildMultiIntent.putString("enter_from_user_id", this.o.getOwnerUserId());
                if (TextUtils.isEmpty(buildMultiIntent.getString("anchor_id"))) {
                    buildMultiIntent.putString("anchor_id", this.o.getOwnerUserId());
                }
                buildMultiIntent.putString("enter_from_user_id", this.o.getOwnerUserId());
                com.bytedance.android.livesdk.feed.log.b.a().a("feed_enter_room", hashMap);
                if (TTLiveSDK.hostService() != null && TTLiveSDK.hostService().action() != null) {
                    com.bytedance.android.livesdk.feed.log.b.a().a(context2, bundle);
                    buildMultiIntent.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.l.l());
                    TTLiveSDK.hostService().action().startLive(context2, this.o.getId(), buildMultiIntent);
                }
            }
            if (this.e) {
                com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a(context2);
                if (a2.a("hotsoon.pref.DISLIKE_TIPS_RECORD_TIME", 0L) >= 0) {
                    a2.a("hotsoon.pref.DISLIKE_TIPS_RECORD_TIME", Long.valueOf(System.currentTimeMillis())).c();
                }
            }
            hashMap.put("time", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
            hashMap.put("location", "after sp");
            com.bytedance.android.livesdk.feed.log.b.a().a("feed_enter_room", hashMap);
        } else {
            Bundle buildBundle = LiveRoomIntentBuilder.buildBundle(context2, this.o, this.d.a(), bundle);
            if (buildBundle != null && TTLiveSDK.hostService() != null && TTLiveSDK.hostService().action() != null) {
                buildBundle.putAll(ArgumentsBuilder.buildRoomArgs(this.o));
                if (buildBundle.get("live.intent.extra.USER_ID") == null) {
                    buildBundle.putString("live.intent.extra.USER_ID", this.o.getOwnerUserId());
                }
                buildBundle.putString("enter_from_user_id", this.o.getOwnerUserId());
                if (this.i) {
                    buildBundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
                    buildBundle.putString("enter_from_live_source", "live_square");
                    buildBundle.putString("live.intent.extra.WINDOW_MODE", "small_picture");
                    buildBundle.putString("live.intent.extra.FEED_URL", l());
                    if (bundle.keySet().contains("live.intent.extra.ENTER_ROOM_IDS")) {
                        buildBundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS"));
                    }
                    if (bundle.keySet().contains("enter_from_live_follow")) {
                        buildBundle.putBoolean("enter_from_live_follow", bundle.getBoolean("enter_from_live_follow", false));
                    }
                } else if (this.h) {
                    buildBundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
                    buildBundle.putString("enter_from_live_source", "live_square");
                    buildBundle.putString("live.intent.extra.WINDOW_MODE", "small_picture");
                    String innerUrl = com.bytedance.android.live.m.e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getInnerUrl() : null;
                    if (TextUtils.isEmpty(innerUrl)) {
                        List<com.bytedance.android.livesdk.feed.k_.f> d = com.bytedance.android.livesdk.feed.tab.b.c.a().d();
                        if (!Lists.isEmpty(d) && d.get(0) != null) {
                            buildBundle.putString("live.intent.extra.FEED_URL", ((com.bytedance.android.livesdk.feed.k_.f) ZeusTransformUtils.preCheckCast(d.get(0), com.bytedance.android.livesdk.feed.k_.f.class, "com.byted.broadcast.lite")).b());
                        }
                    } else {
                        buildBundle.putString("live.intent.extra.FEED_URL", innerUrl);
                    }
                }
                feedItem2 = feedItem;
                if (feedItem2.isPseudoLiving) {
                    buildBundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
                }
                buildBundle.putString("extra_live_room_enter_source", "square_drawer");
                com.bytedance.android.livesdk.feed.log.b.a().a(context2, bundle);
                TTLiveSDK.hostService().action().startLive(context2, this.o.getId(), buildBundle);
                this.a.onNext(feedItem2);
            }
        }
        feedItem2 = feedItem;
        this.a.onNext(feedItem2);
    }

    public void n() {
        if (this.e) {
            com.bytedance.ies.e.a a = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            long a2 = a.a("hotsoon.pref.DISLIKE_TIPS_RECORD_TIME", 0L);
            if (a2 < 0) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis <= a2 || currentTimeMillis - a2 > 5500) {
                return;
            }
            a.a("hotsoon.pref.DISLIKE_TIPS_RECORD_TIME", -1L).c();
            f();
        }
    }

    private void f() {
        int[] iArr = new int[2];
        this.itemView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        View view = (View) ZeusTransformUtils.preCheckCast(this.itemView.getParent(), View.class, "com.byted.broadcast.lite");
        if (view == null) {
            return;
        }
        view.getLocationInWindow(iArr2);
        int max = Math.max(0, iArr2[1] - iArr[1]);
        int height = (this.itemView.getHeight() - max) - Math.max(0, ((iArr[1] + this.itemView.getHeight()) - iArr2[1]) - view.getHeight());
        int dimensionPixelSize = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_dislike_live_tips_content_height, "dimen", "ttlive_dislike_live_tips_content_height"));
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_popup_window_dislike_live_tips, "layout", "ttlive_popup_window_dislike_live_tips"), (ViewGroup) null, "com.byted.broadcast.lite");
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.anim_view, "id", "anim_view")), LottieAnimationView.class, "com.byted.broadcast.lite");
        ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(lottieAnimationView.getLayoutParams(), LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = (int) (((this.itemView.getHeight() / 2.0f) - (dimensionPixelSize / 2.0f)) - max);
        final PopupWindow popupWindow = new PopupWindow(inflate, this.itemView.getWidth(), height, true);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$0gEf0gCgMEImmgBzAmRuUvOZ-Ds
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                popupWindow.dismiss();
            }
        });
        popupWindow.showAtLocation(this.itemView, 51, iArr[0], iArr[1] + max);
        lottieAnimationView.getClass();
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$n0MfDnx0016qF6akkiAGV6-PJQ0
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                lottieAnimationView.cancelAnimation();
            }
        });
        lottieAnimationView.setAnimation("dislike_live_tips_feed.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
    }

    public boolean b(final Room room) {
        if (room == null || room.getOwner() == null) {
            return false;
        }
        int[] iArr = new int[2];
        this.itemView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        View view = (View) ZeusTransformUtils.preCheckCast(this.itemView.getParent(), View.class, "com.byted.broadcast.lite");
        view.getLocationInWindow(iArr2);
        int a = an.a(78.0f);
        int max = Math.max(0, iArr2[1] - iArr[1]);
        int height = (this.itemView.getHeight() - max) - Math.max(0, ((iArr[1] + this.itemView.getHeight()) - iArr2[1]) - view.getHeight());
        float f = a / 2.0f;
        if (height < (this.itemView.getHeight() / 2.0f) + f) {
            return false;
        }
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_popup_window_dislike_with_mask, "layout", "ttlive_feed_popup_window_dislike_with_mask"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dis_btn, "id", "dis_btn"));
        ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = (int) (((this.itemView.getHeight() / 2.0f) - f) - max);
        final PopupWindow popupWindow = new PopupWindow(inflate, this.itemView.getWidth(), height, true);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$MFXEVgJJ3vXsq9QkrrdPgxFFJiY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                popupWindow.dismiss();
            }
        });
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$F46G1Z1643hlRs7WXh58es7v1r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.this.a(room, popupWindow, view2);
            }
        });
        popupWindow.showAtLocation(this.itemView, 51, iArr[0], iArr[1] + max);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, PopupWindow popupWindow, View view) {
        a(room, this.d.a());
        popupWindow.dismiss();
    }

    private void a(final Room room, String str) {
        String str2;
        com.bytedance.android.livesdk.feed.k_.f fVar;
        Observable<DislikeResult> a = this.b.a(room.getId(), room.getOwnerUserId(), room.getRequestId(), str, k(), g());
        if (a != null) {
            a(a.observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$Suh4RsytDOgWD4oycK2fudZXcH8
                public final void accept(Object obj) {
                    a.this.a(room, (DislikeResult) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$a$P6D3tpEFHwj1AntiYTj4buUXNjw
                public final void accept(Object obj) {
                    a.this.a((Throwable) obj);
                }
            }));
        }
        String a2 = this.d.a();
        if (a2.contains("live") && (fVar = this.g) != null) {
            a2 = fVar.f();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", k());
        hashMap.put("enter_method", g());
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        hashMap.put("anchor_id", room.getOwnerUserId());
        hashMap.put("request_id", room.getRequestId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        hashMap.put("event_belong", "live_interact");
        hashMap.put("event_page", "live");
        hashMap.put("event_type", "core");
        hashMap.put("event_module", a2);
        com.bytedance.android.livesdk.feed.log.b.a().a("live_dislike", hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("enter_from_merge", k());
        hashMap2.put("enter_method", g());
        if (m().getOwner() != null) {
            str2 = m().getOwner().getId() + "";
        } else {
            str2 = "";
        }
        hashMap2.put("anchor_id", str2);
        hashMap2.put(DefaultLivePlayerActivity.ROOM_ID, m().getRoomId() + "");
        hashMap2.put("request_id", m().getRequestId() + "");
        hashMap2.put("action_type", "click");
        hashMap2.put(DefaultLivePlayerActivity.LOG_PB, m().getLog_pb());
        hashMap2.put("room_in_or_out", "out");
        hashMap2.put("is_ad", "no_ad");
        if (room.extra != null && room.extra.xiguaUid != 0) {
            hashMap2.put("xg_uid", String.valueOf(room.extra.xiguaUid));
        }
        if (room.appId != 0) {
            hashMap2.put("anchor_aid", String.valueOf(room.appId));
        }
        hashMap2.put("to_user_id", m().getOwnerUserId());
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_dislike", hashMap2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, DislikeResult dislikeResult) throws Exception {
        this.c.b(this.d, String.valueOf(room.getId()));
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike_video_success, "string", "ttlive_feed_dislike_video_success"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
    }

    public String k() {
        return com.bytedance.android.live.m.e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getEnterFromMerge() : "drawer_null";
    }
}
