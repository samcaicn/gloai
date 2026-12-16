package com.bytedance.android.live.base;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseServices.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static com.bytedance.android.live.base.e.a f2143a;

    public static synchronized void a(com.bytedance.android.live.base.e.a aVar) {
        synchronized (a.class) {
            f2143a = (com.bytedance.android.live.base.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.base.e.a.class, "com.byted.broadcast.lite");
        }
    }

    public static <T> T a(Class<T> cls) {
        com.bytedance.android.live.base.e.a aVar = f2143a;
        if (aVar == null) {
            return null;
        }
        return (T) aVar.a(cls);
    }
}
