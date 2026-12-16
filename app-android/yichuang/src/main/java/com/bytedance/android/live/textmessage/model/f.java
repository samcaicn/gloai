package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.aa;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ControlTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends b<aa> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return null;
    }

    public f(aa aaVar) {
        super(aaVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return z.a(((aa) ZeusTransformUtils.preCheckCast(this.b, aa.class, "com.byted.broadcast.lite")).b(), a(b.c.NORMAL));
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.SYSTEM, z()).getB();
        }
        if (cVar == b.c.NORMAL) {
            return z.a(TextMessageConfig.a.a());
        }
        return z.a(TextMessageConfig.a.a());
    }
}
