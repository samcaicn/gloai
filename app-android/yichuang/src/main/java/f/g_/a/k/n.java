package f.g_.a.k;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: TargetTracker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n implements i {
    public final Set<f.g_.a.n.h.j<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public void h() {
        this.a.clear();
    }

    @NonNull
    public List<f.g_.a.n.h.j<?>> i() {
        return f.g_.a.p.j.i(this.a);
    }

    public void j(@NonNull f.g_.a.n.h.j<?> jVar) {
        this.a.add(jVar);
    }

    public void k(@NonNull f.g_.a.n.h.j<?> jVar) {
        this.a.remove(jVar);
    }

    @Override // f.g_.a.k.i
    public void onDestroy() {
        Iterator it = f.g_.a.p.j.i(this.a).iterator();
        while (it.hasNext()) {
            ((f.g_.a.n.h.j) it.next()).onDestroy();
        }
    }

    @Override // f.g_.a.k.i
    public void onStart() {
        Iterator it = f.g_.a.p.j.i(this.a).iterator();
        while (it.hasNext()) {
            ((f.g_.a.n.h.j) it.next()).onStart();
        }
    }

    @Override // f.g_.a.k.i
    public void onStop() {
        Iterator it = f.g_.a.p.j.i(this.a).iterator();
        while (it.hasNext()) {
            ((f.g_.a.n.h.j) it.next()).onStop();
        }
    }
}
