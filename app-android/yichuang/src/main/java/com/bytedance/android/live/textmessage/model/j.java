package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EnterTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j extends b<ex> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public j(ex exVar, MessageSceneType messageSceneType) {
        super(exVar, messageSceneType);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        if (this.e == MessageSceneType.ANCHOR_MESSAGE_FILTER && ((ex) ZeusTransformUtils.preCheckCast(t(), ex.class, "com.byted.broadcast.lite")).supportDisplayText()) {
            Spannable a = e.a(((ex) ZeusTransformUtils.preCheckCast(this.b, ex.class, "com.byted.broadcast.lite")).baseMessage.displayText, v()).a();
            if (TextUtils.isEmpty(a)) {
                return a;
            }
        }
        return z.a(((ex) ZeusTransformUtils.preCheckCast(this.b, ex.class, "com.byted.broadcast.lite")).a, "  ", an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_enter, "string", "ttlive_live_user_enter")), a(b.c.NORMAL, true, false), b(b.c.NORMAL, true, false), false, w_() ? A() : null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((ex) ZeusTransformUtils.preCheckCast(this.b, ex.class, "com.byted.broadcast.lite")).a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void d() {
        if (c() == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(c());
        userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_INCOME_INFO);
        a.a().a(userProfileEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int e() {
        return a(b.c.DISPLAY_TEXT, false, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int h() {
        return b(b.c.DISPLAY_TEXT, false, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean w_() {
        return MessageStyleFormatter.e();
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
