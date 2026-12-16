package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DefaultTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends b<i> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return null;
    }

    public g(i iVar) {
        super(iVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return z.a(this.b.getBaseMessage().getDescribe(), a(b.c.NORMAL));
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.DEFAULT, z()).getB();
        }
        if (cVar == b.c.NORMAL) {
            return z.a(TextMessageConfig.a.a());
        }
        return z.a(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_control, "color", "ttlive_core_hs_control"));
    }
}
