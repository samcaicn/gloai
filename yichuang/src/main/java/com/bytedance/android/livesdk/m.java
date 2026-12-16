package com.bytedance.android.livesdk;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: LiveWidgetProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class m implements com.bytedance.ies.sdk.widgets.c {
    private static volatile m a;
    private Map<Class, com.bytedance.ies.sdk.widgets.b> b = new HashMap();

    public static m a() {
        if (a == null) {
            synchronized (m.class) {
                if (a == null) {
                    a = new m();
                }
            }
        }
        return a;
    }

    public <T extends com.bytedance.ies.sdk.widgets.b> T a(Class<T> cls) {
        T t = (T) ZeusTransformUtils.preCheckCast(this.b.get(cls), com.bytedance.ies.sdk.widgets.b.class, "com.byted.broadcast.lite");
        if (t != null && t.t()) {
            t.s();
            t = null;
        }
        if (t != null) {
            return t;
        }
        try {
            T t2 = (T) ZeusTransformUtils.preCheckCast(cls.newInstance(), com.bytedance.ies.sdk.widgets.b.class, "com.byted.broadcast.lite");
            t2.r();
            this.b.put(cls, t2);
            return t2;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void b() {
        Iterator<Map.Entry<Class, com.bytedance.ies.sdk.widgets.b>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            ((com.bytedance.ies.sdk.widgets.b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), com.bytedance.ies.sdk.widgets.b.class, "com.byted.broadcast.lite")).s();
        }
        this.b.clear();
    }
}
