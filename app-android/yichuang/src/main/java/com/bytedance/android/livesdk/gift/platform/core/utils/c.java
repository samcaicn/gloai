package com.bytedance.android.livesdk.gift.platform.core.utils;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftLogUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002¨\u0006\u0004"}, d2 = {"getCurrentGiftScene", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(a aVar) {
        Integer num;
        int i = 0;
        if (aVar != null && (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) != null) {
            i = num.intValue();
        }
        String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(i);
        l.b(changeMode2String, "ServiceManager.getServic…).changeMode2String(mode)");
        return changeMode2String;
    }
}
