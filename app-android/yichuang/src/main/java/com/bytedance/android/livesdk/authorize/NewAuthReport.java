package com.bytedance.android.livesdk.authorize;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: NewAuthReport.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\r\u001a\u00020\u000e2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0011H\u0002J$\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017J8\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u0017J(\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u0017J\u0016\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010$\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u000eJ\u000e\u0010&\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0017J\u0006\u0010'\u001a\u00020\u000eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/authorize/NewAuthReport;", "", "()V", "BTN_AGREE_PROTO", "", "getBTN_AGREE_PROTO", "()Ljava/lang/String;", "BTN_CANCEL", "getBTN_CANCEL", "BTN_CONFIRM", "getBTN_CONFIRM", "BTN_DOUYIN", "getBTN_DOUYIN", "addCommonParams", "", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "event", "", "getUserType", "logAuthDialogClick", "isOneClick", "", "buttonType", "logAuthDialogShow", "logAuthGuideClick", "isAgree", "isSilentAuthGuide", "isSelectedProtocol", "popupType", "hasCoupon", "hasCoin", "logAuthGuideShow", "logAuthProtoDialogClick", "logAuthProtoDialogShow", "logAuthRewardClick", "logAuthRewardShow", "logCouponAuthGuideClick", "logCouponAuthGuideShow", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewAuthReport {
    public static final NewAuthReport a = new NewAuthReport();
    private static final String b = b;
    private static final String b = b;
    private static final String c = c;
    private static final String c = c;
    private static final String d = d;
    private static final String d = d;
    private static final String e = e;
    private static final String e = e;

    private NewAuthReport() {
    }

    public final String a() {
        return b;
    }

    public final String b() {
        return c;
    }

    public final String c() {
        return d;
    }

    public final String d() {
        return e;
    }

    private final void a(String str, Map<String, String> map) {
        String str2;
        Map a2;
        String str3;
        Map a3;
        q<Boolean> h;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IService a4 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a4, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        String str4 = "";
        if (currentRoom != null) {
            String log_pb = currentRoom.getLog_pb();
            if (log_pb == null) {
                log_pb = "";
            }
            map2.put(DefaultLivePlayerActivity.LOG_PB, log_pb);
            String requestId = currentRoom.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            map2.put("request_id", requestId);
            String ownerUserId = currentRoom.getOwnerUserId();
            if (ownerUserId == null) {
                ownerUserId = "";
            }
            map2.put("anchor_id", ownerUserId);
            String idStr = currentRoom.getIdStr();
            if (idStr == null) {
                idStr = "";
            }
            map2.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
            map2.put("action_type", "click");
        }
        RoomContext a5 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        map2.put("user_type", (a5 == null || (h = a5.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "audience" : "anchor");
        com.bytedance.android.livesdk.log.filter.i a6 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a6 == null || (a3 = a6.a()) == null || (str2 = (String) ZeusTransformUtils.preCheckCast(a3.get("enter_from_merge"), String.class, "com.byted.broadcast.lite")) == null) {
            str2 = "";
        }
        if (a6 != null && (a2 = a6.a()) != null && (str3 = (String) ZeusTransformUtils.preCheckCast(a2.get("enter_method"), String.class, "com.byted.broadcast.lite")) != null) {
            str4 = str3;
        }
        map2.put("enter_from_merge", str2);
        map2.put("enter_method", str4);
        map2.put("is_h5", "no_h5");
        map2.put("is_skip_confirm", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        com.bytedance.android.livesdk.log.h.a().a(str, map2, new Object[]{LoginParams.class});
    }

    public final void a(boolean z) {
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("is_oneclick_login", z ? "yes" : "no");
        a("aweme_authorization_integrate_pop_show", map);
    }

    public final void a(boolean z, String str) {
        kotlin.jvm.internal.l.d(str, "buttonType");
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("is_oneclick_login", z ? "yes" : "no");
        map.put("button_type", str);
        a("aweme_authorization_integrate_pop_click", map);
    }

    public final void b(boolean z) {
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("is_oneclick_login", z ? "yes" : "no");
        a("aweme_authorization_integrate_license_pop_show", map);
    }

    public final void b(boolean z, String str) {
        kotlin.jvm.internal.l.d(str, "buttonType");
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("is_oneclick_login", z ? "yes" : "no");
        map.put("button_type", str);
        a("aweme_authorization_integrate_license_pop_click", map);
    }

    public final void e() {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_coupon_authorization_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    public final void c(boolean z) {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", z ? "confirm" : b);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_coupon_authorization_guide_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    public static /* synthetic */ void a(NewAuthReport newAuthReport, boolean z, String str, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        newAuthReport.a(z, str, z2, z3);
    }

    public final void a(boolean z, String str, boolean z2, boolean z3) {
        kotlin.jvm.internal.l.d(str, "popupType");
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        map.put("is_skip_confirm", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("popup_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_coupon", z2 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (!z3) {
            str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map2.put("is_coin", str2);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_aweme_authorization_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{com.bytedance.android.livesdk.log.model.j.a()});
    }

    public final void a(boolean z, boolean z2, boolean z3, String str, boolean z4, boolean z5) {
        kotlin.jvm.internal.l.d(str, "popupType");
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", z ? "authorization" : b);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        map.put("is_skip_confirm", z2 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_selected_agreement", z3 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("popup_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_coupon", z4 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (!z5) {
            str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map2.put("is_coin", str2);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_aweme_authorization_guide_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{com.bytedance.android.livesdk.log.model.j.a()});
    }

    public final void f() {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        com.bytedance.android.livesdk.log.h.a().a("tobsdk_livesdk_chest_keep_popup_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    public final void d(boolean z) {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", z ? "confirm" : "reject");
        com.bytedance.android.livesdk.log.h.a().a("tobsdk_livesdk_chest_keep_popup_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    private final void a(HashMap<String, String> hashMap) {
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String ownerUserId = currentRoom.getOwnerUserId();
            kotlin.jvm.internal.l.b(ownerUserId, "it.ownerUserId");
            map.put("anchor_id", ownerUserId);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String idStr = currentRoom.getIdStr();
            kotlin.jvm.internal.l.b(idStr, "it.idStr");
            map2.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String requestId = currentRoom.getRequestId();
            kotlin.jvm.internal.l.b(requestId, "it.requestId");
            map3.put("request_id", requestId);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String log_pb = currentRoom.getLog_pb();
            kotlin.jvm.internal.l.b(log_pb, "it.log_pb");
            map4.put(DefaultLivePlayerActivity.LOG_PB, log_pb);
        }
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a3 != null) {
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(a3.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            map5.put("enter_from_merge", str);
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(a3.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
            map6.put("enter_method", str2 != null ? str2 : "");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", g());
    }

    private final String g() {
        return ((IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite")).hostIsLogin() ? "unlogged" : "unauthorized";
    }
}
