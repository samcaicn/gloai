package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.k;
import com.bytedance.android.livesdk.log.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LiveRoomEventParamUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class n {
    public static String a() {
        i a = h.a().a(s.class);
        if (!ZeusTransformUtils.instanceOf(a, t.class)) {
            return "";
        }
        t tVar = (t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite");
        String str = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
        String str2 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
        Map a2 = tVar.a();
        k.a(str, str2, a2);
        return (String) ZeusTransformUtils.preCheckCast(a2.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
    }

    public static String b() {
        return a("is_other_channel");
    }

    public static String c() {
        return a("IESLiveEffectAdTrackExtraServiceKey");
    }

    public static String a(String str) {
        return l.-CC.a(str, h.a().a(j.class));
    }

    public static String d() {
        return b("enter_method");
    }

    public static String e() {
        return b("action_type");
    }

    public static String b(String str) {
        return l.-CC.a(str, h.a().a(s.class));
    }

    public static String f() {
        i a = h.a().a(s.class);
        if (!ZeusTransformUtils.instanceOf(a, t.class)) {
            return "";
        }
        t tVar = (t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite");
        return tVar.a().containsKey("video_id") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("video_id"), String.class, "com.byted.broadcast.lite") : "";
    }

    public static Map<String, String> g() {
        i a = h.a().a(s.class);
        HashMap hashMap = new HashMap(2);
        if (ZeusTransformUtils.instanceOf(a, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite");
            if (tVar.a().containsKey("search_id")) {
                hashMap.put("search_id", tVar.a().get("search_id"));
            }
            if (tVar.a().containsKey("search_type")) {
                hashMap.put("search_type", tVar.a().get("search_type"));
            }
        }
        return hashMap;
    }
}
