package com.bytedance.android.livesdk.chatroom.widget.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import javax.annotation.Nullable;

/* compiled from: MotionEventVGHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private static c a;
    private HashMap<String, WeakReference<b>> b = new HashMap<>();

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    public void a(String str, b bVar) {
        this.b.put(str, new WeakReference<>((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite")));
    }

    @Nullable
    public WeakReference<b> a(String str) {
        return (WeakReference) ZeusTransformUtils.preCheckCast(this.b.get(str), WeakReference.class, "com.byted.broadcast.lite");
    }
}
