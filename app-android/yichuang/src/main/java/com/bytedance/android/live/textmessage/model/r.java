package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cp;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MemberTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r extends b<cp> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean w_() {
        return false;
    }

    public r(cp cpVar, MessageSceneType messageSceneType) {
        super(cpVar, messageSceneType);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        if (this.e == MessageSceneType.ANCHOR_MESSAGE_FILTER && ((cp) ZeusTransformUtils.preCheckCast(t(), cp.class, "com.byted.broadcast.lite")).supportDisplayText()) {
            Spannable a = e.a(((cp) ZeusTransformUtils.preCheckCast(this.b, cp.class, "com.byted.broadcast.lite")).baseMessage.displayText, v()).a();
            if (TextUtils.isEmpty(a)) {
                return a;
            }
        }
        switch ((int) ((cp) ZeusTransformUtils.preCheckCast(this.b, cp.class, "com.byted.broadcast.lite")).b()) {
            case 3:
            case 4:
            case 5:
            case 6:
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
            case 11:
                return z.a(((cp) ZeusTransformUtils.preCheckCast(this.b, cp.class, "com.byted.broadcast.lite")).c(), b(b.c.NORMAL, false, true));
            case 7:
            case 8:
            default:
                return z.a(((cp) ZeusTransformUtils.preCheckCast(this.b, cp.class, "com.byted.broadcast.lite")).a(), "  ", ((cp) ZeusTransformUtils.preCheckCast(this.b, cp.class, "com.byted.broadcast.lite")).c(), a(b.c.NORMAL, false, false), b(b.c.NORMAL, false, false), false);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((cp) ZeusTransformUtils.preCheckCast(this.b, cp.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void d() {
        if (c() == null) {
            return;
        }
        a.a().a(new UserProfileEvent(c()));
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int e() {
        return a(b.c.DISPLAY_TEXT, false, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int h() {
        return b(b.c.DISPLAY_TEXT, false, false);
    }

    private int a(b.c cVar, boolean z, boolean z2) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.INTERACT, z()).getA();
        }
        if (cVar == b.c.NORMAL) {
            if (!z) {
                if (z2) {
                    return z.a(TextMessageConfig.a.b());
                }
                return z.a(TextMessageConfig.a.a(this.e));
            }
            int a = TextMessageConfig.a.a(this.e);
            if (this.e == MessageSceneType.ANCHOR_COMMENT_SECTION) {
                a = ZeusTransformUtils.mapRes(R.color.ttlive_anchor_highlight_content_color, "color", "ttlive_anchor_highlight_content_color");
            }
            return z.a(a);
        }
        if (cVar != b.c.GAME) {
            return MessageCommonColorUtil.a.b(this.e);
        }
        if (!z) {
            if (z2) {
                return z.a(TextMessageConfig.a.b());
            }
            return z.a(TextMessageConfig.a.a(this.e));
        }
        int a2 = TextMessageConfig.a.a(this.e);
        if (this.e == MessageSceneType.ANCHOR_COMMENT_SECTION) {
            a2 = ZeusTransformUtils.mapRes(R.color.ttlive_anchor_highlight_content_color, "color", "ttlive_anchor_highlight_content_color");
        }
        return z.a(a2);
    }

    private int b(b.c cVar, boolean z, boolean z2) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.INTERACT, z()).getB();
        }
        if (cVar == b.c.NORMAL) {
            if (!z) {
                if (z2) {
                    return z.a(TextMessageConfig.a.b());
                }
                return z.a(TextMessageConfig.a.d());
            }
            int mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_content_color_dark, "color", "ttlive_content_color_dark");
            if (this.e == MessageSceneType.ANCHOR_COMMENT_SECTION) {
                mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_anchor_highlight_content_color, "color", "ttlive_anchor_highlight_content_color");
            }
            return z.a(mapRes);
        }
        if (cVar != b.c.GAME) {
            return MessageCommonColorUtil.a.a(this.e);
        }
        if (!z) {
            if (z2) {
                return z.a(TextMessageConfig.a.b());
            }
            return z.a(TextMessageConfig.a.d());
        }
        int mapRes2 = ZeusTransformUtils.mapRes(R.color.ttlive_content_color_dark, "color", "ttlive_content_color_dark");
        if (this.e == MessageSceneType.ANCHOR_COMMENT_SECTION) {
            mapRes2 = ZeusTransformUtils.mapRes(R.color.ttlive_anchor_highlight_content_color, "color", "ttlive_anchor_highlight_content_color");
        }
        return z.a(mapRes2);
    }
}
