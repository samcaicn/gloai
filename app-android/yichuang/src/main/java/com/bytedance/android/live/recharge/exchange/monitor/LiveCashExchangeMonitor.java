package com.bytedance.android.live.recharge.exchange.monitor;

import com.bytedance.android.live.base.c_.a;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.c;
import com.bytedance.android.live.recharge.exchange.model.IncomeExchangeOrder;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveCashExchangeMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0016\u0010\u0016\u001a\u00020\u000f2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018J\u0010\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0015\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u001dJ,\u0010\u001e\u001a\u00020\u000f2\"\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010 j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`!H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/monitor/LiveCashExchangeMonitor;", "", "()V", "ERROR_CREATE_ORDER", "", "ERROR_DIAMOND_LIST", "ERROR_SYNC_FAIL", "KEY_ANCHOR_ID", "", "KEY_ERROR_CODE", "KEY_ERROR_MSG", "KEY_ROOM_ID", "SERVICE_CASH_EXCHANGE_ERROR", "SERVICE_CASH_EXCHANGE_SUCCESS", "onCreateOrderError", "", "throwable", "", "onCreateOrderSuccess", "createOrderResult", "Lcom/bytedance/android/live/recharge/exchange/model/IncomeExchangeOrder;", "onDiamondListError", "onDiamondListSuccess", "list", "", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "onIncomeInfoSyncError", "onIncomeInfoSyncSuccess", "balance", "(Ljava/lang/Integer;)V", "putCommonParams", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveCashExchangeMonitor {
    public static final LiveCashExchangeMonitor a = new LiveCashExchangeMonitor();

    private LiveCashExchangeMonitor() {
    }

    public final void a(Integer num) {
        HashMap<String, Object> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("cash_balance", String.valueOf(num));
        glide.a("ttlive_income_exchange_success", 0, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttlive_exchange", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void a(Throwable th) {
        HashMap<String, Object> hashMap = new HashMap<>();
        a(hashMap);
        if (th != null && ZeusTransformUtils.instanceOf(th, a.class)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", String.valueOf(((a) ZeusTransformUtils.preCheckCast(th, a.class, "com.byted.broadcast.lite")).b()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_message", String.valueOf(th.getMessage()));
        }
        glide.a("ttlive_income_exchange_error", 11, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttlive_exchange", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void a(List<? extends ChargeDeal> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        HashMap<String, Object> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("diamond_list", String.valueOf(list2));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        c rechargeCenter = ((IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter();
        l.b(rechargeCenter, "ServiceManager.getServic…        .rechargeCenter()");
        map.put("current_balance", Integer.valueOf(rechargeCenter.getExchangeInfo().getExchangeBalance()));
        glide.a("ttlive_income_exchange_success", 0, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttlive_exchange", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void b(Throwable th) {
        HashMap<String, Object> hashMap = new HashMap<>();
        a(hashMap);
        if (th != null && ZeusTransformUtils.instanceOf(th, a.class)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", String.valueOf(((a) ZeusTransformUtils.preCheckCast(th, a.class, "com.byted.broadcast.lite")).b()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_message", String.valueOf(th.getMessage()));
        }
        glide.a("ttlive_income_exchange_error", 12, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttlive_exchange", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void a(IncomeExchangeOrder incomeExchangeOrder) {
        HashMap<String, Object> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("order_id", String.valueOf(incomeExchangeOrder != null ? incomeExchangeOrder.getOrderId() : null));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("extra", String.valueOf(incomeExchangeOrder != null ? incomeExchangeOrder.getExtra() : null));
        glide.a("ttlive_income_exchange_success", 0, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttlive_exchange", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void c(Throwable th) {
        HashMap<String, Object> hashMap = new HashMap<>();
        a(hashMap);
        if (th != null && ZeusTransformUtils.instanceOf(th, a.class)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", String.valueOf(((a) ZeusTransformUtils.preCheckCast(th, a.class, "com.byted.broadcast.lite")).b()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_message", String.valueOf(th.getMessage()));
        }
        glide.a("ttlive_income_exchange_error", 12, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttlive_exchange", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    private final void a(HashMap<String, Object> hashMap) {
        Room currentRoom;
        Room currentRoom2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar = (m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite");
        String str = null;
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf((mVar == null || (currentRoom2 = mVar.getCurrentRoom()) == null) ? null : Long.valueOf(currentRoom2.getId())));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar2 = (m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar2 != null && (currentRoom = mVar2.getCurrentRoom()) != null) {
            str = currentRoom.getOwnerUserId();
        }
        map2.put("anchor_id", String.valueOf(str));
    }
}
