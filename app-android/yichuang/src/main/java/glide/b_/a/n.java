package glide.b_.a;

import androidx.collection.ArraySet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PerformanceTracker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n {
    public boolean a = false;
    public final Set<a> b = new ArraySet();

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, glide.b_.a.v.f> f661c = new HashMap();

    /* compiled from: PerformanceTracker.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
        void a(float f2);
    }

    public void a(String str, float f2) {
        if (this.a) {
            glide.b_.a.v.f fVar = this.f661c.get(str);
            if (fVar == null) {
                fVar = new glide.b_.a.v.f();
                this.f661c.put(str, fVar);
            }
            fVar.a(f2);
            if (str.equals("__container")) {
                Iterator<a> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().a(f2);
                }
            }
        }
    }

    public void b(boolean z) {
        this.a = z;
    }
}
