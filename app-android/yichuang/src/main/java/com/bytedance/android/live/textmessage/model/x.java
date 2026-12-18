package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.g;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ScreenTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class x extends b<eg> {
    private boolean k() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public x(eg egVar, MessageSceneType messageSceneType) {
        super(egVar, messageSceneType, messageSceneType == MessageSceneType.ANCHOR_MESSAGE_FILTER ? 5 : 0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        if (this.e == MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return z.b(((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).d(), " ", ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).c(), a(b.c.DISPLAY_TEXT), b(b.c.DISPLAY_TEXT), false);
        }
        return z.b(((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).d(), "：", ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).c(), a(b.c.NORMAL), b(b.c.NORMAL), false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).d();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void d() {
        if (c() == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(c());
        userProfileEvent.mSource = UserProfileEvent.SOURCE_BARRAGE;
        if (this.b != 0) {
            if (TextUtils.isEmpty(c().getId())) {
                userProfileEvent.mCommentReportModel = new g(w(), ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).g(), ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).getMessageId(), 2);
            } else {
                userProfileEvent.mCommentReportModel = new g(c().getId(), ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).g(), ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).getMessageId(), 2);
            }
        }
        a.a().a(userProfileEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable f() {
        super.f();
        if (k()) {
            this.f.a(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a_.class), com.bytedance.android.live.emoji.api.a_.class, "com.byted.broadcast.lite")).parseEmoji(this.f.a(), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f)));
        }
        return this.f.a();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public aj g() {
        super.g();
        if (k()) {
            this.f.a(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a_.class), com.bytedance.android.live.emoji.api.a_.class, "com.byted.broadcast.lite")).parseEmoji(this.f.a(), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f)));
        }
        return this.f;
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getA();
        }
        return z.a(TextMessageConfig.a.a(this.e));
    }

    private int b(b.c cVar) {
        if (MessageStyleFormatter.e() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getB();
        }
        return z.a(TextMessageConfig.a.b(this.e));
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public ImageModel x_() {
        ImageModel a = ((eg) ZeusTransformUtils.preCheckCast(this.b, eg.class, "com.byted.broadcast.lite")).a();
        if (a != null) {
            a.setIconStub(" * ");
        }
        return a;
    }
}
