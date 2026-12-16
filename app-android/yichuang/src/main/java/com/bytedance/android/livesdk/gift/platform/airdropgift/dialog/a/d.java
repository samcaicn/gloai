package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AirdropGiftDialogStateMachine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(c cVar, b bVar) {
        Object b = bVar.b();
        int a = bVar.a();
        if (a == 1) {
            cVar.a(0);
            return;
        }
        if (a == 10) {
            cVar.a(2);
            if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.core.model.b.class)) {
                cVar.a((com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (a == 16) {
            cVar.a(5);
            return;
        }
        if (a == 5) {
            cVar.a(1);
            if (ZeusTransformUtils.instanceOf(b, Integer.class)) {
                cVar.b(((Integer) ZeusTransformUtils.preCheckCast(b, Integer.class, "com.byted.broadcast.lite")).intValue());
                cVar.a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) null);
                return;
            }
            return;
        }
        if (a == 6) {
            cVar.a(2);
            if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class)) {
                cVar.a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (a == 7) {
            cVar.a(3);
            if (ZeusTransformUtils.instanceOf(b, Integer.class)) {
                cVar.c(((Integer) ZeusTransformUtils.preCheckCast(b, Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        if (a == 12) {
            cVar.c(0);
            cVar.a(cVar.b() != null ? cVar.b().s() : 0L, 0);
            return;
        }
        if (a == 13) {
            cVar.a(4);
            return;
        }
        if (a == 18) {
            cVar.a(6);
            return;
        }
        if (a == 19) {
            if (ZeusTransformUtils.instanceOf(b, Boolean.class)) {
                cVar.b(((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            }
        } else if (a != 21) {
            if (a != 22) {
                return;
            }
            cVar.a(7);
        } else if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.model.c.class)) {
            cVar.a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
        }
    }
}
