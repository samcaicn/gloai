package com.bytedance.android.live.liveinteract.api.c_;

import android.text.TextUtils;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.common.utility.Lists;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveSeiCreator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private List<com.ss.avframework.livestreamv2.c_.b_.e_.c> f4437a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private long f4438b = 0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062 A[Catch: JSONException -> 0x018f, TryCatch #0 {JSONException -> 0x018f, blocks: (B:3:0x000a, B:6:0x0030, B:9:0x0039, B:10:0x0048, B:11:0x005c, B:13:0x0062, B:16:0x0075, B:18:0x00c6, B:19:0x00d1, B:22:0x00f7, B:25:0x0104, B:34:0x010c, B:37:0x012f, B:39:0x0135, B:40:0x0168, B:42:0x016e, B:43:0x017b, B:47:0x014c, B:49:0x0152, B:50:0x003f), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016e A[Catch: JSONException -> 0x018f, TryCatch #0 {JSONException -> 0x018f, blocks: (B:3:0x000a, B:6:0x0030, B:9:0x0039, B:10:0x0048, B:11:0x005c, B:13:0x0062, B:16:0x0075, B:18:0x00c6, B:19:0x00d1, B:22:0x00f7, B:25:0x0104, B:34:0x010c, B:37:0x012f, B:39:0x0135, B:40:0x0168, B:42:0x016e, B:43:0x017b, B:47:0x014c, B:49:0x0152, B:50:0x003f), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0152 A[Catch: JSONException -> 0x018f, TryCatch #0 {JSONException -> 0x018f, blocks: (B:3:0x000a, B:6:0x0030, B:9:0x0039, B:10:0x0048, B:11:0x005c, B:13:0x0062, B:16:0x0075, B:18:0x00c6, B:19:0x00d1, B:22:0x00f7, B:25:0x0104, B:34:0x010c, B:37:0x012f, B:39:0x0135, B:40:0x0168, B:42:0x016e, B:43:0x017b, B:47:0x014c, B:49:0x0152, B:50:0x003f), top: B:2:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject a(java.util.List<com.ss.avframework.livestreamv2.c_.b_.e_.c> r9, com.ss.avframework.livestreamv2.c_.b_.e_.a r10, long r11) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.api.c_.e.a(java.util.List, com.ss.avframework.livestreamv2.c_.b_.e_.a, long):org.json.JSONObject");
    }

    public static JSONObject b(List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list, com.ss.avframework.livestreamv2.c_.b_.e_.a aVar, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ver", aVar.A());
            jSONObject.put("vendor", a.i.d.b());
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("channel_id", String.valueOf(j));
            JSONArray jSONArray = new JSONArray();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (cVar.k()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", cVar.a());
                    int i = 1;
                    jSONObject2.put("alpha", 1);
                    jSONObject2.put("w", cVar.f());
                    jSONObject2.put("h", cVar.g());
                    jSONObject2.put("x", cVar.d());
                    jSONObject2.put("y", cVar.e());
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LINK_SEI_UID_AUDIENCE_SHRINK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        jSONObject2.put("account", 0);
                        jSONObject2.put("uid", 0);
                    }
                    jSONObject2.put("uid_str", cVar.b());
                    jSONObject2.put("zorder", 0);
                    jSONObject2.put("stat", cVar.h());
                    jSONObject2.put("talk", cVar.j() ? 1 : 0);
                    if (!cVar.l()) {
                        i = 0;
                    }
                    jSONObject2.put("mute_audio", i);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("grids", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null && currentRoom.getStreamUrlExtra() != null) {
                jSONObject3.put("width", currentRoom.getStreamUrlExtra().getWidth());
                jSONObject3.put("height", currentRoom.getStreamUrlExtra().getHeight());
            } else if (aVar.h() != null) {
                jSONObject3.put("width", aVar.h().a());
                jSONObject3.put("height", aVar.h().b());
            }
            if (aVar.r() != null) {
                jSONObject3.put("background", aVar.r().i());
            }
            jSONObject.put("canvas", jSONObject3);
            HashMap hashMap = new HashMap();
            hashMap.put("sei", jSONObject.toString());
            if (com.bytedance.android.live.linkpk.c.h().f4368c == 0) {
                c.b("rtc_mix_sei", hashMap, com.bytedance.android.live.linkpk.d.h());
            } else {
                c.b("rtc_mix_sei", hashMap, com.bytedance.android.live.linkpk.c.h());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static JSONObject a(List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list, com.ss.avframework.livestreamv2.c_.b_.e_.a aVar, Map<String, Integer> map, long j, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ver", i);
            jSONObject.put("vendor", a.i.d.b());
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("channel_id", String.valueOf(j));
            jSONObject.put("sub_scene", a());
            JSONArray jSONArray = new JSONArray();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (cVar.k() && (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.VIDEO_TALK_POS_SEI_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || map2.containsKey(cVar.b()))) {
                    JSONObject jSONObject2 = new JSONObject();
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.INTERACT_SEI_UID_DISABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        jSONObject2.put("account", cVar.c());
                    }
                    jSONObject2.put("uid_str", cVar.b());
                    jSONObject2.put("talk", cVar.j() ? 1 : 0);
                    jSONObject2.put("type", cVar.a());
                    if (map2.containsKey(cVar.b())) {
                        jSONObject2.put("p", map2.get(cVar.b()));
                    }
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("grids", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null && currentRoom.getStreamUrlExtra() != null) {
                jSONObject3.put("width", currentRoom.getStreamUrlExtra().getWidth());
                jSONObject3.put("height", currentRoom.getStreamUrlExtra().getHeight());
            } else if (aVar.h() != null) {
                jSONObject3.put("width", aVar.h().a());
                jSONObject3.put("height", aVar.h().b());
            }
            if (aVar.r() != null) {
                jSONObject3.put("background", aVar.r().i());
            }
            jSONObject.put("canvas", jSONObject3);
            HashMap hashMap = new HashMap();
            hashMap.put("sei", jSONObject.toString());
            c.b("rtc_mix_sei", hashMap, com.bytedance.android.live.linkpk.d.h());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private static int a() {
        i iVar = (i) ZeusTransformUtils.preCheckCast(j.a(i.class), i.class, "com.byted.broadcast.lite");
        int a2 = (iVar == null || iVar.s().c() == null) ? 0 : ((com.bytedance.android.livesdk.chatroom.o.c) ZeusTransformUtils.preCheckCast(iVar.s().c(), com.bytedance.android.livesdk.chatroom.o.c.class, "com.byted.broadcast.lite")).a().a();
        if (a2 == 0) {
            return 5;
        }
        return a2;
    }

    private boolean a(List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list3) || Lists.isEmpty(list4) || list3.size() != list4.size()) {
            return false;
        }
        for (int i = 0; i < list3.size(); i++) {
            if (!a((com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list3.get(i), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite"), (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list4.get(i), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite"))) {
                return false;
            }
        }
        return true;
    }

    private boolean a(com.ss.avframework.livestreamv2.c_.b_.e_.c cVar, com.ss.avframework.livestreamv2.c_.b_.e_.c cVar2) {
        return cVar != null && cVar2 != null && TextUtils.equals(cVar.b(), cVar2.b()) && cVar.c() == cVar2.c() && cVar.d() == cVar2.d() && cVar.e() == cVar2.e() && cVar.f() == cVar2.f() && cVar.g() == cVar2.g() && cVar.h() == cVar2.h() && cVar.l() == cVar2.l();
    }
}
