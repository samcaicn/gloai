package q.e.e;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: SubstituteLoggerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e implements q.e.a {
    public boolean a = false;
    public final Map<String, d> b = new HashMap();
    public final LinkedBlockingQueue<q.e.d.c> c = new LinkedBlockingQueue<>();

    @Override // q.e.a
    public synchronized q.e.b a(String str) {
        d dVar;
        dVar = this.b.get(str);
        if (dVar == null) {
            dVar = new d(str, this.c, this.a);
            this.b.put(str, dVar);
        }
        return dVar;
    }

    public void b() {
        this.b.clear();
        this.c.clear();
    }

    public LinkedBlockingQueue<q.e.d.c> c() {
        return this.c;
    }

    public List<d> d() {
        return new ArrayList(this.b.values());
    }

    public void e() {
        this.a = true;
    }
}
