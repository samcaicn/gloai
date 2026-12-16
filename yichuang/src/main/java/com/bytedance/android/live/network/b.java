package com.bytedance.android.live.network;

import com.bytedance.retrofit2.Retrofit;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LiveClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static com.bytedance.android.live.b c;
    private static volatile b d;
    private final ConcurrentHashMap<Class, Object> a = new ConcurrentHashMap<>();
    private final Retrofit b = c.a();

    private b() {
    }

    public static void a(com.bytedance.android.live.b bVar) {
        c = (com.bytedance.android.live.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.b.class, "com.byted.broadcast.lite");
    }

    public static b a() {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    public <T> T a(Class<T> cls) {
        if (!this.a.contains(cls)) {
            this.a.putIfAbsent(cls, this.b.create(cls));
        }
        return (T) this.a.get(cls);
    }
}
