package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.ei;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SocialTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class y extends b<ei> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public y(ei eiVar, MessageSceneType messageSceneType) {
        super(eiVar, messageSceneType);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return z.a(((ei) ZeusTransformUtils.preCheckCast(this.b, ei.class, "com.byted.broadcast.lite")).b(), "  ", ((ei) ZeusTransformUtils.preCheckCast(this.b, ei.class, "com.byted.broadcast.lite")).c(), a(b.c.NORMAL), b(b.c.NORMAL), false, w_() ? A() : null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((ei) ZeusTransformUtils.preCheckCast(this.b, ei.class, "com.byted.broadcast.lite")).b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean w_() {
        return MessageStyleFormatter.e();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int e() {
        return a(b.c.DISPLAY_TEXT);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int h() {
        return b(b.c.DISPLAY_TEXT);
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.INTERACT, z()).getA();
        }
        if (cVar == b.c.NORMAL || cVar == b.c.DISPLAY_TEXT) {
            int a = TextMessageConfig.a.a(this.e);
            if (this.e == MessageSceneType.ANCHOR_COMMENT_SECTION) {
                a = ZeusTransformUtils.mapRes(R.color.ttlive_anchor_highlight_content_color, "color", "ttlive_anchor_highlight_content_color");
            }
            return z.a(a);
        }
        return z.a(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_control, "color", "ttlive_core_hs_control"));
    }

    private int b(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.INTERACT, z()).getB();
        }
        if (cVar == b.c.NORMAL || cVar == b.c.DISPLAY_TEXT) {
            int a = TextMessageConfig.a.a();
            if (this.e == MessageSceneType.ANCHOR_COMMENT_SECTION) {
                a = ZeusTransformUtils.mapRes(R.color.ttlive_anchor_highlight_content_color, "color", "ttlive_anchor_highlight_content_color");
            }
            return z.a(a);
        }
        return z.a(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white"));
    }
}
