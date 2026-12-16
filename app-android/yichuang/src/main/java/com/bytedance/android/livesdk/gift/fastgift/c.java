package com.bytedance.android.livesdk.gift.fastgift;

import com.bytedance.android.live.room.m;
import com.bytedance.android.live.room.p;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FastGiftMutexHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"canShowFastGift", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c {
    public static final boolean a(com.bytedance.ies.sdk.widgets.a aVar) {
        if (l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
            return true;
        }
        p pVar = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).toolbarManagerHelper();
        return (pVar.c().a(ToolbarButton.RECHARGE_GUIDE) || pVar.c().a(ToolbarButton.AIRDROP_GIFT) || pVar.c().a(ToolbarButton.USER_FIRST_RECHARGE) || pVar.c().a(ToolbarButton.CASH_EXCHANGE)) ? false : true;
    }
}
