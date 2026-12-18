package org.jsoup.nodes;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.Selector;
import q.b.c.c;
import q.b.d.b;
import q.b.d.e;
import q.b.d.g;
import q.b.d.m;
import q.b.d.n;
import q.b.d.q;
import q.b.e.f;
import q.b.f.d_;
import q.b.f.h_;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class Element extends m {
    public static final List<Element> h = Collections.emptyList();
    public static final Pattern i = Pattern.compile("\\s+");
    public static final String j = e.u("baseUri");
    public f d;

    @Nullable
    public WeakReference<List<Element>> e;
    public List<m> f;

    @Nullable
    public e g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class NodeList extends ChangeNotifyingArrayList<m> {
        private final Element owner;

        public NodeList(Element element, int i) {
            super(i);
            this.owner = element;
        }

        @Override // org.jsoup.helper.ChangeNotifyingArrayList
        public void onContentsChanged() {
            this.owner.I();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public class a implements h {
        public final /* synthetic */ StringBuilder a;

        public a(Element element, StringBuilder sb) {
            this.a = sb;
        }

        public void a(m mVar, int i) {
            if (mVar instanceof q) {
                Element.v0(this.a, (q) mVar);
            } else if (mVar instanceof Element) {
                Element element = (Element) mVar;
                if (this.a.length() > 0) {
                    if ((element.X0() || element.E("br")) && !q.s0(this.a)) {
                        this.a.append(' ');
                    }
                }
            }
        }

        public void b(m mVar, int i) {
            if (mVar instanceof Element) {
                Element element = (Element) mVar;
                m G = mVar.G();
                if (element.X0()) {
                    if (((G instanceof q) || ((G instanceof Element) && !((Element) G).d.c())) && !q.s0(this.a)) {
                        this.a.append(' ');
                    }
                }
            }
        }
    }

    public Element(f fVar, @Nullable String str, @Nullable e eVar) {
        q.b.b.e.k(fVar);
        this.f = m.c;
        this.g = eVar;
        this.d = fVar;
        if (str != null) {
            e0(str);
        }
    }

    public static <E extends Element> int U0(Element element, List<E> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2) == element) {
                return i2;
            }
        }
        return 0;
    }

    public static /* synthetic */ void a1(StringBuilder sb, m mVar, int i2) {
        if (mVar instanceof q.b.d.h) {
            sb.append(((q.b.d.h) mVar).q0());
        } else if (mVar instanceof g) {
            sb.append(((g) mVar).r0());
        } else if (mVar instanceof q.b.d.f) {
            sb.append(((q.b.d.f) mVar).q0());
        }
    }

    public static /* synthetic */ NodeFilter.FilterResult b1(AtomicBoolean atomicBoolean, m mVar, int i2) {
        if ((mVar instanceof q) && !((q) mVar).r0()) {
            atomicBoolean.set(true);
            return NodeFilter.FilterResult.STOP;
        }
        return NodeFilter.FilterResult.CONTINUE;
    }

    public static boolean l1(@Nullable m mVar) {
        if (mVar instanceof Element) {
            Element element = (Element) mVar;
            int i2 = 0;
            while (!element.d.m()) {
                element = element.P();
                i2++;
                if (i2 < 6 && element != null) {
                }
            }
            return true;
        }
        return false;
    }

    public static String q1(Element element, String str) {
        while (element != null) {
            e eVar = element.g;
            if (eVar != null && eVar.o(str)) {
                return element.g.m(str);
            }
            element = element.P();
        }
        return "";
    }

    public static void v0(StringBuilder sb, q qVar) {
        String q0 = qVar.q0();
        if (!l1(((m) qVar).a) && !(qVar instanceof q.b.d.f)) {
            c.a(sb, q0, q.s0(sb));
        } else {
            sb.append(q0);
        }
    }

    public static void w0(m mVar, StringBuilder sb) {
        if (mVar instanceof q) {
            sb.append(((q) mVar).q0());
        } else if (mVar.E("br")) {
            sb.append("\n");
        }
    }

    public boolean A() {
        return this.g != null;
    }

    public Element A0(int i2) {
        return B0().get(i2);
    }

    public List<q> A1() {
        ArrayList arrayList = new ArrayList();
        Iterator<m> it = this.f.iterator();
        while (it.hasNext()) {
            q qVar = (m) it.next();
            if (qVar instanceof q) {
                arrayList.add(qVar);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public List<Element> B0() {
        List<Element> list;
        if (o() == 0) {
            return h;
        }
        WeakReference<List<Element>> weakReference = this.e;
        if (weakReference != null && (list = weakReference.get()) != null) {
            return list;
        }
        int size = this.f.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = this.f.get(i2);
            if (mVar instanceof Element) {
                arrayList.add((Element) mVar);
            }
        }
        this.e = new WeakReference<>(arrayList);
        return arrayList;
    }

    public Element B1(String str) {
        q.b.b.e.k(str);
        Set<String> F0 = F0();
        if (F0.contains(str)) {
            F0.remove(str);
        } else {
            F0.add(str);
        }
        G0(F0);
        return this;
    }

    public Elements C0() {
        return new Elements(B0());
    }

    public Element C1(h hVar) {
        super.j0(hVar);
        return this;
    }

    public int D0() {
        return B0().size();
    }

    public String D1() {
        if (J().equals("textarea")) {
            return y1();
        }
        return h("value");
    }

    public String E0() {
        return h("class").trim();
    }

    public Element E1(String str) {
        if (J().equals("textarea")) {
            z1(str);
        } else {
            x0("value", str);
        }
        return this;
    }

    public Set<String> F0() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(i.split(E0())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    public String F1() {
        StringBuilder b = c.b();
        int o = o();
        for (int i2 = 0; i2 < o; i2++) {
            w0(this.f.get(i2), b);
        }
        return c.n(b);
    }

    public Element G0(Set<String> set) {
        q.b.b.e.k(set);
        if (set.isEmpty()) {
            j().C("class");
        } else {
            j().x("class", c.j(set, " "));
        }
        return this;
    }

    public String G1() {
        StringBuilder b = c.b();
        q.b.f.f_.c(new q.b.d.a(b), this);
        return c.n(b);
    }

    public String H() {
        return this.d.d();
    }

    @Override // 
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public Element r() {
        return (Element) super.r();
    }

    public Element H1(String str) {
        super.l0(str);
        return this;
    }

    public void I() {
        super.I();
        this.e = null;
    }

    public String I0() {
        StringBuilder b = c.b();
        C1(new b(b));
        return c.n(b);
    }

    public String J() {
        return this.d.l();
    }

    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public Element s(@Nullable m mVar) {
        Element element = (Element) super.s(mVar);
        e eVar = this.g;
        element.g = eVar != null ? eVar.k() : null;
        NodeList nodeList = new NodeList(element, this.f.size());
        element.f = nodeList;
        nodeList.addAll(this.f);
        return element;
    }

    public int K0() {
        if (P() == null) {
            return 0;
        }
        return U0(this, P().B0());
    }

    public Element L0() {
        this.f.clear();
        return this;
    }

    public void M(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        if (t1(outputSettings)) {
            if (appendable instanceof StringBuilder) {
                if (((StringBuilder) appendable).length() > 0) {
                    C(appendable, i2, outputSettings);
                }
            } else {
                C(appendable, i2, outputSettings);
            }
        }
        appendable.append('<').append(w1());
        e eVar = this.g;
        if (eVar != null) {
            eVar.r(appendable, outputSettings);
        }
        if (this.f.isEmpty() && this.d.k()) {
            if (outputSettings.o() == Document.OutputSettings.Syntax.html && this.d.f()) {
                appendable.append('>');
                return;
            } else {
                appendable.append(" />");
                return;
            }
        }
        appendable.append('>');
    }

    public Element M0(NodeFilter nodeFilter) {
        super.w(nodeFilter);
        return this;
    }

    public void N(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        if (this.f.isEmpty() && this.d.k()) {
            return;
        }
        if (outputSettings.n() && !this.f.isEmpty() && ((this.d.c() && !l1(((m) this).a)) || (outputSettings.k() && (this.f.size() > 1 || (this.f.size() == 1 && (this.f.get(0) instanceof Element)))))) {
            C(appendable, i2, outputSettings);
        }
        appendable.append("</").append(w1()).append('>');
    }

    public Elements N0(String str) {
        q.b.b.e.h(str);
        return q.b.f.b_.a(new d.k(str), this);
    }

    public boolean O0(String str) {
        e eVar = this.g;
        if (eVar == null) {
            return false;
        }
        String n = eVar.n("class");
        int length = n.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(n);
            }
            boolean z = false;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (Character.isWhitespace(n.charAt(i3))) {
                    if (!z) {
                        continue;
                    } else {
                        if (i3 - i2 == length2 && n.regionMatches(true, i2, str, 0, length2)) {
                            return true;
                        }
                        z = false;
                    }
                } else if (!z) {
                    i2 = i3;
                    z = true;
                }
            }
            if (z && length - i2 == length2) {
                return n.regionMatches(true, i2, str, 0, length2);
            }
        }
        return false;
    }

    public boolean P0() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        M0(new q.b.d.c(atomicBoolean));
        return atomicBoolean.get();
    }

    public <T extends Appendable> T Q0(T t) {
        int size = this.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f.get(i2).L(t);
        }
        return t;
    }

    public String R0() {
        StringBuilder b = c.b();
        Q0(b);
        String n = c.n(b);
        return n.a(this).n() ? n.trim() : n;
    }

    public Element S0(String str) {
        L0();
        r0(str);
        return this;
    }

    public String T0() {
        e eVar = this.g;
        return eVar != null ? eVar.n("id") : "";
    }

    public Element V0(int i2, Collection<? extends m> collection) {
        q.b.b.e.l(collection, "Children collection to be inserted must not be null.");
        int o = o();
        if (i2 < 0) {
            i2 += o + 1;
        }
        q.b.b.e.e(i2 >= 0 && i2 <= o, "Insert position out of bounds.");
        c(i2, (m[]) new ArrayList(collection).toArray(new m[0]));
        return this;
    }

    public boolean W0(d dVar) {
        return dVar.a(d0(), this);
    }

    public boolean X0() {
        return this.d.e();
    }

    public final boolean Y0(Document.OutputSettings outputSettings) {
        return this.d.e() || (P() != null && P().v1().c()) || outputSettings.k();
    }

    public final boolean Z0(Document.OutputSettings outputSettings) {
        if (this.d.h()) {
            return ((P() != null && !P().X0()) || D() || outputSettings.k() || E("br")) ? false : true;
        }
        return false;
    }

    @Nullable
    public Element d1() {
        if (((m) this).a == null) {
            return null;
        }
        List<Element> B0 = P().B0();
        int U0 = U0(this, B0) + 1;
        if (B0.size() > U0) {
            return B0.get(U0);
        }
        return null;
    }

    public String e1() {
        StringBuilder b = c.b();
        f1(b);
        return c.n(b).trim();
    }

    public final void f1(StringBuilder sb) {
        for (int i2 = 0; i2 < o(); i2++) {
            q qVar = (m) this.f.get(i2);
            if (qVar instanceof q) {
                v0(sb, qVar);
            } else if (qVar.E("br") && !q.s0(sb)) {
                sb.append(" ");
            }
        }
    }

    @Nullable
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public final Element P() {
        return (Element) ((m) this).a;
    }

    public Elements h1() {
        Elements elements = new Elements();
        for (Element P = P(); P != null && !P.E("#root"); P = P.P()) {
            elements.add(P);
        }
        return elements;
    }

    public Element i1(String str) {
        q.b.b.e.k(str);
        c(0, (m[]) n.b(this).g(str, this, k()).toArray(new m[0]));
        return this;
    }

    public e j() {
        if (this.g == null) {
            this.g = new e();
        }
        return this.g;
    }

    public Element j1(m mVar) {
        q.b.b.e.k(mVar);
        c(0, new m[]{mVar});
        return this;
    }

    public String k() {
        return q1(this, j);
    }

    public Element k1(String str) {
        Element element = new Element(glide.q(str, n.b(this).j()), k());
        j1(element);
        return element;
    }

    @Nullable
    public Element m1() {
        List<Element> B0;
        int U0;
        if (((m) this).a != null && (U0 = U0(this, (B0 = P().B0()))) > 0) {
            return B0.get(U0 - 1);
        }
        return null;
    }

    public Element n1(String str) {
        super.Y(str);
        return this;
    }

    public int o() {
        return this.f.size();
    }

    public Element o0(String str) {
        q.b.b.e.k(str);
        Set<String> F0 = F0();
        F0.add(str);
        G0(F0);
        return this;
    }

    public Element o1(String str) {
        q.b.b.e.k(str);
        Set<String> F0 = F0();
        F0.remove(str);
        G0(F0);
        return this;
    }

    public Element p0(String str) {
        super.f(str);
        return this;
    }

    /* renamed from: p1, reason: merged with bridge method [inline-methods] */
    public Element d0() {
        return (Element) super.d0();
    }

    public Element q0(m mVar) {
        super.g(mVar);
        return this;
    }

    public Element r0(String str) {
        q.b.b.e.k(str);
        d((m[]) n.b(this).g(str, this, k()).toArray(new m[0]));
        return this;
    }

    public Elements r1(String str) {
        return Selector.c(str, this);
    }

    public Element s0(m mVar) {
        q.b.b.e.k(mVar);
        a0(mVar);
        v();
        this.f.add(mVar);
        mVar.g0(this.f.size() - 1);
        return this;
    }

    @Nullable
    public Element s1(String str) {
        return Selector.e(str, this);
    }

    public void t(String str) {
        j().x(j, str);
    }

    public Element t0(Collection<? extends m> collection) {
        V0(-1, collection);
        return this;
    }

    public boolean t1(Document.OutputSettings outputSettings) {
        return outputSettings.n() && Y0(outputSettings) && !Z0(outputSettings) && !l1(((m) this).a);
    }

    public /* bridge */ /* synthetic */ m u() {
        L0();
        return this;
    }

    public Element u0(String str) {
        Element element = new Element(glide.q(str, n.b(this).j()), k());
        s0(element);
        return element;
    }

    public Elements u1() {
        if (((m) this).a == null) {
            return new Elements(0);
        }
        List<Element> B0 = P().B0();
        Elements elements = new Elements(B0.size() - 1);
        for (Element element : B0) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    public List<m> v() {
        if (this.f == m.c) {
            this.f = new NodeList(this, 4);
        }
        return this.f;
    }

    public f v1() {
        return this.d;
    }

    public String w1() {
        return this.d.d();
    }

    public Element x0(String str, String str2) {
        super.i(str, str2);
        return this;
    }

    public Element x1(String str) {
        q.b.b.e.j(str, "tagName");
        this.d = glide.q(str, n.b(this).j());
        return this;
    }

    public Element y0(String str) {
        super.l(str);
        return this;
    }

    public String y1() {
        StringBuilder b = c.b();
        q.b.f.f_.c(new a(this, b), this);
        return c.n(b).trim();
    }

    public Element z0(m mVar) {
        super.m(mVar);
        return this;
    }

    public Element z1(String str) {
        q.b.b.e.k(str);
        L0();
        Document O = O();
        if (O != null && O.S1().d(J())) {
            s0(new q.b.d.h(str));
        } else {
            s0(new q(str));
        }
        return this;
    }

    public Element(f fVar, @Nullable String str) {
        this(fVar, str, null);
    }
}
