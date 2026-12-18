package q.b.f;

import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

/* compiled from: Evaluator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class d {

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return true;
        }

        public String toString() {
            return WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD;
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a0 extends d0 {
        public a0() {
            super(0, 1);
        }

        @Override // q.b.f.d_.q
        public String toString() {
            return ":last-of-type";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b extends d {
        public final String a;

        public b(String str) {
            this.a = str;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.z(this.a);
        }

        public String toString() {
            return String.format("[%s]", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b0 extends q {
        public b0(int i2, int i3) {
            super(i2, i3);
        }

        @Override // q.b.f.d_.q
        public int b(Element element, Element element2) {
            return element2.K0() + 1;
        }

        @Override // q.b.f.d_.q
        public String c() {
            return "nth-child";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class c extends d {
        public String a;
        public String b;

        public c(String str, String str2) {
            this(str, str2, true);
        }

        public c(String str, String str2, boolean z) {
            q.b.b.e.h(str);
            q.b.b.e.h(str2);
            this.a = q.b.c.b.b(str);
            boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
            this.b = z ? q.b.c.b.b(str2) : q.b.c.b.c(str2, z2);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class c0 extends q {
        public c0(int i2, int i3) {
            super(i2, i3);
        }

        @Override // q.b.f.d_.q
        public int b(Element element, Element element2) {
            if (element2.g1() == null) {
                return 0;
            }
            return element2.g1().C0().size() - element2.K0();
        }

        @Override // q.b.f.d_.q
        public String c() {
            return "nth-last-child";
        }
    }

    /* compiled from: Evaluator.java */
    /* renamed from: q.b.f.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C0045d extends d {
        public final String a;

        public C0045d(String str) {
            q.b.b.e.h(str);
            this.a = q.b.c.b.a(str);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Iterator<q.b.d.d> it = element2.j().h().iterator();
            while (it.hasNext()) {
                if (q.b.c.b.a(it.next().getKey()).startsWith(this.a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class d0 extends q {
        public d0(int i2, int i3) {
            super(i2, i3);
        }

        @Override // q.b.f.d_.q
        public int b(Element element, Element element2) {
            int i2 = 0;
            if (element2.g1() == null) {
                return 0;
            }
            Elements C0 = element2.g1().C0();
            for (int K0 = element2.K0(); K0 < C0.size(); K0++) {
                if (((Element) C0.get(K0)).v1().equals(element2.v1())) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // q.b.f.d_.q
        public String c() {
            return "nth-last-of-type";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class e extends c {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.z(this.a) && this.b.equalsIgnoreCase(element2.h(this.a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.a, this.b);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class e0 extends q {
        public e0(int i2, int i3) {
            super(i2, i3);
        }

        @Override // q.b.f.d_.q
        public int b(Element element, Element element2) {
            int i2 = 0;
            if (element2.g1() == null) {
                return 0;
            }
            Iterator it = element2.g1().C0().iterator();
            while (it.hasNext()) {
                Element element3 = (Element) it.next();
                if (element3.v1().equals(element2.v1())) {
                    i2++;
                }
                if (element3 == element2) {
                    break;
                }
            }
            return i2;
        }

        @Override // q.b.f.d_.q
        public String c() {
            return "nth-of-type";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class f extends c {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.z(this.a) && q.b.c.b.a(element2.h(this.a)).contains(this.b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.a, this.b);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class f0 extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Element g1 = element2.g1();
            return (g1 == null || (g1 instanceof Document) || !element2.u1().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class g extends c {
        public g(String str, String str2) {
            super(str, str2, false);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.z(this.a) && q.b.c.b.a(element2.h(this.a)).endsWith(this.b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.a, this.b);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class g0 extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Element g1 = element2.g1();
            if (g1 == null || (g1 instanceof Document)) {
                return false;
            }
            Iterator it = g1.C0().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (((Element) it.next()).v1().equals(element2.v1())) {
                    i2++;
                }
            }
            return i2 == 1;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class h extends d {
        public String a;
        public Pattern b;

        public h(String str, Pattern pattern) {
            this.a = q.b.c.b.b(str);
            this.b = pattern;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.z(this.a) && this.b.matcher(element2.h(this.a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.a, this.b.toString());
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class h0 extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            if (element instanceof Document) {
                element = element.A0(0);
            }
            return element2 == element;
        }

        public String toString() {
            return ":root";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class i extends c {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return !this.b.equalsIgnoreCase(element2.h(this.a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.a, this.b);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class i0 extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            if (element2 instanceof q.b.d.o) {
                return true;
            }
            for (q.b.d.q qVar : element2.A1()) {
                Element oVar = new q.b.d.o(q.b.e.f.p(element2.w1()), element2.k(), element2.j());
                qVar.c0(oVar);
                oVar.s0(qVar);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class j extends c {
        public j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.z(this.a) && q.b.c.b.a(element2.h(this.a)).startsWith(this.b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.a, this.b);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class j0 extends d {
        public final Pattern a;

        public j0(Pattern pattern) {
            this.a = pattern;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return this.a.matcher(element2.y1()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class k extends d {
        public final String a;

        public k(String str) {
            this.a = str;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.O0(this.a);
        }

        public String toString() {
            return String.format(".%s", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class k0 extends d {
        public final Pattern a;

        public k0(Pattern pattern) {
            this.a = pattern;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return this.a.matcher(element2.e1()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class l extends d {
        public final String a;

        public l(String str) {
            this.a = q.b.c.b.a(str);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return q.b.c.b.a(element2.I0()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class l0 extends d {
        public final Pattern a;

        public l0(Pattern pattern) {
            this.a = pattern;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return this.a.matcher(element2.F1()).find();
        }

        public String toString() {
            return String.format(":matchesWholeOwnText(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class m extends d {
        public final String a;

        public m(String str) {
            this.a = q.b.c.b.a(q.b.c.c.l(str));
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return q.b.c.b.a(element2.e1()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class m0 extends d {
        public final Pattern a;

        public m0(Pattern pattern) {
            this.a = pattern;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return this.a.matcher(element2.G1()).find();
        }

        public String toString() {
            return String.format(":matchesWholeText(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class n extends d {
        public final String a;

        public n(String str) {
            this.a = q.b.c.b.a(q.b.c.c.l(str));
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return q.b.c.b.a(element2.y1()).contains(this.a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class n0 extends d {
        public final String a;

        public n0(String str) {
            this.a = str;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.J().equals(this.a);
        }

        public String toString() {
            return String.format("%s", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class o extends d {
        public final String a;

        public o(String str) {
            this.a = str;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.F1().contains(this.a);
        }

        public String toString() {
            return String.format(":containsWholeOwnText(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class o0 extends d {
        public final String a;

        public o0(String str) {
            this.a = str;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.J().endsWith(this.a);
        }

        public String toString() {
            return String.format("%s", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class p extends d {
        public final String a;

        public p(String str) {
            this.a = str;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.G1().contains(this.a);
        }

        public String toString() {
            return String.format(":containsWholeText(%s)", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class q extends d {
        public final int a;
        public final int b;

        public q(int i2, int i3) {
            this.a = i2;
            this.b = i3;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Element g1 = element2.g1();
            if (g1 == null || (g1 instanceof Document)) {
                return false;
            }
            int b = b(element, element2);
            int i2 = this.a;
            if (i2 == 0) {
                return b == this.b;
            }
            int i3 = this.b;
            return (b - i3) * i2 >= 0 && (b - i3) % i2 == 0;
        }

        public abstract int b(Element element, Element element2);

        public abstract String c();

        public String toString() {
            return this.a == 0 ? String.format(":%s(%d)", c(), Integer.valueOf(this.b)) : this.b == 0 ? String.format(":%s(%dn)", c(), Integer.valueOf(this.a)) : String.format(":%s(%dn%+d)", c(), Integer.valueOf(this.a), Integer.valueOf(this.b));
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class r extends d {
        public final String a;

        public r(String str) {
            this.a = str;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return this.a.equals(element2.T0());
        }

        public String toString() {
            return String.format("#%s", this.a);
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class s extends t {
        public s(int i2) {
            super(i2);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.K0() == this.a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.a));
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class t extends d {
        public int a;

        public t(int i2) {
            this.a = i2;
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class u extends t {
        public u(int i2) {
            super(i2);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element2.K0() > this.a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.a));
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class v extends t {
        public v(int i2) {
            super(i2);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element != element2 && element2.K0() < this.a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.a));
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class w extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            for (q.b.d.m mVar : element2.p()) {
                if (!(mVar instanceof q.b.d.g) && !(mVar instanceof q.b.d.r) && !(mVar instanceof q.b.d.i)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class x extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Element g1 = element2.g1();
            return (g1 == null || (g1 instanceof Document) || element2.K0() != 0) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class y extends e0 {
        public y() {
            super(0, 1);
        }

        @Override // q.b.f.d_.q
        public String toString() {
            return ":first-of-type";
        }
    }

    /* compiled from: Evaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class z extends d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Element g1 = element2.g1();
            return (g1 == null || (g1 instanceof Document) || element2.K0() != g1.C0().size() - 1) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    public abstract boolean a(Element element, Element element2);
}
