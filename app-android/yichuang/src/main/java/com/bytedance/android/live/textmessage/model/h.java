package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.ae;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DiggTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends b<ae> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public h(ae aeVar, MessageSceneType messageSceneType) {
        super(aeVar, messageSceneType);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return z.b(((ae) ZeusTransformUtils.preCheckCast(this.b, ae.class, "com.byted.broadcast.lite")).a(), " ", k(), a(b.c.NORMAL), b(b.c.NORMAL), false, (z() || !w_()) ? null : A());
    }

    private String k() {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null && currentRoom.getOwner() != null && TextUtils.equals(currentRoom.getOwner().getId(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            return ((ae) ZeusTransformUtils.preCheckCast(this.b, ae.class, "com.byted.broadcast.lite")).b();
        }
        return ((ae) ZeusTransformUtils.preCheckCast(this.b, ae.class, "com.byted.broadcast.lite")).c();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((ae) ZeusTransformUtils.preCheckCast(this.b, ae.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean w_() {
        return MessageStyleFormatter.e();
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.INTERACT, z()).getA();
        }
        if (cVar == b.c.NORMAL || cVar == b.c.GAME) {
            return z.a(TextMessageConfig.a.a(this.e));
        }
        return z.a(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_control, "color", "ttlive_core_hs_control"));
    }

    private int b(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.INTERACT, z()).getB();
        }
        if (cVar == b.c.NORMAL) {
            return z.a(ZeusTransformUtils.mapRes(R.color.ttlive_hs_s41, "color", "ttlive_hs_s41"));
        }
        return z.a(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white"));
    }
}
