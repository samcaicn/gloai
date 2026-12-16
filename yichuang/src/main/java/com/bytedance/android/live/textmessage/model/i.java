package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DoodleGiftTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i extends b<af> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public i(af afVar, MessageSceneType messageSceneType) {
        super(afVar, messageSceneType, messageSceneType == MessageSceneType.ANCHOR_MESSAGE_FILTER ? 4 : 0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        String str;
        b.c cVar = b.c.NORMAL;
        if (this.e == MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_message_filter_doodle_gift_msg, "string", "ttlive_message_filter_doodle_gift_msg"));
            cVar = b.c.MESSAGE_FILTER;
        } else {
            str = ((af) ZeusTransformUtils.preCheckCast(this.b, af.class, "com.byted.broadcast.lite")).getBaseMessage().describe;
        }
        return z.b(((af) ZeusTransformUtils.preCheckCast(this.b, af.class, "com.byted.broadcast.lite")).f(), " ", str, a(cVar), b(cVar), false, w_() ? A() : null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((af) ZeusTransformUtils.preCheckCast(this.b, af.class, "com.byted.broadcast.lite")).f();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int e() {
        return a(b.c.DISPLAY_TEXT);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int h() {
        return b(b.c.DISPLAY_TEXT);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean w_() {
        return MessageStyleFormatter.e();
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.GIFT, z()).getA();
        }
        if (cVar == b.c.MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.GIFT, z()).getA();
        }
        if (cVar == b.c.NORMAL) {
            return z.a(TextMessageConfig.a.a(this.e));
        }
        if (cVar == b.c.GAME) {
            return z.a(TextMessageConfig.a.a(this.e));
        }
        return MessageCommonColorUtil.a.b(this.e);
    }

    private int b(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.GIFT, z()).getB();
        }
        if (cVar == b.c.MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.GIFT, z()).getB();
        }
        if (cVar == b.c.NORMAL) {
            return z.a(TextMessageConfig.a.c());
        }
        if (cVar == b.c.GAME) {
            return z.a(TextMessageConfig.a.c());
        }
        return MessageCommonColorUtil.a.d(this.e);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public ImageModel x_() {
        ImageModel d = ((af) ZeusTransformUtils.preCheckCast(this.b, af.class, "com.byted.broadcast.lite")).d();
        if (d != null) {
            d.setIconStub(" * ");
        }
        return d;
    }
}
