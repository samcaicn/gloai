package com.bytedance.android.livesdk.ao;

import com.bytedance.android.livesdkapi.depend.prefs.Property;
import com.bytedance.android.livesdkapi.depend.prefs.PropertyCache;

/* compiled from: PluginProperty.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c<T> extends Property<T> {
    public c(String str, T t) {
        super(str, t);
    }

    public T getValue() {
        T t = (T) d.a(this);
        if (t != null) {
            return t;
        }
        T t2 = (T) PropertyCache.getValue(this);
        setValue(t2);
        return t2;
    }

    public void setValue(T t) {
        d.a(this, t);
    }

    public T a() {
        return (T) super.getValue();
    }

    public void a(T t) {
        super.setValue(t);
    }
}
