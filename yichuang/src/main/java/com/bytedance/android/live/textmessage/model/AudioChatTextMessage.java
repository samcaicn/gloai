package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentFailureClickEvent;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentPlayClickEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.g;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.d;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AudioChatTextMessage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0010J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0006\u0010\u001e\u001a\u00020\u001c¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/textmessage/model/AudioChatTextMessage;", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/AudioChatMessage;", "message", "sceneType", "Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "(Lcom/bytedance/android/livesdk/message/model/AudioChatMessage;Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;)V", "createGameSpannable", "Landroid/text/Spannable;", "createSpannable", "getContent", "", "getDuration", "", "getLocalBadges", "", "", "getNameColor", "getReadStatus", "getSendStatus", "getUser", "Lcom/bytedance/android/live/base/model/user/User;", "hasHonorIcon", "", "innerGetNameColor", "type", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage$SpannableType;", "onAudioClick", "", "onClick", "onFailureClick", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.h.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioChatTextMessage extends b<d> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioChatTextMessage(d dVar, MessageSceneType messageSceneType) {
        super((i) ZeusTransformUtils.preCheckCast(dVar, i.class, "com.byted.broadcast.lite"), 6);
        l.d(dVar, "message");
        l.d(messageSceneType, "sceneType");
        this.e = messageSceneType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        Spannable a = z.a(((d) ZeusTransformUtils.preCheckCast(this.b, d.class, "com.byted.broadcast.lite")).a, "：", a(b.c.NORMAL), false, null);
        l.b(a, "TextMessageHelper.getNam…ype.NORMAL), false, null)");
        return a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void d() {
        if (c() == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(c());
        userProfileEvent.mSource = UserProfileEvent.SOURCE_COMMENT;
        userProfileEvent.mReportTypeForLog = UserProfileEvent.DATA_TYPE_CARD_AUDIENCE;
        if (((d) ZeusTransformUtils.preCheckCast(this.b, d.class, "com.byted.broadcast.lite")) != null) {
            User c = c();
            if (c == null) {
                l.a();
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c.getId(), CharSequence.class, "com.byted.broadcast.lite"))) {
                String w = w();
                String str = ((d) ZeusTransformUtils.preCheckCast(this.b, d.class, "com.byted.broadcast.lite")).b;
                T t = this.b;
                l.b(t, "mMessage");
                userProfileEvent.mCommentReportModel = new g(w, str, ((d) ZeusTransformUtils.preCheckCast(t, d.class, "com.byted.broadcast.lite")).getMessageId(), 1);
            } else {
                User c2 = c();
                if (c2 == null) {
                    l.a();
                }
                String id = c2.getId();
                String str2 = ((d) ZeusTransformUtils.preCheckCast(this.b, d.class, "com.byted.broadcast.lite")).b;
                T t2 = this.b;
                l.b(t2, "mMessage");
                userProfileEvent.mCommentReportModel = new g(id, str2, ((d) ZeusTransformUtils.preCheckCast(t2, d.class, "com.byted.broadcast.lite")).getMessageId(), 1);
            }
        }
        a.a().a(userProfileEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int e() {
        return a(b.c.DISPLAY_TEXT);
    }

    public final void t_() {
        a.a().a(new AudioCommentPlayClickEvent(((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).c, ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).d, ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).e, ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).b));
    }

    public final void u_() {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).d, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        a a = a.a();
        String str = ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).d;
        l.b(str, "message.audioPath");
        a.a(new AudioCommentFailureClickEvent(str, ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).e));
    }

    public final long v_() {
        return ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).e;
    }

    public final String i() {
        return ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).b;
    }

    public final int j() {
        return ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).f;
    }

    public final int k() {
        return ((d) ZeusTransformUtils.preCheckCast(t(), d.class, "com.byted.broadcast.lite")).g;
    }

    private final int a(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getA();
        }
        int i = c.a[cVar.ordinal()];
        if (i == 1) {
            TextMessageConfig textMessageConfig = TextMessageConfig.a;
            MessageSceneType messageSceneType = this.e;
            l.b(messageSceneType, "mSceneType");
            return z.a(textMessageConfig.a(messageSceneType));
        }
        if (i == 2) {
            TextMessageConfig textMessageConfig2 = TextMessageConfig.a;
            MessageSceneType messageSceneType2 = this.e;
            l.b(messageSceneType2, "mSceneType");
            return z.a(textMessageConfig2.a(messageSceneType2));
        }
        MessageCommonColorUtil messageCommonColorUtil = MessageCommonColorUtil.a;
        MessageSceneType messageSceneType3 = this.e;
        l.b(messageSceneType3, "mSceneType");
        return messageCommonColorUtil.b(messageSceneType3);
    }
}
