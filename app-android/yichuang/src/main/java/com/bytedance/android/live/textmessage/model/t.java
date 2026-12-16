package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.util.TextMessageColorConfig;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.g;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PrivilegeTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class t extends b<dc> {
    public boolean a;

    private boolean k() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public t(dc dcVar, MessageSceneType messageSceneType) {
        super(dcVar, messageSceneType, 0);
        this.a = false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        if (this.e == MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            String str = ((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).b;
            if (((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).c.userLabel != null && !af.a(((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).c.userLabel.getUrls())) {
                str = str + " * ";
            }
            return z.b(((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).a, " ", str, a(b.c.NORMAL), b(b.c.NORMAL), false);
        }
        return z.b(((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).a, "：", ((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).b, a(b.c.DISPLAY_TEXT), b(b.c.DISPLAY_TEXT), false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).a;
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
            if (TextUtils.isEmpty(c().getSecUid())) {
                userProfileEvent.mCommentReportModel = new g(w(), ((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).b, ((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).getMessageId(), 1);
            } else {
                userProfileEvent.mCommentReportModel = new g(c().getSecUid(), ((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).b, ((dc) ZeusTransformUtils.preCheckCast(this.b, dc.class, "com.byted.broadcast.lite")).getMessageId(), 1);
            }
        }
        a.a().a(userProfileEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.a) {
            return true;
        }
        return super.a(context2);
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
        return z.a(TextMessageColorConfig.a.a(this.e));
    }

    private int b(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getB();
        }
        return z.a(TextMessageColorConfig.a.b(this.e));
    }
}
