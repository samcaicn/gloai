package com.bytedance.android.livesdk.gift.platform.core.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.RowLocation;
import com.bytedance.android.livesdk.gift.util.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.live.datacontext.IMutableNullable;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import kotlin.n;
import kotlin.ranges.IntRange;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: GiftLogUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J6\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0011H\u0007J<\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0004H\u0007J$\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u00042\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0007J6\u0010*\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0004J@\u00101\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u00102\u001a\u00020\rH\u0007J(\u00103\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\rH\u0007J(\u00107\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00104\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\rH\u0007JR\u0010:\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u00182\u0006\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u0018H\u0007J \u0010C\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u0004H\u0007J6\u0010F\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u00182\u0006\u0010G\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J\u0010\u0010H\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u0018H\u0007J\"\u0010J\u001a\u00020\u000f2\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007JT\u0010M\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u00102\u001a\u00020\r2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040OH\u0002J\b\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u00020QH\u0002J\b\u0010S\u001a\u00020QH\u0002J\b\u0010T\u001a\u00020QH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/utils/GiftLogUtils;", "", "()V", "KEY_GIFT_SHOW_FROM", "", "currentGiftFrom", "getCurrentGiftFrom", "()Ljava/lang/String;", "setCurrentGiftFrom", "(Ljava/lang/String;)V", "locationMap", "", "isRTLForGiftPanel", "", "logFirstSendGift", "", "id", "", "isPorp", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "logGiftDefaultPreview", "obj", "pageType", "", "pos", "toUser", "Lcom/bytedance/android/live/base/model/user/User;", "logGiftDialogDismiss", "showTime", "logGiftDialogShow", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "eventObject", "Lorg/json/JSONObject;", "toUserId", "logGiftInfo", "desc", "giftId", "msgId", "logGiftPanelScroll", "rowLocation", "Lkotlin/ranges/IntRange;", "scrollGiftNum", "scrollDuration", "isVS", "vsSeasonID", "logGiftPreview", "dynamicAnimPreview", "logGiftSendClick", "isGift", "isFirstSend", "isCustomizeGift", "logGiftShow", "giftLayoutPosition", "showSweep", "logPageShowKt", "page", "lastPage", "giftSeen", "switchFrom", "tabType", "fromTabType", "switchRows", "switchGiftNum", "logPropInterruptionToastShow", "propId", "interruptionType", "logTabClick", "showType", "logToolbarGift", "visibility", "sendEcomLogger", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "sendWithGiftPreviewCommonParam", "param", "", "updateDoubleClickUsedTime", "", "updateGiftShowUsedTime", "updatePreviewUsedTime", "updateSendGiftUsedTime", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.f.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftLogUtils {
    public static final GiftLogUtils a = new GiftLogUtils();
    private static String b = "icon";
    private static final int[] c = {0, 1, 5, 2, 6, 3, 7, 4, 8};

    public final boolean b() {
        return false;
    }

    private GiftLogUtils() {
    }

    public final String a() {
        return b;
    }

    @JvmStatic
    public static final void a(String str) {
        l.d(str, "desc");
        a(str, (String) null, (String) null);
    }

    @JvmStatic
    public static final void a(String str, String str2, String str3) {
        l.d(str, "desc");
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("desc", str);
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gift_id", str2);
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"))) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("msg_id", str3);
        }
        j.b().a("ttlive_gift", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void a(int i) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_name", "TOOLBAR_GIFT_ON_COMMAND");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("view_status", i == 0 ? "VISIBLE" : "GONE");
        j.b().b("ttlive_gift", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void a(Context context, a aVar, Room room, JSONObject jSONObject, String str, int i) {
        x<Integer> v;
        w<RowLocation> s;
        RowLocation rowLocation;
        w<RowLocation> s2;
        RowLocation rowLocation2;
        Integer num;
        x<Bundle> i2;
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(jSONObject, "eventObject");
        l.d(str, "toUserId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        Integer num2 = null;
        Bundle bundle = (a2 == null || (i2 = a2.i()) == null) ? null : (Bundle) ZeusTransformUtils.preCheckCast(i2.a(), Bundle.class, "com.byted.broadcast.lite");
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                Object obj = bundle.get(str2);
                if (ZeusTransformUtils.instanceOf(obj, Boolean.class) || ZeusTransformUtils.instanceOf(obj, Byte.class) || ZeusTransformUtils.instanceOf(obj, Character.class) || ZeusTransformUtils.instanceOf(obj, Double.class) || ZeusTransformUtils.instanceOf(obj, Float.class) || ZeusTransformUtils.instanceOf(obj, Integer.class) || ZeusTransformUtils.instanceOf(obj, Long.class) || ZeusTransformUtils.instanceOf(obj, Short.class) || ZeusTransformUtils.instanceOf(obj, String.class)) {
                    l.b(str2, "key");
                    map.put(str2, obj.toString());
                }
            }
            i a3 = h.a().a(s.class);
            l.b(a3, FileUtils.FILTER);
            if (a3.a().containsKey("enter_from_merge")) {
                map.put("enter_from_merge", String.valueOf(a3.a().get("enter_from_merge")));
            }
            if (a3.a().containsKey("enter_method")) {
                map.put("enter_method", String.valueOf(a3.a().get("enter_method")));
            }
        }
        map.put("room_orientation", l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite") : null, true) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        map.put("to_user_id", str.toString());
        map.put("to_user_type", l.a(str, room != null ? room.getOwnerUserId() : null) ? "anchor" : "guest");
        String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String((aVar == null || (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue());
        l.b(changeMode2String, "giftScene");
        map.put("send_gift_scene", changeMode2String);
        if (!map.containsKey("gift_show_from")) {
            map.put("gift_show_from", "icon");
        }
        String str3 = (String) ZeusTransformUtils.preCheckCast(map.get("gift_show_from"), String.class, "com.byted.broadcast.lite");
        b = str3 != null ? str3 : "icon";
        GiftContext a4 = com.bytedance.android.livesdk.gift.util.a.a();
        map.put("start_row_location", String.valueOf((a4 == null || (s2 = a4.s()) == null || (rowLocation2 = (RowLocation) ZeusTransformUtils.preCheckCast(s2.a(), RowLocation.class, "com.byted.broadcast.lite")) == null) ? null : Integer.valueOf(rowLocation2.getStartRowLocation())));
        GiftContext a5 = com.bytedance.android.livesdk.gift.util.a.a();
        map.put("end_row_location", String.valueOf((a5 == null || (s = a5.s()) == null || (rowLocation = (RowLocation) ZeusTransformUtils.preCheckCast(s.a(), RowLocation.class, "com.byted.broadcast.lite")) == null) ? null : Integer.valueOf(rowLocation.getEndRowLocation())));
        String convertPageTypeToChinese = GiftPage.convertPageTypeToChinese(i);
        l.b(convertPageTypeToChinese, "GiftPage.convertPageTypeToChinese(pageType)");
        map.put("tab_name", convertPageTypeToChinese);
        map.put("tab_location", String.valueOf(glide.m() + 1));
        GiftContext a6 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a6 != null && (v = a6.v()) != null) {
            num2 = (Integer) ZeusTransformUtils.preCheckCast(v.a(), Integer.class, "com.byted.broadcast.lite");
        }
        if (num2 == null) {
            num2 = 0;
        }
        Integer valueOf = Integer.valueOf(num2.intValue() + 1);
        int i3 = valueOf.intValue() % 8 == 0 ? 0 : 1;
        map.put("page_location", String.valueOf((valueOf.intValue() / 8) + i3));
        map.put("gift_location", String.valueOf(c[i3 != 0 ? valueOf.intValue() % 8 : 8]));
        h.a().a("gift_show", map, new Object[]{Room.class, new s().b("live_interact").a("live_detail"), new v()});
        a(i, "call", aVar, str, room);
    }

    @JvmStatic
    public static final void a(long j) {
        String str;
        w<String> t;
        w<RowLocation> s;
        RowLocation rowLocation;
        w<RowLocation> s2;
        RowLocation rowLocation2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(1), Map.class, "com.byted.broadcast.lite");
        map.put("stay_duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        Integer num = null;
        map.put("start_row_location", String.valueOf((a2 == null || (s2 = a2.s()) == null || (rowLocation2 = (RowLocation) ZeusTransformUtils.preCheckCast(s2.a(), RowLocation.class, "com.byted.broadcast.lite")) == null) ? null : Integer.valueOf(rowLocation2.getStartRowLocation())));
        GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a3 != null && (s = a3.s()) != null && (rowLocation = (RowLocation) ZeusTransformUtils.preCheckCast(s.a(), RowLocation.class, "com.byted.broadcast.lite")) != null) {
            num = Integer.valueOf(rowLocation.getEndRowLocation());
        }
        map.put("end_row_location", String.valueOf(num));
        GiftPage h = glide.h();
        if (h != null) {
            String convertPageTypeToChinese = GiftPage.convertPageTypeToChinese(h.pageType);
            l.b(convertPageTypeToChinese, "GiftPage.convertPageTypeToChinese(pageType)");
            map.put("tab_name", convertPageTypeToChinese);
        }
        map.put("tab_location", String.valueOf(glide.m() + 1));
        GiftContext a4 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a4 == null || (t = a4.t()) == null || (str = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        map.put("gift_dialog_request_id", str);
        h.a().a("tab_leave", map, new Object[]{Room.class, new s()});
    }

    @JvmStatic
    public static final void a(c cVar, Room room, a aVar) {
        String str;
        l.d(room, "room");
        l.d(aVar, "dataCenter");
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String ownerUserId = room.getOwnerUserId();
        l.b(ownerUserId, "room.ownerUserId");
        map.put("anchor_id", ownerUserId);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (cVar == null || (str = String.valueOf(cVar.e())) == null) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map2.put("amount", str);
        com.bytedance.android.livesdk.gift.fastgift.a.a(aVar, "live_gift", hashMap);
        if (com.bytedance.android.live.core.feed.a.a.a().a(Long.valueOf(room.getId()))) {
            com.bytedance.android.livesdk.gift.fastgift.a.a(aVar, "draw_ad", "click", hashMap);
        }
    }

    @JvmStatic
    public static final void a(int i, String str, a aVar, String str2, Room room) {
        w<RowLocation> s;
        RowLocation rowLocation;
        w<RowLocation> s2;
        RowLocation rowLocation2;
        Integer num;
        l.d(str, "showType");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        l.b(b2, "ServiceManager.getServic…ava).user().currentUserId");
        map.put("user_id", b2);
        map.put("gift_tab_from", String.valueOf(i));
        String convertPageTypeToChinese = GiftPage.convertPageTypeToChinese(i);
        l.b(convertPageTypeToChinese, "GiftPage.convertPageTypeToChinese(tabType)");
        map.put("tab_name", convertPageTypeToChinese);
        map.put("tab_show_type", str);
        String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String((aVar == null || (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue());
        l.b(changeMode2String, "giftScene");
        map.put("send_gift_scene", changeMode2String);
        Integer num2 = null;
        map.put("to_user_type", l.a(str2, room != null ? room.getOwnerUserId() : null) ^ true ? "guest" : "anchor");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        String linkAnchorCount = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount();
        l.b(linkAnchorCount, "ServiceManager.getServic…ass.java).linkAnchorCount");
        map.put("anchor_cnt", linkAnchorCount);
        map.put("is_prop_show", (glide.c() != 5 || glide.e().size() <= 0) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
        map.put("start_row_location", String.valueOf((a3 == null || (s2 = a3.s()) == null || (rowLocation2 = (RowLocation) ZeusTransformUtils.preCheckCast(s2.a(), RowLocation.class, "com.byted.broadcast.lite")) == null) ? null : Integer.valueOf(rowLocation2.getStartRowLocation())));
        GiftContext a4 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a4 != null && (s = a4.s()) != null && (rowLocation = (RowLocation) ZeusTransformUtils.preCheckCast(s.a(), RowLocation.class, "com.byted.broadcast.lite")) != null) {
            num2 = Integer.valueOf(rowLocation.getEndRowLocation());
        }
        map.put("end_row_location", String.valueOf(num2));
        h.a().a("gift_tab_click", map, new Object[]{new s(), Room.class});
    }

    @JvmStatic
    public static final void a(Room room, int i, int i2, String str, String str2, int i3, int i4, int i5, int i6) {
        String str3;
        w<String> t;
        l.d(str, "giftSeen");
        l.d(str2, "switchFrom");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (room != null) {
            map.put("anchor_id", room.getOwnerUserId().toString());
            map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        }
        map.put("switch_from", str2);
        map.put("page", String.valueOf(i));
        map.put("pageType", String.valueOf(i3));
        map.put("gift_seen", str);
        String convertPageTypeToChinese = GiftPage.convertPageTypeToChinese(i3);
        l.b(convertPageTypeToChinese, "GiftPage.convertPageTypeToChinese(tabType)");
        map.put("tab_name", convertPageTypeToChinese);
        String convertPageTypeToChinese2 = GiftPage.convertPageTypeToChinese(i4);
        l.b(convertPageTypeToChinese2, "GiftPage.convertPageTypeToChinese(fromTabType)");
        map.put("from_tab_name", convertPageTypeToChinese2);
        map.put("is_tab_switch", i3 == i4 ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        map.put("tab_location", String.valueOf(glide.m() + 1));
        map.put("from_page", String.valueOf(i2 + 1));
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 == null || (t = a2.t()) == null || (str3 = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) == null) {
            str3 = "";
        }
        map.put("gift_dialog_request_id", str3);
        map.put("switch_time", String.valueOf(a.c()));
        map.put("switch_rows", String.valueOf(i5));
        map.put("switch_gift_num", String.valueOf(i6));
        h.a().a("gift_pages_show", map, new Object[]{new s(), Room.class});
    }

    public final void a(int i, IntRange intRange, int i2, long j, int i3, String str) {
        String str2;
        w<String> t;
        l.d(intRange, "rowLocation");
        l.d(str, "vsSeasonID");
        n[] nVarArr = new n[7];
        nVarArr[0] = t.a("tab_name", GiftPage.convertPageTypeToChinese(i));
        nVarArr[1] = t.a("tab_location", String.valueOf(glide.m() + 1));
        nVarArr[2] = t.a("start_row_location", String.valueOf(intRange.getFirst()));
        nVarArr[3] = t.a("end_row_location", String.valueOf(intRange.getLast()));
        nVarArr[4] = t.a("scroll_rows", String.valueOf((intRange.getLast() - intRange.getFirst()) + 1));
        nVarArr[5] = t.a("scroll_gift_num", String.valueOf(i2));
        nVarArr[6] = t.a("scroll_duration", (0 <= j && ((long) 10000) >= j) ? String.valueOf(j) : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map b2 = ak.b(nVarArr);
        if (com.bytedance.android.livesdk.gift.util.a.a() != null) {
            GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
            if (a2 == null || (t = a2.t()) == null || (str2 = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) == null) {
                str2 = "";
            }
            b2.put("gift_dialog_request_id", str2);
        }
        String b3 = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        l.b(b3, "ServiceManager.getServic…ava).user().currentUserId");
        b2.put("user_id", b3);
        b2.put("is_vs", String.valueOf(i3));
        b2.put("vs_season_id", str);
        b<?> d = glide.d();
        String str3 = ZeusTransformUtils.instanceOf(d != null ? d.y() : null, Prop.class) ? "prop_id" : "gift_id";
        b<?> d2 = glide.d();
        b2.put(str3, String.valueOf(d2 != null ? Long.valueOf(d2.s()) : null));
        h.a().a("gift_panel_scroll", b2, new Object[]{new s(), Room.class});
    }

    @JvmStatic
    public static final void a(long j, boolean z, int i, boolean z2) {
        int i2;
        String str;
        x<Bundle> i3;
        w<String> t;
        if (j <= 0) {
            return;
        }
        String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        int i4 = i + 1;
        int i5 = i4 % 8;
        int i6 = i5 == 0 ? 0 : 1;
        if (e.c()) {
            i2 = i / 4;
        } else {
            i2 = (i % 8) / 4;
        }
        int i7 = i2 + 1;
        int i8 = (i % 4) + 1;
        if (a.b()) {
            i8 = 5 - i8;
        }
        com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar = com.bytedance.android.livesdk.ao.b.gG;
        l.b(cVar, "LivePluginProperties.GIFT_SWEEP_LIGHT_SHOW_TIMES");
        String str2 = (String) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(cVar.getValue(), Map.class, "com.byted.broadcast.lite")).get(String.valueOf(j)), String.class, "com.byted.broadcast.lite");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        n[] nVarArr = new n[10];
        nVarArr[0] = t.a("user_id", b2.toString());
        nVarArr[1] = t.a("tab_name", GiftPage.convertPageTypeToChinese(glide.c()));
        nVarArr[2] = t.a("tab_location", String.valueOf(glide.m() + 1));
        nVarArr[3] = t.a("page_location", String.valueOf((i4 / 8) + i6));
        int[] iArr = c;
        if (i6 == 0) {
            i5 = 8;
        }
        nVarArr[4] = t.a("gift_location", String.valueOf(iArr[i5]));
        GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a3 == null || (t = a3.t()) == null || (str = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        nVarArr[5] = t.a("gift_dialog_request_id", str);
        nVarArr[6] = t.a("show_mode", z2 ? "light_sweep" : "normal");
        nVarArr[7] = t.a("gift_row_location", String.valueOf(i7));
        nVarArr[8] = t.a("gift_column_location", String.valueOf(i8));
        nVarArr[9] = t.a("show_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(linkMode));
        Map b3 = ak.b(nVarArr);
        GiftContext a4 = com.bytedance.android.livesdk.gift.util.a.a();
        Bundle bundle = (a4 == null || (i3 = a4.i()) == null) ? null : (Bundle) ZeusTransformUtils.preCheckCast(i3.a(), Bundle.class, "com.byted.broadcast.lite");
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                Object obj = bundle.get(str3);
                if (ZeusTransformUtils.instanceOf(obj, Boolean.class) || ZeusTransformUtils.instanceOf(obj, Byte.class) || ZeusTransformUtils.instanceOf(obj, Character.class) || ZeusTransformUtils.instanceOf(obj, Double.class) || ZeusTransformUtils.instanceOf(obj, Float.class) || ZeusTransformUtils.instanceOf(obj, Integer.class) || ZeusTransformUtils.instanceOf(obj, Long.class) || ZeusTransformUtils.instanceOf(obj, Short.class) || ZeusTransformUtils.instanceOf(obj, String.class)) {
                    l.b(str3, "key");
                    b3.put(str3, obj.toString());
                }
            }
        }
        b3.put("gift_show_type", ((IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite")).b() != 0 ? "scroll" : "slide");
        if (str2 != null) {
            b3.put("light_sweep_cnt", str2);
        }
        b3.put(z ? "gift_id" : "prop_id", String.valueOf(j));
        h.a().a("distinct_gift_show", b3, new Object[]{Room.class, new s()});
    }

    @JvmStatic
    public static final void a(Room room, Object obj, int i, a aVar, User user, boolean z) {
        int i2;
        if (obj != null) {
            if (e.c()) {
                i2 = i / 4;
            } else {
                i2 = (i % 8) / 4;
            }
            int i3 = i2 + 1;
            int i4 = (i % 4) + 1;
            GiftLogUtils giftLogUtils = a;
            if (giftLogUtils.b()) {
                i4 = 5 - i4;
            }
            Map<String, String> b2 = ak.b(new n[]{t.a("show_type", "click"), t.a("gift_row_location", String.valueOf(i3)), t.a("gift_column_location", String.valueOf(i4))});
            if (room != null) {
                b2.put("anchor_id", room.getOwnerUserId().toString());
                b2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            }
            b2.put("gift_tab_from", String.valueOf(glide.c()));
            String convertPageTypeToChinese = GiftPage.convertPageTypeToChinese(glide.c());
            l.b(convertPageTypeToChinese, "GiftPage.convertPageTypeToChinese(getCurrentTab())");
            b2.put("tab_name", convertPageTypeToChinese);
            giftLogUtils.a(room, obj, i, aVar, user, z, b2);
        }
    }

    private final void a(Room room, Object obj, int i, a aVar, User user, boolean z, Map<String, String> map) {
        String str;
        Integer num;
        w<String> t;
        String str2;
        String str3;
        Object obj2 = obj;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int i2 = i + 1;
        if (obj2 != null) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(obj, c.class) ? null : obj2, c.class, "com.byted.broadcast.lite");
            String str4 = "";
            if (cVar != null) {
                str = String.valueOf(cVar.d());
                map2.put("gift_id", str);
                map2.put("money", String.valueOf(cVar.e()));
                ImageModel n = cVar.n();
                if (n == null || (str3 = n.mUri) == null) {
                    str3 = "";
                }
                map2.put("corner_mark", str3);
            } else {
                str = "";
            }
            if (!ZeusTransformUtils.instanceOf(obj, Prop.class)) {
                obj2 = null;
            }
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(obj2, Prop.class, "com.byted.broadcast.lite");
            if (prop != null) {
                str = String.valueOf(prop.id);
                map2.put("prop_id", str);
                c cVar2 = prop.gift;
                l.b(cVar2, "gift");
                map2.put("gift_id", String.valueOf(cVar2.d()));
                map2.put("money", String.valueOf(prop.diamond));
            }
            GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
            if (a2 != null && (t = a2.t()) != null && (str2 = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) != null) {
                str4 = str2;
            }
            map2.put("gift_dialog_request_id", str4);
            map2.put("tab_location", String.valueOf(glide.m() + 1));
            int i3 = i2 % 8;
            int i4 = i3 == 0 ? 0 : 1;
            map2.put("page_location", String.valueOf((i2 / 8) + i4));
            int[] iArr = c;
            if (i4 == 0) {
                i3 = 8;
            }
            String valueOf = String.valueOf(iArr[i3]);
            l.b(valueOf, "java.lang.String.valueOf…0) 8 else position2 % 8])");
            map2.put("gift_location", valueOf);
            String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String((aVar == null || (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue());
            l.b(changeMode2String, "giftScene");
            map2.put("send_gift_scene", changeMode2String);
            map2.put("to_user_type", (user == null || room == null || !(l.a(user.getId(), room.getOwnerUserId()) ^ true)) ? "anchor" : "guest");
            z zVar = z.a;
            String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(a.d())}, 1));
            l.c(format, "java.lang.String.format(format, *args)");
            map2.put("gift_click_time", format);
            IService a3 = e.a(IInteractService.class);
            l.b(a3, "ServiceManager.getServic…eractService::class.java)");
            String linkAnchorCount = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount();
            l.b(linkAnchorCount, "ServiceManager.getServic…ass.java).linkAnchorCount");
            map2.put("anchor_cnt", linkAnchorCount);
            map2.put("preview_mode", z ? "dynamic" : "static");
            com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar3 = com.bytedance.android.livesdk.ao.b.gG;
            l.b(cVar3, "LivePluginProperties.GIFT_SWEEP_LIGHT_SHOW_TIMES");
            String str5 = (String) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Map.class, "com.byted.broadcast.lite")).get(str), String.class, "com.byted.broadcast.lite");
            if (str5 != null) {
                map2.put("light_sweep_cnt", str5);
            }
            map2.put("gift_show_type", ((IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite")).b() != 0 ? "scroll" : "slide");
            h.a().a("gift_preview", map2, new Object[]{new s(), Room.class});
        }
    }

    @JvmStatic
    public static final void a(Object obj, int i, int i2, a aVar, User user) {
        Integer num;
        w<String> t;
        String str;
        String str2;
        int i3 = i2 + 1;
        if (obj != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("show_type", "call");
            c cVar = (c) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(obj, c.class) ? null : obj, c.class, "com.byted.broadcast.lite");
            String str3 = "";
            if (cVar != null) {
                map.put("gift_id", String.valueOf(cVar.d()));
                map.put("money", String.valueOf(cVar.e()));
                ImageModel n = cVar.n();
                if (n == null || (str2 = n.mUri) == null) {
                    str2 = "";
                }
                map.put("corner_mark", str2);
            }
            if (!ZeusTransformUtils.instanceOf(obj, Prop.class)) {
                obj = null;
            }
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(obj, Prop.class, "com.byted.broadcast.lite");
            if (prop != null) {
                map.put("prop_id", String.valueOf(prop.id));
                c cVar2 = prop.gift;
                l.b(cVar2, "gift");
                map.put("gift_id", String.valueOf(cVar2.d()));
                map.put("money", String.valueOf(prop.diamond));
            }
            String convertPageTypeToChinese = GiftPage.convertPageTypeToChinese(i);
            l.b(convertPageTypeToChinese, "GiftPage.convertPageTypeToChinese(pageType)");
            map.put("tab_name", convertPageTypeToChinese);
            GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
            if (a2 != null && (t = a2.t()) != null && (str = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) != null) {
                str3 = str;
            }
            map.put("gift_dialog_request_id", str3);
            map.put("gift_tab_from", String.valueOf(i));
            map.put("tab_location", String.valueOf(glide.m() + 1));
            int i4 = i3 % 8;
            int i5 = i4 == 0 ? 0 : 1;
            map.put("page_location", String.valueOf((i3 / 8) + i5));
            int[] iArr = c;
            if (i5 == 0) {
                i4 = 8;
            }
            String valueOf = String.valueOf(iArr[i4]);
            l.b(valueOf, "java.lang.String.valueOf… 0) 8 else position % 8])");
            map.put("gift_location", valueOf);
            String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String((aVar == null || (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue());
            l.b(changeMode2String, "giftScene");
            map.put("send_gift_scene", changeMode2String);
            Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite") : null;
            map.put("to_user_type", (user == null || room == null || !(l.a(user.getId(), room.getOwnerUserId()) ^ true)) ? "anchor" : "guest");
            IService a3 = e.a(IInteractService.class);
            l.b(a3, "ServiceManager.getServic…eractService::class.java)");
            String linkAnchorCount = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount();
            l.b(linkAnchorCount, "ServiceManager.getServic…ass.java).linkAnchorCount");
            map.put("anchor_cnt", linkAnchorCount);
            z zVar = z.a;
            String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(a.d())}, 1));
            l.c(format, "java.lang.String.format(format, *args)");
            map.put("gift_click_time", format);
            map.put("gift_show_type", ((IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite")).b() != 0 ? "scroll" : "slide");
            h.a().a("gift_preview", map, new Object[]{new s(), Room.class});
        }
    }

    @JvmStatic
    public static final void a(long j, boolean z, boolean z2, boolean z3) {
        int i;
        String str;
        w<String> t;
        x<Integer> v;
        Integer num;
        String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        int intValue = (a2 == null || (v = a2.v()) == null || (num = (Integer) ZeusTransformUtils.preCheckCast(v.a(), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue();
        if (e.c()) {
            i = intValue / 4;
        } else {
            i = (intValue % 8) / 4;
        }
        int i2 = i + 1;
        int i3 = (intValue % 4) + 1;
        GiftLogUtils giftLogUtils = a;
        if (giftLogUtils.b()) {
            i3 = 5 - i3;
        }
        int i4 = intValue + 1;
        int i5 = i4 % 8;
        int i6 = i5 == 0 ? 0 : 1;
        n[] nVarArr = new n[10];
        nVarArr[0] = t.a("user_id", b2.toString());
        nVarArr[1] = t.a("tab_name", GiftPage.convertPageTypeToChinese(glide.c()));
        nVarArr[2] = t.a("tab_location", String.valueOf(glide.m() + 1));
        nVarArr[3] = t.a("page_location", String.valueOf((i4 / 8) + i6));
        int[] iArr = c;
        if (i6 == 0) {
            i5 = 8;
        }
        nVarArr[4] = t.a("gift_location", String.valueOf(iArr[i5]));
        GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a3 == null || (t = a3.t()) == null || (str = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        nVarArr[5] = t.a("gift_dialog_request_id", str);
        nVarArr[6] = t.a("gift_row_location", String.valueOf(i2));
        nVarArr[7] = t.a("gift_column_location", String.valueOf(i3));
        nVarArr[8] = t.a("click_entrance", "gift_tab");
        nVarArr[9] = t.a("customize", z3 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map b3 = ak.b(nVarArr);
        if (z2) {
            z zVar = z.a;
            String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(giftLogUtils.e())}, 1));
            l.c(format, "java.lang.String.format(format, *args)");
            b3.put("gift_click_time", format);
        }
        b3.put(z ? "gift_id" : "prop_id", String.valueOf(j));
        h.a().a("gift_double_click", b3, new Object[]{Room.class, new s()});
    }

    @JvmStatic
    public static final void a(long j, boolean z, a aVar) {
        String str;
        String b2;
        w<String> t;
        n[] nVarArr = new n[4];
        nVarArr[0] = t.a("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        nVarArr[1] = t.a("tab_name", GiftPage.convertPageTypeToChinese(glide.c()));
        nVarArr[2] = t.a("tab_location", String.valueOf(glide.m() + 1));
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 == null || (t = a2.t()) == null || (str = (String) ZeusTransformUtils.preCheckCast(t.a(), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        nVarArr[3] = t.a("gift_dialog_request_id", str);
        Map b3 = ak.b(nVarArr);
        z zVar = z.a;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(a.f())}, 1));
        l.c(format, "java.lang.String.format(format, *args)");
        b3.put("send_time", format);
        b2 = c.b(aVar);
        b3.put("send_gift_scene", b2);
        b3.put(z ? "prop_id" : "gift_id", String.valueOf(j));
        h.a().a("send_time", b3, new Object[]{Room.class, new s()});
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r7 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        r2 = r3.a((r22 & 1) != 0 ? r3.openDialog : 0, (r22 & 2) != 0 ? r3.giftPreview : 0, (r22 & 4) != 0 ? r3.giftDoubleClick : 0, (r22 & 8) != 0 ? r3.sendGift : 0, (r22 & 16) != 0 ? r3.giftShow : r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if ((((java.lang.Number) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, java.lang.Number.class, "com.byted.broadcast.lite")).longValue() != 0) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final double c() {
        /*
            r18 = this;
            com.bytedance.android.livesdk.gift.platform.core.b r0 = com.bytedance.android.livesdk.gift.util.a.a()
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            if (r0 == 0) goto L1d
            com.bytedance.live.datacontext.IMutableNonNull r0 = r0.w()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.a()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.core.c> r3 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.gift.platform.core.c r0 = (com.bytedance.android.livesdk.gift.platform.core.GiftEventTime) r0
            r3 = r0
            goto L1e
        L1d:
            r3 = r2
        L1e:
            r0 = 1
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L46
            long r7 = r3.getGiftShow()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r8 = (java.lang.Number) r8
            long r8 = r8.longValue()
            int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r10 == 0) goto L3e
            r8 = 1
            goto L3f
        L3e:
            r8 = 0
        L3f:
            if (r8 == 0) goto L42
            goto L43
        L42:
            r7 = r2
        L43:
            if (r7 == 0) goto L46
            goto L64
        L46:
            if (r3 == 0) goto L65
            long r7 = r3.getOpenDialog()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            long r8 = r1.longValue()
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 == 0) goto L61
            goto L62
        L61:
            r0 = 0
        L62:
            if (r0 == 0) goto L65
        L64:
            r2 = r7
        L65:
            if (r2 == 0) goto L6c
            long r0 = r2.longValue()
            goto L70
        L6c:
            long r0 = java.lang.System.currentTimeMillis()
        L70:
            long r16 = java.lang.System.currentTimeMillis()
            if (r3 == 0) goto L98
            r4 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r14 = 15
            r15 = 0
            r12 = r16
            com.bytedance.android.livesdk.gift.platform.core.c r2 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.a(r3, r4, r6, r8, r10, r12, r14, r15)
            if (r2 == 0) goto L98
            com.bytedance.android.livesdk.gift.platform.core.b r3 = com.bytedance.android.livesdk.gift.util.a.a()
            if (r3 == 0) goto L98
            com.bytedance.live.datacontext.IMutableNonNull r3 = r3.w()
            if (r3 == 0) goto L98
            r3.a(r2)
        L98:
            long r0 = r16 - r0
            double r0 = (double) r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 * r2
            r2 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r2
            double r0 = r0 / r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils.c():double");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r7 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        r2 = r3.a((r22 & 1) != 0 ? r3.openDialog : 0, (r22 & 2) != 0 ? r3.giftPreview : r16, (r22 & 4) != 0 ? r3.giftDoubleClick : 0, (r22 & 8) != 0 ? r3.sendGift : 0, (r22 & 16) != 0 ? r3.giftShow : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if ((((java.lang.Number) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, java.lang.Number.class, "com.byted.broadcast.lite")).longValue() != 0) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final double d() {
        /*
            r18 = this;
            com.bytedance.android.livesdk.gift.platform.core.b r0 = com.bytedance.android.livesdk.gift.util.a.a()
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            if (r0 == 0) goto L1d
            com.bytedance.live.datacontext.IMutableNonNull r0 = r0.w()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.a()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.core.c> r3 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.gift.platform.core.c r0 = (com.bytedance.android.livesdk.gift.platform.core.GiftEventTime) r0
            r3 = r0
            goto L1e
        L1d:
            r3 = r2
        L1e:
            r0 = 1
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L46
            long r7 = r3.getGiftPreview()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r8 = (java.lang.Number) r8
            long r8 = r8.longValue()
            int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r10 == 0) goto L3e
            r8 = 1
            goto L3f
        L3e:
            r8 = 0
        L3f:
            if (r8 == 0) goto L42
            goto L43
        L42:
            r7 = r2
        L43:
            if (r7 == 0) goto L46
            goto L64
        L46:
            if (r3 == 0) goto L65
            long r7 = r3.getOpenDialog()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            long r8 = r1.longValue()
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 == 0) goto L61
            goto L62
        L61:
            r0 = 0
        L62:
            if (r0 == 0) goto L65
        L64:
            r2 = r7
        L65:
            if (r2 == 0) goto L6c
            long r0 = r2.longValue()
            goto L70
        L6c:
            long r0 = java.lang.System.currentTimeMillis()
        L70:
            long r16 = java.lang.System.currentTimeMillis()
            if (r3 == 0) goto L98
            r4 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r14 = 29
            r15 = 0
            r6 = r16
            com.bytedance.android.livesdk.gift.platform.core.c r2 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.a(r3, r4, r6, r8, r10, r12, r14, r15)
            if (r2 == 0) goto L98
            com.bytedance.android.livesdk.gift.platform.core.b r3 = com.bytedance.android.livesdk.gift.util.a.a()
            if (r3 == 0) goto L98
            com.bytedance.live.datacontext.IMutableNonNull r3 = r3.w()
            if (r3 == 0) goto L98
            r3.a(r2)
        L98:
            long r0 = r16 - r0
            double r0 = (double) r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 * r2
            r2 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r2
            double r0 = r0 / r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils.d():double");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r7 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        r2 = r3.a((r22 & 1) != 0 ? r3.openDialog : 0, (r22 & 2) != 0 ? r3.giftPreview : 0, (r22 & 4) != 0 ? r3.giftDoubleClick : r16, (r22 & 8) != 0 ? r3.sendGift : 0, (r22 & 16) != 0 ? r3.giftShow : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if ((((java.lang.Number) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, java.lang.Number.class, "com.byted.broadcast.lite")).longValue() != 0) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final double e() {
        /*
            r18 = this;
            com.bytedance.android.livesdk.gift.platform.core.b r0 = com.bytedance.android.livesdk.gift.util.a.a()
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            if (r0 == 0) goto L1d
            com.bytedance.live.datacontext.IMutableNonNull r0 = r0.w()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.a()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.core.c> r3 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.gift.platform.core.c r0 = (com.bytedance.android.livesdk.gift.platform.core.GiftEventTime) r0
            r3 = r0
            goto L1e
        L1d:
            r3 = r2
        L1e:
            r0 = 1
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L46
            long r7 = r3.getGiftDoubleClick()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r8 = (java.lang.Number) r8
            long r8 = r8.longValue()
            int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r10 == 0) goto L3e
            r8 = 1
            goto L3f
        L3e:
            r8 = 0
        L3f:
            if (r8 == 0) goto L42
            goto L43
        L42:
            r7 = r2
        L43:
            if (r7 == 0) goto L46
            goto L64
        L46:
            if (r3 == 0) goto L65
            long r7 = r3.getOpenDialog()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            long r8 = r1.longValue()
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 == 0) goto L61
            goto L62
        L61:
            r0 = 0
        L62:
            if (r0 == 0) goto L65
        L64:
            r2 = r7
        L65:
            if (r2 == 0) goto L6c
            long r0 = r2.longValue()
            goto L70
        L6c:
            long r0 = java.lang.System.currentTimeMillis()
        L70:
            long r16 = java.lang.System.currentTimeMillis()
            if (r3 == 0) goto L98
            r4 = 0
            r6 = 0
            r10 = 0
            r12 = 0
            r14 = 27
            r15 = 0
            r8 = r16
            com.bytedance.android.livesdk.gift.platform.core.c r2 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.a(r3, r4, r6, r8, r10, r12, r14, r15)
            if (r2 == 0) goto L98
            com.bytedance.android.livesdk.gift.platform.core.b r3 = com.bytedance.android.livesdk.gift.util.a.a()
            if (r3 == 0) goto L98
            com.bytedance.live.datacontext.IMutableNonNull r3 = r3.w()
            if (r3 == 0) goto L98
            r3.a(r2)
        L98:
            long r0 = r16 - r0
            double r0 = (double) r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 * r2
            r2 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r2
            double r0 = r0 / r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils.e():double");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r7 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        r2 = r3.a((r22 & 1) != 0 ? r3.openDialog : 0, (r22 & 2) != 0 ? r3.giftPreview : 0, (r22 & 4) != 0 ? r3.giftDoubleClick : 0, (r22 & 8) != 0 ? r3.sendGift : r16, (r22 & 16) != 0 ? r3.giftShow : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if ((((java.lang.Number) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, java.lang.Number.class, "com.byted.broadcast.lite")).longValue() != 0) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final double f() {
        /*
            r18 = this;
            com.bytedance.android.livesdk.gift.platform.core.b r0 = com.bytedance.android.livesdk.gift.util.a.a()
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            if (r0 == 0) goto L1d
            com.bytedance.live.datacontext.IMutableNonNull r0 = r0.w()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.a()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.core.c> r3 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.gift.platform.core.c r0 = (com.bytedance.android.livesdk.gift.platform.core.GiftEventTime) r0
            r3 = r0
            goto L1e
        L1d:
            r3 = r2
        L1e:
            r0 = 1
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L46
            long r7 = r3.getSendGift()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r8 = (java.lang.Number) r8
            long r8 = r8.longValue()
            int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r10 == 0) goto L3e
            r8 = 1
            goto L3f
        L3e:
            r8 = 0
        L3f:
            if (r8 == 0) goto L42
            goto L43
        L42:
            r7 = r2
        L43:
            if (r7 == 0) goto L46
            goto L64
        L46:
            if (r3 == 0) goto L65
            long r7 = r3.getOpenDialog()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            long r8 = r1.longValue()
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 == 0) goto L61
            goto L62
        L61:
            r0 = 0
        L62:
            if (r0 == 0) goto L65
        L64:
            r2 = r7
        L65:
            if (r2 == 0) goto L6c
            long r0 = r2.longValue()
            goto L70
        L6c:
            long r0 = java.lang.System.currentTimeMillis()
        L70:
            long r16 = java.lang.System.currentTimeMillis()
            if (r3 == 0) goto L98
            r4 = 0
            r6 = 0
            r8 = 0
            r12 = 0
            r14 = 23
            r15 = 0
            r10 = r16
            com.bytedance.android.livesdk.gift.platform.core.c r2 = com.bytedance.android.livesdk.gift.platform.core.GiftEventTime.a(r3, r4, r6, r8, r10, r12, r14, r15)
            if (r2 == 0) goto L98
            com.bytedance.android.livesdk.gift.platform.core.b r3 = com.bytedance.android.livesdk.gift.util.a.a()
            if (r3 == 0) goto L98
            com.bytedance.live.datacontext.IMutableNonNull r3 = r3.w()
            if (r3 == 0) goto L98
            r3.a(r2)
        L98:
            long r0 = r16 - r0
            double r0 = (double) r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 * r2
            r2 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r2
            double r0 = r0 / r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils.f():double");
    }

    @JvmStatic
    public static final void a(long j, long j2, String str) {
        l.d(str, "interruptionType");
        h.a().a("livesdk_prop_interruption_toast_show", ak.a(new n[]{t.a("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString()), t.a("gift_id", String.valueOf(j)), t.a("prop_id", String.valueOf(j2)), t.a("interruption_type", str)}), new Object[]{Room.class, new s()});
    }
}
