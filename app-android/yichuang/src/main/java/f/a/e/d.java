package f.a.e;

import com.ss.android.socialbase.downloader.constants.SpJsonConstants;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ttnet.org.chromium.net.impl.URLDispatch;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Hpack.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d {
    static final c[] a = {new c(c.f1448f, ""), new c(c.c, "GET"), new c(c.c, "POST"), new c(c.f1446d, "/"), new c(c.f1446d, "/index.html"), new c(c.f1447e, "http"), new c(c.f1447e, "https"), new c(c.b, "200"), new c(c.b, "204"), new c(c.b, "206"), new c(c.b, "304"), new c(c.b, "400"), new c(c.b, "404"), new c(c.b, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c(SpJsonConstants.CACHE_CONTROL, ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c(URLDispatch.KEY_ETAG, ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c(DownloadUtils.IF_MODIFIED_SINCE, ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
    static final Map<g.f, Integer> b = a();

    /* compiled from: Hpack.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a {
        c[] a;
        int b;
        int c;

        /* renamed from: d, reason: collision with root package name */
        int f1450d;

        /* renamed from: e, reason: collision with root package name */
        private final List<c> f1451e;

        /* renamed from: f, reason: collision with root package name */
        private final g.e f1452f;

        /* renamed from: g, reason: collision with root package name */
        private final int f1453g;
        private int h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i, s sVar) {
            this(i, i, (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite"));
        }

        a(int i, int i2, s sVar) {
            s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite");
            this.f1451e = new ArrayList();
            this.a = new c[8];
            this.b = r0.length - 1;
            this.c = 0;
            this.f1450d = 0;
            this.f1453g = i;
            this.h = i2;
            this.f1452f = g.l.a(sVar2);
        }

        private void d() {
            int i = this.h;
            int i2 = this.f1450d;
            if (i < i2) {
                if (i == 0) {
                    e();
                } else {
                    a(i2 - i);
                }
            }
        }

        private void e() {
            Arrays.fill(this.a, (Object) null);
            this.b = this.a.length - 1;
            this.c = 0;
            this.f1450d = 0;
        }

        private int a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.a.length;
                while (true) {
                    length--;
                    i2 = this.b;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    i -= this.a[length].i;
                    this.f1450d -= this.a[length].i;
                    this.c--;
                    i3++;
                }
                c[] cVarArr = this.a;
                System.arraycopy(cVarArr, i2 + 1, cVarArr, i2 + 1 + i3, this.c);
                this.b += i3;
            }
            return i3;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() throws IOException {
            while (!this.f1452f.g()) {
                int j = this.f1452f.j() & 255;
                if (j == 128) {
                    throw new IOException("index == 0");
                }
                if ((j & MainDexIgnore.IGNORE_METHODS_STATIC) == 128) {
                    b(a(j, 127) - 1);
                } else if (j == 64) {
                    g();
                } else if ((j & 64) == 64) {
                    e(a(j, 63) - 1);
                } else if ((j & 32) == 32) {
                    int a = a(j, 31);
                    this.h = a;
                    if (a < 0 || a > this.f1453g) {
                        throw new IOException("Invalid dynamic table size update " + this.h);
                    }
                    d();
                } else if (j == 16 || j == 0) {
                    f();
                } else {
                    d(a(j, 15) - 1);
                }
            }
        }

        public List<c> b() {
            ArrayList arrayList = new ArrayList(this.f1451e);
            this.f1451e.clear();
            return arrayList;
        }

        private void b(int i) throws IOException {
            if (g(i)) {
                this.f1451e.add(d.a[i]);
                return;
            }
            int c = c(i - d.a.length);
            if (c >= 0) {
                c[] cVarArr = this.a;
                if (c < cVarArr.length) {
                    this.f1451e.add(cVarArr[c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private int c(int i) {
            return this.b + 1 + i;
        }

        private void d(int i) throws IOException {
            this.f1451e.add(new c(f(i), c()));
        }

        private void f() throws IOException {
            this.f1451e.add(new c(d.a(c()), c()));
        }

        private void e(int i) throws IOException {
            a(-1, new c(f(i), c()));
        }

        private void g() throws IOException {
            a(-1, new c(d.a(c()), c()));
        }

        private g.f f(int i) throws IOException {
            if (g(i)) {
                return d.a[i].f1449g;
            }
            int c = c(i - d.a.length);
            if (c >= 0) {
                c[] cVarArr = this.a;
                if (c < cVarArr.length) {
                    return cVarArr[c].f1449g;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private boolean g(int i) {
            return i >= 0 && i <= d.a.length - 1;
        }

        private void a(int i, c cVar) {
            this.f1451e.add(cVar);
            int i2 = cVar.i;
            if (i != -1) {
                i2 -= this.a[c(i)].i;
            }
            int i3 = this.h;
            if (i2 > i3) {
                e();
                return;
            }
            int a = a((this.f1450d + i2) - i3);
            if (i == -1) {
                int i4 = this.c + 1;
                c[] cVarArr = this.a;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.b = this.a.length - 1;
                    this.a = cVarArr2;
                }
                int i5 = this.b;
                this.b = i5 - 1;
                this.a[i5] = cVar;
                this.c++;
            } else {
                this.a[i + c(i) + a] = cVar;
            }
            this.f1450d += i2;
        }

        private int h() throws IOException {
            return this.f1452f.j() & 255;
        }

        int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int h = h();
                if ((h & MainDexIgnore.IGNORE_METHODS_STATIC) == 0) {
                    return i2 + (h << i4);
                }
                i2 += (h & 127) << i4;
                i4 += 7;
            }
        }

        g.f c() throws IOException {
            int h = h();
            boolean z = (h & MainDexIgnore.IGNORE_METHODS_STATIC) == 128;
            int a = a(h, 127);
            if (z) {
                return g.f.a(k.a().a(this.f1452f.g(a)));
            }
            return this.f1452f.c(a);
        }
    }

    private static Map<g.f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i = 0;
        while (true) {
            c[] cVarArr = a;
            if (i < cVarArr.length) {
                if (!linkedHashMap.containsKey(cVarArr[i].f1449g)) {
                    linkedHashMap.put(cVarArr[i].f1449g, Integer.valueOf(i));
                }
                i++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }

    /* compiled from: Hpack.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class b {
        int a;
        int b;
        c[] c;

        /* renamed from: d, reason: collision with root package name */
        int f1454d;

        /* renamed from: e, reason: collision with root package name */
        int f1455e;

        /* renamed from: f, reason: collision with root package name */
        int f1456f;

        /* renamed from: g, reason: collision with root package name */
        private final g.c f1457g;
        private final boolean h;
        private int i;
        private boolean j;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(g.c cVar) {
            this(4096, true, cVar);
        }

        b(int i, boolean z, g.c cVar) {
            this.i = Integer.MAX_VALUE;
            this.c = new c[8];
            this.f1454d = r0.length - 1;
            this.f1455e = 0;
            this.f1456f = 0;
            this.a = i;
            this.b = i;
            this.h = z;
            this.f1457g = cVar;
        }

        private void a() {
            Arrays.fill(this.c, (Object) null);
            this.f1454d = this.c.length - 1;
            this.f1455e = 0;
            this.f1456f = 0;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    i2 = this.f1454d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    i -= this.c[length].i;
                    this.f1456f -= this.c[length].i;
                    this.f1455e--;
                    i3++;
                }
                c[] cVarArr = this.c;
                System.arraycopy(cVarArr, i2 + 1, cVarArr, i2 + 1 + i3, this.f1455e);
                c[] cVarArr2 = this.c;
                int i4 = this.f1454d;
                Arrays.fill(cVarArr2, i4 + 1, i4 + 1 + i3, (Object) null);
                this.f1454d += i3;
            }
            return i3;
        }

        private void a(c cVar) {
            int i = cVar.i;
            int i2 = this.b;
            if (i > i2) {
                a();
                return;
            }
            b((this.f1456f + i) - i2);
            int i3 = this.f1455e + 1;
            c[] cVarArr = this.c;
            if (i3 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f1454d = this.c.length - 1;
                this.c = cVarArr2;
            }
            int i4 = this.f1454d;
            this.f1454d = i4 - 1;
            this.c[i4] = cVar;
            this.f1455e++;
            this.f1456f += i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(List<c> list) throws IOException {
            int i;
            int i2;
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            if (this.j) {
                int i3 = this.i;
                if (i3 < this.b) {
                    a(i3, 31, 32);
                }
                this.j = false;
                this.i = Integer.MAX_VALUE;
                a(this.b, 31, 32);
            }
            int size = list2.size();
            for (int i4 = 0; i4 < size; i4++) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(list2.get(i4), c.class, "com.byted.broadcast.lite");
                g.f f2 = cVar.f1449g.f();
                g.f fVar = cVar.h;
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(d.b.get(f2), Integer.class, "com.byted.broadcast.lite");
                if (num != null) {
                    i = num.intValue() + 1;
                    if (i > 1 && i < 8) {
                        if (f.a.c.a(d.a[i - 1].h, fVar)) {
                            i2 = i;
                        } else if (f.a.c.a(d.a[i].h, fVar)) {
                            i2 = i;
                            i++;
                        }
                    }
                    i2 = i;
                    i = -1;
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (i == -1) {
                    int i5 = this.f1454d + 1;
                    int length = this.c.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (f.a.c.a(this.c[i5].f1449g, f2)) {
                            if (f.a.c.a(this.c[i5].h, fVar)) {
                                i = d.a.length + (i5 - this.f1454d);
                                break;
                            } else if (i2 == -1) {
                                i2 = (i5 - this.f1454d) + d.a.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i != -1) {
                    a(i, 127, MainDexIgnore.IGNORE_METHODS_STATIC);
                } else if (i2 == -1) {
                    this.f1457g.k(64);
                    a(f2);
                    a(fVar);
                    a(cVar);
                } else if (f2.a(c.a) && !c.f1448f.equals(f2)) {
                    a(i2, 15, 0);
                    a(fVar);
                } else {
                    a(i2, 63, 64);
                    a(fVar);
                    a(cVar);
                }
            }
        }

        void a(int i, int i2, int i3) {
            if (i < i2) {
                this.f1457g.k(i | i3);
                return;
            }
            this.f1457g.k(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f1457g.k(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f1457g.k(i4);
        }

        void a(g.f fVar) throws IOException {
            if (this.h && k.a().a(fVar) < fVar.g()) {
                g.c cVar = new g.c();
                k.a().a(fVar, cVar);
                g.f r = cVar.r();
                a(r.g(), 127, MainDexIgnore.IGNORE_METHODS_STATIC);
                this.f1457g.b(r);
                return;
            }
            a(fVar.g(), 127, 0);
            this.f1457g.b(fVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(int i) {
            this.a = i;
            int min = Math.min(i, 16384);
            int i2 = this.b;
            if (i2 == min) {
                return;
            }
            if (min < i2) {
                this.i = Math.min(this.i, min);
            }
            this.j = true;
            this.b = min;
            b();
        }

        private void b() {
            int i = this.b;
            int i2 = this.f1456f;
            if (i < i2) {
                if (i == 0) {
                    a();
                } else {
                    b(i2 - i);
                }
            }
        }
    }

    static g.f a(g.f fVar) throws IOException {
        int g2 = fVar.g();
        for (int i = 0; i < g2; i++) {
            byte a2 = fVar.a(i);
            if (a2 >= 65 && a2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.a());
            }
        }
        return fVar;
    }
}
