package com.bytedance.android.livesdk.gift.platform.core.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.room.k;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.eb;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IMutableNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: SendGiftUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0004H\u0002J6\u0010\n\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\"\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ,\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\t\u001a\u00020\u0004J\u0012\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0002J.\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u0004H\u0002J.\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0004H\u0002¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/utils/SendGiftUtils;", "", "()V", "handleMoneyNotEnough", "", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isAnchor", "handleSendGiftFail", "", "e", "", "runnable", "Ljava/lang/Runnable;", "allowCharge", "", "handleSendGiftSuccess", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "isViewValid", "insertFakeRoomPushMessageIfNeeded", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "from", "Lcom/bytedance/android/live/base/model/user/User;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "showGiftDialog", "mRoom", "showNotFansDialog", "isVertical", "showRechargeDialog", "mToast", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.f.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SendGiftUtils {
    public static final SendGiftUtils a = new SendGiftUtils();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendGiftUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.f.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements com.bytedance.android.live.wallet.c {
        final /* synthetic */ Room a;

        e(Room room) {
            this.a = room;
        }
    }

    private SendGiftUtils() {
    }

    public static final /* synthetic */ void a(SendGiftUtils sendGiftUtils, String str, Context context, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        sendGiftUtils.a(str, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, z);
    }

    public final void a(j jVar, boolean z, com.bytedance.ies.sdk.widgets.a aVar) {
        Integer num;
        Integer num2;
        f user;
        m mVar;
        k messageManagerHelper;
        com.ss.ugc.live.b.a.c_.d a2;
        com.bytedance.android.live.wallet.b walletCenter;
        Boolean bool;
        if (jVar != null) {
            Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            User user2 = aVar != null ? (User) ZeusTransformUtils.preCheckCast(aVar.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite") : null;
            boolean booleanValue = (aVar == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue();
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null && (walletCenter = iWalletService.walletCenter()) != null) {
                walletCenter.a(jVar.c());
            }
            if (z && (mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")) != null && (messageManagerHelper = mVar.messageManagerHelper()) != null && (a2 = messageManagerHelper.a()) != null) {
                a2.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(room != null ? room.getId() : 0L, jVar, user2), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
            }
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(jVar.x, CharSequence.class, "com.byted.broadcast.lite"))) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str = jVar.x;
                l.b(str, "result.giftType");
                map.put("request_page", str);
            }
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IWalletService iWalletService2 = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService2 != null) {
                IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
                num = Integer.valueOf(iWalletService2.isFirstConsume((iUserService == null || (user = iUserService.user()) == null) ? null : user.a()));
            } else {
                num = null;
            }
            map2.put("is_first_consume", String.valueOf(num));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("growth_deepevent", String.valueOf(1));
            String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String((aVar == null || (num2 = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num2.intValue());
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            l.b(changeMode2String, "giftScene");
            map3.put("send_gift_scene", changeMode2String);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", ar.a.a(room != null ? room.getStreamType() : null));
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(room), Map.class, "com.byted.broadcast.lite"));
            LiveAccessibilityHelper.a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            h a3 = h.a();
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Object[] objArr = new Object[7];
            objArr[0] = p.class;
            objArr[1] = new s().a(booleanValue ? "live_take_detail" : "live_detail").c("bottom_tab").b("live_interact").f("other");
            objArr[2] = new o().a(room != null ? room.getId() : 0L);
            objArr[3] = Room.class;
            objArr[4] = com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar);
            objArr[5] = u.class;
            objArr[6] = com.bytedance.android.livesdk.log.model.j.a();
            a3.a("livesdk_send_gift", map4, objArr);
        }
    }

    public final void a(Context context, com.bytedance.ies.sdk.widgets.a aVar, Throwable th, Runnable runnable, int i) {
        Boolean bool;
        Boolean bool2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        boolean booleanValue = (aVar == null || (bool2 = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")) == null) ? true : bool2.booleanValue();
        boolean z = false;
        boolean booleanValue2 = (aVar == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue();
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.gift.b.class) || (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 40001)) {
            if (i == 0) {
                return;
            }
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE;
            l.b(settingKey, "LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (!AppConstants.IS_I18N || ((num != null && num.intValue() == 1) || booleanValue2)) {
                z = a(context2, aVar, booleanValue2);
            } else {
                new j.a(context2, 0).b((CharSequence) ZeusTransformUtils.preCheckCast(context2 != null ? context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_not_enough_diamond, "string", "ttlive_not_enough_diamond")) : null, CharSequence.class, "com.byted.broadcast.lite")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(context2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(c.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
            }
        } else if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 90501) {
            com.bytedance.android.livesdk.gift.platform.core.manager.f.a().b(room != null ? room.getId() : 0L);
            new j.a(context2).a(true).b(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_count_error_title, "string", "ttlive_live_prop_count_error_title")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_label_ok, "string", "ttlive_label_ok"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(d.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
        } else if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            if (((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 43011 && !booleanValue2) {
                SettingKey<String> settingKey2 = LiveConfigSettingKeys.SEND_GIFT_FAIL_DIALOG_URL;
                l.b(settingKey2, "LiveConfigSettingKeys.SEND_GIFT_FAIL_DIALOG_URL");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    a(context2, aVar, room, booleanValue);
                }
            }
            com.bytedance.android.live.core.utils.o.b(context2, th);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_gift_fail, "string", "ttlive_send_gift_fail"));
        }
        if (z || runnable2 == null) {
            return;
        }
        runnable2.run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendGiftUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.f.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        final /* synthetic */ Context a;

        b(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            IHostApp iHostApp = (IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite");
            if (iHostApp != null) {
                iHostApp.openWallet((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a(this.a), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
            }
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendGiftUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.f.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements DialogInterface.OnClickListener {
        public static final c a = new c();

        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendGiftUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.f.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements DialogInterface.OnClickListener {
        public static final d a = new d();

        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    private final void a(Context context, com.bytedance.ies.sdk.widgets.a aVar, Room room, boolean z) {
        String str;
        String ownerUserId;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.c_.a aVar2 = (com.bytedance.android.live.c_.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c_.a.class), com.bytedance.android.live.c_.a.class, "com.byted.broadcast.lite");
        String str2 = "";
        if (aVar2 != null) {
            aVar2.showJoinFansDialog(context2, room, aVar != null ? (String) ZeusTransformUtils.preCheckCast(aVar.b("log_action_type", ""), String.class, "com.byted.broadcast.lite") : null, "fans_gift", z, (Map) null);
        }
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
            str2 = ownerUserId;
        }
        map.put("anchor_id", str2);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (room == null || (str = String.valueOf(room.getId())) == null) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map2.put(DefaultLivePlayerActivity.ROOM_ID, str);
        h.a().a("livesdk_fans_club_gift_notfan_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    private final boolean a(Context context, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        x<com.bytedance.android.livesdk.gift.model.c> k;
        com.bytedance.android.livesdk.gift.model.c cVar;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        w.d dVar = new w.d();
        dVar.a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 != null && (k = a2.k()) != null && (cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(k.a(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")) != null) {
            long e2 = cVar.e() - ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b();
            if (LiveRechargeUtils.a.a(e2)) {
                ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).showExchangeDialogWithCallBack(context2, ExchangeType.EXCHANGE_TYPE_GIFT, cVar.b(), e2, (IExchangeResultListener) ZeusTransformUtils.preCheckCast(new a(cVar, context2, dVar, aVar, z), IExchangeResultListener.class, "com.byted.broadcast.lite"));
                return true;
            }
            a.a((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"), context2, aVar, z);
            return false;
        }
        a((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"), context2, aVar, z);
        return false;
    }

    /* compiled from: SendGiftUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/core/utils/SendGiftUtils$handleMoneyNotEnough$1$1", "Lcom/bytedance/android/live/recharge/api/IExchangeResultListener;", "onExchangeCancel", "", "onExchangeError", "throwable", "", "onExchangeSuccess", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.f.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IExchangeResultListener {
        final /* synthetic */ com.bytedance.android.livesdk.gift.model.c a;
        final /* synthetic */ Context b;
        final /* synthetic */ w.d c;
        final /* synthetic */ com.bytedance.ies.sdk.widgets.a d;
        final /* synthetic */ boolean e;

        a(com.bytedance.android.livesdk.gift.model.c cVar, Context context, w.d dVar, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = cVar;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.c = dVar;
            this.d = aVar;
            this.e = z;
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a() {
            ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).sendGiftInternal(this.a.d(), 1, 1).observeOn(AndroidSchedulers.mainThread()).subscribe();
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void b() {
            SendGiftUtils.a(SendGiftUtils.a, (String) ZeusTransformUtils.preCheckCast(this.c.a, String.class, "com.byted.broadcast.lite"), this.b, this.d, this.e);
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a(Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a_.class)) {
                this.c.a = ((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite")).c();
            }
            SendGiftUtils.a(SendGiftUtils.a, (String) ZeusTransformUtils.preCheckCast(this.c.a, String.class, "com.byted.broadcast.lite"), this.b, this.d, this.e);
        }
    }

    private final void a(String str, Context context, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        au.a(str);
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_bundle_is_anchor", z);
            bundle.putString("KEY_CHARGE_REASON", "gift");
            Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService == null || iWalletService.showRechargeDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite"), bundle, aVar, (com.bytedance.android.live.wallet.c) ZeusTransformUtils.preCheckCast(new e(room), com.bytedance.android.live.wallet.c.class, "com.byted.broadcast.lite")) == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pay_not_supported, "string", "ttlive_pay_not_supported"));
                ab abVar = ab.a;
            }
        }
    }

    public final void a(com.ss.ugc.live.b.a.c_.d dVar, User user, Room room, boolean z) {
        Object obj;
        f user2;
        com.ss.ugc.live.b.a.c_.d dVar2 = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        if (dVar2 == null || user == null || room == null || !com.bytedance.android.livesdk.rank.i.a.a()) {
            return;
        }
        if (z) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.aL;
            l.b(cVar, "LivePluginProperties.ANCHOR_SHOW_BOTTOM_RANK_GUIDE");
            Boolean value = cVar.getValue();
            l.b(value, "LivePluginProperties.ANC…W_BOTTOM_RANK_GUIDE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                eb a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(room.getId(), null, "", 5, com.bytedance.android.livesdk.rank.i.a.c(), "#FFFFFF", IHostAction.IBeautyValueChangeService.GENDER_FEMALE, com.bytedance.android.livesdk.rank.i.a.d());
                l.b(a2, "msg");
                a2.g("#FF5F78");
                a2.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_room_bottom_right_arrow_red, "drawable", "ttlive_room_bottom_right_arrow_red"));
                dVar2.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(a2, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), true);
                com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.aL;
                l.b(cVar2, "LivePluginProperties.ANCHOR_SHOW_BOTTOM_RANK_GUIDE");
                cVar2.setValue(false);
                return;
            }
            return;
        }
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        if (iUserService == null || (user2 = iUserService.user()) == null || (obj = user2.b()) == null) {
            obj = 0L;
        }
        if (l.a(user.getId(), obj)) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar3 = com.bytedance.android.livesdk.ao.b.aK;
            l.b(cVar3, "LivePluginProperties.AUD…CE_SHOW_BOTTOM_RANK_GUIDE");
            Boolean value2 = cVar3.getValue();
            l.b(value2, "LivePluginProperties.AUD…W_BOTTOM_RANK_GUIDE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                eb a3 = com.bytedance.android.livesdk.chatroom.bl.b.a(room.getId(), null, "", 5, com.bytedance.android.livesdk.rank.i.a.b(), "#FFFFFF", IHostAction.IBeautyValueChangeService.GENDER_FEMALE, com.bytedance.android.livesdk.rank.i.a.d());
                l.b(a3, "msg");
                a3.g("#FF5F78");
                a3.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_room_bottom_right_arrow_red, "drawable", "ttlive_room_bottom_right_arrow_red"));
                dVar2.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(a3, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), true);
                com.bytedance.android.livesdk.ao.c<Boolean> cVar4 = com.bytedance.android.livesdk.ao.b.aK;
                l.b(cVar4, "LivePluginProperties.AUD…CE_SHOW_BOTTOM_RANK_GUIDE");
                cVar4.setValue(false);
            }
        }
    }
}
