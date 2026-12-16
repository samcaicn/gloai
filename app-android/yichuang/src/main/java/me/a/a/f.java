package me.a.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MultiTypePool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f implements g {
    private final List<Class<?>> a = new ArrayList();
    private final List<c<?, ?>> b = new ArrayList();
    private final List<d<?>> c = new ArrayList();

    @Override // me.a.a.g
    public <T> void a(Class<? extends T> cls, c<T, ?> cVar, d<T> dVar) {
        d<?> dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.a.add(cls);
        this.b.add(cVar);
        this.c.add(dVar2);
    }

    @Override // me.a.a.g
    public boolean a(Class<?> cls) {
        boolean z = false;
        while (true) {
            int indexOf = this.a.indexOf(cls);
            if (indexOf == -1) {
                return z;
            }
            this.a.remove(indexOf);
            this.b.remove(indexOf);
            this.c.remove(indexOf);
            z = true;
        }
    }

    @Override // me.a.a.g
    public int b(Class<?> cls) {
        int indexOf = this.a.indexOf(cls);
        if (indexOf != -1) {
            return indexOf;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (((Class) ZeusTransformUtils.preCheckCast(this.a.get(i), Class.class, "com.byted.broadcast.lite")).isAssignableFrom(cls)) {
                return i;
            }
        }
        return -1;
    }

    @Override // me.a.a.g
    public c<?, ?> a(int i) {
        return (c) ZeusTransformUtils.preCheckCast(this.b.get(i), c.class, "com.byted.broadcast.lite");
    }

    @Override // me.a.a.g
    public d<?> b(int i) {
        return (d) ZeusTransformUtils.preCheckCast(this.c.get(i), d.class, "com.byted.broadcast.lite");
    }
}
