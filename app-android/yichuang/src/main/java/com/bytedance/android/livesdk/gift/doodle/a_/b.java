package com.bytedance.android.livesdk.gift.doodle.a_;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.ag;
import com.bytedance.android.livesdk.message.model.ah;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: DoodleGiftMessageAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public com.bytedance.android.livesdk.gift.doodle.d_.b a(Object... objArr) {
        af afVar = (af) ZeusTransformUtils.preCheckCast(objArr[0], af.class, "com.byted.broadcast.lite");
        ag j = afVar.j();
        User user = null;
        if (j == null || j.a() == null || j.a().isEmpty()) {
            return null;
        }
        com.bytedance.android.livesdk.gift.doodle.d_.b bVar = new com.bytedance.android.livesdk.gift.doodle.d_.b(afVar.getBaseMessage().messageId);
        bVar.a(j.b(), j.c());
        List<ah> a = j.a();
        float a2 = ((ah) ZeusTransformUtils.preCheckCast(a.get(0), ah.class, "com.byted.broadcast.lite")).a();
        float a3 = ((ah) ZeusTransformUtils.preCheckCast(a.get(0), ah.class, "com.byted.broadcast.lite")).a();
        float b = ((ah) ZeusTransformUtils.preCheckCast(a.get(0), ah.class, "com.byted.broadcast.lite")).b();
        float b2 = ((ah) ZeusTransformUtils.preCheckCast(a.get(0), ah.class, "com.byted.broadcast.lite")).b();
        float f = b;
        float f2 = a3;
        float f3 = a2;
        int i = 0;
        for (int i2 = 0; i2 < a.size(); i2++) {
            ah ahVar = (ah) ZeusTransformUtils.preCheckCast(a.get(i2), ah.class, "com.byted.broadcast.lite");
            bVar.a(ahVar.a(), ahVar.b(), com.bytedance.android.livesdk.gift.platform.core.utils.a.a(ahVar.c()));
            if (ahVar.a() > f2) {
                f2 = ahVar.a();
            } else if (ahVar.a() < f3) {
                f3 = ahVar.a();
            }
            if (ahVar.b() > b2) {
                b2 = ahVar.b();
            } else if (ahVar.b() < f) {
                f = ahVar.b();
            }
            com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(ahVar.c());
            if (findGiftById != null && findGiftById.e() > 0) {
                i += findGiftById.e();
            }
        }
        bVar.a(i);
        if (afVar.k() != null && !TextUtils.isEmpty(afVar.k().getId())) {
            user = afVar.k();
        }
        float f4 = f2 - f3;
        if (f4 > 0.0f) {
            bVar.a(f4);
        }
        float f5 = b2 - f;
        if (f5 > 0.0f) {
            bVar.b(f5);
        }
        bVar.b(f3, f);
        bVar.a(afVar.getBaseMessage().getDescribe());
        bVar.a(afVar.f());
        bVar.b(user);
        bVar.a(afVar.i());
        return bVar;
    }
}
