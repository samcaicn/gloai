package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RoomTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class w extends b<dy> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return null;
    }

    public w(dy dyVar, MessageSceneType messageSceneType) {
        super(dyVar, messageSceneType);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return z.a(((dy) ZeusTransformUtils.preCheckCast(this.b, dy.class, "com.byted.broadcast.lite")).b(), a(b.c.NORMAL));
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
