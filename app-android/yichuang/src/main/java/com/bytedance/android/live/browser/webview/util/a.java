package com.bytedance.android.live.browser.webview.util;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.b;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: LiveBrowserLogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", String.valueOf(((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().b()));
        hashMap.put("page_type", str);
        h.a().a("livesdk_live_web_page_show", hashMap, new Object[]{Room.class, new s()});
    }

    public static void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", String.valueOf(((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().b()));
        hashMap.put("button_type", str);
        hashMap.put("page_type", str2);
        h.a().a("livesdk_live_web_page_button_click", hashMap, new Object[]{Room.class, new s()});
    }
}
