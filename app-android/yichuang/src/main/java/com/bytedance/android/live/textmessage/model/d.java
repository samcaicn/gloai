package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.g;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ChatTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends b<s> {
    private boolean k() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public d(s sVar, MessageSceneType messageSceneType) {
        super(sVar, messageSceneType, messageSceneType == MessageSceneType.ANCHOR_MESSAGE_FILTER ? 5 : 0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        if (this.e == MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return z.b(((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).b(), " ", ((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).a(), a(b.c.NORMAL), b(b.c.NORMAL), false);
        }
        return z.b(((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).b(), "：", ((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).a(), a(b.c.DISPLAY_TEXT), b(b.c.DISPLAY_TEXT), false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void d() {
        if (c() == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(c());
        userProfileEvent.mSource = UserProfileEvent.SOURCE_COMMENT;
        userProfileEvent.mReportTypeForLog = UserProfileEvent.DATA_TYPE_CARD_AUDIENCE;
        if (this.b != 0) {
            if (TextUtils.isEmpty(c().getId())) {
                userProfileEvent.mCommentReportModel = new g(w(), ((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).c(), ((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).getMessageId(), 1);
            } else {
                userProfileEvent.mCommentReportModel = new g(c().getId(), ((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).c(), ((s) ZeusTransformUtils.preCheckCast(this.b, s.class, "com.byted.broadcast.lite")).getMessageId(), 1);
            }
        }
        a.a().a(userProfileEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable f() {
        super.f();
        if (k()) {
            this.f.a(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).parseEmoji(this.f.a(), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f)));
        }
        return this.f.a();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public aj g() {
        super.g();
        if (k()) {
            this.f.a(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).parseEmoji(this.f.a(), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f)));
        }
        return this.f;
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
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getA();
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
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getB();
        }
        if (cVar == b.c.NORMAL) {
            return z.a(TextMessageConfig.a.b(this.e));
        }
        if (cVar == b.c.GAME) {
            return z.a(TextMessageConfig.a.b(this.e));
        }
        return MessageCommonColorUtil.a.c(this.e);
    }
}
