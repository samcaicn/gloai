package glide.g_.a.k;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: RequestTracker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m {
    public final Set<glide.g_.a.n.c> a = Collections.newSetFromMap(new WeakHashMap());
    public final List<glide.g_.a.n.c> b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f1265c;

    public boolean a(@Nullable glide.g_.a.n.c cVar) {
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = this.a.remove(cVar);
        if (!this.b.remove(cVar) && !remove) {
            z = false;
        }
        if (z) {
            cVar.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = glide.g_.a.p.j.i(this.a).iterator();
        while (it.hasNext()) {
            a((glide.g_.a.n.c) it.next());
        }
        this.b.clear();
    }

    public void c() {
        this.f1265c = true;
        for (glide.g_.a.n.c cVar : glide.g_.a.p.j.i(this.a)) {
            if (cVar.isRunning() || cVar.i()) {
                cVar.clear();
                this.b.add(cVar);
            }
        }
    }

    public void d() {
        this.f1265c = true;
        for (glide.g_.a.n.c cVar : glide.g_.a.p.j.i(this.a)) {
            if (cVar.isRunning()) {
                cVar.pause();
                this.b.add(cVar);
            }
        }
    }

    public void e() {
        for (glide.g_.a.n.c cVar : glide.g_.a.p.j.i(this.a)) {
            if (!cVar.i() && !cVar.f()) {
                cVar.clear();
                if (!this.f1265c) {
                    cVar.begin();
                } else {
                    this.b.add(cVar);
                }
            }
        }
    }

    public void f() {
        this.f1265c = false;
        for (glide.g_.a.n.c cVar : glide.g_.a.p.j.i(this.a)) {
            if (!cVar.i() && !cVar.isRunning()) {
                cVar.begin();
            }
        }
        this.b.clear();
    }

    public void g(@NonNull glide.g_.a.n.c cVar) {
        this.a.add(cVar);
        if (!this.f1265c) {
            cVar.begin();
            return;
        }
        cVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(cVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.f1265c + "}";
    }
}
