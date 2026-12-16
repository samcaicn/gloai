package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.event.ao;
import com.bytedance.android.livesdk.chatroom.textmessage.a;
import com.bytedance.android.livesdk.message.model.cm;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LuckyBoxActionTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class p extends a<cm> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public ImageModel k() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a, com.bytedance.android.livesdk.chatroom.textmessage.b
    public String m() {
        return "#fe2c55";
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public boolean n() {
        return true;
    }

    public p(cm cmVar) {
        super(cmVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        String a;
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        String str = "";
        String id = Room.isValid(currentRoom) ? currentRoom.getOwner().getId() : "";
        if (((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).a == null) {
            str = null;
        } else if (TextUtils.equals(((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).a.getId(), id)) {
            str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor, "string", "ttlive_anchor"));
        } else {
            String nickName = ((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).a.getNickName();
            if (nickName != null) {
                str = nickName;
            }
        }
        int i = ((cm) ZeusTransformUtils.preCheckCast(t(), cm.class, "com.byted.broadcast.lite")).g;
        int a2 = ((int) ((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).a()) / 1000;
        String D = D();
        if (((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).x || a2 <= 0) {
            a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_red_envelope_text_message_real_time_v2, "string", "ttlive_red_envelope_text_message_real_time_v2"), new Object[]{str, Integer.valueOf(i), D, ((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).f});
        } else if (a2 < 60) {
            a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_red_envelope_text_message_delay_s_v2, "string", "ttlive_red_envelope_text_message_delay_s_v2"), new Object[]{str, Integer.valueOf(i), D, ((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).f, Integer.valueOf(a2)});
        } else {
            a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_red_envelope_text_message_delay_v2, "string", "ttlive_red_envelope_text_message_delay_v2"), new Object[]{str, Integer.valueOf(i), D, ((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).f, Integer.valueOf(a2 / 60)});
        }
        h.a().a("livesdk_packetcommentarea_show", new Object[0]);
        return new SpannableString(a);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a, com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((cm) ZeusTransformUtils.preCheckCast(this.b, cm.class, "com.byted.broadcast.lite")).a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public int l() {
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_red_envelope_text_message_v2, "drawable", "ttlive_ic_red_envelope_text_message_v2");
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public void a(Context context, Room room) {
        ao aoVar = new ao(1);
        aoVar.b = t();
        com.bytedance.android.livesdk.ak.a.a().a(aoVar);
    }

    private String D() {
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_red_envelope_text_coin_mark_default, "string", "ttlive_red_envelope_text_coin_mark_default"));
    }
}
