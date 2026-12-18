package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.gift.effect.entry.asset.LocalImageProvider;
import com.bytedance.android.livesdk.gift.effect.entry.view.EnterAnimationView;
import com.bytedance.android.livesdk.message.model.ci;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class EnterAnimWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.bytedance.android.live.gift.f, com.ss.ugc.live.b.a.c_.g {
    private EnterAnimationView a;
    private int b;
    private com.bytedance.android.livesdk.gift.effect.entry.a.c c;
    private com.ss.ugc.live.b.a.c_.d d = null;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        switch (a.hashCode()) {
            case -1349952138:
                if (a.equals("data_hiboard_showing")) {
                    c = 0;
                    break;
                }
                break;
            case -970251873:
                if (a.equals("data_member_count")) {
                    c = 1;
                    break;
                }
                break;
            case 294674590:
                if (a.equals("data_keyboard_status_douyin")) {
                    c = 2;
                    break;
                }
                break;
            case 771158242:
                if (a.equals("data_live_ecom_message")) {
                    c = 3;
                    break;
                }
                break;
            case 1060055221:
                if (a.equals("data_keyboard_status")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (dVar.b() != null) {
                    UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                    return;
                }
                return;
            case 1:
                if (isViewValid()) {
                    this.b = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
                    return;
                }
                return;
            case 2:
            case 4:
                if (isViewValid()) {
                    if ((((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || w()) && dVar.b() != null && ZeusTransformUtils.instanceOf(dVar.b(), Boolean.class)) {
                        UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (ZeusTransformUtils.instanceOf(dVar.b(), ci.class)) {
                    a((ci) ZeusTransformUtils.preCheckCast(dVar.b(), ci.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_enter_anim, "layout", "ttlive_widget_enter_anim");
    }

    public void a(Object... objArr) {
        this.c = new com.bytedance.android.livesdk.gift.effect.entry.a.c();
        this.a = (EnterAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_enter, "id", "ttlive_enter")), EnterAnimationView.class, "com.byted.broadcast.lite");
        if (objArr.length > 0 && ZeusTransformUtils.instanceOf(objArr[0], Integer.class)) {
            this.a.setChildMarginBottom(((Integer) ZeusTransformUtils.preCheckCast(objArr[0], Integer.class, "com.byted.broadcast.lite")).intValue());
        }
        this.a.setUserEventListener(this);
    }

    public void b(Object... objArr) {
        this.dataCenter.a("data_live_ecom_message", this);
        this.dataCenter.a("data_hiboard_showing", this);
        this.dataCenter.b("data_keyboard_status", this);
        this.dataCenter.b("data_keyboard_status_douyin", this);
        this.dataCenter.a("data_member_count", this);
        if (this.dataCenter.b("data_message_manager", (Object) null) != null) {
            com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
            this.d = dVar;
            dVar.a(MessageType.ENTER.getIntType(), this);
        }
        if (this.a != null && objArr.length > 0 && ZeusTransformUtils.instanceOf(objArr[0], Integer.class)) {
            this.a.setChildMarginBottom(((Integer) ZeusTransformUtils.preCheckCast(objArr[0], Integer.class, "com.byted.broadcast.lite")).intValue());
        }
        EnterAnimationView enterAnimationView = this.a;
        if (enterAnimationView != null) {
            enterAnimationView.setDataCenter(this.dataCenter);
        }
        b();
    }

    private void b() {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !w()) {
            this.containerView.setVisibility(8);
        } else {
            this.containerView.setVisibility(0);
        }
    }

    private void a(ex exVar) {
        User user;
        if (!w() || exVar == null || !isViewValid() || this.a == null || (user = exVar.a) == null) {
            return;
        }
        if (TextUtils.equals(user.getId(), TTLiveSDKContext.getHostService().g().b()) && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_need_to_filter_self_enter_msg", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        com.bytedance.android.livesdk.gift.effect.entry.e.a a = this.c.a(exVar);
        if (exVar.a() != null) {
            if (a.l()) {
                a(a);
            } else {
                this.a.a(a);
            }
            if (!TextUtils.equals(user.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) || exVar.a() == null || exVar.a().k() == null) {
                return;
            }
            a(exVar.a().k());
        }
    }

    private void a(ci ciVar) {
        if (ciVar == null || !isViewValid() || this.a == null || ciVar.a() != 0 || ciVar.c() <= 0 || TextUtils.isEmpty(ciVar.b())) {
            return;
        }
        this.a.a(ciVar);
    }

    private void a(final com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        ImageModel e = aVar.k().e();
        if (e != null) {
            if (TextUtils.isEmpty(LocalImageProvider.a.a(e))) {
                LocalImageProvider.a.a(e, new LocalImageProvider.c() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.EnterAnimWidget.1
                    @Override // com.bytedance.android.livesdk.gift.effect.entry.asset.LocalImageProvider.c
                    public void b(ImageModel imageModel) {
                    }

                    @Override // com.bytedance.android.livesdk.gift.effect.entry.asset.LocalImageProvider.c
                    public void a(ImageModel imageModel) {
                        if (EnterAnimWidget.this.isViewValid()) {
                            EnterAnimWidget.this.a.a(aVar);
                        }
                    }
                });
            } else {
                this.a.a(aVar);
            }
        }
    }

    public void a_() {
        this.dataCenter.a(this);
        com.ss.ugc.live.b.a.c_.d dVar = this.d;
        if (dVar != null) {
            dVar.a(new com.ss.ugc.live.b.a.c_.g() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$mNRsyPey1KQ461qVRQC6zlGF3HY
                public final void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
                    EnterAnimWidget.this.onMessage(bVar);
                }
            });
        }
    }

    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        super.onPause();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.dataCenter.a("cmd_show_user_profile", new UserProfileEvent(str));
    }

    public void a(u uVar) {
        EnterAnimationView enterAnimationView = this.a;
        if (enterAnimationView != null) {
            enterAnimationView.a();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (((com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite")).getMessageType() == MessageType.ENTER) {
            a((ex) ZeusTransformUtils.preCheckCast(bVar2, ex.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(Map<String, String> map) {
        HashMap hashMap = new HashMap((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(RoomContext.class, RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        Room room = roomContext != null ? (Room) ZeusTransformUtils.preCheckCast(roomContext.a().a(), Room.class, "com.byted.broadcast.lite") : null;
        long id = room == null ? 0L : room.getId();
        String ownerUserId = room == null ? "" : room.getOwnerUserId();
        String requestId = room != null ? room.getRequestId() : "";
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.toString(id));
        hashMap.put("anchor_id", ownerUserId);
        hashMap.put("request_id", requestId);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_enter_effect_show", hashMap, new Object[]{s.class, Room.class});
    }
}
