package com.bytedance.android.livesdk.microom;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.jsbridge.event.x;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.c;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.c.j;
import com.bytedance.android.livesdk.u.c.m;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.c.u;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.u.l;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdk.utils.r;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MicRoomAnchorInfoWidget extends LiveRecyclableWidget implements Observer<d>, WeakHandler.IHandler {
    private static final String a = MicRoomChannelInfoWidget.class.getName();
    private f c;
    private Room d;
    private boolean e;
    private String f;
    private View g;
    private View h;
    private View i;
    private View j;
    private View k;
    private View l;
    private ProgressBar m;
    private VHeadView n;
    private TextView o;
    private FragmentActivity p;
    private WeakHandler q;
    private User r;
    private boolean s;
    private User v;
    private final CompositeDisposable b = new CompositeDisposable();
    private boolean t = true;
    private boolean u = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public void handleMsg(Message message) {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -1741164106:
                if (a2.equals("data_user_in_room")) {
                    c = 0;
                    break;
                }
                break;
            case 294674590:
                if (a2.equals("data_keyboard_status_douyin")) {
                    c = 1;
                    break;
                }
                break;
            case 506917167:
                if (a2.equals("data_login_event")) {
                    c = 2;
                    break;
                }
                break;
            case 1060055221:
                if (a2.equals("data_keyboard_status")) {
                    c = 3;
                    break;
                }
                break;
            case 2143307222:
                if (a2.equals("cmd_wanna_follow_anchor")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                Object b = dVar.b();
                if (ZeusTransformUtils.instanceOf(b, User.class)) {
                    this.r = (User) ZeusTransformUtils.preCheckCast(b, User.class, "com.byted.broadcast.lite");
                }
                if (!ZeusTransformUtils.instanceOf(b, User.class) || this.e) {
                    return;
                }
                this.s = (this.r.getFansClub() == null || this.r.getFansClub().getData() == null || this.r.getFansClub().getData().anchorId != this.v.getId()) ? false : true;
                return;
            case 1:
                UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                return;
            case 2:
                if (((ab) ZeusTransformUtils.preCheckCast(dVar.b(), ab.class, "com.byted.broadcast.lite")).a) {
                    ((ac) ZeusTransformUtils.preCheckCast(TTLiveSDKContext.getHostService().g().b(this.v.getId()).observeOn(AndroidSchedulers.mainThread()).map(new Function() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$zpLaaspU8MctvqJSzyH_FxL-MQE
                        public final Object apply(Object obj) {
                            User a3;
                            a3 = MicRoomAnchorInfoWidget.a((b) obj);
                            return a3;
                        }
                    }).as(autoDispose()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$tSKvp7yV88OuBbhZZ3xo9ZUny_c
                        public final void accept(Object obj) {
                            MicRoomAnchorInfoWidget.this.b((User) obj);
                        }
                    }, new Consumer() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$ZhLmMszDTIzA339_4tk_mlCbUPo
                        public final void accept(Object obj) {
                            MicRoomAnchorInfoWidget.a((Throwable) obj);
                        }
                    });
                    return;
                }
                return;
            case 3:
                this.g.setVisibility(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                return;
            case 4:
                if (this.k.getVisibility() == 0) {
                    b();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ User a(b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(User user) throws Exception {
        if (isViewValid()) {
            User from = User.from(user);
            this.v.setFollowInfo(from.getFollowInfo());
            if (from.isFollowing()) {
                this.j.setVisibility(8);
                Room room = this.d;
                if (room == null || room.officialChannelInfo == null || this.d.officialChannelInfo.backupRoomId == this.d.getId()) {
                    return;
                }
                this.l.setVisibility(0);
                return;
            }
            if (this.u) {
                b();
                return;
            }
            a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f));
            b(0);
            this.m.setVisibility(8);
            this.o.setVisibility(0);
            this.j.setVisibility(0);
            this.l.setVisibility(8);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_mic_room_anchor, "layout", "ttlive_mic_room_anchor");
    }

    public void a(Object... objArr) {
        this.g = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_info_container, "id", "anchor_info_container"));
        this.h = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_info_container, "id", "anchor_info_container"));
        this.i = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.name_layout, "id", "name_layout"));
        this.j = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.follow_layout, "id", "follow_layout"));
        this.k = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow"));
        this.m = (ProgressBar) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.follow_progress, "id", "follow_progress")), ProgressBar.class, "com.byted.broadcast.lite");
        this.l = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans, "id", "fans"));
        this.n = (VHeadView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), VHeadView.class, "com.byted.broadcast.lite");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        if (UIUtils.getScreenWidth(this.context) < 500) {
            this.o.setMaxWidth(100);
        }
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$z9-pZAjgl4RMEyHw3kECJ_XATio
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MicRoomAnchorInfoWidget.this.c(view);
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$J8FbsbylkOQUUwaixsu1mte5fTE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MicRoomAnchorInfoWidget.this.b(view);
            }
        });
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$gDPOxtc125G5_wUvA6Upf2rbYIM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MicRoomAnchorInfoWidget.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a("fans_club_button");
        h.a().a("livesdk_fans_club_audience_open", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        d();
    }

    public void b(Object... objArr) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.d = room;
        if (room == null) {
            return;
        }
        this.v = room.getOwner();
        if (this.d.hasMicRoomField() && this.d.officialChannelInfo != null && this.d.officialChannelInfo.backupRoomId == this.d.getId() && this.d.officialChannelInfo.livingUser != null) {
            this.v = this.d.officialChannelInfo.livingUser;
        }
        this.dataCenter.b("data_anchor_ticket_count", this).b("data_current_room_ticket_count", this).b("data_login_event", this).b("data_keyboard_status", this).b("data_keyboard_status_douyin", this).a("data_user_in_room", this).a("cmd_dismiss_dialog_end", this).a("data_xt_followed_change", this).a("cmd_wanna_follow_anchor", this);
        this.e = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.t = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        c();
    }

    private void c() {
        this.f = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
        this.c = (f) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_center"), f.class, "com.byted.broadcast.lite");
        this.p = (FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite");
        this.l.setVisibility(8);
        this.j.setVisibility(0);
        this.m.setVisibility(8);
        if (!this.e) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("anchor_id", this.d.getOwnerUserId() + "");
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, this.d.getIdStr());
                hashMap.put("rank_type", new String[]{"money", "fans", "nothing", "room_money"}[3]);
                TTLiveSDKContext.getHostService().d().logV3("livesdk_live_room_info", hashMap);
            } catch (Exception e) {
                Logger.throwException(e);
            }
        }
        if (this.e) {
            a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f));
            this.j.setVisibility(8);
            a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f));
        }
        if (!this.e) {
            this.b.add(this.c.c(this.v.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$qDlKF3mS9MSXaUZJTuYcJGCtKG8
                public final void accept(Object obj) {
                    MicRoomAnchorInfoWidget.this.a((FollowPair) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                public final void accept(Object obj) {
                    ((Throwable) obj).printStackTrace();
                }
            }));
            this.b.add(((y) ZeusTransformUtils.preCheckCast(a.a().a(x.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomAnchorInfoWidget$gA64bQYcNTlt7xTIkyXQSlURzcw
                public final void accept(Object obj) {
                    MicRoomAnchorInfoWidget.this.a((x) obj);
                }
            }));
        }
        e();
        this.q = new WeakHandler(this.context.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(x xVar) throws Exception {
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).insertFakeFanClubPushMessage(this.d.getId(), xVar.a(), TextUtils.isEmpty(xVar.b()) ? "join_fans_club" : xVar.b());
    }

    private void a(int i) {
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class)) {
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin = i;
            this.i.setLayoutParams(layoutParams);
        }
    }

    public void a_() {
        this.b.clear();
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
        this.u = false;
        WeakHandler weakHandler = this.q;
        if (weakHandler != null) {
            weakHandler.removeCallbacksAndMessages((Object) null);
        }
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).setLiveContext((Context) null);
        try {
            VHeadView vHeadView = this.n;
            if (vHeadView != null) {
                vHeadView.setImageDrawable((Drawable) null);
                this.n.setBackgroundDrawable((Drawable) null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b() {
        if (isViewValid()) {
            String str = "live";
            if (!TTLiveSDKContext.getHostService().g().d()) {
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", "live_detail");
                bundle.putString("action_type", "follow");
                bundle.putString("source", "live");
                bundle.putString("v1_source", "follow");
                this.u = true;
                TTLiveSDKContext.getHostService().g().a(this.context, LoginParams.a().setMsg(c.a()).setImageUrl(c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("live").setFromType(1).build()).subscribe(new g());
                return;
            }
            if (this.p != null) {
                TTLiveSDKContext.getHostService().c().checkAndShowGuide(this.p, "live", ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_push_dialog_tips_live, "string", "ttlive_push_dialog_tips_live")));
            }
            User user = this.v;
            if (r.b(this.dataCenter) && this.d.author() != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("anchor_id", String.valueOf(this.d.author().getId()));
                    jSONObject.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId()));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).logEvent(true, "live_ad", "follow", l.a.a().a(jSONObject).a(r.c(this.dataCenter)).b());
                if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.d.getId()))) {
                    ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).logEvent(true, "draw_ad", "click", l.a.a().a(jSONObject).a(r.c(this.dataCenter)).b());
                }
            }
            if (r.d(this.dataCenter) && this.d.author() != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("anchor_id", String.valueOf(this.d.author().getId()));
                    jSONObject2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId()));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).logEvent(true, "live_ad", "follow", l.a.a().a(jSONObject2).a(r.f(this.dataCenter)).b());
                if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.d.getId()))) {
                    ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).logEvent(true, "draw_ad", "click", l.a.a().a(jSONObject2).a(r.f(this.dataCenter)).b());
                }
            }
            TTLiveSDKContext.getHostService().g().a(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.o().a(user.getId()), b.a.class, "com.byted.broadcast.lite")).c(this.d.getRequestId()), e.b.class, "com.byted.broadcast.lite")).d(this.f), e.b.class, "com.byted.broadcast.lite")).e("live"), e.b.class, "com.byted.broadcast.lite")).a(this.d.getId()), e.b.class, "com.byted.broadcast.lite")).a(this.p), e.b.class, "com.byted.broadcast.lite")).f("live_detail"), e.b.class, "com.byted.broadcast.lite")).g("follow"), e.b.class, "com.byted.broadcast.lite")).d()).observeOn(AndroidSchedulers.mainThread()).compose(getAutoUnbindTransformer()).subscribe(new io.reactivex.Observer<FollowPair>() { // from class: com.bytedance.android.livesdk.microom.MicRoomAnchorInfoWidget.1
                public void onComplete() {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public /* synthetic */ void onNext(Object obj) {
                    a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
                }

                public void a(FollowPair followPair) {
                    MicRoomAnchorInfoWidget.this.a(followPair);
                }

                public void onError(Throwable th) {
                    if (MicRoomAnchorInfoWidget.this.isViewValid()) {
                        MicRoomAnchorInfoWidget.this.b(0);
                        MicRoomAnchorInfoWidget.this.m.setVisibility(8);
                        o.a(MicRoomAnchorInfoWidget.this.context, th);
                    }
                }
            });
            b(8);
            this.m.setVisibility(0);
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("growth_deepevent", String.valueOf(1));
                hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.putAll(ar.a.a(this.d));
                hashMap.put("live_type", ar.a.a(this.d.getStreamType()));
                IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
                String b = TTLiveSDKContext.getHostService().g().b();
                boolean z = iMicRoomService != null && iMicRoomService.isMicRoom(this.d);
                boolean z2 = iMicRoomService != null && z && iMicRoomService.isLoyalAudience();
                if (z && ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isMicRoomHost(b)) {
                    str = "carousel_host_c_anchor";
                } else if (z2) {
                    str = "loyal_audience_c_anchor";
                } else if (z) {
                    str = "carousel_audience_c_anchor";
                }
                hashMap.put("action_page", "carousel_room");
                h.a().a("livesdk_follow", hashMap, new Object[]{new com.bytedance.android.livesdk.u.c.e(str, user.getId()), new s().b("live_interact").a("live_detail"), Room.class, u.class, j.a(), m.class});
            } catch (Exception e3) {
                Logger.e(a, e3.toString());
            }
        }
    }

    private void d() {
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.v.getId());
        userProfileEvent.mSource = UserProfileEvent.SOURCE_ANCHOR_AVATAR;
        userProfileEvent.setClickUserPosition(UserProfileEvent.POSITION_OPEN_TOP_LEFT_ANCHOR);
        userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_ANCHOR);
        a.a().a(userProfileEvent);
    }

    private void e() {
        if (isViewValid()) {
            User user = this.v;
            a(user);
            if (user != null) {
                this.n.setVAble(false);
                com.bytedance.android.livesdk.chatroom.utils.l.b(this.n, user.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                this.o.setText(user.getRealNickName());
                if (user.isFollowing()) {
                    this.j.setVisibility(8);
                    Room room = this.d;
                    if (room != null && room.officialChannelInfo != null && this.d.officialChannelInfo.backupRoomId != this.d.getId()) {
                        this.l.setVisibility(0);
                    }
                    a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f));
                }
                if (TTLiveSDKContext.getHostService().g().b() == user.getId()) {
                    this.j.setVisibility(8);
                }
            }
        }
    }

    private void a(User user) {
        String str;
        if (user != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("{\"uri\":");
            sb.append("\"");
            sb.append(user.getAvatarThumb() != null ? user.getAvatarThumb().toString() : "");
            sb.append("\"");
            sb.append(",");
            sb.append("\"anchor_id\":");
            sb.append("\"");
            sb.append(String.valueOf(user.getId()));
            sb.append("\"");
            sb.append(",");
            sb.append("\"name\":");
            sb.append("\"");
            sb.append(user.getNickName());
            sb.append("\"}");
            str = sb.toString();
        } else {
            str = "null";
        }
        com.bytedance.android.live.core.b.a.e("updateUserInfo", str);
    }

    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        super.onPause();
        if (com.bytedance.android.livesdk.floatwindow.g.b("msg_view") != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FollowPair followPair) {
        if (isViewValid()) {
            this.v.setFollowStatus(followPair.getFollowStatus());
            if (followPair.getFollowStatus() == 0) {
                this.j.setVisibility(0);
                this.l.setVisibility(8);
                return;
            }
            b(0);
            this.m.setVisibility(8);
            this.j.setVisibility(8);
            Room room = this.d;
            if (room != null && room.officialChannelInfo != null && this.d.officialChannelInfo.backupRoomId != this.d.getId()) {
                this.l.setVisibility(0);
            }
            a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        UIUtils.setViewVisibility(this.k, i);
    }

    private void a(String str) {
        String str2;
        if (this.d == null || this.dataCenter == null) {
            return;
        }
        String id = this.v.getId();
        if (this.d.officialChannelInfo != null && this.d.officialChannelInfo.livingUser != null && this.d.officialChannelInfo.backupRoomId == this.d.getId()) {
            id = this.d.officialChannelInfo.livingUser.getId();
        }
        String str3 = id;
        if (this.e) {
            str2 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_anchor_url", LiveSettingKeys.LIVE_FANS_GROUP_ANCHOR_URL.getValue()), String.class, "com.byted.broadcast.lite");
        } else {
            str2 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_audience_url", LiveSettingKeys.LIVE_FANS_GROUP_URL.getValue()), String.class, "com.byted.broadcast.lite");
        }
        Uri parse = Uri.parse(str2);
        if (r.d(this.dataCenter) || r.b(this.dataCenter)) {
            parse = parse.buildUpon().appendQueryParameter("live_ad", new JSONObject(r.b(this.dataCenter) ? r.c(this.dataCenter) : r.f(this.dataCenter)).toString()).build();
        }
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).showFansEntranceDialogForDH(this.context, parse.toString(), this.d.getId(), str3, this.s, this.t, str, this.f, "top", new HashMap());
        User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
        this.r = user;
        int i = (user == null || user.getFansClub() == null || this.r.getFansClub().getData() == null) ? 0 : this.r.getFansClub().getData().userFansClubStatus;
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", String.valueOf(this.v.getId()));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId()));
        hashMap.put("fans_status", this.e ? "3" : String.valueOf(i));
        h.a().a("livesdk_fans_club_entrance_click", hashMap, new Object[0]);
    }
}
