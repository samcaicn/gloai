package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.an;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FansclubTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class k extends b<an> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    public k(an anVar, MessageSceneType messageSceneType) {
        super(anVar, messageSceneType);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        int a = a(b.c.NORMAL);
        Spannable a2 = (((an) ZeusTransformUtils.preCheckCast(this.b, an.class, "com.byted.broadcast.lite")).baseMessage == null || ((an) ZeusTransformUtils.preCheckCast(this.b, an.class, "com.byted.broadcast.lite")).baseMessage.displayText == null) ? null : e.a(((an) ZeusTransformUtils.preCheckCast(this.b, an.class, "com.byted.broadcast.lite")).baseMessage.displayText, v()).a();
        if (!TextUtils.isEmpty(a2)) {
            return z.a(a2.toString(), a);
        }
        return z.a(((an) ZeusTransformUtils.preCheckCast(this.b, an.class, "com.byted.broadcast.lite")).b, a);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((an) ZeusTransformUtils.preCheckCast(this.b, an.class, "com.byted.broadcast.lite")).c;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean w_() {
        return MessageStyleFormatter.e();
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.INTERACT, z()).getA();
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
