package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.bo;
import com.umeng.analytics.pro.br;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.by;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.ce;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cl;
import com.umeng.analytics.pro.cq;
import com.umeng.analytics.pro.cr;
import com.umeng.analytics.pro.ct;
import com.umeng.analytics.pro.cv;
import com.umeng.analytics.pro.cw;
import com.umeng.analytics.pro.cy;
import com.umeng.analytics.pro.cz;
import com.umeng.analytics.pro.da;
import com.umeng.analytics.pro.db;
import com.umeng.analytics.pro.dc;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: IdSnapshot.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class b implements br<b, e>, Serializable, Cloneable {
    public static final Map<e, cd> d;
    private static final long e = -6496538196005191531L;
    private static final cv f = new cv("IdSnapshot");
    private static final cl g = new cl("identity", (byte) 11, 1);
    private static final cl h = new cl("ts", (byte) 10, 2);
    private static final cl i = new cl("version", (byte) 8, 3);
    private static final Map<Class<? extends cy>, cz> j;
    private static final int k = 0;
    private static final int l = 1;
    public String a;
    public long b;
    public int c;
    private byte m;

    /* compiled from: IdSnapshot.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class a extends da<b> {
        private a() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cq cqVar, b bVar) {
            cqVar.j();
            while (true) {
                cl l = cqVar.l();
                byte b = l.b;
                if (b == 0) {
                    break;
                }
                short s = l.c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            ct.a(cqVar, b);
                        } else if (b == 8) {
                            bVar.c = cqVar.w();
                            bVar.c(true);
                        } else {
                            ct.a(cqVar, b);
                        }
                    } else if (b == 10) {
                        bVar.b = cqVar.x();
                        bVar.b(true);
                    } else {
                        ct.a(cqVar, b);
                    }
                } else if (b == 11) {
                    bVar.a = cqVar.z();
                    bVar.a(true);
                } else {
                    ct.a(cqVar, b);
                }
                cqVar.m();
            }
            cqVar.k();
            if (bVar.g()) {
                if (bVar.j()) {
                    bVar.k();
                    return;
                }
                throw new cr("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
            throw new cr("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cq cqVar, b bVar) {
            bVar.k();
            cqVar.a(b.f);
            if (bVar.a != null) {
                cqVar.a(b.g);
                cqVar.a(bVar.a);
                cqVar.c();
            }
            cqVar.a(b.h);
            cqVar.a(bVar.b);
            cqVar.c();
            cqVar.a(b.i);
            cqVar.a(bVar.c);
            cqVar.c();
            cqVar.d();
            cqVar.b();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class C0005b implements cz {
        private C0005b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class c extends db<b> {
        private c() {
        }

        public void a(cq cqVar, b bVar) {
            cw cwVar = (cw) cqVar;
            cwVar.a(bVar.a);
            cwVar.a(bVar.b);
            cwVar.a(bVar.c);
        }

        public void b(cq cqVar, b bVar) {
            cw cwVar = (cw) cqVar;
            bVar.a = cwVar.z();
            bVar.a(true);
            bVar.b = cwVar.x();
            bVar.b(true);
            bVar.c = cwVar.w();
            bVar.c(true);
        }
    }

    /* compiled from: IdSnapshot.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class d implements cz {
        private d() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        j = hashMap;
        hashMap.put(da.class, new C0005b());
        hashMap.put(db.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.IDENTITY, (e) new cd("identity", (byte) 1, new ce((byte) 11)));
        enumMap.put((EnumMap) e.TS, (e) new cd("ts", (byte) 1, new ce((byte) 10)));
        enumMap.put((EnumMap) e.VERSION, (e) new cd("version", (byte) 1, new ce((byte) 8)));
        Map<e, cd> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = unmodifiableMap;
        cd.a(b.class, unmodifiableMap);
    }

    public b() {
        this.m = (byte) 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b deepCopy() {
        return new b(this);
    }

    public String b() {
        return this.a;
    }

    public void c() {
        this.a = null;
    }

    public void clear() {
        this.a = null;
        b(false);
        this.b = 0L;
        c(false);
        this.c = 0;
    }

    public boolean d() {
        return this.a != null;
    }

    public long e() {
        return this.b;
    }

    public void f() {
        this.m = bo.b(this.m, 0);
    }

    public boolean g() {
        return bo.a(this.m, 0);
    }

    public int h() {
        return this.c;
    }

    public void i() {
        this.m = bo.b(this.m, 1);
    }

    public boolean j() {
        return bo.a(this.m, 1);
    }

    public void k() {
        if (this.a != null) {
            return;
        }
        throw new cr("Required field 'identity' was not present! Struct: " + toString());
    }

    public void read(cq cqVar) {
        j.get(cqVar.D()).b().b(cqVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }

    public void write(cq cqVar) {
        j.get(cqVar.D()).b().a(cqVar, this);
    }

    /* compiled from: IdSnapshot.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public enum e implements by {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");

        private static final Map<String, e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                d.put(eVar.b(), eVar);
            }
        }

        e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        public static e a(int i) {
            if (i == 1) {
                return IDENTITY;
            }
            if (i == 2) {
                return TS;
            }
            if (i != 3) {
                return null;
            }
            return VERSION;
        }

        public static e b(int i) {
            e a = a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        public String b() {
            return this.f;
        }

        public static e a(String str) {
            return d.get(str);
        }

        public short a() {
            return this.e;
        }
    }

    public b a(String str) {
        this.a = str;
        return this;
    }

    public void b(boolean z) {
        this.m = bo.a(this.m, 0, z);
    }

    public void c(boolean z) {
        this.m = bo.a(this.m, 1, z);
    }

    public b(String str, long j2, int i2) {
        this();
        this.a = str;
        this.b = j2;
        b(true);
        this.c = i2;
        c(true);
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.a = null;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i2) {
        return e.a(i2);
    }

    public b a(long j2) {
        this.b = j2;
        b(true);
        return this;
    }

    public b a(int i2) {
        this.c = i2;
        c(true);
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) {
        try {
            write(new ck(new dc(objectOutputStream)));
        } catch (bx e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public b(b bVar) {
        this.m = (byte) 0;
        this.m = bVar.m;
        if (bVar.d()) {
            this.a = bVar.a;
        }
        this.b = bVar.b;
        this.c = bVar.c;
    }

    private void a(ObjectInputStream objectInputStream) {
        try {
            this.m = (byte) 0;
            read(new ck(new dc(objectInputStream)));
        } catch (bx e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
