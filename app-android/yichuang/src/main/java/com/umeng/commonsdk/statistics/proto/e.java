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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ImprintValue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class e implements br<e, EnumC0008e>, Serializable, Cloneable {
    public static final Map<EnumC0008e, cd> d;
    private static final long e = 7501688097813630241L;
    private static final cv f = new cv("ImprintValue");
    private static final cl g = new cl("value", (byte) 11, 1);
    private static final cl h = new cl("ts", (byte) 10, 2);
    private static final cl i = new cl("guid", (byte) 11, 3);
    private static final Map<Class<? extends cy>, cz> j;
    private static final int k = 0;
    public String a;
    public long b;
    public String c;
    private byte l;
    private EnumC0008e[] m;

    /* compiled from: ImprintValue.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class a extends da<e> {
        private a() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cq cqVar, e eVar) {
            cqVar.j();
            while (true) {
                cl l = cqVar.l();
                byte b = l.b;
                if (b == 0) {
                    cqVar.k();
                    eVar.k();
                    return;
                }
                short s = l.c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            ct.a(cqVar, b);
                        } else if (b == 11) {
                            eVar.c = cqVar.z();
                            eVar.c(true);
                        } else {
                            ct.a(cqVar, b);
                        }
                    } else if (b == 10) {
                        eVar.b = cqVar.x();
                        eVar.b(true);
                    } else {
                        ct.a(cqVar, b);
                    }
                } else if (b == 11) {
                    eVar.a = cqVar.z();
                    eVar.a(true);
                } else {
                    ct.a(cqVar, b);
                }
                cqVar.m();
            }
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cq cqVar, e eVar) {
            eVar.k();
            cqVar.a(e.f);
            if (eVar.a != null && eVar.d()) {
                cqVar.a(e.g);
                cqVar.a(eVar.a);
                cqVar.c();
            }
            if (eVar.g()) {
                cqVar.a(e.h);
                cqVar.a(eVar.b);
                cqVar.c();
            }
            if (eVar.c != null && eVar.j()) {
                cqVar.a(e.i);
                cqVar.a(eVar.c);
                cqVar.c();
            }
            cqVar.d();
            cqVar.b();
        }
    }

    /* compiled from: ImprintValue.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class b implements cz {
        private b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    /* compiled from: ImprintValue.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class c extends db<e> {
        private c() {
        }

        public void a(cq cqVar, e eVar) {
            cw cwVar = (cw) cqVar;
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            if (eVar.g()) {
                bitSet.set(1);
            }
            if (eVar.j()) {
                bitSet.set(2);
            }
            cwVar.a(bitSet, 3);
            if (eVar.d()) {
                cwVar.a(eVar.a);
            }
            if (eVar.g()) {
                cwVar.a(eVar.b);
            }
            if (eVar.j()) {
                cwVar.a(eVar.c);
            }
        }

        public void b(cq cqVar, e eVar) {
            cw cwVar = (cw) cqVar;
            BitSet b = cwVar.b(3);
            if (b.get(0)) {
                eVar.a = cwVar.z();
                eVar.a(true);
            }
            if (b.get(1)) {
                eVar.b = cwVar.x();
                eVar.b(true);
            }
            if (b.get(2)) {
                eVar.c = cwVar.z();
                eVar.c(true);
            }
        }
    }

    /* compiled from: ImprintValue.java */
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
        hashMap.put(da.class, new b());
        hashMap.put(db.class, new d());
        EnumMap enumMap = new EnumMap(EnumC0008e.class);
        enumMap.put((EnumMap) EnumC0008e.VALUE, (EnumC0008e) new cd("value", (byte) 2, new ce((byte) 11)));
        enumMap.put((EnumMap) EnumC0008e.TS, (EnumC0008e) new cd("ts", (byte) 2, new ce((byte) 10)));
        enumMap.put((EnumMap) EnumC0008e.GUID, (EnumC0008e) new cd("guid", (byte) 2, new ce((byte) 11)));
        Map<EnumC0008e, cd> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = unmodifiableMap;
        cd.a(e.class, unmodifiableMap);
    }

    public e() {
        this.l = (byte) 0;
        this.m = new EnumC0008e[]{EnumC0008e.VALUE, EnumC0008e.TS, EnumC0008e.GUID};
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e deepCopy() {
        return new e(this);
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
        this.c = null;
    }

    public boolean d() {
        return this.a != null;
    }

    public long e() {
        return this.b;
    }

    public void f() {
        this.l = bo.b(this.l, 0);
    }

    public boolean g() {
        return bo.a(this.l, 0);
    }

    public String h() {
        return this.c;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public void k() {
    }

    public void read(cq cqVar) {
        j.get(cqVar.D()).b().b(cqVar, this);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    public void write(cq cqVar) {
        j.get(cqVar.D()).b().a(cqVar, this);
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public enum EnumC0008e implements by {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");

        private static final Map<String, EnumC0008e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            Iterator it = EnumSet.allOf(EnumC0008e.class).iterator();
            while (it.hasNext()) {
                EnumC0008e enumC0008e = (EnumC0008e) it.next();
                d.put(enumC0008e.b(), enumC0008e);
            }
        }

        EnumC0008e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        public static EnumC0008e a(int i) {
            if (i == 1) {
                return VALUE;
            }
            if (i == 2) {
                return TS;
            }
            if (i != 3) {
                return null;
            }
            return GUID;
        }

        public static EnumC0008e b(int i) {
            EnumC0008e a = a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        public String b() {
            return this.f;
        }

        public static EnumC0008e a(String str) {
            return d.get(str);
        }

        public short a() {
            return this.e;
        }
    }

    public e a(String str) {
        this.a = str;
        return this;
    }

    public void b(boolean z) {
        this.l = bo.a(this.l, 0, z);
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.c = null;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.a = null;
    }

    public e b(String str) {
        this.c = str;
        return this;
    }

    public e(long j2, String str) {
        this();
        this.b = j2;
        b(true);
        this.c = str;
    }

    public e a(long j2) {
        this.b = j2;
        b(true);
        return this;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnumC0008e fieldForId(int i2) {
        return EnumC0008e.a(i2);
    }

    private void a(ObjectOutputStream objectOutputStream) {
        try {
            write(new ck(new dc(objectOutputStream)));
        } catch (bx e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public e(e eVar) {
        this.l = (byte) 0;
        this.m = new EnumC0008e[]{EnumC0008e.VALUE, EnumC0008e.TS, EnumC0008e.GUID};
        this.l = eVar.l;
        if (eVar.d()) {
            this.a = eVar.a;
        }
        this.b = eVar.b;
        if (eVar.j()) {
            this.c = eVar.c;
        }
    }

    private void a(ObjectInputStream objectInputStream) {
        try {
            this.l = (byte) 0;
            read(new ck(new dc(objectInputStream)));
        } catch (bx e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
