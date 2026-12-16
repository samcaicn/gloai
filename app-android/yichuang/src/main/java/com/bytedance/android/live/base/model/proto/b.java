package com.bytedance.android.live.base.model.proto;

import java.util.HashMap;
import java.util.Map;

/* compiled from: ProtoDecoders_livesdk.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Class, com.bytedance.android.tools.pbadapter.a.b> f2246a;

    static {
        HashMap hashMap = new HashMap();
        f2246a = hashMap;
        new c().a(hashMap);
        new h().a(hashMap);
        new g().a(hashMap);
        new f().a(hashMap);
        new d().a(hashMap);
        new j().a(hashMap);
        new _ProtoDecoders_LIVEBASE().inject(hashMap);
        new e().a(hashMap);
        new i().a(hashMap);
    }

    public static Map<Class, com.bytedance.android.tools.pbadapter.a.b> a() {
        return f2246a;
    }
}
