package com.bytedance.android.live.recharge.util;

import com.bytedance.android.live.wallet.a_;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveRechargeDataConverter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/recharge/util/LiveRechargeDataConverter;", "", "()V", "buildDetailChargeDeal", "Lcom/bytedance/android/live/wallet/DetailChargeDeal;", "roomId", "", "requestPage", "", "tradeType", "", "deal", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "payProgressConverter", "progress", "payResultStatusConverter", "Lcom/bytedance/android/live/recharge/pay/PayResult;", "walletPayResult", "Lcom/bytedance/android/live/wallet/IWalletService$WalletPayResult;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRechargeDataConverter {
    public static final LiveRechargeDataConverter a = new LiveRechargeDataConverter();

    private LiveRechargeDataConverter() {
    }

    public final a a(long j, String str, int i, ChargeDeal chargeDeal) {
        l.d(chargeDeal, "deal");
        a a2 = new a.C0032a().b(chargeDeal.getId()).b(chargeDeal.getPrice()).a(i).a(j).a(str).a();
        l.b(a2, "DetailChargeDeal.Builder…\n                .build()");
        return a2;
    }
}
