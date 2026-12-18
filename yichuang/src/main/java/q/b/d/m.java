package q.b.d;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nullable;
import org.jsoup.SerializationException;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.NodeFilter;

/* compiled from: Node.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class m implements Cloneable {
    public static final List<m> c = Collections.emptyList();

    @Nullable
    public m a;
    public int b;

    /* compiled from: Node.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a implements q.b.f.h {
        public final Appendable a;
        public final Document.OutputSettings b;

        public a(Appendable appendable, Document.OutputSettings outputSettings) {
            this.a = appendable;
            this.b = outputSettings;
            outputSettings.l();
        }

        @Override // q.b.f.h
        public void a(m mVar, int i2) {
            try {
                mVar.M(this.a, i2, this.b);
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }

        @Override // q.b.f.h
        public void b(m mVar, int i2) {
            if (mVar.H().equals("#text")) {
                return;
            }
            try {
                mVar.N(this.a, i2, this.b);
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }
    }

    public static boolean F(@Nullable m mVar, String str) {
        return mVar != null && mVar.J().equals(str);
    }

    public abstract boolean A();

    public boolean B() {
        return this.a != null;
    }

    public void C(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        appendable.append('\n').append(q.b.c.c.m(i2 * outputSettings.i(), outputSettings.j()));
    }

    public final boolean D() {
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        m R = R();
        return (R instanceof q) && ((q) R).r0();
    }

    public final boolean E(String str) {
        return J().equals(str);
    }

    @Nullable
    public m G() {
        m mVar = this.a;
        if (mVar == null) {
            return null;
        }
        List<m> v = mVar.v();
        int i2 = this.b + 1;
        if (v.size() > i2) {
            return v.get(i2);
        }
        return null;
    }

    public abstract String H();

    public void I() {
    }

    public String J() {
        return H();
    }

    public String K() {
        StringBuilder b = q.b.c.c.b();
        L(b);
        return q.b.c.c.n(b);
    }

    public void L(Appendable appendable) {
        q.b.f.f_.c(new a(appendable, n.a(this)), this);
    }

    public abstract void M(Appendable appendable, int i2, Document.OutputSettings outputSettings);

    public abstract void N(Appendable appendable, int i2, Document.OutputSettings outputSettings);

    @Nullable
    public Document O() {
        Document d0 = d0();
        if (d0 instanceof Document) {
            return d0;
        }
        return null;
    }

    @Nullable
    public m P() {
        return this.a;
    }

    @Nullable
    public final m Q() {
        return this.a;
    }

    @Nullable
    public m R() {
        m mVar = this.a;
        if (mVar != null && this.b > 0) {
            return mVar.v().get(this.b - 1);
        }
        return null;
    }

    public final void W(int i2) {
        int o2 = o();
        if (o2 == 0) {
            return;
        }
        List<m> v = v();
        while (i2 < o2) {
            v.get(i2).g0(i2);
            i2++;
        }
    }

    public void X() {
        m mVar = this.a;
        if (mVar != null) {
            mVar.Z(this);
        }
    }

    public m Y(String str) {
        q.b.b.e.k(str);
        if (A()) {
            j().D(str);
        }
        return this;
    }

    public void Z(m mVar) {
        q.b.b.e.d(mVar.a == this);
        int i2 = mVar.b;
        v().remove(i2);
        W(i2);
        mVar.a = null;
    }

    public void a0(m mVar) {
        mVar.f0(this);
    }

    public String b(String str) {
        q.b.b.e.h(str);
        return (A() && j().p(str)) ? q.b.c.c.o(k(), j().n(str)) : "";
    }

    public void b0(m mVar, m mVar2) {
        q.b.b.e.d(mVar.a == this);
        q.b.b.e.k(mVar2);
        if (mVar == mVar2) {
            return;
        }
        m mVar3 = mVar2.a;
        if (mVar3 != null) {
            mVar3.Z(mVar2);
        }
        int i2 = mVar.b;
        v().set(i2, mVar2);
        mVar2.a = this;
        mVar2.g0(i2);
        mVar.a = null;
    }

    public void c(int i2, m... mVarArr) {
        boolean z;
        q.b.b.e.k(mVarArr);
        if (mVarArr.length == 0) {
            return;
        }
        List<m> v = v();
        m P = mVarArr[0].P();
        if (P != null && P.o() == mVarArr.length) {
            List<m> v2 = P.v();
            int length = mVarArr.length;
            while (true) {
                int i3 = length - 1;
                if (length <= 0) {
                    z = true;
                    break;
                } else {
                    if (mVarArr[i3] != v2.get(i3)) {
                        z = false;
                        break;
                    }
                    length = i3;
                }
            }
            if (z) {
                boolean z2 = o() == 0;
                P.u();
                v.addAll(i2, Arrays.asList(mVarArr));
                int length2 = mVarArr.length;
                while (true) {
                    int i4 = length2 - 1;
                    if (length2 <= 0) {
                        break;
                    }
                    mVarArr[i4].a = this;
                    length2 = i4;
                }
                if (z2 && mVarArr[0].b == 0) {
                    return;
                }
                W(i2);
                return;
            }
        }
        q.b.b.e.f(mVarArr);
        for (m mVar : mVarArr) {
            a0(mVar);
        }
        v.addAll(i2, Arrays.asList(mVarArr));
        W(i2);
    }

    public void c0(m mVar) {
        q.b.b.e.k(mVar);
        q.b.b.e.k(this.a);
        this.a.b0(this, mVar);
    }

    public void d(m... mVarArr) {
        List<m> v = v();
        for (m mVar : mVarArr) {
            a0(mVar);
            v.add(mVar);
            mVar.g0(v.size() - 1);
        }
    }

    public m d0() {
        m mVar = this;
        while (true) {
            m mVar2 = mVar.a;
            if (mVar2 == null) {
                return mVar;
            }
            mVar = mVar2;
        }
    }

    public final void e(int i2, String str) {
        q.b.b.e.k(str);
        q.b.b.e.k(this.a);
        this.a.c(i2, (m[]) n.b(this).g(str, P() instanceof Element ? (Element) P() : null, k()).toArray(new m[0]));
    }

    public void e0(String str) {
        q.b.b.e.k(str);
        t(str);
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public m f(String str) {
        e(this.b + 1, str);
        return this;
    }

    public void f0(m mVar) {
        q.b.b.e.k(mVar);
        m mVar2 = this.a;
        if (mVar2 != null) {
            mVar2.Z(this);
        }
        this.a = mVar;
    }

    public m g(m mVar) {
        q.b.b.e.k(mVar);
        q.b.b.e.k(this.a);
        if (mVar.a == this.a) {
            mVar.X();
        }
        this.a.c(this.b + 1, mVar);
        return this;
    }

    public void g0(int i2) {
        this.b = i2;
    }

    public String h(String str) {
        q.b.b.e.k(str);
        if (!A()) {
            return "";
        }
        String n2 = j().n(str);
        return n2.length() > 0 ? n2 : str.startsWith("abs:") ? b(str.substring(4)) : "";
    }

    public int h0() {
        return this.b;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public m i(String str, String str2) {
        j().z(n.b(this).j().b(str), str2);
        return this;
    }

    public List<m> i0() {
        m mVar = this.a;
        if (mVar == null) {
            return Collections.emptyList();
        }
        List<m> v = mVar.v();
        ArrayList arrayList = new ArrayList(v.size() - 1);
        for (m mVar2 : v) {
            if (mVar2 != this) {
                arrayList.add(mVar2);
            }
        }
        return arrayList;
    }

    public abstract e j();

    public m j0(q.b.f.h hVar) {
        q.b.b.e.k(hVar);
        q.b.f.f_.c(hVar, this);
        return this;
    }

    public abstract String k();

    @Nullable
    public m k0() {
        q.b.b.e.k(this.a);
        m x = x();
        this.a.c(this.b, q());
        X();
        return x;
    }

    public m l(String str) {
        e(this.b, str);
        return this;
    }

    public m l0(String str) {
        Element element;
        q.b.b.e.h(str);
        Element element2 = this.a;
        if (element2 == null || !(element2 instanceof Element)) {
            element = this instanceof Element ? (Element) this : null;
        } else {
            element = element2;
        }
        List<m> g2 = n.b(this).g(str, element, k());
        m mVar = g2.get(0);
        if (!(mVar instanceof Element)) {
            return this;
        }
        m mVar2 = (Element) mVar;
        Element y = y(mVar2);
        m mVar3 = this.a;
        if (mVar3 != null) {
            mVar3.b0(this, mVar2);
        }
        y.d(this);
        if (g2.size() > 0) {
            for (int i2 = 0; i2 < g2.size(); i2++) {
                m mVar4 = g2.get(i2);
                if (mVar2 != mVar4) {
                    m mVar5 = mVar4.a;
                    if (mVar5 != null) {
                        mVar5.Z(mVar4);
                    }
                    mVar2.q0(mVar4);
                }
            }
        }
        return this;
    }

    public m m(m mVar) {
        q.b.b.e.k(mVar);
        q.b.b.e.k(this.a);
        if (mVar.a == this.a) {
            mVar.X();
        }
        this.a.c(this.b, mVar);
        return this;
    }

    public m n(int i2) {
        return v().get(i2);
    }

    public abstract int o();

    public List<m> p() {
        if (o() == 0) {
            return c;
        }
        List<m> v = v();
        ArrayList arrayList = new ArrayList(v.size());
        arrayList.addAll(v);
        return Collections.unmodifiableList(arrayList);
    }

    public m[] q() {
        return (m[]) v().toArray(new m[0]);
    }

    @Override // 
    public m r() {
        m s2 = s(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(s2);
        while (!linkedList.isEmpty()) {
            m mVar = (m) linkedList.remove();
            int o2 = mVar.o();
            for (int i2 = 0; i2 < o2; i2++) {
                List<m> v = mVar.v();
                m s3 = v.get(i2).s(mVar);
                v.set(i2, s3);
                linkedList.add(s3);
            }
        }
        return s2;
    }

    public m s(@Nullable m mVar) {
        Document O;
        try {
            m mVar2 = (m) super.clone();
            mVar2.a = mVar;
            mVar2.b = mVar == null ? 0 : this.b;
            if (mVar == null && !(this instanceof Document) && (O = O()) != null) {
                Document V1 = O.V1();
                mVar2.a = V1;
                V1.v().add(mVar2);
            }
            return mVar2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract void t(String str);

    public String toString() {
        return K();
    }

    public abstract m u();

    public abstract List<m> v();

    public m w(NodeFilter nodeFilter) {
        q.b.b.e.k(nodeFilter);
        q.b.f.f_.a(nodeFilter, this);
        return this;
    }

    @Nullable
    public m x() {
        if (o() == 0) {
            return null;
        }
        return v().get(0);
    }

    public final Element y(Element element) {
        while (element.D0() > 0) {
            element = (Element) element.B0().get(0);
        }
        return element;
    }

    public boolean z(String str) {
        q.b.b.e.k(str);
        if (!A()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (j().p(substring) && !b(substring).isEmpty()) {
                return true;
            }
        }
        return j().p(str);
    }
}
