package q.a.b;

import java.util.HashMap;
import java.util.Map;

/* compiled from: AbstractDaoMaster.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final q.a.b.g.a f85595a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<Class<? extends a<?, ?>>, q.a.b.i.a> f85596b = new HashMap();

    public b(q.a.b.g.a aVar, int i2) {
        this.f85595a = aVar;
    }

    public void a(Class<? extends a<?, ?>> cls) {
        this.f85596b.put(cls, new q.a.b.i.a(this.f85595a, cls));
    }
}
