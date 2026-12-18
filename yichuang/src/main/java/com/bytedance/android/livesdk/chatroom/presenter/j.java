package com.bytedance.android.livesdk.chatroom.presenter;

import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MessagePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j implements com.ss.ugc.live.b.a.c_.g {
    private com.bytedance.android.livesdk.chatroom.view.b a;

    public void a(com.bytedance.android.livesdk.chatroom.view.b bVar) {
        this.a = (com.bytedance.android.livesdk.chatroom.view.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.chatroom.view.b.class, "com.byted.broadcast.lite");
        com.ss.ugc.live.b.a.c_.d a = ba.a();
        if (a != null) {
            a.a(MessageType.MEMBER.getIntType(), this);
            a.a(MessageType.ROOM_NOTIFY.getIntType(), this);
            a.a(MessageType.REMIND.getIntType(), this);
            a.a(MessageType.COMMON_TOAST.getIntType(), this);
            a.a(MessageType.FOLLOW_GUIDE.getIntType(), this);
            a.a(MessageType.GUIDE_MESSAGE.getIntType(), this);
            a.a(MessageType.COMMON_GUIDE.getIntType(), this);
            a.a(MessageType.DOU_PLUS_MESSAGE.getIntType(), this);
            a.a(MessageType.ROOM_HOTSPOT_MESSAGE.getIntType(), this);
            a.a(MessageType.LIVE_ECOM_MESSAGE.getIntType(), this);
            a.a(MessageType.CEREMONY_MESSAGE.getIntType(), this);
            a.a(MessageType.RECOMMEND_USER_MESSAGE.getIntType(), this);
            a.a(MessageType.ROOM_AUTH_MESSAGE.getIntType(), this);
            a.a(MessageType.AUTH_NOTIFY_MESSAGE.getIntType(), this);
            a.a(MessageType.COVER_MESSAGE.getIntType(), this);
            a.a(MessageType.ROOM.getIntType(), this);
            a.a(MessageType.USER_SEQ.getIntType(), this);
            a.a(MessageType.STREAM_CONTROL_MESSAGE.getIntType(), this);
            a.a(MessageType.PULL_STREAM_UPDATE.getIntType(), this);
            a.a(MessageType.COMMON_TOAST.getIntType(), this);
            a.a(MessageType.TRACK_REPORT_MESSAGE.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.view.b bVar3 = this.a;
        if (bVar3 != null) {
            bVar3.a((com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite"));
        }
    }

    public void a() {
        if (ba.a() != null) {
            ba.a().a(this);
        }
        this.a = null;
    }
}
