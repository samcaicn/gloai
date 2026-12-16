package com.bytedance.android.live.core.utils.fresco;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ImageTypeRecorder {

    /* renamed from: a, reason: collision with root package name */
    private static ImageTypeRecorder f3656a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, Integer> f3657b = new ConcurrentHashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public @interface Type {
    }

    public static ImageTypeRecorder a() {
        ImageTypeRecorder imageTypeRecorder = f3656a;
        if (imageTypeRecorder != null) {
            return imageTypeRecorder;
        }
        synchronized (ImageTypeRecorder.class) {
            if (f3656a == null) {
                f3656a = new ImageTypeRecorder();
            }
        }
        return f3656a;
    }

    private ImageTypeRecorder() {
    }

    public void a(List<String> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            this.f3657b.put((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), Integer.valueOf(i));
        }
    }

    public void b() {
        this.f3657b.clear();
    }
}
