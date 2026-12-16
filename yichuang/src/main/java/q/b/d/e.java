package q.b.d;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import org.jsoup.SerializationException;
import org.jsoup.nodes.Document;

/* compiled from: Attributes.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e implements Iterable<d>, Cloneable {
    public int a = 0;
    public String[] b = new String[3];
    public Object[] c = new Object[3];

    /* compiled from: Attributes.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Iterator<d> {
        public int a = 0;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d next() {
            e eVar = e.this;
            String[] strArr = eVar.b;
            int i2 = this.a;
            d dVar = new d(strArr[i2], (String) eVar.c[i2], eVar);
            this.a++;
            return dVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.a < e.this.a) {
                e eVar = e.this;
                if (!eVar.v(eVar.b[this.a])) {
                    break;
                }
                this.a++;
            }
            return this.a < e.this.a;
        }

        @Override // java.util.Iterator
        public void remove() {
            e eVar = e.this;
            int i2 = this.a - 1;
            this.a = i2;
            eVar.B(i2);
        }
    }

    public static String j(@Nullable Object obj) {
        return obj == null ? "" : (String) obj;
    }

    public static String u(String str) {
        return '/' + str;
    }

    public e A(String str, Object obj) {
        q.b.b.e.k(str);
        if (!v(str)) {
            str = u(str);
        }
        q.b.b.e.k(obj);
        int s2 = s(str);
        if (s2 != -1) {
            this.c[s2] = obj;
        } else {
            g(str, obj);
        }
        return this;
    }

    public final void B(int i2) {
        q.b.b.e.b(i2 >= this.a);
        int i3 = (this.a - i2) - 1;
        if (i3 > 0) {
            String[] strArr = this.b;
            int i4 = i2 + 1;
            System.arraycopy(strArr, i4, strArr, i2, i3);
            Object[] objArr = this.c;
            System.arraycopy(objArr, i4, objArr, i2, i3);
        }
        int i5 = this.a - 1;
        this.a = i5;
        this.b[i5] = null;
        this.c[i5] = null;
    }

    public void C(String str) {
        int s2 = s(str);
        if (s2 != -1) {
            B(s2);
        }
    }

    public void D(String str) {
        int t2 = t(str);
        if (t2 != -1) {
            B(t2);
        }
    }

    public e e(String str, @Nullable String str2) {
        g(str, str2);
        return this;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.a != eVar.a) {
            return false;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            int s2 = eVar.s(this.b[i2]);
            if (s2 == -1) {
                return false;
            }
            Object obj2 = this.c[i2];
            Object obj3 = eVar.c[s2];
            if (obj2 == null) {
                if (obj3 != null) {
                    return false;
                }
            } else if (!obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public void f(e eVar) {
        if (eVar.size() == 0) {
            return;
        }
        i(this.a + eVar.a);
        boolean z = this.a != 0;
        Iterator<d> it = eVar.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (z) {
                y(next);
            } else {
                e(next.getKey(), next.getValue());
            }
        }
    }

    public final void g(String str, @Nullable Object obj) {
        i(this.a + 1);
        String[] strArr = this.b;
        int i2 = this.a;
        strArr[i2] = str;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public List<d> h() {
        ArrayList arrayList = new ArrayList(this.a);
        for (int i2 = 0; i2 < this.a; i2++) {
            if (!v(this.b[i2])) {
                arrayList.add(new d(this.b[i2], (String) this.c[i2], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    public final void i(int i2) {
        q.b.b.e.d(i2 >= this.a);
        String[] strArr = this.b;
        int length = strArr.length;
        if (length >= i2) {
            return;
        }
        int i3 = length >= 3 ? this.a * 2 : 3;
        if (i2 <= i3) {
            i2 = i3;
        }
        this.b = (String[]) Arrays.copyOf(strArr, i2);
        this.c = Arrays.copyOf(this.c, i2);
    }

    public boolean isEmpty() {
        return this.a == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<d> iterator() {
        return new a();
    }

    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public e clone() {
        try {
            e eVar = (e) super.clone();
            eVar.a = this.a;
            eVar.b = (String[]) Arrays.copyOf(this.b, this.a);
            eVar.c = Arrays.copyOf(this.c, this.a);
            return eVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public int l(q.b.e.d dVar) {
        int i2 = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean e = dVar.e();
        int i3 = 0;
        while (i2 < this.b.length) {
            int i4 = i2 + 1;
            int i5 = i4;
            while (true) {
                Object[] objArr = this.b;
                if (i5 < objArr.length && objArr[i5] != null) {
                    if (!e || !objArr[i2].equals(objArr[i5])) {
                        if (!e) {
                            String[] strArr = this.b;
                            if (!strArr[i2].equalsIgnoreCase(strArr[i5])) {
                            }
                        }
                        i5++;
                    }
                    i3++;
                    B(i5);
                    i5--;
                    i5++;
                }
            }
            i2 = i4;
        }
        return i3;
    }

    public String m(String str) {
        int s2 = s(str);
        return s2 == -1 ? "" : j(this.c[s2]);
    }

    public String n(String str) {
        int t2 = t(str);
        return t2 == -1 ? "" : j(this.c[t2]);
    }

    public boolean o(String str) {
        return s(str) != -1;
    }

    public boolean p(String str) {
        return t(str) != -1;
    }

    public String q() {
        StringBuilder b = q.b.c.c.b();
        try {
            r(b, new Document("").Q1());
            return q.b.c.c.n(b);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    public final void r(Appendable appendable, Document.OutputSettings outputSettings) {
        String d;
        int i2 = this.a;
        for (int i3 = 0; i3 < i2; i3++) {
            if (!v(this.b[i3]) && (d = d.d(this.b[i3], outputSettings.o())) != null) {
                d.i(d, (String) this.c[i3], appendable.append(' '), outputSettings);
            }
        }
    }

    public int s(String str) {
        q.b.b.e.k(str);
        for (int i2 = 0; i2 < this.a; i2++) {
            if (str.equals(this.b[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public int size() {
        return this.a;
    }

    public final int t(String str) {
        q.b.b.e.k(str);
        for (int i2 = 0; i2 < this.a; i2++) {
            if (str.equalsIgnoreCase(this.b[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public String toString() {
        return q();
    }

    public final boolean v(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    public void w() {
        for (int i2 = 0; i2 < this.a; i2++) {
            String[] strArr = this.b;
            strArr[i2] = q.b.c.b.a(strArr[i2]);
        }
    }

    public e x(String str, @Nullable String str2) {
        q.b.b.e.k(str);
        int s2 = s(str);
        if (s2 != -1) {
            this.c[s2] = str2;
        } else {
            e(str, str2);
        }
        return this;
    }

    public e y(d dVar) {
        q.b.b.e.k(dVar);
        x(dVar.getKey(), dVar.getValue());
        dVar.c = this;
        return this;
    }

    public void z(String str, @Nullable String str2) {
        int t2 = t(str);
        if (t2 != -1) {
            this.c[t2] = str2;
            if (this.b[t2].equals(str)) {
                return;
            }
            this.b[t2] = str;
            return;
        }
        e(str, str2);
    }
}
