package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.af;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cm;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.message.TextPieceUser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: LuckyBoxTextMessage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0014J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/textmessage/model/LuckyBoxTextMessage;", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/LuckyBoxMessage;", "msg", "(Lcom/bytedance/android/livesdk/message/model/LuckyBoxMessage;)V", "textParams", "Lcom/bytedance/android/livesdk/chatroom/model/LuckyBoxTextMessageParams;", "createSpannable", "Landroid/text/Spannable;", "getContentColor", "", "getNameColor", "getRiskyUserName", "", "isRiskyOwner", "", "user", "Lcom/bytedance/android/live/base/model/user/User;", "getUser", "hasHonorIcon", "innerGetContentColor", "type", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage$SpannableType;", "innerGetNameColor", "onClick", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.h.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LuckyBoxTextMessage extends b<cm> {
    private final af a;

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuckyBoxTextMessage(cm cmVar) {
        super((i) ZeusTransformUtils.preCheckCast(cmVar, i.class, "com.byted.broadcast.lite"));
        l.d(cmVar, "msg");
        this.a = cmVar.v;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        Text text;
        Text text2;
        List pieces;
        TextPiece textPiece;
        TextPieceUser userValue;
        af afVar = this.a;
        User user = (afVar == null || (text2 = afVar.a) == null || (pieces = text2.getPieces()) == null || (textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(pieces.get(0), TextPiece.class, "com.byted.broadcast.lite")) == null || (userValue = textPiece.getUserValue()) == null) ? null : userValue.getUser();
        if (user != null) {
            user.setNickName(a(((cm) ZeusTransformUtils.preCheckCast(t(), cm.class, "com.byted.broadcast.lite")).w, user));
        }
        af afVar2 = this.a;
        if (afVar2 == null || (text = afVar2.a) == null) {
            CommonMessageData commonMessageData = ((cm) ZeusTransformUtils.preCheckCast(t(), cm.class, "com.byted.broadcast.lite")).baseMessage;
            text = commonMessageData != null ? commonMessageData.displayText : null;
        }
        String defaultPattern = text != null ? text.getDefaultPattern() : null;
        e.a v = v();
        if (MessageStyleFormatter.e()) {
            MessageStyleFormatter.b a = MessageStyleFormatter.a(MessageStyleFormatter.c.RED_BOX, z());
            v.a(a.getA());
            v.d(a.getB());
            v.b(a.getB());
            v.c(a.getB());
            v.e(a.getB());
        }
        aj a2 = e.a(defaultPattern, text, v);
        l.b(a2, "TextPieceHelper.parsePat…lt(pattern, text, config)");
        Spannable a3 = a2.a();
        l.b(a3, "TextPieceHelper.parsePat…, text, config).spannable");
        return a3;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((cm) ZeusTransformUtils.preCheckCast(t(), cm.class, "com.byted.broadcast.lite")).a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int e() {
        return a(b.c.DISPLAY_TEXT);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public int h() {
        return b(b.c.DISPLAY_TEXT);
    }

    private final int a(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.RED_BOX, z()).getA();
        }
        MessageCommonColorUtil messageCommonColorUtil = MessageCommonColorUtil.a;
        MessageSceneType messageSceneType = this.e;
        l.b(messageSceneType, "mSceneType");
        return messageCommonColorUtil.b(messageSceneType);
    }

    private final int b(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.RED_BOX, z()).getB();
        }
        MessageCommonColorUtil messageCommonColorUtil = MessageCommonColorUtil.a;
        MessageSceneType messageSceneType = this.e;
        l.b(messageSceneType, "mSceneType");
        return messageCommonColorUtil.d(messageSceneType);
    }

    private final String a(boolean z, User user) {
        String str;
        if (user == null || (str = user.getNickName()) == null) {
            str = "";
        }
        if (!z) {
            return str;
        }
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
            return str;
        }
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        if (str.offsetByCodePoints(0, 1) == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(n.e(str, 1));
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("*", CharSequence.class, "com.byted.broadcast.lite");
            int length = str.length();
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            sb.append(n.a(charSequence, str.codePointCount(0, length) - 1));
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n.e(str, 2));
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast("*", CharSequence.class, "com.byted.broadcast.lite");
        int length2 = str.length();
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        sb2.append(n.a(charSequence2, str.codePointCount(0, length2) - 1));
        return sb2.toString();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void d() {
        if (((cm) ZeusTransformUtils.preCheckCast(t(), cm.class, "com.byted.broadcast.lite")).w) {
            return;
        }
        super.d();
    }
}
