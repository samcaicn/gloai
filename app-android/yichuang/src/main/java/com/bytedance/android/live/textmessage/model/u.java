package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.dx;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RoomIntroTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class u extends b<dx> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    public u(dx dxVar) {
        super(dxVar, 7);
        b(true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return z.a(((dx) ZeusTransformUtils.preCheckCast(this.b, dx.class, "com.byted.broadcast.lite")).c, a(b.c.NORMAL));
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((dx) ZeusTransformUtils.preCheckCast(this.b, dx.class, "com.byted.broadcast.lite")).a;
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.SYSTEM, z()).getA();
        }
        if (cVar == b.c.NORMAL) {
            int a = TextMessageConfig.a.a();
            if (this.e == MessageSceneType.ANCHOR_COMMENT_SECTION) {
                a = ZeusTransformUtils.mapRes(R.color.ttlive_anchor_highlight_content_color, "color", "ttlive_anchor_highlight_content_color");
            }
            return z.a(a);
        }
        return z.a(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_control, "color", "ttlive_core_hs_control"));
    }
}
