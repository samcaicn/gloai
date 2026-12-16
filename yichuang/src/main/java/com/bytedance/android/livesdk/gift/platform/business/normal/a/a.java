package com.bytedance.android.livesdk.gift.platform.business.normal.a;

import android.content.Context;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.normal.e.b;
import com.bytedance.android.livesdk.gift.platform.business.tray.BigGiftTrayMessage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.ah;
import com.bytedance.android.livesdk.message.model.bb;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* compiled from: NormalGiftAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public b a(Object... objArr) {
        return a((bb) ZeusTransformUtils.preCheckCast(objArr[0], bb.class, "com.byted.broadcast.lite"), (c) ZeusTransformUtils.preCheckCast(objArr[1], c.class, "com.byted.broadcast.lite"), (User) ZeusTransformUtils.preCheckCast(objArr[2], User.class, "com.byted.broadcast.lite"), true);
    }

    public b a(bb bbVar, c cVar, User user, boolean z) {
        String str;
        String str2;
        boolean z2;
        User user2;
        boolean z3;
        b bigGiftTrayMessage;
        boolean z4;
        String c = cVar.c();
        int o = bbVar.o();
        int p = bbVar.p();
        String str3 = null;
        if (bbVar.l() == 1) {
            str3 = GsonHelper.get().toJson(bbVar.i());
            str = bbVar.getBaseMessage().getDescribe();
            if (str != null) {
                String[] split = str.split(":");
                if (split.length > 1) {
                    str = split[1];
                }
            }
        } else {
            str = null;
        }
        if (str3 == null) {
            str3 = "";
        }
        if (str == null) {
            str = "";
        }
        if (bbVar.n() == null || TextUtils.isEmpty(bbVar.n().getId()) || (user != null && TextUtils.equals(bbVar.n().getId(), user.getId()))) {
            str2 = c;
            z2 = true;
            user2 = user;
        } else {
            user2 = bbVar.n();
            str2 = a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_send_to, "string", "ttlive_gift_send_to"), user2.getNickName());
            z2 = false;
        }
        long j = bbVar.getBaseMessage().messageId;
        b.a aVar = bbVar.p() > 1 ? b.a.group : b.a.normal;
        boolean F = cVar.F();
        if (z) {
            z3 = z2;
            bigGiftTrayMessage = new b(j, bbVar.g());
            z4 = F;
        } else {
            z3 = z2;
            z4 = F;
            bigGiftTrayMessage = new BigGiftTrayMessage(j, bbVar.g(), true);
        }
        bigGiftTrayMessage.c(str3);
        bigGiftTrayMessage.b(str);
        bigGiftTrayMessage.b(bbVar.l() == 1);
        bigGiftTrayMessage.c(o);
        bigGiftTrayMessage.a(p);
        bigGiftTrayMessage.a(bbVar.q());
        bigGiftTrayMessage.a(cVar.b());
        bigGiftTrayMessage.a(str2);
        bigGiftTrayMessage.a(bbVar.i());
        bigGiftTrayMessage.b(user2);
        bigGiftTrayMessage.b(cVar.e());
        bigGiftTrayMessage.a(z3);
        bigGiftTrayMessage.a(aVar);
        bigGiftTrayMessage.a(cVar.r());
        bigGiftTrayMessage.a(bbVar);
        bigGiftTrayMessage.c(z4);
        bigGiftTrayMessage.a(bbVar.m());
        return bigGiftTrayMessage;
    }

    public b a(af afVar, User user) {
        String describe = afVar.getBaseMessage().getDescribe();
        boolean z = true;
        int i = 0;
        if (afVar.k() != null && !TextUtils.isEmpty(afVar.k().getId()) && (user == null || !TextUtils.equals(afVar.k().getId(), user.getId()))) {
            user = afVar.k();
            describe = a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_send_to, "string", "ttlive_gift_send_to"), user.getNickName());
            z = false;
        }
        if (afVar.j() != null && afVar.j().a() != null) {
            Iterator<ah> it = afVar.j().a().iterator();
            while (it.hasNext()) {
                c findGiftById = GiftManager.inst().findGiftById(((ah) ZeusTransformUtils.preCheckCast(it.next(), ah.class, "com.byted.broadcast.lite")).c());
                if (findGiftById != null && findGiftById.e() > 0) {
                    i += findGiftById.e();
                }
            }
        }
        BigGiftTrayMessage bigGiftTrayMessage = new BigGiftTrayMessage(afVar.getBaseMessage().messageId, afVar.e(), false);
        bigGiftTrayMessage.a(b.a.normal);
        bigGiftTrayMessage.c(afVar.f() != null ? GsonHelper.get().toJson(afVar.f()) : "");
        bigGiftTrayMessage.a(describe);
        bigGiftTrayMessage.a(z);
        bigGiftTrayMessage.b(user);
        bigGiftTrayMessage.a(afVar.f());
        bigGiftTrayMessage.b(i);
        bigGiftTrayMessage.a(afVar.i());
        return bigGiftTrayMessage;
    }

    public b a(com.bytedance.android.livesdk.message.model.c cVar, User user) {
        String describe = cVar.getBaseMessage().getDescribe();
        boolean z = false;
        if (cVar.j() == null || TextUtils.isEmpty(cVar.j().getId()) || (user != null && TextUtils.equals(cVar.j().getId(), user.getId()))) {
            z = true;
        } else {
            user = cVar.j();
            describe = a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_send_to, "string", "ttlive_gift_send_to"), user.getNickName());
        }
        BigGiftTrayMessage bigGiftTrayMessage = new BigGiftTrayMessage(cVar.getBaseMessage().messageId, 0L, false);
        bigGiftTrayMessage.a(b.a.normal);
        bigGiftTrayMessage.c(cVar.i() != null ? GsonHelper.get().toJson(cVar.i()) : "");
        bigGiftTrayMessage.a(describe);
        bigGiftTrayMessage.a(z);
        bigGiftTrayMessage.b(user);
        bigGiftTrayMessage.a(cVar.i());
        return bigGiftTrayMessage;
    }

    private String a(int i, Object... objArr) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (objArr != null && objArr.length > 0) {
            return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(i, objArr);
        }
        return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(i);
    }
}
