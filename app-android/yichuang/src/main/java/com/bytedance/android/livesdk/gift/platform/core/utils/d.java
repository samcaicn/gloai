package com.bytedance.android.livesdk.gift.platform.core.utils;

import android.content.res.Resources;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.gift.effect.b.a;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.model.g;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.model.h;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.u.c.y;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: GiftModelConstructHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    public static bb a(long j, j jVar, User user) {
        return a(j, jVar, null, user);
    }

    public static bb a(long j, j jVar, User user, User user2) {
        User user3;
        bb bbVar = new bb();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = jVar.e();
        commonMessageData.showMsg = true;
        commonMessageData.describe = jVar.i();
        commonMessageData.displayText = jVar.b();
        bbVar.setBaseMessage(commonMessageData);
        Text text = jVar.b;
        if (text != null && !CollectionUtils.isEmpty(text.getPieces())) {
            Iterator it = text.getPieces().iterator();
            while (it.hasNext()) {
                TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
                if (textPiece.getUserValue() != null && textPiece.getUserValue().getUser() != null && a(textPiece.getUserValue().getUser(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                    user3 = textPiece.getUserValue().getUser();
                    break;
                }
            }
        }
        user3 = null;
        if (user3 != null) {
            bbVar.a(user3);
        } else if (user2 != null) {
            bbVar.a(user2);
        } else {
            bbVar.a(User.from(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a()));
        }
        List<g> o = jVar.o();
        if (o != null && !o.isEmpty()) {
            bbVar.a(((g) ZeusTransformUtils.preCheckCast(o.get(0), g.class, "com.byted.broadcast.lite")).h);
        }
        bbVar.a(jVar.f());
        bbVar.b(jVar.g());
        bbVar.b(jVar.h());
        bbVar.a(jVar.d());
        bbVar.b(user);
        bbVar.d(jVar.j());
        bbVar.e(jVar.k());
        bbVar.c(jVar.l());
        bbVar.m = true;
        bbVar.isLocalInsertMsg = true;
        bbVar.a(jVar.a);
        return bbVar;
    }

    public static List<bb> b(long j, j jVar, User user, User user2) {
        List<g> o;
        ArrayList arrayList = new ArrayList();
        if (jVar == null || (o = jVar.o()) == null) {
            return arrayList;
        }
        Iterator<g> it = o.iterator();
        while (it.hasNext()) {
            g gVar = (g) ZeusTransformUtils.preCheckCast(it.next(), g.class, "com.byted.broadcast.lite");
            bb bbVar = new bb();
            CommonMessageData commonMessageData = new CommonMessageData();
            commonMessageData.roomId = j;
            commonMessageData.messageId = gVar.g;
            commonMessageData.showMsg = true;
            commonMessageData.describe = gVar.b;
            commonMessageData.displayText = gVar.a;
            bbVar.setBaseMessage(commonMessageData);
            Text text = gVar.a;
            User user3 = null;
            if (text != null && !CollectionUtils.isEmpty(text.getPieces())) {
                Iterator it2 = text.getPieces().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it2.next(), TextPiece.class, "com.byted.broadcast.lite");
                    if (textPiece.getUserValue() != null && textPiece.getUserValue().getUser() != null && a(textPiece.getUserValue().getUser(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                        user3 = textPiece.getUserValue().getUser();
                        break;
                    }
                }
            }
            if (user3 != null) {
                bbVar.a(user3);
            } else if (user2 != null) {
                bbVar.a(user2);
            } else {
                bbVar.a(User.from(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a()));
            }
            bbVar.a(gVar.e);
            bbVar.b(jVar.g());
            bbVar.b(jVar.h());
            bbVar.a(gVar.c);
            bbVar.b(user);
            bbVar.d(gVar.f);
            bbVar.e(gVar.d);
            bbVar.c(jVar.l());
            bbVar.m = true;
            bbVar.isLocalInsertMsg = true;
            bbVar.a(jVar.a);
            bbVar.a(gVar.h);
            arrayList.add(bbVar);
        }
        return arrayList;
    }

    private static boolean a(User user, String str) {
        return TextUtils.equals(user.getId(), str);
    }

    public static bb a(long j, h hVar, User user) {
        bb bbVar = new bb();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = hVar.a();
        commonMessageData.showMsg = true;
        bbVar.setBaseMessage(commonMessageData);
        bbVar.e(1);
        if (user != null) {
            bbVar.a(user);
        } else {
            bbVar.a(User.from(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a()));
        }
        bbVar.d(hVar.b());
        bbVar.b(0);
        bbVar.a(hVar.c());
        bbVar.m = true;
        return bbVar;
    }

    public static y a(j jVar) {
        c findGiftById = GiftManager.inst().findGiftById(jVar.d());
        return new y(jVar.d(), findGiftById, jVar.m, jVar.u, jVar.v, jVar.j(), jVar.j, jVar.k(), findGiftById == null ? 0 : findGiftById.e());
    }

    public static a a(bb bbVar, User user) {
        c findGiftById;
        String c;
        if (bbVar == null || bbVar.getMessageId() == 0 || bbVar.i() == null || (findGiftById = GiftManager.inst().findGiftById(bbVar.g())) == null) {
            return null;
        }
        String b = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").b(findGiftById.q());
        if (bbVar.n() == null || TextUtils.isEmpty(bbVar.n().getId()) || (user != null && TextUtils.equals(bbVar.n().getId(), user.getId()))) {
            c = findGiftById.c();
        } else {
            Resources resources = an.getResources();
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_gift_send_to, "string", "ttlive_gift_send_to");
            Object[] objArr = new Object[1];
            objArr[0] = com.bytedance.android.livesdk.message.j.a(bbVar.n()) == null ? "" : com.bytedance.android.livesdk.message.j.a(bbVar.n());
            c = resources.getString(mapRes, objArr);
        }
        return new a().a(bbVar.getMessageId()).b(findGiftById.q()).a(findGiftById.e()).a(b).a(bbVar.r()).a(bbVar.n()).b(bbVar.i()).b(c).a(bbVar.f()).c(findGiftById.d()).b(bbVar.h()).c(bbVar.e()).d(bbVar.v());
    }

    public static a a(com.bytedance.android.livesdk.message.model.c cVar) {
        if (cVar == null || cVar.getMessageId() == 0) {
            return null;
        }
        String b = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").b(cVar.e());
        Spannable spannableString = new SpannableString("");
        if (cVar.f() != null) {
            String defaultPattern = cVar.f().getDefaultPattern();
            e.a a = com.bytedance.android.livesdk.chatroom.textmessage.e.a();
            a.d(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_height_color, "color", "ttlive_text_message_height_color")));
            spannableString = com.bytedance.android.livesdk.chatroom.textmessage.e.a(defaultPattern, cVar.f(), a).a();
        }
        return new a().a(cVar.getMessageId()).b(cVar.e()).a(b).a(true).a(cVar.j()).b(cVar.i()).b(cVar.g()).c(cVar.h()).a(spannableString).c(cVar.d());
    }
}
