package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: LiveInviteLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {
    public static void a(Room room, Throwable th, d.a aVar) {
        String str;
        HashMap hashMap = new HashMap();
        i iVar = new i();
        if (th == null) {
            hashMap.put("invitee_status", "0");
        } else {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 31002) {
                hashMap.put("invitee_status", "1");
            }
            hashMap.put("invitee_status", "2");
        }
        if (room != null && room.getOwner() != null) {
            iVar.d(room.getOwner().getId());
        }
        hashMap.put("is_oncemore", "0");
        hashMap.put("pitch_on", aVar == d.a_.USER_SELECT ? "1" : "0");
        hashMap.put("pk_time", String.valueOf(com.bytedance.android.livesdk.ao.b.bj.getValue()));
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        if (h.ae != null) {
            if (h.ae.b == u.a.d.ordinal()) {
                str = "distance";
            } else {
                str = h.ae.b == u.a.e.ordinal() ? "city" : "money";
            }
            hashMap.put("inviter_level", String.valueOf(h.af));
            HashMap hashMap2 = new HashMap();
            hashMap2.put(str, h.ae.a);
            hashMap.put("anchor_info", new Gson().toJson(hashMap2));
        }
        if (((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom() != null) {
            iVar.c(((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom().getOwnerUserId());
        }
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i.d() && h.g == 2) {
            hashMap.put("is_recommend_list", "1");
        } else {
            hashMap.put("is_recommend_list", "0");
        }
        h.a().a("connection_invite", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().l(), new s().b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other").a("live_detail"), iVar.b((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite")).a(com.bytedance.android.live.linkpk.c.h().g), Room.class});
    }
}
