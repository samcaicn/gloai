package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.LotteryEventMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.message.TextPieceUser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LotteryEventTextMessage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/textmessage/model/LotteryEventTextMessage;", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/LotteryEventMessage;", "message", "(Lcom/bytedance/android/livesdk/message/model/LotteryEventMessage;)V", "createSpannable", "Landroid/text/Spannable;", "getUser", "Lcom/bytedance/android/live/base/model/user/User;", "hasHonorIcon", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.h.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LotteryEventTextMessage extends b<LotteryEventMessage> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LotteryEventTextMessage(LotteryEventMessage lotteryEventMessage) {
        super((i) ZeusTransformUtils.preCheckCast(lotteryEventMessage, i.class, "com.byted.broadcast.lite"));
        l.d(lotteryEventMessage, "message");
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        CommonMessageData commonMessageData;
        Text text;
        List pieces;
        Object obj;
        TextPieceUser userValue;
        LotteryEventMessage lotteryEventMessage = (LotteryEventMessage) ZeusTransformUtils.preCheckCast(this.b, LotteryEventMessage.class, "com.byted.broadcast.lite");
        if (lotteryEventMessage == null || (commonMessageData = lotteryEventMessage.baseMessage) == null || (text = commonMessageData.displayText) == null || (pieces = text.getPieces()) == null) {
            return null;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(pieces, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(obj, TextPiece.class, "com.byted.broadcast.lite");
            l.b(textPiece, "it");
            if (textPiece.getType() == PieceType.USER.getPieceType() && textPiece.getUserValue() != null) {
                break;
            }
        }
        TextPiece textPiece2 = (TextPiece) ZeusTransformUtils.preCheckCast(obj, TextPiece.class, "com.byted.broadcast.lite");
        if (textPiece2 == null || (userValue = textPiece2.getUserValue()) == null) {
            return null;
        }
        return userValue.getUser();
    }
}
