package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: UMEnvelope.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class bj implements br<bj, e>, Serializable, Cloneable {
    private static final int A = 2;
    private static final int B = 3;
    public static final Map<e, cd> k;
    private static final long l = 420342210744516016L;
    private static final cv m = new cv("UMEnvelope");
    private static final cl n = new cl("version", (byte) 11, 1);
    private static final cl o = new cl("address", (byte) 11, 2);
    private static final cl p = new cl("signature", (byte) 11, 3);
    private static final cl q = new cl("serial_num", (byte) 8, 4);
    private static final cl r = new cl("ts_secs", (byte) 8, 5);
    private static final cl s = new cl("length", (byte) 8, 6);
    private static final cl t = new cl("entity", (byte) 11, 7);
    private static final cl u = new cl("guid", (byte) 11, 8);
    private static final cl v = new cl("checksum", (byte) 11, 9);
    private static final cl w = new cl("codex", (byte) 8, 10);
    private static final Map<Class<? extends cy>, cz> x;
    private static final int y = 0;
    private static final int z = 1;
    private byte C;
    private e[] D;
    public String a;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;
    public ByteBuffer g;
    public String h;
    public String i;
    public int j;

    /* compiled from: UMEnvelope.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class a extends da<bj> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cq cqVar, bj bjVar) {
            cqVar.j();
            while (true) {
                cl l = cqVar.l();
                byte b = l.b;
                if (b == 0) {
                    cqVar.k();
                    if (bjVar.m()) {
                        if (bjVar.p()) {
                            if (bjVar.s()) {
                                bjVar.G();
                                return;
                            }
                            throw new cr("Required field 'length' was not found in serialized data! Struct: " + toString());
                        }
                        throw new cr("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    throw new cr("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                }
                switch (l.c) {
                    case 1:
                        if (b == 11) {
                            bjVar.a = cqVar.z();
                            bjVar.a(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 2:
                        if (b == 11) {
                            bjVar.b = cqVar.z();
                            bjVar.b(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 3:
                        if (b == 11) {
                            bjVar.c = cqVar.z();
                            bjVar.c(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 4:
                        if (b == 8) {
                            bjVar.d = cqVar.w();
                            bjVar.d(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 5:
                        if (b == 8) {
                            bjVar.e = cqVar.w();
                            bjVar.e(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 6:
                        if (b == 8) {
                            bjVar.f = cqVar.w();
                            bjVar.f(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 7:
                        if (b == 11) {
                            bjVar.g = cqVar.A();
                            bjVar.g(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 8:
                        if (b == 11) {
                            bjVar.h = cqVar.z();
                            bjVar.h(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 9:
                        if (b == 11) {
                            bjVar.i = cqVar.z();
                            bjVar.i(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    case 10:
                        if (b == 8) {
                            bjVar.j = cqVar.w();
                            bjVar.j(true);
                            break;
                        } else {
                            ct.a(cqVar, b);
                            break;
                        }
                    default:
                        ct.a(cqVar, b);
                        break;
                }
                cqVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.cy
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cq cqVar, bj bjVar) {
            bjVar.G();
            cqVar.a(bj.m);
            if (bjVar.a != null) {
                cqVar.a(bj.n);
                cqVar.a(bjVar.a);
                cqVar.c();
            }
            if (bjVar.b != null) {
                cqVar.a(bj.o);
                cqVar.a(bjVar.b);
                cqVar.c();
            }
            if (bjVar.c != null) {
                cqVar.a(bj.p);
                cqVar.a(bjVar.c);
                cqVar.c();
            }
            cqVar.a(bj.q);
            cqVar.a(bjVar.d);
            cqVar.c();
            cqVar.a(bj.r);
            cqVar.a(bjVar.e);
            cqVar.c();
            cqVar.a(bj.s);
            cqVar.a(bjVar.f);
            cqVar.c();
            if (bjVar.g != null) {
                cqVar.a(bj.t);
                cqVar.a(bjVar.g);
                cqVar.c();
            }
            if (bjVar.h != null) {
                cqVar.a(bj.u);
                cqVar.a(bjVar.h);
                cqVar.c();
            }
            if (bjVar.i != null) {
                cqVar.a(bj.v);
                cqVar.a(bjVar.i);
                cqVar.c();
            }
            if (bjVar.F()) {
                cqVar.a(bj.w);
                cqVar.a(bjVar.j);
                cqVar.c();
            }
            cqVar.d();
            cqVar.b();
        }
    }

    /* compiled from: UMEnvelope.java */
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

    /* compiled from: UMEnvelope.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class c extends db<bj> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cy
        public void a(cq cqVar, bj bjVar) {
            cw cwVar = (cw) cqVar;
            cwVar.a(bjVar.a);
            cwVar.a(bjVar.b);
            cwVar.a(bjVar.c);
            cwVar.a(bjVar.d);
            cwVar.a(bjVar.e);
            cwVar.a(bjVar.f);
            cwVar.a(bjVar.g);
            cwVar.a(bjVar.h);
            cwVar.a(bjVar.i);
            BitSet bitSet = new BitSet();
            if (bjVar.F()) {
                bitSet.set(0);
            }
            cwVar.a(bitSet, 1);
            if (bjVar.F()) {
                cwVar.a(bjVar.j);
            }
        }

        @Override // com.umeng.analytics.pro.cy
        public void b(cq cqVar, bj bjVar) {
            cw cwVar = (cw) cqVar;
            bjVar.a = cwVar.z();
            bjVar.a(true);
            bjVar.b = cwVar.z();
            bjVar.b(true);
            bjVar.c = cwVar.z();
            bjVar.c(true);
            bjVar.d = cwVar.w();
            bjVar.d(true);
            bjVar.e = cwVar.w();
            bjVar.e(true);
            bjVar.f = cwVar.w();
            bjVar.f(true);
            bjVar.g = cwVar.A();
            bjVar.g(true);
            bjVar.h = cwVar.z();
            bjVar.h(true);
            bjVar.i = cwVar.z();
            bjVar.i(true);
            if (cwVar.b(1).get(0)) {
                bjVar.j = cwVar.w();
                bjVar.j(true);
            }
        }
    }

    /* compiled from: UMEnvelope.java */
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
        x = hashMap;
        hashMap.put(da.class, new b());
        hashMap.put(db.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.VERSION, (e) new cd("version", (byte) 1, new ce((byte) 11)));
        enumMap.put((EnumMap) e.ADDRESS, (e) new cd("address", (byte) 1, new ce((byte) 11)));
        enumMap.put((EnumMap) e.SIGNATURE, (e) new cd("signature", (byte) 1, new ce((byte) 11)));
        enumMap.put((EnumMap) e.SERIAL_NUM, (e) new cd("serial_num", (byte) 1, new ce((byte) 8)));
        enumMap.put((EnumMap) e.TS_SECS, (e) new cd("ts_secs", (byte) 1, new ce((byte) 8)));
        enumMap.put((EnumMap) e.LENGTH, (e) new cd("length", (byte) 1, new ce((byte) 8)));
        enumMap.put((EnumMap) e.ENTITY, (e) new cd("entity", (byte) 1, new ce((byte) 11, true)));
        enumMap.put((EnumMap) e.GUID, (e) new cd("guid", (byte) 1, new ce((byte) 11)));
        enumMap.put((EnumMap) e.CHECKSUM, (e) new cd("checksum", (byte) 1, new ce((byte) 11)));
        enumMap.put((EnumMap) e.CODEX, (e) new cd("codex", (byte) 2, new ce((byte) 8)));
        Map<e, cd> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        k = unmodifiableMap;
        cd.a(bj.class, unmodifiableMap);
    }

    public bj() {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
    }

    public String A() {
        return this.i;
    }

    public void B() {
        this.i = null;
    }

    public boolean C() {
        return this.i != null;
    }

    public int D() {
        return this.j;
    }

    public void E() {
        this.C = bo.b(this.C, 3);
    }

    public boolean F() {
        return bo.a(this.C, 3);
    }

    public void G() {
        if (this.a != null) {
            if (this.b != null) {
                if (this.c != null) {
                    if (this.g != null) {
                        if (this.h != null) {
                            if (this.i != null) {
                                return;
                            }
                            throw new cr("Required field 'checksum' was not present! Struct: " + toString());
                        }
                        throw new cr("Required field 'guid' was not present! Struct: " + toString());
                    }
                    throw new cr("Required field 'entity' was not present! Struct: " + toString());
                }
                throw new cr("Required field 'signature' was not present! Struct: " + toString());
            }
            throw new cr("Required field 'address' was not present! Struct: " + toString());
        }
        throw new cr("Required field 'version' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.br
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public bj deepCopy() {
        return new bj(this);
    }

    public String b() {
        return this.a;
    }

    public void c() {
        this.a = null;
    }

    @Override // com.umeng.analytics.pro.br
    public void clear() {
        this.a = null;
        this.b = null;
        this.c = null;
        d(false);
        this.d = 0;
        e(false);
        this.e = 0;
        f(false);
        this.f = 0;
        this.g = null;
        this.h = null;
        this.i = null;
        j(false);
        this.j = 0;
    }

    public boolean d() {
        return this.a != null;
    }

    public String e() {
        return this.b;
    }

    public void f() {
        this.b = null;
    }

    public boolean g() {
        return this.b != null;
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

    public int k() {
        return this.d;
    }

    public void l() {
        this.C = bo.b(this.C, 0);
    }

    public boolean m() {
        return bo.a(this.C, 0);
    }

    public int n() {
        return this.e;
    }

    public void o() {
        this.C = bo.b(this.C, 1);
    }

    public boolean p() {
        return bo.a(this.C, 1);
    }

    public int q() {
        return this.f;
    }

    public void r() {
        this.C = bo.b(this.C, 2);
    }

    @Override // com.umeng.analytics.pro.br
    public void read(cq cqVar) {
        x.get(cqVar.D()).b().b(cqVar, this);
    }

    public boolean s() {
        return bo.a(this.C, 2);
    }

    public byte[] t() {
        a(bs.c(this.g));
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            bs.a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.j);
        }
        sb.append(")");
        return sb.toString();
    }

    public ByteBuffer u() {
        return this.g;
    }

    public void v() {
        this.g = null;
    }

    public boolean w() {
        return this.g != null;
    }

    @Override // com.umeng.analytics.pro.br
    public void write(cq cqVar) {
        x.get(cqVar.D()).b().a(cqVar, this);
    }

    public String x() {
        return this.h;
    }

    public void y() {
        this.h = null;
    }

    public boolean z() {
        return this.h != null;
    }

    /* compiled from: UMEnvelope.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public enum e implements by {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, "signature"),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");

        private static final Map<String, e> k = new HashMap();
        private final short l;
        private final String m;

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                k.put(eVar.b(), eVar);
            }
        }

        e(short s, String str) {
            this.l = s;
            this.m = str;
        }

        public static e a(int i) {
            switch (i) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        public static e b(int i) {
            e a = a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.by
        public String b() {
            return this.m;
        }

        public static e a(String str) {
            return k.get(str);
        }

        @Override // com.umeng.analytics.pro.by
        public short a() {
            return this.l;
        }
    }

    public bj a(String str) {
        this.a = str;
        return this;
    }

    public bj b(String str) {
        this.b = str;
        return this;
    }

    public bj c(String str) {
        this.c = str;
        return this;
    }

    public void d(boolean z2) {
        this.C = bo.a(this.C, 0, z2);
    }

    public void e(boolean z2) {
        this.C = bo.a(this.C, 1, z2);
    }

    public void f(boolean z2) {
        this.C = bo.a(this.C, 2, z2);
    }

    public void g(boolean z2) {
        if (z2) {
            return;
        }
        this.g = null;
    }

    public void h(boolean z2) {
        if (z2) {
            return;
        }
        this.h = null;
    }

    public void i(boolean z2) {
        if (z2) {
            return;
        }
        this.i = null;
    }

    public void j(boolean z2) {
        this.C = bo.a(this.C, 3, z2);
    }

    public void a(boolean z2) {
        if (z2) {
            return;
        }
        this.a = null;
    }

    public void b(boolean z2) {
        if (z2) {
            return;
        }
        this.b = null;
    }

    public void c(boolean z2) {
        if (z2) {
            return;
        }
        this.c = null;
    }

    public bj d(String str) {
        this.h = str;
        return this;
    }

    public bj e(String str) {
        this.i = str;
        return this;
    }

    public bj(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        d(true);
        this.e = i2;
        e(true);
        this.f = i3;
        f(true);
        this.g = byteBuffer;
        this.h = str4;
        this.i = str5;
    }

    public bj a(int i) {
        this.d = i;
        d(true);
        return this;
    }

    public bj b(int i) {
        this.e = i;
        e(true);
        return this;
    }

    public bj c(int i) {
        this.f = i;
        f(true);
        return this;
    }

    public bj d(int i) {
        this.j = i;
        j(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.br
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i) {
        return e.a(i);
    }

    public bj a(byte[] bArr) {
        a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    public bj a(ByteBuffer byteBuffer) {
        this.g = byteBuffer;
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) {
        try {
            write(new ck(new dc(objectOutputStream)));
        } catch (bx e2) {
            throw new IOException(e2.getMessage());
        }
    }

    private void a(ObjectInputStream objectInputStream) {
        try {
            this.C = (byte) 0;
            read(new ck(new dc(objectInputStream)));
        } catch (bx e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public bj(bj bjVar) {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
        this.C = bjVar.C;
        if (bjVar.d()) {
            this.a = bjVar.a;
        }
        if (bjVar.g()) {
            this.b = bjVar.b;
        }
        if (bjVar.j()) {
            this.c = bjVar.c;
        }
        this.d = bjVar.d;
        this.e = bjVar.e;
        this.f = bjVar.f;
        if (bjVar.w()) {
            this.g = bs.d(bjVar.g);
        }
        if (bjVar.z()) {
            this.h = bjVar.h;
        }
        if (bjVar.C()) {
            this.i = bjVar.i;
        }
        this.j = bjVar.j;
    }
}
