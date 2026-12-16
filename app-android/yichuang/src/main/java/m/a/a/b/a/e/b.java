package m.a.a.b.a.e;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.TreeSet;

/* compiled from: Danmakus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b implements m.a.a.b.a.d {
    public Collection<m.a.a.b.a.b> a;
    public C0033b b;
    public int c;

    /* compiled from: Danmakus.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Comparator<m.a.a.b.a.b> {
        public boolean a;

        public a(b bVar, boolean z) {
            b(z);
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(m.a.a.b.a.b bVar, m.a.a.b.a.b bVar2) {
            if (this.a && m.a.a.b.c.a.b(bVar, bVar2)) {
                return 0;
            }
            return m.a.a.b.c.a.a(bVar, bVar2);
        }

        public void b(boolean z) {
            this.a = z;
        }
    }

    /* compiled from: Danmakus.java */
    /* renamed from: m.a.a.b.a.e.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0033b implements m.a.a.b.a.c {
        public Collection<m.a.a.b.a.b> a;
        public Iterator<m.a.a.b.a.b> b;
        public boolean c;

        public C0033b(Collection<m.a.a.b.a.b> collection) {
            b(collection);
        }

        public synchronized void a() {
            if (this.c || this.b == null) {
                if (this.a != null && b.this.c > 0) {
                    this.b = this.a.iterator();
                } else {
                    this.b = null;
                }
                this.c = false;
            }
        }

        public synchronized void b(Collection<m.a.a.b.a.b> collection) {
            if (this.a != collection) {
                this.c = false;
                this.b = null;
            }
            this.a = collection;
        }

        @Override // m.a.a.b.a.c
        public synchronized boolean hasNext() {
            boolean z;
            Iterator<m.a.a.b.a.b> it = this.b;
            if (it != null) {
                z = it.hasNext();
            }
            return z;
        }

        @Override // m.a.a.b.a.c
        public synchronized m.a.a.b.a.b next() {
            Iterator<m.a.a.b.a.b> it;
            this.c = true;
            it = this.b;
            return it != null ? it.next() : null;
        }
    }

    /* compiled from: Danmakus.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c extends a {
        public c(b bVar, boolean z) {
            super(bVar, z);
        }

        @Override // m.a.a.b.a.e.b.a
        /* renamed from: a */
        public int compare(m.a.a.b.a.b bVar, m.a.a.b.a.b bVar2) {
            return super.compare(bVar, bVar2);
        }
    }

    /* compiled from: Danmakus.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class d extends a {
        public d(b bVar, boolean z) {
            super(bVar, z);
        }

        @Override // m.a.a.b.a.e.b.a
        /* renamed from: a */
        public int compare(m.a.a.b.a.b bVar, m.a.a.b.a.b bVar2) {
            if (this.a && m.a.a.b.c.a.b(bVar, bVar2)) {
                return 0;
            }
            return Float.compare(bVar.e(), bVar2.e());
        }
    }

    /* compiled from: Danmakus.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class e extends a {
        public e(b bVar, boolean z) {
            super(bVar, z);
        }

        @Override // m.a.a.b.a.e.b.a
        /* renamed from: a */
        public int compare(m.a.a.b.a.b bVar, m.a.a.b.a.b bVar2) {
            if (this.a && m.a.a.b.c.a.b(bVar, bVar2)) {
                return 0;
            }
            return Float.compare(bVar2.e(), bVar.e());
        }
    }

    public b() {
        this(0, false);
    }

    @Override // m.a.a.b.a.d
    public boolean a(m.a.a.b.a.b bVar) {
        Collection<m.a.a.b.a.b> collection = this.a;
        if (collection == null) {
            return false;
        }
        try {
            if (!collection.add(bVar)) {
                return false;
            }
            this.c++;
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // m.a.a.b.a.d
    public boolean isEmpty() {
        Collection<m.a.a.b.a.b> collection = this.a;
        return collection == null || collection.isEmpty();
    }

    @Override // m.a.a.b.a.d
    public m.a.a.b.a.c iterator() {
        this.b.a();
        return this.b;
    }

    public b(int i2, boolean z) {
        a eVar;
        this.c = 0;
        if (i2 == 0) {
            eVar = new c(this, z);
        } else if (i2 == 1) {
            eVar = new d(this, z);
        } else {
            eVar = i2 == 2 ? new e(this, z) : null;
        }
        if (i2 == 4) {
            this.a = new LinkedList();
        } else {
            eVar.b(z);
            this.a = new TreeSet(eVar);
        }
        this.c = 0;
        this.b = new C0033b(this.a);
    }
}
