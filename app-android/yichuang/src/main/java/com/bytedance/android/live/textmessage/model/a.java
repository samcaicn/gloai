package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.c;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* compiled from: AssetTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends b<c> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    public a(c cVar) {
        super(cVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        if (this.b == 0 || ((c) ZeusTransformUtils.preCheckCast(this.b, c.class, "com.byted.broadcast.lite")).getBaseMessage() == null || ((c) ZeusTransformUtils.preCheckCast(this.b, c.class, "com.byted.broadcast.lite")).getBaseMessage().displayText == null) {
            return null;
        }
        Iterator it = ((c) ZeusTransformUtils.preCheckCast(this.b, c.class, "com.byted.broadcast.lite")).getBaseMessage().displayText.getPieces().iterator();
        while (it.hasNext()) {
            TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
            if (textPiece.getType() == PieceType.USER.getPieceType() && textPiece.getUserValue() != null) {
                return textPiece.getUserValue().getUser();
            }
        }
        return null;
    }
}
