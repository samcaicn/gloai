package o.l0.k;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jxl.biff.BaseCompoundFile;
import okio.ByteString;
import p.r;

/* compiled from: Hpack.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public static final o.l0.k.a[] a;
    public static final Map<ByteString, Integer> b;

    /* compiled from: Hpack.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public final List<o.l0.k.a> a;
        public final p.e b;
        public final int c;
        public int d;
        public o.l0.k.a[] e;

        /* renamed from: f, reason: collision with root package name */
        public int f370f;

        /* renamed from: g, reason: collision with root package name */
        public int f371g;

        /* renamed from: h, reason: collision with root package name */
        public int f372h;

        public a(int i2, r rVar) {
            this(i2, i2, rVar);
        }

        public final void a() {
            int i2 = this.d;
            int i3 = this.f372h;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    d(i3 - i2);
                }
            }
        }

        public final void b() {
            Arrays.fill(this.e, (Object) null);
            this.f370f = this.e.length - 1;
            this.f371g = 0;
            this.f372h = 0;
        }

        public final int c(int i2) {
            return this.f370f + 1 + i2;
        }

        public final int d(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i3 = this.f370f;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    o.l0.k.a[] aVarArr = this.e;
                    i2 -= aVarArr[length].c;
                    this.f372h -= aVarArr[length].c;
                    this.f371g--;
                    i4++;
                }
                o.l0.k.a[] aVarArr2 = this.e;
                System.arraycopy(aVarArr2, i3 + 1, aVarArr2, i3 + 1 + i4, this.f371g);
                this.f370f += i4;
            }
            return i4;
        }

        public List<o.l0.k.a> e() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        public final ByteString f(int i2) {
            if (h(i2)) {
                return b.a[i2].a;
            }
            int c = c(i2 - b.a.length);
            if (c >= 0) {
                o.l0.k.a[] aVarArr = this.e;
                if (c < aVarArr.length) {
                    return aVarArr[c].a;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        public final void g(int i2, o.l0.k.a aVar) {
            this.a.add(aVar);
            int i3 = aVar.c;
            if (i2 != -1) {
                i3 -= this.e[c(i2)].c;
            }
            int i4 = this.d;
            if (i3 > i4) {
                b();
                return;
            }
            int d = d((this.f372h + i3) - i4);
            if (i2 == -1) {
                int i5 = this.f371g + 1;
                o.l0.k.a[] aVarArr = this.e;
                if (i5 > aVarArr.length) {
                    o.l0.k.a[] aVarArr2 = new o.l0.k.a[aVarArr.length * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.f370f = this.e.length - 1;
                    this.e = aVarArr2;
                }
                int i6 = this.f370f;
                this.f370f = i6 - 1;
                this.e[i6] = aVar;
                this.f371g++;
            } else {
                this.e[i2 + c(i2) + d] = aVar;
            }
            this.f372h += i3;
        }

        public final boolean h(int i2) {
            return i2 >= 0 && i2 <= b.a.length - 1;
        }

        public final int i() {
            return this.b.readByte() & 255;
        }

        public ByteString j() {
            int i2 = i();
            boolean z = (i2 & BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) == 128;
            int m2 = m(i2, 127);
            if (z) {
                return ByteString.of(i.f().c(this.b.A(m2)));
            }
            return this.b.h(m2);
        }

        public void k() {
            while (!this.b.m()) {
                int readByte = this.b.readByte() & 255;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                }
                if ((readByte & BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) == 128) {
                    l(m(readByte, 127) - 1);
                } else if (readByte == 64) {
                    o();
                } else if ((readByte & 64) == 64) {
                    n(m(readByte, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    int m2 = m(readByte, 31);
                    this.d = m2;
                    if (m2 >= 0 && m2 <= this.c) {
                        a();
                    } else {
                        throw new IOException("Invalid dynamic table size update " + this.d);
                    }
                } else if (readByte != 16 && readByte != 0) {
                    p(m(readByte, 15) - 1);
                } else {
                    q();
                }
            }
        }

        public final void l(int i2) {
            if (h(i2)) {
                this.a.add(b.a[i2]);
                return;
            }
            int c = c(i2 - b.a.length);
            if (c >= 0) {
                o.l0.k.a[] aVarArr = this.e;
                if (c < aVarArr.length) {
                    this.a.add(aVarArr[c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        public int m(int i2, int i3) {
            int i4 = i2 & i3;
            if (i4 < i3) {
                return i4;
            }
            int i5 = 0;
            while (true) {
                int i6 = i();
                if ((i6 & BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) == 0) {
                    return i3 + (i6 << i5);
                }
                i3 += (i6 & 127) << i5;
                i5 += 7;
            }
        }

        public final void n(int i2) {
            g(-1, new o.l0.k.a(f(i2), j()));
        }

        public final void o() {
            ByteString j2 = j();
            b.a(j2);
            g(-1, new o.l0.k.a(j2, j()));
        }

        public final void p(int i2) {
            this.a.add(new o.l0.k.a(f(i2), j()));
        }

        public final void q() {
            ByteString j2 = j();
            b.a(j2);
            this.a.add(new o.l0.k.a(j2, j()));
        }

        public a(int i2, int i3, r rVar) {
            this.a = new ArrayList();
            this.e = new o.l0.k.a[8];
            this.f370f = r0.length - 1;
            this.f371g = 0;
            this.f372h = 0;
            this.c = i2;
            this.d = i3;
            this.b = p.k.d(rVar);
        }
    }

    /* compiled from: Hpack.java */
    /* renamed from: o.l0.k.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C0038b {
        public final p.c a;
        public final boolean b;
        public int c;
        public boolean d;
        public int e;

        /* renamed from: f, reason: collision with root package name */
        public o.l0.k.a[] f373f;

        /* renamed from: g, reason: collision with root package name */
        public int f374g;

        /* renamed from: h, reason: collision with root package name */
        public int f375h;

        /* renamed from: i, reason: collision with root package name */
        public int f376i;

        public C0038b(p.c cVar) {
            this(4096, true, cVar);
        }

        public final void a() {
            int i2 = this.e;
            int i3 = this.f376i;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    c(i3 - i2);
                }
            }
        }

        public final void b() {
            Arrays.fill(this.f373f, (Object) null);
            this.f374g = this.f373f.length - 1;
            this.f375h = 0;
            this.f376i = 0;
        }

        public final int c(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.f373f.length;
                while (true) {
                    length--;
                    i3 = this.f374g;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    o.l0.k.a[] aVarArr = this.f373f;
                    i2 -= aVarArr[length].c;
                    this.f376i -= aVarArr[length].c;
                    this.f375h--;
                    i4++;
                }
                o.l0.k.a[] aVarArr2 = this.f373f;
                System.arraycopy(aVarArr2, i3 + 1, aVarArr2, i3 + 1 + i4, this.f375h);
                o.l0.k.a[] aVarArr3 = this.f373f;
                int i5 = this.f374g;
                Arrays.fill(aVarArr3, i5 + 1, i5 + 1 + i4, (Object) null);
                this.f374g += i4;
            }
            return i4;
        }

        public final void d(o.l0.k.a aVar) {
            int i2 = aVar.c;
            int i3 = this.e;
            if (i2 > i3) {
                b();
                return;
            }
            c((this.f376i + i2) - i3);
            int i4 = this.f375h + 1;
            o.l0.k.a[] aVarArr = this.f373f;
            if (i4 > aVarArr.length) {
                o.l0.k.a[] aVarArr2 = new o.l0.k.a[aVarArr.length * 2];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.f374g = this.f373f.length - 1;
                this.f373f = aVarArr2;
            }
            int i5 = this.f374g;
            this.f374g = i5 - 1;
            this.f373f[i5] = aVar;
            this.f375h++;
            this.f376i += i2;
        }

        public void e(int i2) {
            int min = Math.min(i2, 16384);
            int i3 = this.e;
            if (i3 == min) {
                return;
            }
            if (min < i3) {
                this.c = Math.min(this.c, min);
            }
            this.d = true;
            this.e = min;
            a();
        }

        public void f(ByteString byteString) {
            if (this.b && i.f().e(byteString) < byteString.size()) {
                p.c cVar = new p.c();
                i.f().d(byteString, cVar);
                ByteString Y = cVar.Y();
                h(Y.size(), 127, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                this.a.i0(Y);
                return;
            }
            h(byteString.size(), 127, 0);
            this.a.i0(byteString);
        }

        public void g(List<o.l0.k.a> list) {
            int i2;
            int i3;
            if (this.d) {
                int i4 = this.c;
                if (i4 < this.e) {
                    h(i4, 31, 32);
                }
                this.d = false;
                this.c = Integer.MAX_VALUE;
                h(this.e, 31, 32);
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                o.l0.k.a aVar = list.get(i5);
                ByteString asciiLowercase = aVar.a.toAsciiLowercase();
                ByteString byteString = aVar.b;
                Integer num = b.b.get(asciiLowercase);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        o.l0.k.a[] aVarArr = b.a;
                        if (Objects.equals(aVarArr[i2 - 1].b, byteString)) {
                            i3 = i2;
                        } else if (Objects.equals(aVarArr[i2].b, byteString)) {
                            i3 = i2;
                            i2++;
                        }
                    }
                    i3 = i2;
                    i2 = -1;
                } else {
                    i2 = -1;
                    i3 = -1;
                }
                if (i2 == -1) {
                    int i6 = this.f374g + 1;
                    int length = this.f373f.length;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        if (Objects.equals(this.f373f[i6].a, asciiLowercase)) {
                            if (Objects.equals(this.f373f[i6].b, byteString)) {
                                i2 = b.a.length + (i6 - this.f374g);
                                break;
                            } else if (i3 == -1) {
                                i3 = (i6 - this.f374g) + b.a.length;
                            }
                        }
                        i6++;
                    }
                }
                if (i2 != -1) {
                    h(i2, 127, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                } else if (i3 == -1) {
                    this.a.l0(64);
                    f(asciiLowercase);
                    f(byteString);
                    d(aVar);
                } else if (asciiLowercase.startsWith(o.l0.k.a.d) && !o.l0.k.a.f369i.equals(asciiLowercase)) {
                    h(i3, 15, 0);
                    f(byteString);
                } else {
                    h(i3, 63, 64);
                    f(byteString);
                    d(aVar);
                }
            }
        }

        public void h(int i2, int i3, int i4) {
            if (i2 < i3) {
                this.a.l0(i2 | i4);
                return;
            }
            this.a.l0(i4 | i3);
            int i5 = i2 - i3;
            while (i5 >= 128) {
                this.a.l0(128 | (i5 & 127));
                i5 >>>= 7;
            }
            this.a.l0(i5);
        }

        public C0038b(int i2, boolean z, p.c cVar) {
            this.c = Integer.MAX_VALUE;
            this.f373f = new o.l0.k.a[8];
            this.f374g = r0.length - 1;
            this.f375h = 0;
            this.f376i = 0;
            this.e = i2;
            this.b = z;
            this.a = cVar;
        }
    }

    static {
        ByteString byteString = o.l0.k.a.f366f;
        ByteString byteString2 = o.l0.k.a.f367g;
        ByteString byteString3 = o.l0.k.a.f368h;
        ByteString byteString4 = o.l0.k.a.e;
        a = new o.l0.k.a[]{new o.l0.k.a(o.l0.k.a.f369i, ""), new o.l0.k.a(byteString, "GET"), new o.l0.k.a(byteString, "POST"), new o.l0.k.a(byteString2, "/"), new o.l0.k.a(byteString2, "/index.html"), new o.l0.k.a(byteString3, "http"), new o.l0.k.a(byteString3, "https"), new o.l0.k.a(byteString4, "200"), new o.l0.k.a(byteString4, "204"), new o.l0.k.a(byteString4, "206"), new o.l0.k.a(byteString4, "304"), new o.l0.k.a(byteString4, "400"), new o.l0.k.a(byteString4, "404"), new o.l0.k.a(byteString4, "500"), new o.l0.k.a("accept-charset", ""), new o.l0.k.a("accept-encoding", "gzip, deflate"), new o.l0.k.a("accept-language", ""), new o.l0.k.a("accept-ranges", ""), new o.l0.k.a("accept", ""), new o.l0.k.a("access-control-allow-origin", ""), new o.l0.k.a("age", ""), new o.l0.k.a("allow", ""), new o.l0.k.a("authorization", ""), new o.l0.k.a("cache-control", ""), new o.l0.k.a("content-disposition", ""), new o.l0.k.a("content-encoding", ""), new o.l0.k.a("content-language", ""), new o.l0.k.a("content-length", ""), new o.l0.k.a("content-location", ""), new o.l0.k.a("content-range", ""), new o.l0.k.a("content-type", ""), new o.l0.k.a("cookie", ""), new o.l0.k.a("date", ""), new o.l0.k.a("etag", ""), new o.l0.k.a("expect", ""), new o.l0.k.a("expires", ""), new o.l0.k.a("from", ""), new o.l0.k.a("host", ""), new o.l0.k.a("if-match", ""), new o.l0.k.a("if-modified-since", ""), new o.l0.k.a("if-none-match", ""), new o.l0.k.a("if-range", ""), new o.l0.k.a("if-unmodified-since", ""), new o.l0.k.a("last-modified", ""), new o.l0.k.a("link", ""), new o.l0.k.a("location", ""), new o.l0.k.a("max-forwards", ""), new o.l0.k.a("proxy-authenticate", ""), new o.l0.k.a("proxy-authorization", ""), new o.l0.k.a("range", ""), new o.l0.k.a("referer", ""), new o.l0.k.a("refresh", ""), new o.l0.k.a("retry-after", ""), new o.l0.k.a("server", ""), new o.l0.k.a("set-cookie", ""), new o.l0.k.a("strict-transport-security", ""), new o.l0.k.a("transfer-encoding", ""), new o.l0.k.a("user-agent", ""), new o.l0.k.a("vary", ""), new o.l0.k.a("via", ""), new o.l0.k.a("www-authenticate", "")};
        b = b();
    }

    public static ByteString a(ByteString byteString) {
        int size = byteString.size();
        for (int i2 = 0; i2 < size; i2++) {
            byte b2 = byteString.getByte(i2);
            if (b2 >= 65 && b2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    public static Map<ByteString, Integer> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i2 = 0;
        while (true) {
            o.l0.k.a[] aVarArr = a;
            if (i2 < aVarArr.length) {
                if (!linkedHashMap.containsKey(aVarArr[i2].a)) {
                    linkedHashMap.put(aVarArr[i2].a, Integer.valueOf(i2));
                }
                i2++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }
}
