package q.a.b;

import java.util.HashMap;
import java.util.Map;

/* compiled from: AbstractDaoSession.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final q.a.b.g.a f85597a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, a<?, ?>> f85598b = new HashMap();

    public c(q.a.b.g.a aVar) {
        this.f85597a = aVar;
    }

    public <T> void a(Class<T> cls, a<T, ?> aVar) {
        this.f85598b.put(cls, aVar);
    }
}
