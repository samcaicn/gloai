package f.a.c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d4 {
    public ArrayList<m1> a = new ArrayList<>();
    public ArrayList<m1> b = new ArrayList<>();

    public final m1 a(float f2, float f3) {
        m1 m1Var;
        synchronized (this) {
            Iterator<m1> it = this.a.iterator();
            m1Var = null;
            while (it.hasNext()) {
                m1 next = it.next();
                boolean z = false;
                if (next != null) {
                    v D = next.D();
                    float f4 = D.a;
                    if (f2 >= f4 && f2 <= f4 + D.f580c) {
                        float f5 = D.b;
                        if (f3 >= f5 && f3 <= f5 + D.f581d && next.Y() && next.U()) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    m1Var = next;
                }
            }
        }
        return m1Var;
    }

    public final void b() {
        synchronized (this) {
            Iterator<m1> it = this.a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public final void c(m1 m1Var) {
        if (!this.a.contains(m1Var)) {
            this.a.add(m1Var);
        }
        n();
    }

    public final void d(c4 c4Var) {
        synchronized (this) {
            if (c4Var.b > this.a.size() - 1) {
                c4Var.b = this.a.size() - 1;
            }
            if (this.a.contains(c4Var.a)) {
                this.a.remove(c4Var.a);
                this.a.add(c4Var.b, c4Var.a);
                for (int i = 0; i < this.a.size(); i++) {
                    this.a.get(i).w = i;
                }
            }
        }
    }

    public final void e() {
        synchronized (this) {
            Iterator<m1> it = this.a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public final boolean f(m1 m1Var) {
        boolean z;
        synchronized (this) {
            if (m1Var != null) {
                if (this.a.contains(m1Var)) {
                    s.c("remove layer on gpu.layer :".concat(String.valueOf(m1Var)));
                    this.a.remove(m1Var);
                    try {
                        m1Var.r();
                    } catch (Exception e2) {
                        s.e(m1Var + " release layer on gpu ", e2);
                    }
                    z = true;
                    n();
                }
            }
            z = false;
            n();
        }
        return z;
    }

    public final void g() {
        synchronized (this) {
            Iterator<m1> it = this.a.iterator();
            while (it.hasNext()) {
                m1 next = it.next();
                if (next != null && next.Y()) {
                    try {
                        next.d();
                    } catch (Exception e2) {
                        s.e(next + " drawWithFbo fbo on gpu catch error:", e2);
                    }
                }
            }
        }
    }

    public final void h() {
        synchronized (this) {
            Iterator<m1> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().y();
            }
        }
    }

    public final List<m1> i() {
        ArrayList<m1> arrayList;
        synchronized (this) {
            arrayList = this.a;
        }
        return arrayList;
    }

    public final List<m1> j() {
        ArrayList<m1> arrayList;
        synchronized (this) {
            this.b.clear();
            this.b.addAll(i());
            arrayList = this.b;
        }
        return arrayList;
    }

    public final void k() {
        synchronized (this) {
            Iterator<m1> it = this.a.iterator();
            while (it.hasNext()) {
                m1 next = it.next();
                if (next != null && next.Y()) {
                    try {
                        next.o();
                    } catch (Exception e2) {
                        s.e(next + " drawWithFbo on gpu catch error:", e2);
                    }
                }
            }
        }
    }

    public final void l() {
        synchronized (this) {
            Iterator<m1> it = this.a.iterator();
            while (it.hasNext()) {
                m1 next = it.next();
                if (next != null && next.Y()) {
                    next.z();
                    next.o();
                    next.X();
                }
            }
        }
    }

    public final boolean m() {
        boolean z;
        synchronized (this) {
            z = this.a.size() > 0;
            if (this.a.size() > 0) {
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    m1 m1Var = this.a.get(size);
                    if (this.a.contains(m1Var)) {
                        this.a.remove(m1Var);
                        m1Var.r();
                        z = true;
                    }
                }
                this.a.clear();
            }
        }
        return z;
    }

    public final void n() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).w = i;
        }
    }
}
