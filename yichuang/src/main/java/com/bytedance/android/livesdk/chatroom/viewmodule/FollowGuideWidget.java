package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.barrage.IBarrageService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.message.model.ap;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FollowGuideWidget extends RoomWidget implements View.OnClickListener {
    private boolean a;
    private Room b;
    private a c;
    private View d;
    private TextView e;
    private TextView f;
    private TextView g;
    private TextView h;
    private HSImageView i;
    private String j;
    private View.OnAttachStateChangeListener k = new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.FollowGuideWidget.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
        }
    };

    public FollowGuideWidget(boolean z) {
        this.a = true;
        this.a = z;
    }

    public void onCreate() {
        super.onCreate();
        a();
        b();
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void a(Room room, ap apVar, final com.bytedance.ies.sdk.widgets.a aVar) {
        if (room == null || !isViewValid()) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            return;
        }
        if (((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).getDigging()) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            return;
        }
        RoomContext roomContext = getDataContext();
        if (roomContext != null && ((Boolean) ZeusTransformUtils.preCheckCast(roomContext.v().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.live.core.b.a.c("follow_guide", "intercept since hasShownLinkFollowGuide");
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            return;
        }
        this.b = room;
        String a2 = apVar.a();
        long followStatus = room.getOwner().getFollowInfo().getFollowStatus();
        if (TextUtils.isEmpty(a2) || followStatus == 1 || followStatus == 2) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            return;
        }
        a(room, apVar);
        this.j = apVar.c();
        if (this.c.getWindow() != null) {
            this.c.getWindow().setDimAmount(0.0f);
        }
        this.c.show();
        com.bytedance.android.livesdk.c.a().b();
        this.c.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$FollowGuideWidget$0zNjgtxi6-f9ieP0BdpUzlbc79k
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                FollowGuideWidget.a(aVar, dialogInterface);
            }
        });
        if (apVar.a > 0) {
            this.d.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$FollowGuideWidget$eNv9Kfh-toiat-Pp-_tyk-8pPSw
                @Override // java.lang.Runnable
                public final void run() {
                    FollowGuideWidget.this.e();
                }
            }, apVar.a);
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.ies.sdk.widgets.a aVar, DialogInterface dialogInterface) {
        com.bytedance.android.livesdk.c.a().c();
        aVar.a("cmd_start_count_authorization", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (this.c != null && isViewValid()) {
            this.c.dismiss();
        } else {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
        }
    }

    private void a() {
        if (this.d != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.context);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$FollowGuideWidget$UcLUAVc8uW9R73KGaqcVDXEuwa8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FollowGuideWidget.this.a(view);
            }
        });
        View inflate = ZeusTransformUtils.inflate(this.context, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_follow_guide, "layout", "ttlive_dialog_follow_guide"), frameLayout, "com.byted.broadcast.lite");
        this.d = inflate;
        inflate.removeOnAttachStateChangeListener(this.k);
        this.d.addOnAttachStateChangeListener(this.k);
        this.i = (HSImageView) ZeusTransformUtils.preCheckCast(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.tv_follow_hint, "id", "tv_follow_hint")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.tv_hour_rank_info, "id", "tv_hour_rank_info")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.btn_follow, "id", "btn_follow")), TextView.class, "com.byted.broadcast.lite");
        this.c = new a(this.context, this.a, frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.c.dismiss();
    }

    private void b() {
        this.g.setOnClickListener(this);
    }

    private void a(Room room, ap apVar) {
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.i, apVar.b() == null ? room.getOwner().getAvatarThumbByRoomAuth(room.mRoomAuthStatus) : apVar.b(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"), an.b(ZeusTransformUtils.mapRes(R.color.commonui_white, "color", "commonui_white")), bs.b(this.context, 2.0f), null);
        this.e.setText(room.getOwner().getNickNameByRoomAuth(room.mRoomAuthStatus));
        if (TextUtils.isEmpty(apVar.e)) {
            this.f.setVisibility(8);
        } else {
            this.f.setText(apVar.e);
            this.f.setVisibility(0);
        }
        this.h.setText(apVar.a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.b == null || this.context == null) {
            this.c.dismiss();
            return;
        }
        if (view.equals(this.g)) {
            if (!TTLiveSDKContext.getHostService().g().d()) {
                TTLiveSDKContext.getHostService().g().a(this.context, LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(1).build()).subscribe(new com.bytedance.android.livesdk.user.g());
                return;
            }
            ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite")).makeFollowByRoom(this.context, this.b, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$FollowGuideWidget$FOGum2Ir-F91PwE_ixMxFhhUtcE
                public final Object invoke(Object obj) {
                    com.bytedance.android.livesdk.user.b a2;
                    a2 = FollowGuideWidget.this.a((Boolean) obj);
                    return a2;
                }
            }).subscribe();
            d();
            this.c.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.livesdk.user.b a(Boolean bool) {
        return ((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.n().a(this.b.author().getId()), b.a.class, "com.byted.broadcast.lite")).c(this.b.getRequestId()), b.b.class, "com.byted.broadcast.lite")).d("live_detail"), b.b.class, "com.byted.broadcast.lite")).e("live"), b.b.class, "com.byted.broadcast.lite")).a(this.b.getId()), b.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), b.b.class, "com.byted.broadcast.lite")).c();
    }

    private void c() {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.b.getId()));
        hashMap.put("anchor_id", this.b.author().getId());
        hashMap.put("request_id", this.b.getRequestId());
        hashMap.put("popup_reason", this.j);
        if (this.b.extra != null && this.b.extra.xiguaUid != 0) {
            hashMap.put("xg_uid", String.valueOf(this.b.extra.xiguaUid));
        }
        if (this.b.appId != 0) {
            hashMap.put("anchor_aid", String.valueOf(this.b.appId));
        }
        a(hashMap, "enter_from_merge", "enter_method");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_follow_card_show", hashMap, new Object[0]);
    }

    private void d() {
        HashMap hashMap = new HashMap();
        hashMap.put("scene_id", String.valueOf(1003));
        hashMap.put("request_page", "follow_card");
        hashMap.put("request_id", this.b.getRequestId());
        hashMap.put("to_user_id", this.b.author().getId());
        hashMap.put("anchor_id", this.b.author().getId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.b.getId()));
        if (this.b != null) {
            hashMap.put("live_type", ar.a.a(this.b.getStreamType()));
        }
        hashMap.putAll(ar.a.a(this.b));
        a(hashMap, "enter_from_merge", "enter_method", "action_type");
        hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("popup_reason", this.j);
        hashMap.put("from_room_id", l.-CC.a("from_room_id", com.bytedance.android.livesdk.log.h.a().a(s.class)));
        if (this.b.extra != null && this.b.extra.xiguaUid != 0) {
            hashMap.put("xg_uid", String.valueOf(this.b.extra.xiguaUid));
        }
        if (this.b.appId != 0) {
            hashMap.put("anchor_aid", String.valueOf(this.b.appId));
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_follow", hashMap, new Object[]{p.class, u.class, com.bytedance.android.livesdk.log.model.j.a()});
    }

    private void a(Map<String, String> map, String... strArr) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        t tVar = (t) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.log.h.a().a(s.class), t.class, "com.byted.broadcast.lite");
        if (tVar == null || strArr == null || strArr.length < 1) {
            return;
        }
        for (String str : strArr) {
            if (tVar.a().containsKey(str)) {
                map2.put(str, tVar.a().get(str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends com.bytedance.android.livesdk.common.c {
        private View a;
        private boolean b;

        public a(Context context, boolean z, View view) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), z);
            this.b = false;
            this.a = view;
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(this.a);
            setCanceledOnTouchOutside(true);
        }

        @Override // com.bytedance.android.livesdk.common.c, android.app.Dialog
        public void onStart() {
            super.onStart();
            if (getWindow() != null) {
                getWindow().setLayout(-1, -1);
            }
        }

        @Override // com.bytedance.android.livesdk.common.c, android.app.Dialog
        public void show() {
            if ((ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class) && ((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).isFinishing()) || isShowing()) {
                return;
            }
            super.show();
        }

        @Override // com.bytedance.android.livesdk.common.c, android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            if (this.b) {
                super.dismiss();
            }
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.b = true;
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.b = false;
        }
    }
}
