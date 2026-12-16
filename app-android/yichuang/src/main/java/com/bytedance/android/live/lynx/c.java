package com.bytedance.android.live.lynx;

import com.bytedance.android.live.lynx.LynxCompatImpl;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LynxFlavorServiceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private static final ConcurrentHashMap<Class, a> a;

    /* compiled from: LynxFlavorServiceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a<T> {
        T b();
    }

    static {
        ConcurrentHashMap<Class, a> concurrentHashMap = new ConcurrentHashMap<>();
        a = concurrentHashMap;
        concurrentHashMap.put(com.bytedance.android.live.lynx.a.class, new LynxCompatImpl.a());
    }

    public static <T> T a(Class<T> cls) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(a.get(cls), a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            return (T) aVar.b();
        }
        return null;
    }
}
