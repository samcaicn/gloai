package com.bytedance.android.live.recharge.util;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.setting.HostSettingCache;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveRechargeUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\nJ\u0006\u0010\u0010\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\nJ\u0006\u0010\u001a\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/recharge/util/LiveRechargeUtils;", "", "()V", "EXCHANGE_DIAMOND_LIMIT", "", "EXCHANGE_FILED", "", "EXCHANGE_INTERFACE_FILED", "SHOW_FAST_EXCHANGE_BALANCE", "canExchangeDiamond", "", "needDiamond", "", "cashExchangeGiftAutoSend", "cashExchangeNotEnough", "enableCashExchange", "enableDiamondExchange", "enableExchangeBuyAndSendDialog", "enableExchangeNewStyle", "exchangeAuthorizeEnable", "getExchangeAmount", "exchangeAmount", "setCashExchangeGiftAutoSend", "", "autoSend", "showCashExchangeEntrance", "showCashExchangeFastEntrance", "liverecharge-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRechargeUtils {
    public static final LiveRechargeUtils a = new LiveRechargeUtils();

    private LiveRechargeUtils() {
    }

    public final boolean a() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(d.a(HostSettingKey.LIVE_SAAS_CASH_EXCHANGE_ENABLE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final boolean b() {
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_SAAS_DIAMOND_EXCHANGE_ENABLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_SAAS_DIAMOND_EXCHANGE_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_SAA…OND_EXCHANGE_ENABLE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final boolean c() {
        if (a()) {
            c<Boolean> cVar = b.bQ;
            l.b(cVar, "LivePluginProperties.CAS…XCHANGE_GIFT_SEND_CHECKED");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(d.a(HostSettingKey.LIVE_SAAS_CASH_EXCHANGE_NEW_STYLE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final boolean e() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(d.a(HostSettingKey.LIVE_EXCHANGE_AUTHORIZE_ENABLE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final boolean f() {
        com.bytedance.android.live.recharge.api.c rechargeCenter = ((IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter();
        l.b(rechargeCenter, "ServiceManager.getServic…ss.java).rechargeCenter()");
        return rechargeCenter.getExchangeInfo().getExchangeBalance() < 10;
    }

    public final void a(boolean z) {
        c<Boolean> cVar = b.dg;
        l.b(cVar, "LivePluginProperties.CASH_EXCHANGE_GIFT_SEND_AUTO");
        cVar.setValue(Boolean.valueOf(z));
    }

    public final boolean g() {
        c<Boolean> cVar = b.dg;
        l.b(cVar, "LivePluginProperties.CASH_EXCHANGE_GIFT_SEND_AUTO");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.CAS…ANGE_GIFT_SEND_AUTO.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final boolean h() {
        com.bytedance.android.live.recharge.api.c rechargeCenter;
        IRechargeService iRechargeService = (IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite");
        ExchangeInfo exchangeInfo = (iRechargeService == null || (rechargeCenter = iRechargeService.rechargeCenter()) == null) ? null : rechargeCenter.getExchangeInfo();
        return exchangeInfo != null && a.a() && exchangeInfo.isFirstExchange() && exchangeInfo.getExchangeBalance() >= 10;
    }

    public final boolean a(long j) {
        com.bytedance.android.live.recharge.api.c rechargeCenter;
        IRechargeService iRechargeService = (IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite");
        ExchangeInfo exchangeInfo = (iRechargeService == null || (rechargeCenter = iRechargeService.rechargeCenter()) == null) ? null : rechargeCenter.getExchangeInfo();
        if (exchangeInfo == null) {
            return false;
        }
        LiveRechargeUtils liveRechargeUtils = a;
        return liveRechargeUtils.a() && ((long) exchangeInfo.getExchangeDiamond()) >= j && liveRechargeUtils.c();
    }

    public final String a(int i) {
        return i == -1 ? "--" : String.valueOf(i);
    }
}
