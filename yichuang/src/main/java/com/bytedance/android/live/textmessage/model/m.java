package com.bytedance.android.live.textmessage.model;

import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* compiled from: GiftTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class m extends b<bb> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public m(bb bbVar, MessageSceneType messageSceneType) {
        super(bbVar, messageSceneType, messageSceneType == MessageSceneType.ANCHOR_MESSAGE_FILTER ? 4 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015d  */
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.text.Spannable a() {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.textmessage.model.m.a():android.text.Spannable");
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void a(b.a aVar) {
        c findGiftById;
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        if (((bb) ZeusTransformUtils.preCheckCast(this.b, bb.class, "com.byted.broadcast.lite")).getBaseMessage() == null || ((bb) ZeusTransformUtils.preCheckCast(this.b, bb.class, "com.byted.broadcast.lite")).getBaseMessage().displayText == null) {
            return;
        }
        Text text = ((bb) ZeusTransformUtils.preCheckCast(this.b, bb.class, "com.byted.broadcast.lite")).getBaseMessage().displayText;
        if (text.getDefaultPattern() != null) {
            Iterator it = text.getPieces().iterator();
            while (it.hasNext()) {
                TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
                if (textPiece.getType() == PieceType.GIFT.getPieceType() && textPiece.getGiftValue() != null) {
                    if (e.a(IGiftService.class) == null || (findGiftById = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(textPiece.getGiftValue().getGiftId())) == null) {
                        return;
                    } else {
                        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(findGiftById.b(), new IHostFrescoHelper.GetBitmapCallBack(this, aVar2) { // from class: com.bytedance.android.live.textmessage.h.m.1
                            final /* synthetic */ b.a a;
                            final /* synthetic */ m b;

                            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                            public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                            }

                            {
                                b.a aVar3 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar2, b.a.class, "com.byted.broadcast.lite");
                                this.b = this;
                                this.a = aVar3;
                            }

                            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                            public void onNewResultImpl(Bitmap bitmap) {
                                Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                                b.a aVar3 = this.a;
                                if (aVar3 != null) {
                                    aVar3.updateBitmap(copy);
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public ImageModel x_() {
        ImageModel d = ((bb) ZeusTransformUtils.preCheckCast(this.b, bb.class, "com.byted.broadcast.lite")).d();
        if (d != null) {
            d.setIconStub(" * ");
        }
        return d;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((bb) ZeusTransformUtils.preCheckCast(this.b, bb.class, "com.byted.broadcast.lite")).i();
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
}
