package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.core.model.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GiftDialogStateMachine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(e eVar, d dVar) {
        Object b = dVar.b();
        int a = dVar.a();
        if (a == 1) {
            eVar.a(0);
            return;
        }
        if (a == 10) {
            eVar.a(2);
            if (ZeusTransformUtils.instanceOf(b, b.class)) {
                eVar.a((b) ZeusTransformUtils.preCheckCast(b, b.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (a == 5) {
            eVar.a(1);
            if (ZeusTransformUtils.instanceOf(b, Integer.class)) {
                eVar.b(((Integer) ZeusTransformUtils.preCheckCast(b, Integer.class, "com.byted.broadcast.lite")).intValue());
                eVar.a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) null);
                return;
            }
            return;
        }
        if (a == 6) {
            eVar.a(2);
            if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class)) {
                eVar.a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (a == 7) {
            eVar.a(3);
            if (ZeusTransformUtils.instanceOf(b, Integer.class)) {
                eVar.c(((Integer) ZeusTransformUtils.preCheckCast(b, Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        if (a == 12) {
            eVar.c(0);
            eVar.a(eVar.b() != null ? eVar.b().s() : 0L, 0);
            return;
        }
        if (a == 13) {
            eVar.a(4);
            return;
        }
        if (a == 21) {
            if (ZeusTransformUtils.instanceOf(b, c.class)) {
                eVar.a((c) ZeusTransformUtils.preCheckCast(b, c.class, "com.byted.broadcast.lite"));
            }
        } else {
            if (a != 22) {
                switch (a) {
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        eVar.a(5);
                        return;
                    case 17:
                        eVar.a(8);
                        return;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        eVar.a(6);
                        return;
                    case 19:
                        if (ZeusTransformUtils.instanceOf(b, Boolean.class)) {
                            eVar.b(((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
            eVar.a(7);
        }
    }
}
