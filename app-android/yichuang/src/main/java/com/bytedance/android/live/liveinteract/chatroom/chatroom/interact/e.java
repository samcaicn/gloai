package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;

/* compiled from: LivePkLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static String f5016a;

    /* renamed from: b, reason: collision with root package name */
    private static long f5017b;

    /* renamed from: c, reason: collision with root package name */
    private static String f5018c;
    private static String d;

    public static void a() {
        f5017b = System.currentTimeMillis();
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        h.U = f5017b;
        if (h.N == 2) {
            if (h.Q == 1) {
                f5016a = "non_connection_screen_match";
            } else {
                f5016a = "non_connection_screen";
            }
        } else if (h.j <= 0) {
            f5016a = "anchor";
        } else {
            f5016a = PkFeedbackDialog.f4617b;
        }
        if (h.N == 0) {
            f5018c = "manual";
        } else {
            f5018c = "random";
        }
        d = h.e;
    }

    public static void b() {
        if (f5017b == 0) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("watch_connection_duration", String.valueOf((System.currentTimeMillis() - f5017b) / 1000));
        if (com.bytedance.android.live.linkpk.c.h().N == 2 && com.bytedance.android.live.linkpk.c.h().av != null) {
            hashMap.put("right_user_id", com.bytedance.android.live.linkpk.c.h().av.getId());
            com.bytedance.android.live.linkpk.c.h().e = com.bytedance.android.live.linkpk.c.h().av.getId();
        }
        i iVar = new i();
        if (com.bytedance.android.live.linkpk.c.h().N == 0) {
            iVar.a(com.bytedance.android.live.linkpk.c.h().g);
        }
        h.a().a("livesdk_connection_watch_duration", hashMap, new Object[]{Room.class, new s(), com.bytedance.android.live.linkpk.c.h().l(), iVar});
        c();
    }

    private static void c() {
        f5017b = 0L;
        f5016a = null;
        f5018c = null;
        d = "";
    }
}
