package com.bytedance.android.live.profit.api;

import com.bytedance.android.live.profit.lottery.ILotteryContext;
import com.bytedance.android.live.profit.privilege.IPrivilegeContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.IEventMember;
import kotlin.Metadata;

/* compiled from: IProfitContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/profit/api/IProfitContext;", "", "lotteryContext", "Lcom/bytedance/live/datacontext/IConstantNullable;", "Lcom/bytedance/android/live/profit/lottery/ILotteryContext;", "getLotteryContext", "()Lcom/bytedance/live/datacontext/IConstantNullable;", "onInteractionLayerCreated", "Lcom/bytedance/live/datacontext/IEventMember;", "Lcom/bytedance/android/live/profit/api/InteractionLayerInfo;", "getOnInteractionLayerCreated", "()Lcom/bytedance/live/datacontext/IEventMember;", "privilegeContext", "Lcom/bytedance/android/live/profit/privilege/IPrivilegeContext;", "getPrivilegeContext", "redPacketService", "Lcom/bytedance/android/live/redpacket/api/IRedPacketService;", "getRedPacketService", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.api.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IProfitContext {
    t<InteractionLayerInfo> a();

    r<? extends ILotteryContext> b();

    r<? extends IPrivilegeContext> c();
}
