package com.umeng.analytics.pro;

import com.umeng.analytics.pro.by;
import com.umeng.analytics.pro.cb;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: TUnion.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public abstract class cb<T extends cb<?, ?>, F extends by> implements br<T, F> {
    private static final Map<Class<? extends cy>, cz> c;
    public Object a;
    public F b;

    /* compiled from: TUnion.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class a extends da<cb> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cq cqVar, cb cbVar) {
            cbVar.b = null;
            cbVar.a = null;
            cqVar.j();
            cl l = cqVar.l();
            Object a = cbVar.a(cqVar, l);
            cbVar.a = a;
            if (a != null) {
                cbVar.b = (F) cbVar.a(l.c);
            }
            cqVar.m();
            cqVar.l();
            cqVar.k();
        }

        @Override // com.umeng.analytics.pro.cy
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cq cqVar, cb cbVar) {
            if (cbVar.a() != null && cbVar.b() != null) {
                cqVar.a(cbVar.d());
                cqVar.a(cbVar.c(cbVar.b));
                cbVar.a(cqVar);
                cqVar.c();
                cqVar.d();
                cqVar.b();
                return;
            }
            throw new cr("Cannot write a TUnion with no set value!");
        }
    }

    /* compiled from: TUnion.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class b implements cz {
        private b() {
        }

        @Override // com.umeng.analytics.pro.cz
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    /* compiled from: TUnion.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class c extends db<cb> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cq cqVar, cb cbVar) {
            cbVar.b = null;
            cbVar.a = null;
            short v = cqVar.v();
            Object a = cbVar.a(cqVar, v);
            cbVar.a = a;
            if (a != null) {
                cbVar.b = (F) cbVar.a(v);
            }
        }

        @Override // com.umeng.analytics.pro.cy
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cq cqVar, cb cbVar) {
            if (cbVar.a() != null && cbVar.b() != null) {
                cqVar.a(cbVar.b.a());
                cbVar.b(cqVar);
                return;
            }
            throw new cr("Cannot write a TUnion with no set value!");
        }
    }

    /* compiled from: TUnion.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class d implements cz {
        private d() {
        }

        @Override // com.umeng.analytics.pro.cz
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        c = hashMap;
        hashMap.put(da.class, new b());
        hashMap.put(db.class, new d());
    }

    public cb() {
        this.b = null;
        this.a = null;
    }

    private static Object a(Object obj) {
        if (obj instanceof br) {
            return ((br) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return bs.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    public abstract F a(short s);

    public abstract Object a(cq cqVar, cl clVar);

    public abstract Object a(cq cqVar, short s);

    public abstract void a(cq cqVar);

    public Object b() {
        return this.a;
    }

    public abstract void b(F f, Object obj);

    public abstract void b(cq cqVar);

    public abstract cl c(F f);

    public boolean c() {
        return this.b != null;
    }

    @Override // com.umeng.analytics.pro.br
    public final void clear() {
        this.b = null;
        this.a = null;
    }

    public abstract cv d();

    @Override // com.umeng.analytics.pro.br
    public void read(cq cqVar) {
        c.get(cqVar.D()).b().b(cqVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (a() != null) {
            Object b2 = b();
            sb.append(c(a()).a);
            sb.append(":");
            if (b2 instanceof ByteBuffer) {
                bs.a((ByteBuffer) b2, sb);
            } else {
                sb.append(b2.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.br
    public void write(cq cqVar) {
        c.get(cqVar.D()).b().a(cqVar, this);
    }

    public boolean b(F f) {
        return this.b == f;
    }

    public boolean b(int i) {
        return b((cb<T, F>) a((short) i));
    }

    public cb(F f, Object obj) {
        a((cb<T, F>) f, obj);
    }

    public cb(cb<T, F> cbVar) {
        if (cbVar.getClass().equals(getClass())) {
            this.b = cbVar.b;
            this.a = a(cbVar.a);
            return;
        }
        throw new ClassCastException();
    }

    private static Map a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(a(entry.getKey()), a(entry.getValue()));
        }
        return hashMap;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.b;
    }

    public Object a(F f) {
        if (f == this.b) {
            return b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.b);
    }

    public Object a(int i) {
        return a((cb<T, F>) a((short) i));
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.b = f;
        this.a = obj;
    }

    public void a(int i, Object obj) {
        a((cb<T, F>) a((short) i), obj);
    }
}
