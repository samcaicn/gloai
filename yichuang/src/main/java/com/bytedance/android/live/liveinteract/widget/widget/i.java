package com.bytedance.android.live.liveinteract.widget.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LinkFollowGuideDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i extends com.bytedance.android.livesdk.common.c {
    private TextView a;
    private TextView b;
    private TextView c;
    private HSImageView d;
    private RoomContext e;
    private final Room f;
    private final LifecycleOwner g;
    private final com.bytedance.android.live.liveinteract.api.j h;
    private boolean i;
    private final boolean j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i(android.content.Context r3, com.bytedance.android.livesdk.chatroom.RoomContext r4, androidx.lifecycle.LifecycleOwner r5, boolean r6, com.bytedance.android.live.liveinteract.api.j r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            java.lang.Class<com.bytedance.android.live.liveinteract.api.j> r0 = com.bytedance.android.live.liveinteract.api.j.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.android.live.liveinteract.api.j r7 = (com.bytedance.android.live.liveinteract.api.j) r7
            r0 = 1
            r2.<init>(r3, r0)
            r3 = 0
            r2.i = r3
            r2.e = r4
            com.bytedance.live.datacontext.IMutableNonNull r3 = r4.a()
            java.lang.Object r3 = r3.a()
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r4 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r3
            r2.f = r3
            r2.g = r5
            r2.h = r7
            r2.j = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.i.<init>(android.content.Context, com.bytedance.android.livesdk.chatroom.RoomContext, androidx.lifecycle.LifecycleOwner, boolean, com.bytedance.android.live.liveinteract.api.j):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        FrameLayout frameLayout = new FrameLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.widget.widget.-$$Lambda$i$CVA4GigERB8m2Gg5VjVNaNv8w2o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.b(view);
            }
        });
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_link_follow_guide, "layout", "ttlive_dialog_link_follow_guide"), frameLayout, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        this.a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_follow, "id", "btn_follow")), TextView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_follow_hint, "id", "tv_follow_hint")), TextView.class, "com.byted.broadcast.lite");
        setContentView(inflate);
        a(this.f);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (this.j) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_link_addsong_follow_guide_dismiss_toast, "string", "ttlive_link_addsong_follow_guide_dismiss_toast"));
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_link_follow_guide_dismiss_toast, "string", "ttlive_link_follow_guide_dismiss_toast"));
        }
        dismiss();
    }

    private void a(Room room) {
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, room.getOwner().getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"), an.b(ZeusTransformUtils.mapRes(R.color.commonui_white, "color", "commonui_white")), bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2.0f), null);
        this.a.setText(room.author().getNickName());
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.widget.widget.-$$Lambda$i$kl0mvSjglXJo9HLoF4FsIK_FxOI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.a(view);
            }
        });
        if (this.j) {
            this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_link_ktv_follow_guide_hint, "string", "ttlive_link_ktv_follow_guide_hint"));
            this.b.setText(ZeusTransformUtils.mapRes(R.string.ttlive_link_ktv_follow_guide_btn_text, "string", "ttlive_link_ktv_follow_guide_btn_text"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        b();
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("live").setFromType(1).build()).subscribe(new com.bytedance.android.livesdk.user.g());
            return;
        }
        ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.n().a(this.f.author().getId()), b.a.class, "com.byted.broadcast.lite")).c(this.f.getRequestId()), b.b.class, "com.byted.broadcast.lite")).d("live_detail"), b.b.class, "com.byted.broadcast.lite")).e("live"), b.b.class, "com.byted.broadcast.lite")).a(this.f.getId()), b.b.class, "com.byted.broadcast.lite")).c()).compose(com.bytedance.android.live.core.rxutils.j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.g)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.widget.widget.-$$Lambda$i$mQenMQpkCEHxWyUNJa0C-Rd2_Tw
            public final void accept(Object obj) {
                i.this.a((FollowPair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.widget.widget.-$$Lambda$i$CfcPY1zYU1ai8to74eL99XOrgpo
            public final void accept(Object obj) {
                com.bytedance.android.live.core.b.a.b("ttlive_link", (Throwable) obj);
            }
        });
        c();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FollowPair followPair) throws Exception {
        if (this.h != null) {
            com.bytedance.android.live.core.b.a.e("ttlive_link", "follow success");
            this.h.onFollowSuccess();
        }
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
        if (this.i) {
            super.dismiss();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i = false;
        this.e = null;
    }

    private void a() {
        HashMap hashMap = new HashMap();
        TalkRoomLogUtils.a(hashMap, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_link_guide_show", hashMap, new Object[]{Room.class, s.class});
    }

    private void b() {
        HashMap hashMap = new HashMap();
        TalkRoomLogUtils.a(hashMap, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_link_guide_click", hashMap, new Object[]{Room.class, s.class});
    }

    private void c() {
        HashMap hashMap = new HashMap();
        hashMap.put("follow_source", "fans_link");
        hashMap.put("scene_id", String.valueOf(1003));
        hashMap.put("request_page", "follow_card");
        hashMap.put("request_id", this.f.getRequestId());
        hashMap.put("to_user_id", String.valueOf(this.f.author().getId()));
        hashMap.put("anchor_id", String.valueOf(this.f.author().getId()));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.f.getId()));
        if (this.f.extra != null && this.f.extra.xiguaUid != 0) {
            hashMap.put("xg_uid", String.valueOf(this.f.extra.xiguaUid));
        }
        TalkRoomLogUtils.b(hashMap);
        hashMap.putAll(ar.a.a(this.f));
        a(hashMap, "enter_from_merge", "enter_method", "action_type");
        hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("popup_reason", "");
        hashMap.put("connection_type", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType());
        com.bytedance.android.livesdk.log.h.a().a("livesdk_follow", hashMap, new Object[]{Room.class, s.class, com.bytedance.android.livesdk.log.model.LiveShareLog.class, u.class, com.bytedance.android.livesdk.log.model.j.a(), com.bytedance.android.livesdk.u.c.m.class});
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
}
