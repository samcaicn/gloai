package com.bytedance.android.livesdk.gift.fastgift;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: FastGiftLoggerHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\u0004H\u0007J$\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007JP\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/fastgift/FastGiftLoggerHelper;", "", "()V", "logConfirmShow", "", "logFirstTimeRechargeGuideClicked", "logFirstTimeRechargeGuideShow", "logFirstTimeRechargeSuccess", "logIconClicked", "isVertical", "", "logIconShow", "logSendFastGiftSuccess", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "giftId", "", "logSendGift", "giftValue", "count", "", "context", "Landroid/content/Context;", "sendGiftResult", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.fastgift.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FastGiftLoggerHelper {
    public static final FastGiftLoggerHelper a = new FastGiftLoggerHelper();

    private FastGiftLoggerHelper() {
    }

    @JvmStatic
    public static final void a() {
        com.bytedance.android.livesdk.log.h.a().a("shortcut_gift_show", new Object[]{Room.class, new s().a("live_detail").c("bottom_tab").b("live").f("other")});
    }

    @JvmStatic
    public static final void a(boolean z) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("room_orientation", z ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        com.bytedance.android.livesdk.log.h.a().a("shortcut_gift_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s().b("live").f("click").a("live_detail").c("bottom_tab")});
    }

    @JvmStatic
    public static final void a(long j, long j2, int i, boolean z, Room room, Context context, com.bytedance.ies.sdk.widgets.a aVar, j jVar) {
        String str;
        String ownerUserId;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i <= 0) {
            return;
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("gift_type", "convenient_gift");
        map.put("gift_cnt", String.valueOf(i));
        map.put("gift_id", String.valueOf(j));
        map.put("money", String.valueOf(i * j2));
        map.put("request_page", "shortcut");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(j), Integer.valueOf(i));
        String a2 = com.bytedance.android.livesdk.gift.d.a_.a(hashMap);
        l.b(a2, "GiftInfoLogUtil.mapToString(giftInfo)");
        map.put("gift_info", a2);
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        String str2 = "";
        if (iWalletService == null || (str = String.valueOf(iWalletService.isFirstConsume(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a()))) == null) {
            str = "";
        }
        map.put("is_first_consume", str);
        String str3 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        map.put("growth_deepevent", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        map.put("room_orientation", z ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        IService a3 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
        l.b(a3, "ServiceManager.getServic…dcastService::class.java)");
        if (!((IBroadcastService) ZeusTransformUtils.preCheckCast(a3, IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
            str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map.put("is_gaming", str3);
        map.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(room), Map.class, "com.byted.broadcast.lite"));
        map.put("live_type", ar.a.a(room != null ? room.getStreamType() : null));
        if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
            str2 = ownerUserId;
        }
        map.put("to_user_id", str2);
        map.put("to_user_type", "anchor");
        map.put("gift_source", String.valueOf(126));
        if (room == null || room.autoCover != 0) {
            map.put("cover_type", (room == null || room.autoCover != 1) ? "other" : "autocover");
        }
        if (aVar != null) {
            Object b = aVar.b("data_link_state", 0);
            l.b(b, "dataCenter.get(WidgetCon…kControlWidget.MODE_NONE)");
            String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Number) ZeusTransformUtils.preCheckCast(b, Number.class, "com.byted.broadcast.lite")).intValue());
            l.b(changeMode2String, "giftScene");
            map.put("send_gift_scene", changeMode2String);
        }
        LiveAccessibilityHelper.a((Map<String, String>) map, context2);
        if (jVar == null) {
            com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
            IService a5 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class);
            l.b(a5, "ServiceManager.getServic…inkPkService::class.java)");
            a4.a("livesdk_send_gift", map, new Object[]{p.class, new s().a("live_detail").c("bottom_tab").b("live_interact").f("other"), Room.class, ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(a5, com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog(), u.class, com.bytedance.android.livesdk.log.model.j.a()});
            return;
        }
        com.bytedance.android.livesdk.log.h a6 = com.bytedance.android.livesdk.log.h.a();
        IService a7 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class);
        l.b(a7, "ServiceManager.getServic…inkPkService::class.java)");
        a6.a("livesdk_send_gift", map, new Object[]{p.class, new s().a("live_detail").c("bottom_tab").b("live_interact").f("other"), Room.class, com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar), ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(a7, com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog(), u.class, com.bytedance.android.livesdk.log.model.j.a()});
    }

    @JvmStatic
    public static final void a(com.bytedance.ies.sdk.widgets.a aVar, Room room, long j) {
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        if (room == null || (findGiftById = GiftManager.inst().findGiftById(j)) == null) {
            return;
        }
        if (aVar == null) {
            l.a();
        }
        GiftLogUtils.a(findGiftById, room, aVar);
    }

    @JvmStatic
    public static final void b() {
        com.bytedance.android.livesdk.log.h.a().a("shortcut_popup_show", new Object[]{Room.class, s.class});
    }
}
