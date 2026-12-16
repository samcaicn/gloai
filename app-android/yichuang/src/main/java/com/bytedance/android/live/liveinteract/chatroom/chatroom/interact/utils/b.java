package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.am;
import com.bytedance.android.livesdk.u.c.i;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PKInviteControlUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static String[] f5236a = {"manual_pk", "random_pk", "non_connection_screen"};

    public static boolean a(int i) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dz.getValue(), Map.class, "com.byted.broadcast.lite");
        int i2 = Calendar.getInstance().get(6);
        if (map.get(String.valueOf(i)) == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(i2));
            map.put(String.valueOf(i), arrayList);
            com.bytedance.android.livesdk.ao.b.dz.setValue(map);
            return true;
        }
        List list = (List) ZeusTransformUtils.preCheckCast(map.get(String.valueOf(i)), List.class, "com.byted.broadcast.lite");
        if (list.size() > 3 || list.contains(String.valueOf(i2))) {
            return false;
        }
        list.add(String.valueOf(i2));
        com.bytedance.android.livesdk.ao.b.dz.setValue(map);
        return true;
    }

    public static boolean a(int i, int i2, String str, int i3) {
        if (i != 2 || !b().a) {
            return true;
        }
        if (System.currentTimeMillis() - ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dw.getValue(), Long.class, "com.byted.broadcast.lite")).longValue() < b().b) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_often, "string", "ttlive_interact_pk_often"));
            a("10s_control", i2, str, i3);
            return false;
        }
        List list = (List) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dy.getValue(), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            try {
                if (list.size() >= b().c) {
                    double doubleValue = ((Double) ZeusTransformUtils.preCheckCast(list.get(list.size() - b().c), Double.class, "com.byted.broadcast.lite")).doubleValue();
                    double doubleValue2 = ((Double) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), Double.class, "com.byted.broadcast.lite")).doubleValue();
                    if (doubleValue2 - doubleValue < b().d && System.currentTimeMillis() - doubleValue2 < b().d) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_cancel_often, "string", "ttlive_interact_pk_cancel_often"));
                        a("times_control", i2, str, i3);
                        return false;
                    }
                }
            } catch (Exception unused) {
            }
        }
        com.bytedance.android.livesdk.ao.b.dw.setValue(Long.valueOf(System.currentTimeMillis()));
        return true;
    }

    public static void a() {
        List list = (List) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dy.getValue(), List.class, "com.byted.broadcast.lite");
        list.add(Double.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.ao.b.dy.setValue(list);
    }

    public static boolean a(String str, int i, int i2) {
        List list;
        if (i != 2 || !b().a || (list = (List) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dx.getValue(), Map.class, "com.byted.broadcast.lite")).get(str), List.class, "com.byted.broadcast.lite")) == null || list.size() < b().f || b().f <= 0) {
            return true;
        }
        double doubleValue = ((Double) ZeusTransformUtils.preCheckCast(list.get(list.size() - b().f), Double.class, "com.byted.broadcast.lite")).doubleValue();
        double doubleValue2 = ((Double) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), Double.class, "com.byted.broadcast.lite")).doubleValue();
        if (System.currentTimeMillis() - doubleValue2 >= b().g || doubleValue2 - doubleValue >= b().e) {
            return true;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pok_another_invite, "string", "ttlive_interact_pok_another_invite"));
        a("rejection_control", i2, str, 0);
        return false;
    }

    public static void a(String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dx.getValue(), Map.class, "com.byted.broadcast.lite");
        if (map.get(str) == null) {
            map.put(str, new ArrayList());
        }
        ((List) ZeusTransformUtils.preCheckCast(map.get(str), List.class, "com.byted.broadcast.lite")).add(Double.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.ao.b.dx.setValue(map);
    }

    private static am b() {
        return (am) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_INVITE_CONFIG.getValue(), am.class, "com.byted.broadcast.lite");
    }

    private static void a(String str, int i, String str2, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("control_type", str);
        i iVar = new i();
        if (i >= 0) {
            iVar.a(i);
        }
        if (str2 != null && !str2.isEmpty()) {
            iVar.d(str2);
        }
        String[] strArr = f5236a;
        if (i2 < strArr.length && i2 >= 0) {
            hashMap.put("connection_type", strArr[i2]);
        }
        h.a().a("livesdk_pk_frequency_control_toast_show", hashMap, new Object[]{iVar, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
    }
}
