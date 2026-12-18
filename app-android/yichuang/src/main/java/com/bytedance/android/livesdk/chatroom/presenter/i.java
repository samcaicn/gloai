package com.bytedance.android.livesdk.chatroom.presenter;

import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.er;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.alog.middleware.ALogService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveRoomUserInfoPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i extends n<a> implements com.ss.ugc.live.b.a.c_.g {
    private Room a;
    private com.bytedance.ies.sdk.widgets.a b;
    private boolean e;

    /* compiled from: LiveRoomUserInfoPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void a(int i);

        void a(er erVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public i(Room room, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        this.a = room;
        this.b = aVar;
        this.e = z;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(a aVar) {
        super.a((i) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEBUG_ANCHOR_TAB_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        int a2 = intValue > 0 ? intValue : a(this.a.anchorTabType);
        ALogService.iSafely("UserInfo_Presenter", "filter server anchor tab type; server_value=" + this.a.anchorTabType + ", local_value=" + a2 + ", debug_value=" + intValue);
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(a2);
        } else {
            com.bytedance.android.live.core.b_.a.e("UserInfo_Presenter", "view interface is null");
        }
        if (this.d != null) {
            this.d.a(MessageType.UPDATE_FAN_TICKET_MESSAGE.getIntType(), this);
        }
    }

    private int a(int i) {
        if (i == 4 && this.e) {
            ALogService.wSafely("UserInfo_Presenter", "filter server anchor tab type; current user is anchor, but type is " + i);
            return 1;
        }
        if (com.bytedance.android.livesdk.chatroom.model.b.a.contains(Integer.valueOf(i)) && this.a.mRoomAuthStatus != null && !this.a.mRoomAuthStatus.enableDigg) {
            ALogService.wSafely("UserInfo_Presenter", "filter server anchor tab type; current room does't support dig");
            return c();
        }
        if (i == 0) {
            return a();
        }
        return (i > 6 || i < 0) ? c() : i;
    }

    private int a() {
        return this.e ? 5 : 3;
    }

    private int c() {
        return this.e ? 1 : 2;
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() != null && ((com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite")).getMessageType() == MessageType.UPDATE_FAN_TICKET_MESSAGE) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((er) ZeusTransformUtils.preCheckCast(bVar2, er.class, "com.byted.broadcast.lite"));
        }
    }
}
