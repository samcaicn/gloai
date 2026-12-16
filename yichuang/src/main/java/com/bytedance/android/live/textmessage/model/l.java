package com.bytedance.android.live.textmessage.model;

import android.graphics.Bitmap;
import android.text.Spannable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* compiled from: GiftGroupTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class l extends b<az> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public l(az azVar, MessageSceneType messageSceneType) {
        super(azVar, messageSceneType, messageSceneType == MessageSceneType.ANCHOR_MESSAGE_FILTER ? 4 : 0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        String str;
        if (this.e == MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            c findGiftById = ((IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).findGiftById(((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).e());
            if (findGiftById != null) {
                str = findGiftById.a() + " . x" + ((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).b();
            } else {
                str = "";
            }
            return z.b(((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).d(), (((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).c() == null || af.a(((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).c().getUrls())) ? " " : " *  ", str, a(b.c.MESSAGE_FILTER), b(b.c.MESSAGE_FILTER), true);
        }
        return z.b(((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).d(), " ", ((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).f(), a(b.c.NORMAL), b(b.c.NORMAL), false, w_() ? A() : null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void a(b.a aVar) {
        c findGiftById;
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        if (((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).getBaseMessage() == null || ((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).getBaseMessage().displayText == null) {
            return;
        }
        Text text = ((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).getBaseMessage().displayText;
        if (text.getDefaultPattern() != null) {
            Iterator it = text.getPieces().iterator();
            while (it.hasNext()) {
                TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
                if (textPiece.getType() == PieceType.GIFT.getPieceType() && textPiece.getGiftValue() != null) {
                    if (e.a(IGiftService.class) == null || (findGiftById = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(textPiece.getGiftValue().getGiftId())) == null) {
                        return;
                    } else {
                        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(findGiftById.b(), new IHostFrescoHelper.GetBitmapCallBack(this, aVar2) { // from class: com.bytedance.android.live.textmessage.h.l.1
                            final /* synthetic */ b.a a;
                            final /* synthetic */ l b;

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
        ImageModel c = ((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).c();
        if (c != null) {
            c.setIconStub(" * ");
        }
        return c;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((az) ZeusTransformUtils.preCheckCast(this.b, az.class, "com.byted.broadcast.lite")).d();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public void d() {
        if (c() == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(c());
        userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_SEND_GIFT_INFO);
        a.a().a(userProfileEvent);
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
