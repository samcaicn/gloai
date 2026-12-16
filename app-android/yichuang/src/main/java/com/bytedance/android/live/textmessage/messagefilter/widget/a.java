package com.bytedance.android.live.textmessage.messagefilter.widget;

import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.ag;
import com.bytedance.android.livesdk.message.model.ah;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftTextWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getTotalPiece", "", "Lcom/bytedance/android/livesdk/message/model/DoodleGiftMessage;", "livetextmessage-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a {
    public static final int a(af afVar) {
        List<ah> a;
        l.d(afVar, "$this$getTotalPiece");
        ag j = afVar.j();
        int i = 0;
        if (j != null && (a = j.a()) != null && a.isEmpty()) {
            return 0;
        }
        ag j2 = afVar.j();
        l.b(j2, "compose");
        List<ah> a2 = j2.a();
        l.b(a2, "compose.points");
        Iterator<ah> it = a2.iterator();
        while (it.hasNext()) {
            ah ahVar = (ah) ZeusTransformUtils.preCheckCast(it.next(), ah.class, "com.byted.broadcast.lite");
            IGiftService iGiftService = (IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.gift.model.c findGiftById = iGiftService != null ? iGiftService.findGiftById(ahVar.c()) : null;
            if (findGiftById != null && findGiftById.e() > 0) {
                i += findGiftById.e();
            }
        }
        return i;
    }
}
