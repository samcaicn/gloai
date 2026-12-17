package com.bytedance.android.live.profit.api;

import com.bytedance.android.live.profit.lottery.ILotteryContext;
import com.bytedance.android.live.profit.privilege.IPrivilegeContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.h;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: Profit.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0012\u001a\u00020\u0013*\u00020\u000eH\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/profit/api/Profit;", "", "()V", "lotteryContext", "Lcom/bytedance/android/live/profit/lottery/ILotteryContext;", "lotteryContext$annotations", "getLotteryContext", "()Lcom/bytedance/android/live/profit/lottery/ILotteryContext;", "privilegeContext", "Lcom/bytedance/android/live/profit/privilege/IPrivilegeContext;", "privilegeContext$annotations", "getPrivilegeContext", "()Lcom/bytedance/android/live/profit/privilege/IPrivilegeContext;", "profitContext", "Lcom/bytedance/android/live/profit/api/IProfitContext;", "profitContext$annotations", "getProfitContext", "()Lcom/bytedance/android/live/profit/api/IProfitContext;", "share", "", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.api.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class Profit {
    public static final Profit a = new Profit();

    private Profit() {
    }

    @JvmStatic
    public static final void a(IProfitContext iProfitContext) {
        IProfitContext iProfitContext2 = (IProfitContext) ZeusTransformUtils.wrapperContextForParams(iProfitContext, IProfitContext.class, "com.byted.broadcast.lite");
        l.d(iProfitContext2, "$this$share");
        h.a((g) ZeusTransformUtils.preCheckCast(iProfitContext2, g.class, "com.byted.broadcast.lite"), IProfitContext.class);
    }

    public static final IProfitContext a() {
        g a2 = j.a(IProfitContext.class);
        if (!ZeusTransformUtils.instanceOf(a2, IProfitContext.class)) {
            a2 = null;
        }
        return (IProfitContext) ZeusTransformUtils.preCheckCast(a2, IProfitContext.class, "com.byted.broadcast.lite");
    }

    public static final ILotteryContext b() {
        r<? extends ILotteryContext> b;
        IProfitContext a2 = a();
        if (a2 == null || (b = a2.b()) == null) {
            return null;
        }
        return (ILotteryContext) ZeusTransformUtils.preCheckCast(b.c(), ILotteryContext.class, "com.byted.broadcast.lite");
    }

    public static final IPrivilegeContext c() {
        r<? extends IPrivilegeContext> c;
        IProfitContext a2 = a();
        if (a2 == null || (c = a2.c()) == null) {
            return null;
        }
        return (IPrivilegeContext) ZeusTransformUtils.preCheckCast(c.c(), IPrivilegeContext.class, "com.byted.broadcast.lite");
    }
}
