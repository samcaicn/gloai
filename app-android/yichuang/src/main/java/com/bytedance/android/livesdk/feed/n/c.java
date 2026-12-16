package com.bytedance.android.livesdk.feed.n;

import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FeedInternalService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private static c a = new c();

    private c() {
    }

    public static c a() {
        return a;
    }

    public com.bytedance.android.livesdk.feed.c.b b() {
        return (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.preCheckCast(b.a(com.bytedance.android.livesdk.feed.c.b.class), com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
    }

    public com.bytedance.android.livesdk.feed.g.a c() {
        return (com.bytedance.android.livesdk.feed.g.a) ZeusTransformUtils.preCheckCast(b.a(com.bytedance.android.livesdk.feed.g.a.class), com.bytedance.android.livesdk.feed.g.a.class, "com.byted.broadcast.lite");
    }

    public Gson d() {
        return (Gson) ZeusTransformUtils.preCheckCast(b.a(Gson.class), Gson.class, "com.byted.broadcast.lite");
    }
}
