package glide.g_.a.k;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: TargetTracker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n implements i {
    public final Set<glide.g_.a.n.h.j<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public void h() {
        this.a.clear();
    }

    @NonNull
    public List<glide.g_.a.n.h.j<?>> i() {
        return glide.g_.a.p.j.i(this.a);
    }

    public void j(@NonNull glide.g_.a.n.h.j<?> jVar) {
        this.a.add(jVar);
    }

    public void k(@NonNull glide.g_.a.n.h.j<?> jVar) {
        this.a.remove(jVar);
    }

    @Override // glide.g_.a.k.i
    public void onDestroy() {
        Iterator it = glide.g_.a.p.j.i(this.a).iterator();
        while (it.hasNext()) {
            ((glide.g_.a.n.h.j) it.next()).onDestroy();
        }
    }

    @Override // glide.g_.a.k.i
    public void onStart() {
        Iterator it = glide.g_.a.p.j.i(this.a).iterator();
        while (it.hasNext()) {
            ((glide.g_.a.n.h.j) it.next()).onStart();
        }
    }

    @Override // glide.g_.a.k.i
    public void onStop() {
        Iterator it = glide.g_.a.p.j.i(this.a).iterator();
        while (it.hasNext()) {
            ((glide.g_.a.n.h.j) it.next()).onStop();
        }
    }
}
