package com.bytedance.android.livesdk.chatroom.bl;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.model.Barrage;
import com.bytedance.android.livesdk.chatroom.model.ChatResult;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.message.model.dz;
import com.bytedance.android.livesdk.message.model.eb;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.ei;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Random;

/* compiled from: MessageConstructHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static aa a(long j, boolean z) {
        aa aaVar = new aa();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = -1L;
        commonMessageData.showMsg = true;
        aaVar.setBaseMessage(commonMessageData);
        aaVar.a(z ? 2 : 1);
        return aaVar;
    }

    public static eg a(Barrage barrage) {
        try {
            com.bytedance.android.tools.pbadapter.a.b protoDecoder = ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(eg.class);
            if (protoDecoder == null) {
                return null;
            }
            return (eg) ZeusTransformUtils.preCheckCast(protoDecoder.decode(new g().a(com.bytedance.android.tools.pbadapter.a.d.a(Base64.decode(barrage.getScreenChatMsg(), 0)))), eg.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.e("ttlive_msg", e.toString());
            return null;
        }
    }

    public static s a(long j, j jVar, User user) {
        User user2;
        s sVar = new s();
        int nextInt = new Random().nextInt(10000000);
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = nextInt;
        commonMessageData.showMsg = true;
        sVar.setBaseMessage(commonMessageData);
        Text text = jVar.b;
        if (text != null && !CollectionUtils.isEmpty(text.getPieces())) {
            Iterator it = text.getPieces().iterator();
            while (it.hasNext()) {
                TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
                if (textPiece.getUserValue() != null && textPiece.getUserValue().getUser() != null && a(textPiece.getUserValue().getUser(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                    user2 = textPiece.getUserValue().getUser();
                    break;
                }
            }
        }
        user2 = null;
        if (user2 != null) {
            sVar.a(user2);
        } else if (user != null) {
            sVar.a(user);
        } else {
            sVar.a(User.from(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a()));
        }
        sVar.b(jVar.t);
        return sVar;
    }

    public static s a(long j, ChatResult chatResult, User user, h hVar) {
        User user2;
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        s sVar = new s();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = chatResult.getMsgId();
        commonMessageData.showMsg = true;
        commonMessageData.displayText = chatResult.getDisplayText();
        sVar.setBaseMessage(commonMessageData);
        Text displayText = chatResult.getDisplayText();
        if (displayText != null && !CollectionUtils.isEmpty(displayText.getPieces())) {
            Iterator it = displayText.getPieces().iterator();
            while (it.hasNext()) {
                TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
                if (textPiece.getUserValue() != null && textPiece.getUserValue().getUser() != null && a(textPiece.getUserValue().getUser(), hVar2.getId())) {
                    user2 = textPiece.getUserValue().getUser();
                    break;
                }
            }
        }
        user2 = null;
        sVar.b(chatResult.getContent());
        if (user2 != null) {
            sVar.a(user2);
        } else if (user != null) {
            sVar.a(user);
        } else {
            sVar.a(User.from(hVar2));
        }
        return sVar;
    }

    public static com.bytedance.android.livesdk.message.model.d a(long j, String str, long j2, h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.message.model.d dVar = new com.bytedance.android.livesdk.message.model.d();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.showMsg = true;
        dVar.setBaseMessage(commonMessageData);
        dVar.a(str);
        dVar.a(j2);
        dVar.a(User.from(hVar2));
        return dVar;
    }

    public static com.bytedance.android.livesdk.message.model.e a(String str) {
        com.bytedance.android.livesdk.message.model.e eVar = new com.bytedance.android.livesdk.message.model.e();
        eVar.k = str;
        return eVar;
    }

    public static s a(long j, User user, String str) {
        s sVar = new s();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = -1L;
        commonMessageData.showMsg = true;
        sVar.setBaseMessage(commonMessageData);
        sVar.b(str);
        sVar.a(user);
        return sVar;
    }

    private static boolean a(User user, String str) {
        return TextUtils.equals(user.getId(), str);
    }

    public static dy a(long j, String str) {
        dy dyVar = new dy();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.showMsg = true;
        dyVar.setBaseMessage(commonMessageData);
        dyVar.a(str);
        return dyVar;
    }

    public static eb a(long j, ImageModel imageModel, String str, int i, String str2, String str3, String str4, String str5) {
        eb ebVar = new eb();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        ebVar.setBaseMessage(commonMessageData);
        ebVar.a(imageModel);
        ebVar.c(str);
        ebVar.a(i);
        ebVar.a(str2);
        ebVar.b(str3);
        ebVar.e(str4);
        ebVar.d(str5);
        return ebVar;
    }

    public static com.bytedance.android.livesdk.gift.effect.b.b a(int i, boolean z, int i2, boolean z2) {
        if (com.bytedance.android.live.m.e.a(IGiftCoreService.class) == null) {
            return null;
        }
        long j = i;
        String assetsPath = ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).getAssetsPath("effects", j);
        if (StringUtils.isEmpty(assetsPath)) {
            return null;
        }
        return (com.bytedance.android.livesdk.gift.effect.b.b) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.gift.effect.b.b().e(z2).d(i2).a(System.currentTimeMillis()).b(j).a(assetsPath).a(z), com.bytedance.android.livesdk.gift.effect.b.b.class, "com.byted.broadcast.lite");
    }

    public static ei a(long j, Text text, User user) {
        if (text == null) {
            return null;
        }
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.showMsg = true;
        commonMessageData.displayText = text;
        ei eiVar = new ei();
        eiVar.setBaseMessage(commonMessageData);
        eiVar.a(user);
        return eiVar;
    }

    public static dz a(String str, int i) {
        dz dzVar = new dz();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.createTime = com.bytedance.android.livesdk.utils.ntp.a.a();
        commonMessageData.showMsg = true;
        dzVar.baseMessage = commonMessageData;
        dzVar.isLocalInsertMsg = true;
        dzVar.a("");
        dzVar.a(i);
        Text text = new Text();
        text.setDefaultPattern(str);
        TextFormat textFormat = new TextFormat();
        textFormat.setColor("#FFFFFF");
        text.setDefaultFormat(textFormat);
        commonMessageData.displayText = text;
        return dzVar;
    }
}
