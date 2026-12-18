package com.bytedance.android.livesdk.gift.platform.business.dialog.v2;

import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.g;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.gift.util.f;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: GiftLogHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static void a(String str, Room room, boolean z) {
        String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user() != null ? ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b() : "";
        HashMap hashMap = new HashMap();
        if (room != null) {
            hashMap.put("anchor_id", room.getOwnerUserId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        }
        hashMap.put("room_orientation", String.valueOf(!z ? 1 : 0));
        hashMap.put("user_id", b);
        h.a().a(str, hashMap, new Object[]{new s(), Room.class});
    }

    public static void a(Room room, com.bytedance.android.livesdk.gift.model.c cVar) {
        if (cVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (room != null) {
            hashMap.put("anchor_id", room.getOwnerUserId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        }
        hashMap.put("gift_id", String.valueOf(cVar.d()));
        hashMap.put("money", String.valueOf(cVar.e()));
        h.a().a("gift_preview", hashMap, new Object[]{new s(), Room.class});
    }

    public static void a(com.bytedance.android.livesdk.gift.model.c cVar) {
        if (cVar == null) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        hashMap.put("gift_id", String.valueOf(cVar.d()));
        hashMap.put("money", String.valueOf(cVar.e()));
        h.a().a("defaultgift_preview", hashMap, new Object[]{new s(), Room.class});
    }

    public static void a(String str, int i, Room room, String str2) {
        if (str == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("to_user_id", str);
        hashMap.put("send_user_count", String.valueOf(i));
        hashMap.put("to_user_type", TextUtils.equals(str, room.getOwnerUserId()) ? "anchor" : "guest");
        hashMap.put("send_gift_scene", str2);
        h.a().a("gift_show_change_click", hashMap, new Object[]{new s(), Room.class});
    }

    public static void a(String str, int i, String str2, String str3) {
        if (str == null || str2 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("to_user_id", str);
        hashMap.put("send_user_count", String.valueOf(i));
        hashMap.put("send_gift_scene", str3);
        hashMap.put("to_user_type", str2);
        h.a().a("gift_show_send_show", hashMap, new Object[]{new s(), Room.class});
    }

    public static void a(j jVar, User user, boolean z, Room room, int i, int i2, boolean z2, com.bytedance.ies.sdk.widgets.a aVar) {
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        int i3;
        String str;
        Bundle bundle;
        if (jVar == null || jVar.d() == -1 || jVar.f() <= 0 || (findGiftById = GiftManager.inst().findGiftById(((g) ZeusTransformUtils.preCheckCast(jVar.r.get(0), g.class, "com.byted.broadcast.lite")).c)) == null || findGiftById.getType() == 2 || findGiftById.getType() == 8 || findGiftById.getType() == 4) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (com.bytedance.android.livesdk.gift.platform.core.utils.e.c()) {
            i3 = ((i2 - 1) / 4) + 1;
        } else {
            i3 = (((i2 - 1) % 8) / 4) + 1;
        }
        hashMap.put("gift_column_location", (((i2 - 1) % 4) + 1) + "");
        hashMap.put("gift_row_location", i3 + "");
        GiftPage h = glide.h();
        if (h != null) {
            hashMap.put("tab_name", GiftPage.convertPageTypeToChinese(h.pageType));
        }
        str = "bottom_tab";
        if (jVar.m > 0) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(Long.valueOf(((g) ZeusTransformUtils.preCheckCast(jVar.r.get(0), g.class, "com.byted.broadcast.lite")).c), Integer.valueOf(findGiftById.getType() == 2 ? 1 : jVar.f()));
            hashMap.put("prop_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
            hashMap.put("gift_cnt", String.valueOf(findGiftById.getType() == 2 ? 1 : jVar.f()));
            hashMap.put("money", String.valueOf((findGiftById.getType() == 2 ? 1 : jVar.f()) * findGiftById.e()));
            if (user != null && !user.getId().equals(room.getOwnerUserId())) {
                hashMap.put("to_user_id", user.getId());
            }
            h a = h.a();
            Object[] objArr = new Object[7];
            objArr[0] = p.class;
            objArr[1] = new s().a(z ? "live_take_detail" : "live_detail").c("bottom_tab").b("live_interact").f("other");
            objArr[2] = Room.class;
            objArr[3] = com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar);
            objArr[4] = ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog();
            objArr[5] = new v();
            objArr[6] = com.bytedance.android.livesdk.log.model.j.a();
            a.a("send_prop", hashMap, objArr);
            return;
        }
        hashMap.put("gift_position", String.valueOf(i2));
        if (!TextUtils.isEmpty(jVar.x)) {
            hashMap.put("request_page", jVar.x);
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put(Long.valueOf(jVar.d()), Integer.valueOf(findGiftById.getType() == 2 ? 1 : jVar.f()));
        hashMap.put("gift_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap3));
        hashMap.put("gift_cnt", String.valueOf(findGiftById.getType() == 2 ? 1 : jVar.f()));
        hashMap.put("money", String.valueOf((findGiftById.getType() == 2 ? 1 : jVar.f()) * findGiftById.e()));
        hashMap.put("request_page", "normal");
        if (user != null && !user.getId().equals(room.getOwnerUserId())) {
            hashMap.put("to_user_id", user.getId());
        }
        hashMap.put("growth_deepevent", String.valueOf(1));
        hashMap.put("to_user_id", user != null ? user.getId() : room.getOwnerUserId());
        hashMap.put("to_user_type", (user == null || user.getId().equals(room.getOwnerUserId())) ? "anchor" : "guest");
        hashMap.put("room_orientation", String.valueOf(!z2 ? 1 : 0));
        if (findGiftById.getType() == 10) {
            hashMap.put("gift_type", "coin_gift");
        }
        hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()));
        hashMap.put("gift_show_from", GiftLogUtils.a.a());
        hashMap.put("live_type", ar.a.a(room.getStreamType()));
        hashMap.putAll(ar.a.a(room));
        if (com.bytedance.android.livesdk.gift.util.a.a() != null && (bundle = (Bundle) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.a().i().a(), Bundle.class, "com.byted.broadcast.lite")) != null) {
            str = TextUtils.equals(bundle.getString("event_module"), "contribution_list") ? "contribution_list" : "bottom_tab";
            if (bundle.containsKey("task_name")) {
                hashMap.put("task_name", bundle.get("task_name").toString());
            }
            if (bundle.containsKey("task_type")) {
                hashMap.put("task_type", bundle.get("task_type").toString());
            }
            if (bundle.containsKey("reward_type")) {
                hashMap.put("reward_type", bundle.get("reward_type").toString());
            }
            if (bundle.containsKey("task_source")) {
                hashMap.put("task_source", bundle.get("task_source").toString());
            }
            if (bundle.containsKey("pop_type")) {
                hashMap.put("pop_type", bundle.get("pop_type").toString());
            }
            i a2 = h.a().a(s.class);
            if (a2.a().containsKey("enter_from_merge")) {
                hashMap.put("enter_from_merge", a2.a().get("enter_from_merge").toString());
            }
            if (a2.a().containsKey("enter_method")) {
                hashMap.put("enter_method", a2.a().get("enter_method").toString());
            }
        }
        hashMap.put("gift_tab_from", String.valueOf(i));
        LiveAccessibilityHelper.a(hashMap, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
        h a3 = h.a();
        Object[] objArr2 = new Object[7];
        objArr2[0] = p.class;
        objArr2[1] = new s().a(z ? "live_take_detail" : "live_detail").c(str).b("live_interact").f("other");
        objArr2[2] = Room.class;
        objArr2[3] = com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar);
        objArr2[4] = ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog();
        objArr2[5] = u.class;
        objArr2[6] = com.bytedance.android.livesdk.log.model.j.a();
        a3.a("livesdk_send_gift", hashMap, objArr2);
        GiftLogUtils.a(GiftManager.inst().findGiftById(jVar.g), room, aVar);
    }

    public static void a(Room room, int i, int i2, String str) {
        HashMap hashMap = new HashMap();
        if (room != null) {
            hashMap.put("anchor_id", room.getOwnerUserId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        }
        hashMap.put("page", String.valueOf(i));
        hashMap.put("pageType", String.valueOf(i2));
        hashMap.put("gift_seen", str);
        h.a().a("gift_pages_show", hashMap, new Object[]{new s(), Room.class});
    }

    public static void a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("cards_left", String.valueOf(i));
        hashMap.put("cards_time", str);
        h.a().a("popular_card_show", hashMap, new Object[]{Room.class});
    }

    public static void a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("gift_id", Long.valueOf(j));
        h.a().a("giftgroup_show", new Object[]{hashMap, new s(), Room.class});
    }

    public static void a(Room room, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, int i) {
        String str;
        HashMap hashMap = new HashMap();
        if (room != null) {
            hashMap.put("anchor_id", room.getOwnerUserId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        }
        long j = 0;
        if (bVar != null) {
            if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                j = ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d();
                str = "gift";
            } else if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
                j = ((Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite")).id;
                str = "prop";
            }
            hashMap.put("type", str);
            hashMap.put("id", String.valueOf(j));
            hashMap.put("group_cnt", String.valueOf(i));
            h.a().a("group_cnt_click", hashMap, new Object[]{Room.class, new s()});
        }
        str = "";
        hashMap.put("type", str);
        hashMap.put("id", String.valueOf(j));
        hashMap.put("group_cnt", String.valueOf(i));
        h.a().a("group_cnt_click", hashMap, new Object[]{Room.class, new s()});
    }
}
